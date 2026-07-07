package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueDisposable;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.observers.InnerQueuedObserver;
import io.reactivex.internal.observers.InnerQueuedObserverSupport;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableConcatMapEager<T, R> extends AbstractObservableWithUpstream<T, R> {
    final Function<? super T, ? extends ObservableSource<? extends R>> b;
    final ErrorMode c;
    final int d;
    final int e;

    public ObservableConcatMapEager(ObservableSource<T> observableSource, Function<? super T, ? extends ObservableSource<? extends R>> function, ErrorMode errorMode, int i, int i2) {
        super(observableSource);
        this.b = function;
        this.c = errorMode;
        this.d = i;
        this.e = i2;
    }

    @Override // io.reactivex.Observable
    protected void subscribeActual(Observer<? super R> observer) {
        this.a.subscribe(new ConcatMapEagerMainObserver(observer, this.b, this.d, this.e, this.c));
    }

    static final class ConcatMapEagerMainObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable, InnerQueuedObserverSupport<R> {
        private static final long serialVersionUID = 8080567949447303262L;
        final Observer<? super R> a;
        final Function<? super T, ? extends ObservableSource<? extends R>> b;
        final int c;
        final int d;
        final ErrorMode e;
        final AtomicThrowable f = new AtomicThrowable();
        final ArrayDeque<InnerQueuedObserver<R>> g = new ArrayDeque<>();
        SimpleQueue<T> h;
        Disposable i;
        volatile boolean j;
        int k;
        volatile boolean l;
        InnerQueuedObserver<R> m;
        int n;

        ConcatMapEagerMainObserver(Observer<? super R> observer, Function<? super T, ? extends ObservableSource<? extends R>> function, int i, int i2, ErrorMode errorMode) {
            this.a = observer;
            this.b = function;
            this.c = i;
            this.d = i2;
            this.e = errorMode;
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.validate(this.i, disposable)) {
                this.i = disposable;
                if (disposable instanceof QueueDisposable) {
                    QueueDisposable queueDisposable = (QueueDisposable) disposable;
                    int iRequestFusion = queueDisposable.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.k = iRequestFusion;
                        this.h = queueDisposable;
                        this.j = true;
                        this.a.onSubscribe(this);
                        a();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.k = iRequestFusion;
                        this.h = queueDisposable;
                        this.a.onSubscribe(this);
                        return;
                    }
                }
                this.h = new SpscLinkedArrayQueue(this.d);
                this.a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(T t) {
            if (this.k == 0) {
                this.h.offer(t);
            }
            a();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f.addThrowable(th)) {
                this.j = true;
                a();
            } else {
                RxJavaPlugins.a(th);
            }
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.j = true;
            a();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (!this.l) {
                this.l = true;
                this.i.dispose();
                b();
            }
        }

        void b() {
            if (getAndIncrement() == 0) {
                do {
                    this.h.clear();
                    c();
                } while (decrementAndGet() != 0);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.l;
        }

        void c() {
            InnerQueuedObserver<R> innerQueuedObserver = this.m;
            if (innerQueuedObserver != null) {
                innerQueuedObserver.dispose();
            }
            while (true) {
                InnerQueuedObserver<R> innerQueuedObserverPoll = this.g.poll();
                if (innerQueuedObserverPoll == null) {
                    return;
                } else {
                    innerQueuedObserverPoll.dispose();
                }
            }
        }

        @Override // io.reactivex.internal.observers.InnerQueuedObserverSupport
        public void a(InnerQueuedObserver<R> innerQueuedObserver, R r) {
            innerQueuedObserver.queue().offer(r);
            a();
        }

        @Override // io.reactivex.internal.observers.InnerQueuedObserverSupport
        public void a(InnerQueuedObserver<R> innerQueuedObserver, Throwable th) {
            if (this.f.addThrowable(th)) {
                if (this.e == ErrorMode.IMMEDIATE) {
                    this.i.dispose();
                }
                innerQueuedObserver.setDone();
                a();
                return;
            }
            RxJavaPlugins.a(th);
        }

        @Override // io.reactivex.internal.observers.InnerQueuedObserverSupport
        public void a(InnerQueuedObserver<R> innerQueuedObserver) {
            innerQueuedObserver.setDone();
            a();
        }

        @Override // io.reactivex.internal.observers.InnerQueuedObserverSupport
        public void a() {
            int i;
            R rPoll;
            boolean z;
            if (getAndIncrement() == 0) {
                SimpleQueue<T> simpleQueue = this.h;
                ArrayDeque<InnerQueuedObserver<R>> arrayDeque = this.g;
                Observer<? super R> observer = this.a;
                ErrorMode errorMode = this.e;
                int i2 = 1;
                while (true) {
                    int i3 = this.n;
                    while (true) {
                        i = i3;
                        if (i == this.c) {
                            break;
                        }
                        if (this.l) {
                            simpleQueue.clear();
                            c();
                            return;
                        }
                        if (errorMode == ErrorMode.IMMEDIATE && this.f.get() != null) {
                            simpleQueue.clear();
                            c();
                            observer.onError(this.f.terminate());
                            return;
                        }
                        try {
                            T tPoll = simpleQueue.poll();
                            if (tPoll == null) {
                                break;
                            }
                            ObservableSource observableSource = (ObservableSource) ObjectHelper.a(this.b.apply(tPoll), "The mapper returned a null ObservableSource");
                            InnerQueuedObserver<R> innerQueuedObserver = new InnerQueuedObserver<>(this, this.d);
                            arrayDeque.offer(innerQueuedObserver);
                            observableSource.subscribe(innerQueuedObserver);
                            i3 = i + 1;
                        } catch (Throwable th) {
                            Exceptions.b(th);
                            this.i.dispose();
                            simpleQueue.clear();
                            c();
                            this.f.addThrowable(th);
                            observer.onError(this.f.terminate());
                            return;
                        }
                    }
                    this.n = i;
                    if (this.l) {
                        simpleQueue.clear();
                        c();
                        return;
                    }
                    if (errorMode == ErrorMode.IMMEDIATE && this.f.get() != null) {
                        simpleQueue.clear();
                        c();
                        observer.onError(this.f.terminate());
                        return;
                    }
                    InnerQueuedObserver<R> innerQueuedObserverPoll = this.m;
                    if (innerQueuedObserverPoll == null) {
                        if (errorMode == ErrorMode.BOUNDARY && this.f.get() != null) {
                            simpleQueue.clear();
                            c();
                            observer.onError(this.f.terminate());
                            return;
                        }
                        boolean z2 = this.j;
                        innerQueuedObserverPoll = arrayDeque.poll();
                        boolean z3 = innerQueuedObserverPoll == null;
                        if (z2 && z3) {
                            if (this.f.get() != null) {
                                simpleQueue.clear();
                                c();
                                observer.onError(this.f.terminate());
                                return;
                            }
                            observer.onComplete();
                            return;
                        }
                        if (!z3) {
                            this.m = innerQueuedObserverPoll;
                        }
                    }
                    InnerQueuedObserver<R> innerQueuedObserver2 = innerQueuedObserverPoll;
                    if (innerQueuedObserver2 != null) {
                        SimpleQueue<R> simpleQueueQueue = innerQueuedObserver2.queue();
                        while (!this.l) {
                            boolean zIsDone = innerQueuedObserver2.isDone();
                            if (errorMode == ErrorMode.IMMEDIATE && this.f.get() != null) {
                                simpleQueue.clear();
                                c();
                                observer.onError(this.f.terminate());
                                return;
                            }
                            try {
                                rPoll = simpleQueueQueue.poll();
                                z = rPoll == null;
                            } catch (Throwable th2) {
                                Exceptions.b(th2);
                                this.f.addThrowable(th2);
                                this.m = null;
                                this.n--;
                            }
                            if (zIsDone && z) {
                                this.m = null;
                                this.n--;
                            } else if (!z) {
                                observer.onNext(rPoll);
                            }
                        }
                        simpleQueue.clear();
                        c();
                        return;
                    }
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
}
