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
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableCombineLatest<T, R> extends Observable<R> {
    final ObservableSource<? extends T>[] a;
    final Iterable<? extends ObservableSource<? extends T>> b;
    final Function<? super Object[], ? extends R> c;
    final int d;
    final boolean e;

    public ObservableCombineLatest(ObservableSource<? extends T>[] observableSourceArr, Iterable<? extends ObservableSource<? extends T>> iterable, Function<? super Object[], ? extends R> function, int i, boolean z) {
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
        ObservableSource<? extends T>[] observableSourceArr2;
        ObservableSource<? extends T>[] observableSourceArr3 = this.a;
        if (observableSourceArr3 == null) {
            ObservableSource<? extends T>[] observableSourceArr4 = new Observable[8];
            length = 0;
            for (ObservableSource<? extends T> observableSource : this.b) {
                if (length == observableSourceArr4.length) {
                    observableSourceArr2 = new ObservableSource[(length >> 2) + length];
                    System.arraycopy(observableSourceArr4, 0, observableSourceArr2, 0, length);
                } else {
                    observableSourceArr2 = observableSourceArr4;
                }
                observableSourceArr2[length] = observableSource;
                length++;
                observableSourceArr4 = observableSourceArr2;
            }
            observableSourceArr = observableSourceArr4;
        } else {
            length = observableSourceArr3.length;
            observableSourceArr = observableSourceArr3;
        }
        if (length == 0) {
            EmptyDisposable.complete(observer);
        } else {
            new LatestCoordinator(observer, this.c, length, this.d, this.e).a(observableSourceArr);
        }
    }

    static final class LatestCoordinator<T, R> extends AtomicInteger implements Disposable {
        private static final long serialVersionUID = 8567835998786448817L;
        final Observer<? super R> a;
        final Function<? super Object[], ? extends R> b;
        final CombinerObserver<T, R>[] c;
        Object[] d;
        final SpscLinkedArrayQueue<Object[]> e;
        final boolean f;
        volatile boolean g;
        volatile boolean h;
        final AtomicThrowable i = new AtomicThrowable();
        int j;
        int k;

        LatestCoordinator(Observer<? super R> observer, Function<? super Object[], ? extends R> function, int i, int i2, boolean z) {
            this.a = observer;
            this.b = function;
            this.f = z;
            this.d = new Object[i];
            CombinerObserver<T, R>[] combinerObserverArr = new CombinerObserver[i];
            for (int i3 = 0; i3 < i; i3++) {
                combinerObserverArr[i3] = new CombinerObserver<>(this, i3);
            }
            this.c = combinerObserverArr;
            this.e = new SpscLinkedArrayQueue<>(i2);
        }

        public void a(ObservableSource<? extends T>[] observableSourceArr) {
            CombinerObserver<T, R>[] combinerObserverArr = this.c;
            int length = combinerObserverArr.length;
            this.a.onSubscribe(this);
            for (int i = 0; i < length && !this.h && !this.g; i++) {
                observableSourceArr[i].subscribe(combinerObserverArr[i]);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (!this.g) {
                this.g = true;
                a();
                if (getAndIncrement() == 0) {
                    a((SpscLinkedArrayQueue<?>) this.e);
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.g;
        }

        void a() {
            for (CombinerObserver<T, R> combinerObserver : this.c) {
                combinerObserver.a();
            }
        }

        void a(SpscLinkedArrayQueue<?> spscLinkedArrayQueue) {
            synchronized (this) {
                this.d = null;
            }
            spscLinkedArrayQueue.clear();
        }

        void b() {
            if (getAndIncrement() == 0) {
                SpscLinkedArrayQueue<Object[]> spscLinkedArrayQueue = this.e;
                Observer<? super R> observer = this.a;
                boolean z = this.f;
                int i = 1;
                while (!this.g) {
                    if (!z && this.i.get() != null) {
                        a();
                        a((SpscLinkedArrayQueue<?>) spscLinkedArrayQueue);
                        observer.onError(this.i.terminate());
                        return;
                    }
                    boolean z2 = this.h;
                    Object[] objArrPoll = spscLinkedArrayQueue.poll();
                    boolean z3 = objArrPoll == null;
                    if (z2 && z3) {
                        a((SpscLinkedArrayQueue<?>) spscLinkedArrayQueue);
                        Throwable thTerminate = this.i.terminate();
                        if (thTerminate == null) {
                            observer.onComplete();
                            return;
                        } else {
                            observer.onError(thTerminate);
                            return;
                        }
                    }
                    if (!z3) {
                        try {
                            observer.onNext((Object) ObjectHelper.a(this.b.apply(objArrPoll), "The combiner returned a null value"));
                        } catch (Throwable th) {
                            Exceptions.b(th);
                            this.i.addThrowable(th);
                            a();
                            a((SpscLinkedArrayQueue<?>) spscLinkedArrayQueue);
                            observer.onError(this.i.terminate());
                            return;
                        }
                    } else {
                        int iAddAndGet = addAndGet(-i);
                        if (iAddAndGet == 0) {
                            return;
                        } else {
                            i = iAddAndGet;
                        }
                    }
                }
                a((SpscLinkedArrayQueue<?>) spscLinkedArrayQueue);
            }
        }

        void a(int i, T t) {
            boolean z = false;
            synchronized (this) {
                Object[] objArr = this.d;
                if (objArr != null) {
                    Object obj = objArr[i];
                    int i2 = this.j;
                    if (obj == null) {
                        i2++;
                        this.j = i2;
                    }
                    objArr[i] = t;
                    if (i2 == objArr.length) {
                        this.e.offer((Object[]) objArr.clone());
                        z = true;
                    }
                    if (z) {
                        b();
                    }
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0023 A[Catch: all -> 0x0032, TryCatch #0 {, blocks: (B:7:0x000e, B:9:0x0012, B:11:0x0014, B:14:0x001a, B:17:0x0026, B:16:0x0023), top: B:26:0x000e }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        void a(int r4, java.lang.Throwable r5) {
            /*
                r3 = this;
                r0 = 1
                io.reactivex.internal.util.AtomicThrowable r1 = r3.i
                boolean r1 = r1.addThrowable(r5)
                if (r1 == 0) goto L35
                boolean r1 = r3.f
                if (r1 == 0) goto L27
                monitor-enter(r3)
                java.lang.Object[] r1 = r3.d     // Catch: java.lang.Throwable -> L32
                if (r1 != 0) goto L14
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L32
            L13:
                return
            L14:
                r2 = r1[r4]     // Catch: java.lang.Throwable -> L32
                if (r2 != 0) goto L30
            L18:
                if (r0 != 0) goto L23
                int r2 = r3.k     // Catch: java.lang.Throwable -> L32
                int r2 = r2 + 1
                r3.k = r2     // Catch: java.lang.Throwable -> L32
                int r1 = r1.length     // Catch: java.lang.Throwable -> L32
                if (r2 != r1) goto L26
            L23:
                r1 = 1
                r3.h = r1     // Catch: java.lang.Throwable -> L32
            L26:
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L32
            L27:
                if (r0 == 0) goto L2c
                r3.a()
            L2c:
                r3.b()
                goto L13
            L30:
                r0 = 0
                goto L18
            L32:
                r0 = move-exception
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L32
                throw r0
            L35:
                io.reactivex.plugins.RxJavaPlugins.a(r5)
                goto L13
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableCombineLatest.LatestCoordinator.a(int, java.lang.Throwable):void");
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0017 A[Catch: all -> 0x0026, TryCatch #0 {, blocks: (B:4:0x0002, B:6:0x0006, B:8:0x0008, B:11:0x000e, B:14:0x001a, B:13:0x0017), top: B:22:0x0002 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        void a(int r4) {
            /*
                r3 = this;
                r0 = 1
                monitor-enter(r3)
                java.lang.Object[] r1 = r3.d     // Catch: java.lang.Throwable -> L26
                if (r1 != 0) goto L8
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L26
            L7:
                return
            L8:
                r2 = r1[r4]     // Catch: java.lang.Throwable -> L26
                if (r2 != 0) goto L24
            Lc:
                if (r0 != 0) goto L17
                int r2 = r3.k     // Catch: java.lang.Throwable -> L26
                int r2 = r2 + 1
                r3.k = r2     // Catch: java.lang.Throwable -> L26
                int r1 = r1.length     // Catch: java.lang.Throwable -> L26
                if (r2 != r1) goto L1a
            L17:
                r1 = 1
                r3.h = r1     // Catch: java.lang.Throwable -> L26
            L1a:
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L26
                if (r0 == 0) goto L20
                r3.a()
            L20:
                r3.b()
                goto L7
            L24:
                r0 = 0
                goto Lc
            L26:
                r0 = move-exception
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L26
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableCombineLatest.LatestCoordinator.a(int):void");
        }
    }

    static final class CombinerObserver<T, R> extends AtomicReference<Disposable> implements Observer<T> {
        private static final long serialVersionUID = -4823716997131257941L;
        final LatestCoordinator<T, R> a;
        final int b;

        CombinerObserver(LatestCoordinator<T, R> latestCoordinator, int i) {
            this.a = latestCoordinator;
            this.b = i;
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            DisposableHelper.setOnce(this, disposable);
        }

        @Override // io.reactivex.Observer
        public void onNext(T t) {
            this.a.a(this.b, t);
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.a.a(this.b, th);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.a.a(this.b);
        }

        public void a() {
            DisposableHelper.dispose(this);
        }
    }
}
