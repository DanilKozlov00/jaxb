package io.reactivex.internal.operators.flowable;

import io.reactivex.Emitter;
import io.reactivex.Flowable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableGenerate<T, S> extends Flowable<T> {
    final Callable<S> b;
    final BiFunction<S, Emitter<T>, S> c;
    final Consumer<? super S> d;

    public FlowableGenerate(Callable<S> callable, BiFunction<S, Emitter<T>, S> biFunction, Consumer<? super S> consumer) {
        this.b = callable;
        this.c = biFunction;
        this.d = consumer;
    }

    @Override // io.reactivex.Flowable
    public void e(Subscriber<? super T> subscriber) {
        try {
            subscriber.onSubscribe(new GeneratorSubscription(subscriber, this.c, this.d, this.b.call()));
        } catch (Throwable th) {
            Exceptions.b(th);
            EmptySubscription.error(th, subscriber);
        }
    }

    static final class GeneratorSubscription<T, S> extends AtomicLong implements Emitter<T>, Subscription {
        private static final long serialVersionUID = 7565982551505011832L;
        final Subscriber<? super T> a;
        final BiFunction<S, ? super Emitter<T>, S> b;
        final Consumer<? super S> c;
        S d;
        volatile boolean e;
        boolean f;
        boolean g;

        GeneratorSubscription(Subscriber<? super T> subscriber, BiFunction<S, ? super Emitter<T>, S> biFunction, Consumer<? super S> consumer, S s) {
            this.a = subscriber;
            this.b = biFunction;
            this.c = consumer;
            this.d = s;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (SubscriptionHelper.validate(j) && BackpressureHelper.a(this, j) == 0) {
                S sApply = this.d;
                BiFunction<S, ? super Emitter<T>, S> biFunction = this.b;
                long j2 = 0;
                while (true) {
                    if (j2 != j) {
                        if (this.e) {
                            this.d = null;
                            b(sApply);
                            return;
                        }
                        this.g = false;
                        try {
                            sApply = biFunction.apply(sApply, this);
                            if (this.f) {
                                this.e = true;
                                this.d = null;
                                b(sApply);
                                return;
                            }
                            j2++;
                        } catch (Throwable th) {
                            Exceptions.b(th);
                            this.e = true;
                            this.d = null;
                            a(th);
                            b(sApply);
                            return;
                        }
                    } else {
                        j = get();
                        if (j2 == j) {
                            this.d = sApply;
                            j = addAndGet(-j2);
                            if (j == 0) {
                                return;
                            } else {
                                j2 = 0;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
        }

        private void b(S s) {
            try {
                this.c.accept(s);
            } catch (Throwable th) {
                Exceptions.b(th);
                RxJavaPlugins.a(th);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (!this.e) {
                this.e = true;
                if (BackpressureHelper.a(this, 1L) == 0) {
                    S s = this.d;
                    this.d = null;
                    b(s);
                }
            }
        }

        @Override // io.reactivex.Emitter
        public void a(T t) {
            if (!this.f) {
                if (this.g) {
                    a((Throwable) new IllegalStateException("onNext already called in this generate turn"));
                } else if (t == null) {
                    a((Throwable) new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                } else {
                    this.g = true;
                    this.a.onNext(t);
                }
            }
        }

        @Override // io.reactivex.Emitter
        public void a(Throwable th) {
            if (this.f) {
                RxJavaPlugins.a(th);
                return;
            }
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            this.f = true;
            this.a.onError(th);
        }

        @Override // io.reactivex.Emitter
        public void a() {
            if (!this.f) {
                this.f = true;
                this.a.onComplete();
            }
        }
    }
}
