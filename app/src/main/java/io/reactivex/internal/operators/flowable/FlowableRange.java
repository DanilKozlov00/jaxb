package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.annotations.Nullable;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.BasicQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableRange extends Flowable<Integer> {
    final int b;
    final int c;

    public FlowableRange(int i, int i2) {
        this.b = i;
        this.c = i + i2;
    }

    @Override // io.reactivex.Flowable
    public void e(Subscriber<? super Integer> subscriber) {
        if (subscriber instanceof ConditionalSubscriber) {
            subscriber.onSubscribe(new RangeConditionalSubscription((ConditionalSubscriber) subscriber, this.b, this.c));
        } else {
            subscriber.onSubscribe(new RangeSubscription(subscriber, this.b, this.c));
        }
    }

    static abstract class BaseRangeSubscription extends BasicQueueSubscription<Integer> {
        private static final long serialVersionUID = -2252972430506210021L;
        final int f;
        int g;
        volatile boolean h;

        abstract void a(long j);

        abstract void b();

        BaseRangeSubscription(int i, int i2) {
            this.g = i;
            this.f = i2;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public final int requestFusion(int i) {
            return i & 1;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer poll() {
            int i = this.g;
            if (i == this.f) {
                return null;
            }
            this.g = i + 1;
            return Integer.valueOf(i);
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
            return this.g == this.f;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            this.g = this.f;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.validate(j) && BackpressureHelper.a(this, j) == 0) {
                if (j == Long.MAX_VALUE) {
                    b();
                } else {
                    a(j);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.h = true;
        }
    }

    static final class RangeSubscription extends BaseRangeSubscription {
        private static final long serialVersionUID = 2587302975077663557L;
        final Subscriber<? super Integer> i;

        RangeSubscription(Subscriber<? super Integer> subscriber, int i, int i2) {
            super(i, i2);
            this.i = subscriber;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRange.BaseRangeSubscription
        void b() {
            int i = this.f;
            Subscriber<? super Integer> subscriber = this.i;
            for (int i2 = this.g; i2 != i; i2++) {
                if (!this.h) {
                    subscriber.onNext(Integer.valueOf(i2));
                } else {
                    return;
                }
            }
            if (!this.h) {
                subscriber.onComplete();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRange.BaseRangeSubscription
        void a(long j) {
            int i = this.f;
            int i2 = this.g;
            Subscriber<? super Integer> subscriber = this.i;
            long j2 = 0;
            while (true) {
                if (j2 != j && i2 != i) {
                    if (!this.h) {
                        subscriber.onNext(Integer.valueOf(i2));
                        j2++;
                        i2++;
                    } else {
                        return;
                    }
                } else {
                    if (i2 == i) {
                        if (!this.h) {
                            subscriber.onComplete();
                            return;
                        }
                        return;
                    }
                    j = get();
                    if (j2 == j) {
                        this.g = i2;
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

    static final class RangeConditionalSubscription extends BaseRangeSubscription {
        private static final long serialVersionUID = 2587302975077663557L;
        final ConditionalSubscriber<? super Integer> i;

        RangeConditionalSubscription(ConditionalSubscriber<? super Integer> conditionalSubscriber, int i, int i2) {
            super(i, i2);
            this.i = conditionalSubscriber;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRange.BaseRangeSubscription
        void b() {
            int i = this.f;
            ConditionalSubscriber<? super Integer> conditionalSubscriber = this.i;
            for (int i2 = this.g; i2 != i; i2++) {
                if (!this.h) {
                    conditionalSubscriber.a(Integer.valueOf(i2));
                } else {
                    return;
                }
            }
            if (!this.h) {
                conditionalSubscriber.onComplete();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRange.BaseRangeSubscription
        void a(long j) {
            int i = this.f;
            int i2 = this.g;
            ConditionalSubscriber<? super Integer> conditionalSubscriber = this.i;
            long j2 = 0;
            while (true) {
                if (j2 != j && i2 != i) {
                    if (!this.h) {
                        if (conditionalSubscriber.a(Integer.valueOf(i2))) {
                            j2++;
                        }
                        i2++;
                    } else {
                        return;
                    }
                } else {
                    if (i2 == i) {
                        if (!this.h) {
                            conditionalSubscriber.onComplete();
                            return;
                        }
                        return;
                    }
                    j = get();
                    if (j2 == j) {
                        this.g = i2;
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
}
