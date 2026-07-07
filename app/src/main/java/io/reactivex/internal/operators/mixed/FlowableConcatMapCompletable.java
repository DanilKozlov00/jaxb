package io.reactivex.internal.operators.mixed;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableConcatMapCompletable<T> extends Completable {
    final Flowable<T> a;
    final Function<? super T, ? extends CompletableSource> b;
    final ErrorMode c;
    final int d;

    public FlowableConcatMapCompletable(Flowable<T> flowable, Function<? super T, ? extends CompletableSource> function, ErrorMode errorMode, int i) {
        this.a = flowable;
        this.b = function;
        this.c = errorMode;
        this.d = i;
    }

    @Override // io.reactivex.Completable
    protected void b(CompletableObserver completableObserver) {
        this.a.a((FlowableSubscriber) new ConcatMapCompletableObserver(completableObserver, this.b, this.c, this.d));
    }

    static final class ConcatMapCompletableObserver<T> extends AtomicInteger implements FlowableSubscriber<T>, Disposable {
        private static final long serialVersionUID = 3610901111000061034L;
        final CompletableObserver a;
        final Function<? super T, ? extends CompletableSource> b;
        final ErrorMode c;
        final AtomicThrowable d = new AtomicThrowable();
        final ConcatMapInnerObserver e = new ConcatMapInnerObserver(this);
        final int f;
        final SimplePlainQueue<T> g;
        Subscription h;
        volatile boolean i;
        volatile boolean j;
        volatile boolean k;
        int l;

        ConcatMapCompletableObserver(CompletableObserver completableObserver, Function<? super T, ? extends CompletableSource> function, ErrorMode errorMode, int i) {
            this.a = completableObserver;
            this.b = function;
            this.c = errorMode;
            this.f = i;
            this.g = new SpscArrayQueue(i);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.h, subscription)) {
                this.h = subscription;
                this.a.onSubscribe(this);
                subscription.request(this.f);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.g.offer(t)) {
                b();
            } else {
                this.h.cancel();
                onError(new MissingBackpressureException("Queue full?!"));
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.d.addThrowable(th)) {
                if (this.c == ErrorMode.IMMEDIATE) {
                    this.e.a();
                    Throwable thTerminate = this.d.terminate();
                    if (thTerminate != ExceptionHelper.a) {
                        this.a.onError(thTerminate);
                    }
                    if (getAndIncrement() == 0) {
                        this.g.clear();
                        return;
                    }
                    return;
                }
                this.j = true;
                b();
                return;
            }
            RxJavaPlugins.a(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.j = true;
            b();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.k = true;
            this.h.cancel();
            this.e.a();
            if (getAndIncrement() == 0) {
                this.g.clear();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.k;
        }

        void a(Throwable th) {
            if (this.d.addThrowable(th)) {
                if (this.c == ErrorMode.IMMEDIATE) {
                    this.h.cancel();
                    Throwable thTerminate = this.d.terminate();
                    if (thTerminate != ExceptionHelper.a) {
                        this.a.onError(thTerminate);
                    }
                    if (getAndIncrement() == 0) {
                        this.g.clear();
                        return;
                    }
                    return;
                }
                this.i = false;
                b();
                return;
            }
            RxJavaPlugins.a(th);
        }

        void a() {
            this.i = false;
            b();
        }

        void b() {
            if (getAndIncrement() == 0) {
                while (!this.k) {
                    if (!this.i) {
                        if (this.c == ErrorMode.BOUNDARY && this.d.get() != null) {
                            this.g.clear();
                            this.a.onError(this.d.terminate());
                            return;
                        }
                        boolean z = this.j;
                        T tPoll = this.g.poll();
                        boolean z2 = tPoll == null;
                        if (z && z2) {
                            Throwable thTerminate = this.d.terminate();
                            if (thTerminate != null) {
                                this.a.onError(thTerminate);
                                return;
                            } else {
                                this.a.onComplete();
                                return;
                            }
                        }
                        if (!z2) {
                            int i = this.f - (this.f >> 1);
                            int i2 = this.l + 1;
                            if (i2 == i) {
                                this.l = 0;
                                this.h.request(i);
                            } else {
                                this.l = i2;
                            }
                            try {
                                CompletableSource completableSource = (CompletableSource) ObjectHelper.a(this.b.apply(tPoll), "The mapper returned a null CompletableSource");
                                this.i = true;
                                completableSource.a(this.e);
                            } catch (Throwable th) {
                                Exceptions.b(th);
                                this.g.clear();
                                this.h.cancel();
                                this.d.addThrowable(th);
                                this.a.onError(this.d.terminate());
                                return;
                            }
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
                this.g.clear();
            }
        }

        static final class ConcatMapInnerObserver extends AtomicReference<Disposable> implements CompletableObserver {
            private static final long serialVersionUID = 5638352172918776687L;
            final ConcatMapCompletableObserver<?> a;

            ConcatMapInnerObserver(ConcatMapCompletableObserver<?> concatMapCompletableObserver) {
                this.a = concatMapCompletableObserver;
            }

            @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver, io.reactivex.SingleObserver
            public void onSubscribe(Disposable disposable) {
                DisposableHelper.replace(this, disposable);
            }

            @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver, io.reactivex.SingleObserver
            public void onError(Throwable th) {
                this.a.a(th);
            }

            @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
            public void onComplete() {
                this.a.a();
            }

            void a() {
                DisposableHelper.dispose(this);
            }
        }
    }
}
