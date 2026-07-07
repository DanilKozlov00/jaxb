package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.observers.DisposableObserver;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subjects.UnicastSubject;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableWindowBoundarySupplier<T, B> extends AbstractObservableWithUpstream<T, Observable<T>> {
    final Callable<? extends ObservableSource<B>> b;
    final int c;

    public ObservableWindowBoundarySupplier(ObservableSource<T> observableSource, Callable<? extends ObservableSource<B>> callable, int i) {
        super(observableSource);
        this.b = callable;
        this.c = i;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(Observer<? super Observable<T>> observer) {
        this.a.subscribe(new WindowBoundaryMainObserver(observer, this.c, this.b));
    }

    static final class WindowBoundaryMainObserver<T, B> extends AtomicInteger implements Observer<T>, Disposable, Runnable {
        static final WindowBoundaryInnerObserver<Object, Object> d = new WindowBoundaryInnerObserver<>(null);
        static final Object j = new Object();
        private static final long serialVersionUID = 2233020065421370272L;
        final Observer<? super Observable<T>> a;
        final int b;
        final AtomicReference<WindowBoundaryInnerObserver<T, B>> c = new AtomicReference<>();
        final AtomicInteger e = new AtomicInteger(1);
        final MpscLinkedQueue<Object> f = new MpscLinkedQueue<>();
        final AtomicThrowable g = new AtomicThrowable();
        final AtomicBoolean h = new AtomicBoolean();
        final Callable<? extends ObservableSource<B>> i;
        Disposable k;
        volatile boolean l;
        UnicastSubject<T> m;

        WindowBoundaryMainObserver(Observer<? super Observable<T>> observer, int i, Callable<? extends ObservableSource<B>> callable) {
            this.a = observer;
            this.b = i;
            this.i = callable;
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.validate(this.k, disposable)) {
                this.k = disposable;
                this.a.onSubscribe(this);
                this.f.offer(j);
                c();
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(T t) {
            this.f.offer(t);
            c();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            a();
            if (this.g.addThrowable(th)) {
                this.l = true;
                c();
            } else {
                RxJavaPlugins.a(th);
            }
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            a();
            this.l = true;
            c();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (this.h.compareAndSet(false, true)) {
                a();
                if (this.e.decrementAndGet() == 0) {
                    this.k.dispose();
                }
            }
        }

        void a() {
            WindowBoundaryInnerObserver<T, B> andSet = this.c.getAndSet((WindowBoundaryInnerObserver<T, B>) d);
            if (andSet != null && andSet != d) {
                andSet.dispose();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.h.get();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.e.decrementAndGet() == 0) {
                this.k.dispose();
            }
        }

        void a(WindowBoundaryInnerObserver<T, B> windowBoundaryInnerObserver) {
            this.c.compareAndSet(windowBoundaryInnerObserver, null);
            this.f.offer(j);
            c();
        }

        void a(Throwable th) {
            this.k.dispose();
            if (this.g.addThrowable(th)) {
                this.l = true;
                c();
            } else {
                RxJavaPlugins.a(th);
            }
        }

        void b() {
            this.k.dispose();
            this.l = true;
            c();
        }

        void c() {
            if (getAndIncrement() == 0) {
                Observer<? super Observable<T>> observer = this.a;
                MpscLinkedQueue<Object> mpscLinkedQueue = this.f;
                AtomicThrowable atomicThrowable = this.g;
                int i = 1;
                while (this.e.get() != 0) {
                    UnicastSubject<T> unicastSubject = this.m;
                    boolean z = this.l;
                    if (z && atomicThrowable.get() != null) {
                        mpscLinkedQueue.clear();
                        Throwable thTerminate = atomicThrowable.terminate();
                        if (unicastSubject != null) {
                            this.m = null;
                            unicastSubject.onError(thTerminate);
                        }
                        observer.onError(thTerminate);
                        return;
                    }
                    Object objPoll = mpscLinkedQueue.poll();
                    boolean z2 = objPoll == null;
                    if (z && z2) {
                        Throwable thTerminate2 = atomicThrowable.terminate();
                        if (thTerminate2 == null) {
                            if (unicastSubject != null) {
                                this.m = null;
                                unicastSubject.onComplete();
                            }
                            observer.onComplete();
                            return;
                        }
                        if (unicastSubject != null) {
                            this.m = null;
                            unicastSubject.onError(thTerminate2);
                        }
                        observer.onError(thTerminate2);
                        return;
                    }
                    if (!z2) {
                        if (objPoll != j) {
                            unicastSubject.onNext((T) objPoll);
                        } else {
                            if (unicastSubject != null) {
                                this.m = null;
                                unicastSubject.onComplete();
                            }
                            if (!this.h.get()) {
                                UnicastSubject<T> unicastSubjectA = UnicastSubject.a(this.b, this);
                                this.m = unicastSubjectA;
                                this.e.getAndIncrement();
                                try {
                                    ObservableSource observableSource = (ObservableSource) ObjectHelper.a(this.i.call(), "The other Callable returned a null ObservableSource");
                                    WindowBoundaryInnerObserver<T, B> windowBoundaryInnerObserver = new WindowBoundaryInnerObserver<>(this);
                                    if (this.c.compareAndSet(null, windowBoundaryInnerObserver)) {
                                        observableSource.subscribe(windowBoundaryInnerObserver);
                                        observer.onNext(unicastSubjectA);
                                    }
                                } catch (Throwable th) {
                                    Exceptions.b(th);
                                    atomicThrowable.addThrowable(th);
                                    this.l = true;
                                }
                            }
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
                mpscLinkedQueue.clear();
                this.m = null;
            }
        }
    }

    static final class WindowBoundaryInnerObserver<T, B> extends DisposableObserver<B> {
        final WindowBoundaryMainObserver<T, B> a;
        boolean b;

        WindowBoundaryInnerObserver(WindowBoundaryMainObserver<T, B> windowBoundaryMainObserver) {
            this.a = windowBoundaryMainObserver;
        }

        @Override // io.reactivex.Observer
        public void onNext(B b) {
            if (!this.b) {
                this.b = true;
                dispose();
                this.a.a(this);
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.b) {
                RxJavaPlugins.a(th);
            } else {
                this.b = true;
                this.a.a(th);
            }
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (!this.b) {
                this.b = true;
                this.a.b();
            }
        }
    }
}
