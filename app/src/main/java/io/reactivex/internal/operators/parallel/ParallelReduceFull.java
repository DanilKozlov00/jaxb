package io.reactivex.internal.operators.parallel;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class ParallelReduceFull<T> extends Flowable<T> {
    final ParallelFlowable<? extends T> b;
    final BiFunction<T, T, T> c;

    public ParallelReduceFull(ParallelFlowable<? extends T> parallelFlowable, BiFunction<T, T, T> biFunction) {
        this.b = parallelFlowable;
        this.c = biFunction;
    }

    @Override // io.reactivex.Flowable
    protected void e(Subscriber<? super T> subscriber) {
        ParallelReduceFullMainSubscriber parallelReduceFullMainSubscriber = new ParallelReduceFullMainSubscriber(subscriber, this.b.a(), this.c);
        subscriber.onSubscribe(parallelReduceFullMainSubscriber);
        this.b.a(parallelReduceFullMainSubscriber.f);
    }

    static final class ParallelReduceFullMainSubscriber<T> extends DeferredScalarSubscription<T> {
        private static final long serialVersionUID = -5370107872170712765L;
        final ParallelReduceFullInnerSubscriber<T>[] f;
        final BiFunction<T, T, T> g;
        final AtomicReference<SlotPair<T>> h;
        final AtomicInteger i;
        final AtomicReference<Throwable> j;

        ParallelReduceFullMainSubscriber(Subscriber<? super T> subscriber, int i, BiFunction<T, T, T> biFunction) {
            super(subscriber);
            this.h = new AtomicReference<>();
            this.i = new AtomicInteger();
            this.j = new AtomicReference<>();
            ParallelReduceFullInnerSubscriber<T>[] parallelReduceFullInnerSubscriberArr = new ParallelReduceFullInnerSubscriber[i];
            for (int i2 = 0; i2 < i; i2++) {
                parallelReduceFullInnerSubscriberArr[i2] = new ParallelReduceFullInnerSubscriber<>(this, biFunction);
            }
            this.f = parallelReduceFullInnerSubscriberArr;
            this.g = biFunction;
            this.i.lazySet(i);
        }

        SlotPair<T> a(T t) {
            SlotPair<T> slotPair;
            int iA;
            while (true) {
                slotPair = this.h.get();
                if (slotPair == null) {
                    slotPair = new SlotPair<>();
                    if (!this.h.compareAndSet(null, slotPair)) {
                        continue;
                    }
                }
                iA = slotPair.a();
                if (iA >= 0) {
                    break;
                }
                this.h.compareAndSet(slotPair, null);
            }
            if (iA == 0) {
                slotPair.a = t;
            } else {
                slotPair.b = t;
            }
            if (!slotPair.b()) {
                return null;
            }
            this.h.compareAndSet(slotPair, null);
            return slotPair;
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
        public void cancel() {
            for (ParallelReduceFullInnerSubscriber<T> parallelReduceFullInnerSubscriber : this.f) {
                parallelReduceFullInnerSubscriber.a();
            }
        }

        void a(Throwable th) {
            if (this.j.compareAndSet(null, th)) {
                cancel();
                this.downstream.onError(th);
            } else if (th != this.j.get()) {
                RxJavaPlugins.a(th);
            }
        }

        void b(T t) {
            if (t != null) {
                while (true) {
                    SlotPair<T> slotPairA = a(t);
                    if (slotPairA == null) {
                        break;
                    }
                    try {
                        t = (T) ObjectHelper.a((Object) this.g.apply(slotPairA.a, slotPairA.b), "The reducer returned a null value");
                    } catch (Throwable th) {
                        Exceptions.b(th);
                        a(th);
                        return;
                    }
                }
            }
            if (this.i.decrementAndGet() == 0) {
                SlotPair<T> slotPair = this.h.get();
                this.h.lazySet(null);
                if (slotPair != null) {
                    complete(slotPair.a);
                } else {
                    this.downstream.onComplete();
                }
            }
        }
    }

    static final class ParallelReduceFullInnerSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T> {
        private static final long serialVersionUID = -7954444275102466525L;
        final ParallelReduceFullMainSubscriber<T> a;
        final BiFunction<T, T, T> b;
        T c;
        boolean d;

        ParallelReduceFullInnerSubscriber(ParallelReduceFullMainSubscriber<T> parallelReduceFullMainSubscriber, BiFunction<T, T, T> biFunction) {
            this.a = parallelReduceFullMainSubscriber;
            this.b = biFunction;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            SubscriptionHelper.setOnce(this, subscription, Long.MAX_VALUE);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (!this.d) {
                T t2 = this.c;
                if (t2 == null) {
                    this.c = t;
                    return;
                }
                try {
                    this.c = (T) ObjectHelper.a((Object) this.b.apply(t2, t), "The reducer returned a null value");
                } catch (Throwable th) {
                    Exceptions.b(th);
                    get().cancel();
                    onError(th);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.d) {
                RxJavaPlugins.a(th);
            } else {
                this.d = true;
                this.a.a(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (!this.d) {
                this.d = true;
                this.a.b(this.c);
            }
        }

        void a() {
            SubscriptionHelper.cancel(this);
        }
    }

    static final class SlotPair<T> extends AtomicInteger {
        private static final long serialVersionUID = 473971317683868662L;
        T a;
        T b;
        final AtomicInteger c = new AtomicInteger();

        SlotPair() {
        }

        int a() {
            int i;
            do {
                i = get();
                if (i >= 2) {
                    return -1;
                }
            } while (!compareAndSet(i, i + 1));
            return i;
        }

        boolean b() {
            return this.c.incrementAndGet() == 2;
        }
    }
}
