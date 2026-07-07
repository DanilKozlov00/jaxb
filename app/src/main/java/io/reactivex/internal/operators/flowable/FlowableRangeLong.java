package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.annotations.Nullable;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.BasicQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableRangeLong extends Flowable<Long> {
    final long b;
    final long c;

    public FlowableRangeLong(long j, long j2) {
        this.b = j;
        this.c = j + j2;
    }

    @Override // io.reactivex.Flowable
    public void e(Subscriber<? super Long> subscriber) {
        if (subscriber instanceof ConditionalSubscriber) {
            subscriber.onSubscribe(new RangeConditionalSubscription((ConditionalSubscriber) subscriber, this.b, this.c));
        } else {
            subscriber.onSubscribe(new RangeSubscription(subscriber, this.b, this.c));
        }
    }

    static abstract class BaseRangeSubscription extends BasicQueueSubscription<Long> {
        private static final long serialVersionUID = -2252972430506210021L;
        final long f;
        long g;
        volatile boolean h;

        abstract void a(long j);

        abstract void b();

        BaseRangeSubscription(long j, long j2) {
            this.g = j;
            this.f = j2;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public final int requestFusion(int i) {
            return i & 1;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long poll() {
            long j = this.g;
            if (j == this.f) {
                return null;
            }
            this.g = 1 + j;
            return Long.valueOf(j);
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
        final Subscriber<? super Long> i;

        RangeSubscription(Subscriber<? super Long> subscriber, long j, long j2) {
            super(j, j2);
            this.i = subscriber;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRangeLong.BaseRangeSubscription
        void b() {
            long j = this.f;
            Subscriber<? super Long> subscriber = this.i;
            for (long j2 = this.g; j2 != j; j2++) {
                if (!this.h) {
                    subscriber.onNext(Long.valueOf(j2));
                } else {
                    return;
                }
            }
            if (!this.h) {
                subscriber.onComplete();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRangeLong.BaseRangeSubscription
        void a(long j) {
            long j2 = this.f;
            long j3 = this.g;
            Subscriber<? super Long> subscriber = this.i;
            long j4 = 0;
            while (true) {
                if (j4 == j || j3 == j2) {
                    if (j3 == j2) {
                        if (!this.h) {
                            subscriber.onComplete();
                            return;
                        }
                        return;
                    }
                    j = get();
                    if (j4 == j) {
                        this.g = j3;
                        j = addAndGet(-j4);
                        if (j == 0) {
                            return;
                        } else {
                            j4 = 0;
                        }
                    } else {
                        continue;
                    }
                } else if (!this.h) {
                    subscriber.onNext(Long.valueOf(j3));
                    j4++;
                    j3++;
                } else {
                    return;
                }
            }
        }
    }

    static final class RangeConditionalSubscription extends BaseRangeSubscription {
        private static final long serialVersionUID = 2587302975077663557L;
        final ConditionalSubscriber<? super Long> i;

        RangeConditionalSubscription(ConditionalSubscriber<? super Long> conditionalSubscriber, long j, long j2) {
            super(j, j2);
            this.i = conditionalSubscriber;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRangeLong.BaseRangeSubscription
        void b() {
            long j = this.f;
            ConditionalSubscriber<? super Long> conditionalSubscriber = this.i;
            for (long j2 = this.g; j2 != j; j2++) {
                if (!this.h) {
                    conditionalSubscriber.a(Long.valueOf(j2));
                } else {
                    return;
                }
            }
            if (!this.h) {
                conditionalSubscriber.onComplete();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRangeLong.BaseRangeSubscription
        void a(long j) {
            long j2 = this.f;
            long j3 = this.g;
            ConditionalSubscriber<? super Long> conditionalSubscriber = this.i;
            long j4 = 0;
            while (true) {
                if (j4 == j || j3 == j2) {
                    if (j3 == j2) {
                        if (!this.h) {
                            conditionalSubscriber.onComplete();
                            return;
                        }
                        return;
                    }
                    j = get();
                    if (j4 == j) {
                        this.g = j3;
                        j = addAndGet(-j4);
                        if (j == 0) {
                            return;
                        } else {
                            j4 = 0;
                        }
                    } else {
                        continue;
                    }
                } else if (!this.h) {
                    if (conditionalSubscriber.a(Long.valueOf(j3))) {
                        j4++;
                    }
                    j3++;
                } else {
                    return;
                }
            }
        }
    }
}
