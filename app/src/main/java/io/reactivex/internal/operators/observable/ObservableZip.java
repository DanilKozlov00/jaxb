package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableZip<T, R> extends Observable<R> {
    final ObservableSource<? extends T>[] a;
    final Iterable<? extends ObservableSource<? extends T>> b;
    final Function<? super Object[], ? extends R> c;
    final int d;
    final boolean e;

    public ObservableZip(ObservableSource<? extends T>[] observableSourceArr, Iterable<? extends ObservableSource<? extends T>> iterable, Function<? super Object[], ? extends R> function, int i, boolean z) {
        this.a = observableSourceArr;
        this.b = iterable;
        this.c = function;
        this.d = i;
        this.e = z;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(Observer<? super R> observer) {
        int length;
        ObservableSource<? extends T>[] observableSourceArr;
        ObservableSource<? extends T>[] observableSourceArr2 = this.a;
        if (observableSourceArr2 == null) {
            observableSourceArr2 = new Observable[8];
            length = 0;
            for (ObservableSource<? extends T> observableSource : this.b) {
                if (length == observableSourceArr2.length) {
                    observableSourceArr = new ObservableSource[(length >> 2) + length];
                    System.arraycopy(observableSourceArr2, 0, observableSourceArr, 0, length);
                } else {
                    observableSourceArr = observableSourceArr2;
                }
                observableSourceArr[length] = observableSource;
                length++;
                observableSourceArr2 = observableSourceArr;
            }
        } else {
            length = observableSourceArr2.length;
        }
        if (length == 0) {
            EmptyDisposable.complete(observer);
        } else {
            new ZipCoordinator(observer, this.c, length, this.e).a(observableSourceArr2, this.d);
        }
    }

    static final class ZipCoordinator<T, R> extends AtomicInteger implements Disposable {
        private static final long serialVersionUID = 2983708048395377667L;
        final Observer<? super R> a;
        final Function<? super Object[], ? extends R> b;
        final ZipObserver<T, R>[] c;
        final T[] d;
        final boolean e;
        volatile boolean f;

        ZipCoordinator(Observer<? super R> observer, Function<? super Object[], ? extends R> function, int i, boolean z) {
            this.a = observer;
            this.b = function;
            this.c = new ZipObserver[i];
            this.d = (T[]) new Object[i];
            this.e = z;
        }

        public void a(ObservableSource<? extends T>[] observableSourceArr, int i) {
            ZipObserver<T, R>[] zipObserverArr = this.c;
            int length = zipObserverArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                zipObserverArr[i2] = new ZipObserver<>(this, i);
            }
            lazySet(0);
            this.a.onSubscribe(this);
            for (int i3 = 0; i3 < length && !this.f; i3++) {
                observableSourceArr[i3].subscribe(zipObserverArr[i3]);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (!this.f) {
                this.f = true;
                b();
                if (getAndIncrement() == 0) {
                    c();
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.f;
        }

        void a() {
            c();
            b();
        }

        void b() {
            for (ZipObserver<T, R> zipObserver : this.c) {
                zipObserver.a();
            }
        }

        void c() {
            for (ZipObserver<T, R> zipObserver : this.c) {
                zipObserver.b.clear();
            }
        }

        public void d() {
            Throwable th;
            int i;
            if (getAndIncrement() == 0) {
                ZipObserver<T, R>[] zipObserverArr = this.c;
                Observer<? super R> observer = this.a;
                T[] tArr = this.d;
                boolean z = this.e;
                int i2 = 1;
                while (true) {
                    int i3 = 0;
                    int length = zipObserverArr.length;
                    int i4 = 0;
                    int i5 = 0;
                    while (i4 < length) {
                        ZipObserver<T, R> zipObserver = zipObserverArr[i4];
                        if (tArr[i5] == null) {
                            boolean z2 = zipObserver.c;
                            T tPoll = zipObserver.b.poll();
                            boolean z3 = tPoll == null;
                            if (!a(z2, z3, observer, z, zipObserver)) {
                                if (!z3) {
                                    tArr[i5] = tPoll;
                                    i = i3;
                                } else {
                                    i = i3 + 1;
                                }
                                i3 = i;
                            } else {
                                return;
                            }
                        } else if (zipObserver.c && !z && (th = zipObserver.d) != null) {
                            this.f = true;
                            a();
                            observer.onError(th);
                            return;
                        }
                        i4++;
                        i5++;
                    }
                    if (i3 == 0) {
                        try {
                            observer.onNext((Object) ObjectHelper.a(this.b.apply(tArr.clone()), "The zipper returned a null value"));
                            Arrays.fill(tArr, (Object) null);
                        } catch (Throwable th2) {
                            Exceptions.b(th2);
                            a();
                            observer.onError(th2);
                            return;
                        }
                    } else {
                        int iAddAndGet = addAndGet(-i2);
                        if (iAddAndGet == 0) {
                            return;
                        } else {
                            i2 = iAddAndGet;
                        }
                    }
                }
            }
        }

        boolean a(boolean z, boolean z2, Observer<? super R> observer, boolean z3, ZipObserver<?, ?> zipObserver) {
            if (this.f) {
                a();
                return true;
            }
            if (z) {
                if (z3) {
                    if (z2) {
                        Throwable th = zipObserver.d;
                        this.f = true;
                        a();
                        if (th != null) {
                            observer.onError(th);
                            return true;
                        }
                        observer.onComplete();
                        return true;
                    }
                } else {
                    Throwable th2 = zipObserver.d;
                    if (th2 != null) {
                        this.f = true;
                        a();
                        observer.onError(th2);
                        return true;
                    }
                    if (z2) {
                        this.f = true;
                        a();
                        observer.onComplete();
                        return true;
                    }
                }
            }
            return false;
        }
    }

    static final class ZipObserver<T, R> implements Observer<T> {
        final ZipCoordinator<T, R> a;
        final SpscLinkedArrayQueue<T> b;
        volatile boolean c;
        Throwable d;
        final AtomicReference<Disposable> e = new AtomicReference<>();

        ZipObserver(ZipCoordinator<T, R> zipCoordinator, int i) {
            this.a = zipCoordinator;
            this.b = new SpscLinkedArrayQueue<>(i);
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            DisposableHelper.setOnce(this.e, disposable);
        }

        @Override // io.reactivex.Observer
        public void onNext(T t) {
            this.b.offer(t);
            this.a.d();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.d = th;
            this.c = true;
            this.a.d();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.c = true;
            this.a.d();
        }

        public void a() {
            DisposableHelper.dispose(this.e);
        }
    }
}
