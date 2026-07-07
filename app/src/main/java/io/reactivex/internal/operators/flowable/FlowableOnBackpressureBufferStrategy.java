package io.reactivex.internal.operators.flowable;

import io.reactivex.BackpressureOverflowStrategy;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Action;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableOnBackpressureBufferStrategy<T> extends AbstractFlowableWithUpstream<T, T> {
    final long c;
    final Action d;
    final BackpressureOverflowStrategy e;

    public FlowableOnBackpressureBufferStrategy(Flowable<T> flowable, long j, Action action, BackpressureOverflowStrategy backpressureOverflowStrategy) {
        super(flowable);
        this.c = j;
        this.d = action;
        this.e = backpressureOverflowStrategy;
    }

    @Override // io.reactivex.Flowable
    protected void e(Subscriber<? super T> subscriber) {
        this.b.a((FlowableSubscriber) new OnBackpressureBufferStrategySubscriber(subscriber, this.d, this.e, this.c));
    }

    static final class OnBackpressureBufferStrategySubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {
        private static final long serialVersionUID = 3240706908776709697L;
        final Subscriber<? super T> a;
        final Action b;
        final BackpressureOverflowStrategy c;
        final long d;
        final AtomicLong e = new AtomicLong();
        final Deque<T> f = new ArrayDeque();
        Subscription g;
        volatile boolean h;
        volatile boolean i;
        Throwable j;

        OnBackpressureBufferStrategySubscriber(Subscriber<? super T> subscriber, Action action, BackpressureOverflowStrategy backpressureOverflowStrategy, long j) {
            this.a = subscriber;
            this.b = action;
            this.c = backpressureOverflowStrategy;
            this.d = j;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.g, subscription)) {
                this.g = subscription;
                this.a.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            boolean z;
            boolean z2;
            if (!this.i) {
                Deque<T> deque = this.f;
                synchronized (deque) {
                    if (deque.size() == this.d) {
                        switch (this.c) {
                            case DROP_LATEST:
                                deque.pollLast();
                                deque.offer(t);
                                z = false;
                                z2 = true;
                                break;
                            case DROP_OLDEST:
                                deque.poll();
                                deque.offer(t);
                                z = false;
                                z2 = true;
                                break;
                            default:
                                z = true;
                                z2 = false;
                                break;
                        }
                    } else {
                        deque.offer(t);
                        z = false;
                        z2 = false;
                    }
                }
                if (z2) {
                    if (this.b != null) {
                        try {
                            this.b.a();
                            return;
                        } catch (Throwable th) {
                            Exceptions.b(th);
                            this.g.cancel();
                            onError(th);
                            return;
                        }
                    }
                    return;
                }
                if (z) {
                    this.g.cancel();
                    onError(new MissingBackpressureException());
                } else {
                    a();
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.i) {
                RxJavaPlugins.a(th);
                return;
            }
            this.j = th;
            this.i = true;
            a();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.i = true;
            a();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                BackpressureHelper.a(this.e, j);
                a();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.h = true;
            this.g.cancel();
            if (getAndIncrement() == 0) {
                a(this.f);
            }
        }

        void a(Deque<T> deque) {
            synchronized (deque) {
                deque.clear();
            }
        }

        void a() {
            boolean zIsEmpty;
            T tPoll;
            if (getAndIncrement() == 0) {
                Deque<T> deque = this.f;
                Subscriber<? super T> subscriber = this.a;
                int iAddAndGet = 1;
                do {
                    long j = this.e.get();
                    long j2 = 0;
                    while (j2 != j) {
                        if (this.h) {
                            a(deque);
                            return;
                        }
                        boolean z = this.i;
                        synchronized (deque) {
                            tPoll = deque.poll();
                        }
                        boolean z2 = tPoll == null;
                        if (z) {
                            Throwable th = this.j;
                            if (th != null) {
                                a(deque);
                                subscriber.onError(th);
                                return;
                            } else if (z2) {
                                subscriber.onComplete();
                                return;
                            }
                        }
                        if (z2) {
                            break;
                        }
                        subscriber.onNext(tPoll);
                        j2 = 1 + j2;
                    }
                    if (j2 == j) {
                        if (this.h) {
                            a(deque);
                            return;
                        }
                        boolean z3 = this.i;
                        synchronized (deque) {
                            zIsEmpty = deque.isEmpty();
                        }
                        if (z3) {
                            Throwable th2 = this.j;
                            if (th2 != null) {
                                a(deque);
                                subscriber.onError(th2);
                                return;
                            } else if (zIsEmpty) {
                                subscriber.onComplete();
                                return;
                            }
                        }
                    }
                    if (j2 != 0) {
                        BackpressureHelper.c(this.e, j2);
                    }
                    iAddAndGet = addAndGet(-iAddAndGet);
                } while (iAddAndGet != 0);
            }
        }
    }
}
