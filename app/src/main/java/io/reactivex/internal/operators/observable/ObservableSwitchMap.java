package io.reactivex.internal.operators.observable;

import android.Manifest;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueDisposable;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableSwitchMap<T, R> extends AbstractObservableWithUpstream<T, R> {
    final Function<? super T, ? extends ObservableSource<? extends R>> b;
    final int c;
    final boolean d;

    public ObservableSwitchMap(ObservableSource<T> observableSource, Function<? super T, ? extends ObservableSource<? extends R>> function, int i, boolean z) {
        super(observableSource);
        this.b = function;
        this.c = i;
        this.d = z;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(Observer<? super R> observer) {
        if (!ObservableScalarXMap.a(this.a, observer, this.b)) {
            this.a.subscribe(new SwitchMapObserver(observer, this.b, this.c, this.d));
        }
    }

    static final class SwitchMapObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable {
        static final SwitchMapInnerObserver<Object, Object> j = new SwitchMapInnerObserver<>(null, -1, 1);
        private static final long serialVersionUID = -3491074160481096299L;
        final Observer<? super R> a;
        final Function<? super T, ? extends ObservableSource<? extends R>> b;
        final int c;
        final boolean d;
        volatile boolean f;
        volatile boolean g;
        Disposable h;
        volatile long k;
        final AtomicReference<SwitchMapInnerObserver<T, R>> i = new AtomicReference<>();
        final AtomicThrowable e = new AtomicThrowable();

        static {
            j.a();
        }

        SwitchMapObserver(Observer<? super R> observer, Function<? super T, ? extends ObservableSource<? extends R>> function, int i, boolean z) {
            this.a = observer;
            this.b = function;
            this.c = i;
            this.d = z;
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.validate(this.h, disposable)) {
                this.h = disposable;
                this.a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(T t) {
            SwitchMapInnerObserver<T, R> switchMapInnerObserver;
            long j2 = 1 + this.k;
            this.k = j2;
            SwitchMapInnerObserver<T, R> switchMapInnerObserver2 = this.i.get();
            if (switchMapInnerObserver2 != null) {
                switchMapInnerObserver2.a();
            }
            try {
                ObservableSource observableSource = (ObservableSource) ObjectHelper.a(this.b.apply(t), "The ObservableSource returned is null");
                SwitchMapInnerObserver<T, R> switchMapInnerObserver3 = new SwitchMapInnerObserver<>(this, j2, this.c);
                do {
                    switchMapInnerObserver = this.i.get();
                    if (switchMapInnerObserver == j) {
                        return;
                    }
                } while (!this.i.compareAndSet(switchMapInnerObserver, switchMapInnerObserver3));
                observableSource.subscribe(switchMapInnerObserver3);
            } catch (Throwable th) {
                Exceptions.b(th);
                this.h.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (!this.f && this.e.addThrowable(th)) {
                if (!this.d) {
                    a();
                }
                this.f = true;
                b();
                return;
            }
            RxJavaPlugins.a(th);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (!this.f) {
                this.f = true;
                b();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (!this.g) {
                this.g = true;
                this.h.dispose();
                a();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.g;
        }

        void a() {
            SwitchMapInnerObserver<T, R> andSet;
            if (this.i.get() != j && (andSet = this.i.getAndSet((SwitchMapInnerObserver<T, R>) j)) != j && andSet != null) {
                andSet.a();
            }
        }

        void b() {
            SimpleQueue<R> simpleQueue;
            boolean z;
            Manifest manifestPoll;
            if (getAndIncrement() == 0) {
                Observer<? super R> observer = this.a;
                AtomicReference<SwitchMapInnerObserver<T, R>> atomicReference = this.i;
                boolean z2 = this.d;
                int i = 1;
                while (!this.g) {
                    if (this.f) {
                        boolean z3 = atomicReference.get() == null;
                        if (z2) {
                            if (z3) {
                                Throwable th = this.e.get();
                                if (th != null) {
                                    observer.onError(th);
                                    return;
                                } else {
                                    observer.onComplete();
                                    return;
                                }
                            }
                        } else if (this.e.get() != null) {
                            observer.onError(this.e.terminate());
                            return;
                        } else if (z3) {
                            observer.onComplete();
                            return;
                        }
                    }
                    SwitchMapInnerObserver<T, R> switchMapInnerObserver = atomicReference.get();
                    if (switchMapInnerObserver != null && (simpleQueue = switchMapInnerObserver.d) != null) {
                        if (switchMapInnerObserver.e) {
                            boolean zIsEmpty = simpleQueue.isEmpty();
                            if (z2) {
                                if (zIsEmpty) {
                                    atomicReference.compareAndSet(switchMapInnerObserver, null);
                                }
                            } else if (this.e.get() != null) {
                                observer.onError(this.e.terminate());
                                return;
                            } else if (zIsEmpty) {
                                atomicReference.compareAndSet(switchMapInnerObserver, null);
                            }
                        }
                        boolean z4 = false;
                        while (!this.g) {
                            if (switchMapInnerObserver != atomicReference.get()) {
                                z = true;
                            } else {
                                if (!z2 && this.e.get() != null) {
                                    observer.onError(this.e.terminate());
                                    return;
                                }
                                boolean z5 = switchMapInnerObserver.e;
                                try {
                                    manifestPoll = simpleQueue.poll();
                                    z = z4;
                                } catch (Throwable th2) {
                                    Exceptions.b(th2);
                                    this.e.addThrowable(th2);
                                    atomicReference.compareAndSet(switchMapInnerObserver, null);
                                    if (!z2) {
                                        a();
                                        this.h.dispose();
                                        this.f = true;
                                    } else {
                                        switchMapInnerObserver.a();
                                    }
                                    manifestPoll = null;
                                    z = true;
                                }
                                boolean z6 = manifestPoll == null;
                                if (z5 && z6) {
                                    atomicReference.compareAndSet(switchMapInnerObserver, null);
                                    z = true;
                                } else if (!z6) {
                                    observer.onNext(manifestPoll);
                                    z4 = z;
                                }
                            }
                            if (z) {
                                continue;
                            }
                        }
                        return;
                    }
                    int iAddAndGet = addAndGet(-i);
                    if (iAddAndGet == 0) {
                        return;
                    } else {
                        i = iAddAndGet;
                    }
                }
            }
        }

        void a(SwitchMapInnerObserver<T, R> switchMapInnerObserver, Throwable th) {
            if (switchMapInnerObserver.b == this.k && this.e.addThrowable(th)) {
                if (!this.d) {
                    this.h.dispose();
                }
                switchMapInnerObserver.e = true;
                b();
                return;
            }
            RxJavaPlugins.a(th);
        }
    }

    static final class SwitchMapInnerObserver<T, R> extends AtomicReference<Disposable> implements Observer<R> {
        private static final long serialVersionUID = 3837284832786408377L;
        final SwitchMapObserver<T, R> a;
        final long b;
        final int c;
        volatile SimpleQueue<R> d;
        volatile boolean e;

        SwitchMapInnerObserver(SwitchMapObserver<T, R> switchMapObserver, long j, int i) {
            this.a = switchMapObserver;
            this.b = j;
            this.c = i;
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.setOnce(this, disposable)) {
                if (disposable instanceof QueueDisposable) {
                    QueueDisposable queueDisposable = (QueueDisposable) disposable;
                    int iRequestFusion = queueDisposable.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.d = queueDisposable;
                        this.e = true;
                        this.a.b();
                        return;
                    } else if (iRequestFusion == 2) {
                        this.d = queueDisposable;
                        return;
                    }
                }
                this.d = new SpscLinkedArrayQueue(this.c);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(R r) {
            if (this.b == this.a.k) {
                if (r != null) {
                    this.d.offer(r);
                }
                this.a.b();
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.a.a(this, th);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.b == this.a.k) {
                this.e = true;
                this.a.b();
            }
        }

        public void a() {
            DisposableHelper.dispose(this);
        }
    }
}
