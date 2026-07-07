package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.annotations.Nullable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.BasicQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableFromArray<T> extends Flowable<T> {
    final T[] b;

    public FlowableFromArray(T[] tArr) {
        this.b = tArr;
    }

    @Override // io.reactivex.Flowable
    public void e(Subscriber<? super T> subscriber) {
        if (subscriber instanceof ConditionalSubscriber) {
            subscriber.onSubscribe(new ArrayConditionalSubscription((ConditionalSubscriber) subscriber, this.b));
        } else {
            subscriber.onSubscribe(new ArraySubscription(subscriber, this.b));
        }
    }

    static abstract class BaseArraySubscription<T> extends BasicQueueSubscription<T> {
        private static final long serialVersionUID = -2252972430506210021L;
        final T[] g;
        int h;
        volatile boolean i;

        abstract void a();

        abstract void a(long j);

        BaseArraySubscription(T[] tArr) {
            this.g = tArr;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public final int requestFusion(int i) {
            return i & 1;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public final T poll() {
            int i = this.h;
            T[] tArr = this.g;
            if (i == tArr.length) {
                return null;
            }
            this.h = i + 1;
            return (T) ObjectHelper.a((Object) tArr[i], "array element is null");
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
            return this.h == this.g.length;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            this.h = this.g.length;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.validate(j) && BackpressureHelper.a(this, j) == 0) {
                if (j == Long.MAX_VALUE) {
                    a();
                } else {
                    a(j);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.i = true;
        }
    }

    static final class ArraySubscription<T> extends BaseArraySubscription<T> {
        private static final long serialVersionUID = 2587302975077663557L;
        final Subscriber<? super T> f;

        ArraySubscription(Subscriber<? super T> subscriber, T[] tArr) {
            super(tArr);
            this.f = subscriber;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableFromArray.BaseArraySubscription
        void a() {
            T[] tArr = this.g;
            int length = tArr.length;
            Subscriber<? super T> subscriber = this.f;
            for (int i = this.h; i != length; i++) {
                if (!this.i) {
                    T t = tArr[i];
                    if (t == null) {
                        subscriber.onError(new NullPointerException("The element at index " + i + " is null"));
                        return;
                    }
                    subscriber.onNext(t);
                } else {
                    return;
                }
            }
            if (!this.i) {
                subscriber.onComplete();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableFromArray.BaseArraySubscription
        void a(long j) {
            T[] tArr = this.g;
            int length = tArr.length;
            int i = this.h;
            Subscriber<? super T> subscriber = this.f;
            long j2 = 0;
            while (true) {
                if (j2 != j && i != length) {
                    if (!this.i) {
                        T t = tArr[i];
                        if (t == null) {
                            subscriber.onError(new NullPointerException("The element at index " + i + " is null"));
                            return;
                        } else {
                            subscriber.onNext(t);
                            j2++;
                            i++;
                        }
                    } else {
                        return;
                    }
                } else {
                    if (i == length) {
                        if (!this.i) {
                            subscriber.onComplete();
                            return;
                        }
                        return;
                    }
                    j = get();
                    if (j2 == j) {
                        this.h = i;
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

    static final class ArrayConditionalSubscription<T> extends BaseArraySubscription<T> {
        private static final long serialVersionUID = 2587302975077663557L;
        final ConditionalSubscriber<? super T> f;

        ArrayConditionalSubscription(ConditionalSubscriber<? super T> conditionalSubscriber, T[] tArr) {
            super(tArr);
            this.f = conditionalSubscriber;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableFromArray.BaseArraySubscription
        void a() {
            T[] tArr = this.g;
            int length = tArr.length;
            ConditionalSubscriber<? super T> conditionalSubscriber = this.f;
            for (int i = this.h; i != length; i++) {
                if (!this.i) {
                    T t = tArr[i];
                    if (t == null) {
                        conditionalSubscriber.onError(new NullPointerException("The element at index " + i + " is null"));
                        return;
                    }
                    conditionalSubscriber.a(t);
                } else {
                    return;
                }
            }
            if (!this.i) {
                conditionalSubscriber.onComplete();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableFromArray.BaseArraySubscription
        void a(long j) {
            T[] tArr = this.g;
            int length = tArr.length;
            int i = this.h;
            ConditionalSubscriber<? super T> conditionalSubscriber = this.f;
            long j2 = 0;
            while (true) {
                if (j2 != j && i != length) {
                    if (!this.i) {
                        T t = tArr[i];
                        if (t == null) {
                            conditionalSubscriber.onError(new NullPointerException("The element at index " + i + " is null"));
                            return;
                        } else {
                            if (conditionalSubscriber.a(t)) {
                                j2++;
                            }
                            i++;
                        }
                    } else {
                        return;
                    }
                } else {
                    if (i == length) {
                        if (!this.i) {
                            conditionalSubscriber.onComplete();
                            return;
                        }
                        return;
                    }
                    j = get();
                    if (j2 == j) {
                        this.h = i;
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
