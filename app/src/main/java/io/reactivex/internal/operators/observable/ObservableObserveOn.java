package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.QueueDisposable;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.schedulers.TrampolineScheduler;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableObserveOn<T> extends AbstractObservableWithUpstream<T, T> {
    final Scheduler b;
    final boolean c;
    final int d;

    public ObservableObserveOn(ObservableSource<T> observableSource, Scheduler scheduler, boolean z, int i) {
        super(observableSource);
        this.b = scheduler;
        this.c = z;
        this.d = i;
    }

    @Override // io.reactivex.Observable
    protected void subscribeActual(Observer<? super T> observer) {
        if (this.b instanceof TrampolineScheduler) {
            this.a.subscribe(observer);
        } else {
            this.a.subscribe(new ObserveOnObserver(observer, this.b.b(), this.c, this.d));
        }
    }

    static final class ObserveOnObserver<T> extends BasicIntQueueDisposable<T> implements Observer<T>, Runnable {
        private static final long serialVersionUID = 6576896619930983584L;
        final Observer<? super T> f;
        final Scheduler.Worker g;
        final boolean h;
        final int i;
        SimpleQueue<T> j;
        Disposable k;
        Throwable l;
        volatile boolean m;
        volatile boolean n;
        int o;
        boolean p;

        ObserveOnObserver(Observer<? super T> observer, Scheduler.Worker worker, boolean z, int i) {
            this.f = observer;
            this.g = worker;
            this.h = z;
            this.i = i;
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.validate(this.k, disposable)) {
                this.k = disposable;
                if (disposable instanceof QueueDisposable) {
                    QueueDisposable queueDisposable = (QueueDisposable) disposable;
                    int iRequestFusion = queueDisposable.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.o = iRequestFusion;
                        this.j = queueDisposable;
                        this.m = true;
                        this.f.onSubscribe(this);
                        a();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.o = iRequestFusion;
                        this.j = queueDisposable;
                        this.f.onSubscribe(this);
                        return;
                    }
                }
                this.j = new SpscLinkedArrayQueue(this.i);
                this.f.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(T t) {
            if (!this.m) {
                if (this.o != 2) {
                    this.j.offer(t);
                }
                a();
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.m) {
                RxJavaPlugins.a(th);
                return;
            }
            this.l = th;
            this.m = true;
            a();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (!this.m) {
                this.m = true;
                a();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (!this.n) {
                this.n = true;
                this.k.dispose();
                this.g.dispose();
                if (getAndIncrement() == 0) {
                    this.j.clear();
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.n;
        }

        void a() {
            if (getAndIncrement() == 0) {
                this.g.a(this);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
        
            r0 = addAndGet(-r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x002c, code lost:
        
            if (r0 != 0) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:?, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        void b() {
            /*
                r7 = this;
                r1 = 1
                io.reactivex.internal.fuseable.SimpleQueue<T> r3 = r7.j
                io.reactivex.Observer<? super T> r4 = r7.f
                r0 = r1
            L6:
                boolean r2 = r7.m
                boolean r5 = r3.isEmpty()
                boolean r2 = r7.a(r2, r5, r4)
                if (r2 == 0) goto L16
            L12:
                return
            L13:
                r4.onNext(r6)
            L16:
                boolean r5 = r7.m
                java.lang.Object r6 = r3.poll()     // Catch: java.lang.Throwable -> L2f
                if (r6 != 0) goto L46
                r2 = r1
            L1f:
                boolean r5 = r7.a(r5, r2, r4)
                if (r5 != 0) goto L12
                if (r2 == 0) goto L13
                int r0 = -r0
                int r0 = r7.addAndGet(r0)
                if (r0 != 0) goto L6
                goto L12
            L2f:
                r0 = move-exception
                io.reactivex.exceptions.Exceptions.b(r0)
                r7.n = r1
                io.reactivex.disposables.Disposable r1 = r7.k
                r1.dispose()
                r3.clear()
                r4.onError(r0)
                io.reactivex.Scheduler$Worker r0 = r7.g
                r0.dispose()
                goto L12
            L46:
                r2 = 0
                goto L1f
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableObserveOn.ObserveOnObserver.b():void");
        }

        void c() {
            int iAddAndGet = 1;
            while (!this.n) {
                boolean z = this.m;
                Throwable th = this.l;
                if (!this.h && z && th != null) {
                    this.n = true;
                    this.f.onError(this.l);
                    this.g.dispose();
                    return;
                }
                this.f.onNext(null);
                if (z) {
                    this.n = true;
                    Throwable th2 = this.l;
                    if (th2 != null) {
                        this.f.onError(th2);
                    } else {
                        this.f.onComplete();
                    }
                    this.g.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.p) {
                c();
            } else {
                b();
            }
        }

        boolean a(boolean z, boolean z2, Observer<? super T> observer) {
            if (this.n) {
                this.j.clear();
                return true;
            }
            if (z) {
                Throwable th = this.l;
                if (this.h) {
                    if (z2) {
                        this.n = true;
                        if (th != null) {
                            observer.onError(th);
                        } else {
                            observer.onComplete();
                        }
                        this.g.dispose();
                        return true;
                    }
                } else {
                    if (th != null) {
                        this.n = true;
                        this.j.clear();
                        observer.onError(th);
                        this.g.dispose();
                        return true;
                    }
                    if (z2) {
                        this.n = true;
                        observer.onComplete();
                        this.g.dispose();
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.p = true;
            return 2;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public T poll() throws Exception {
            return this.j.poll();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.j.clear();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.j.isEmpty();
        }
    }
}
