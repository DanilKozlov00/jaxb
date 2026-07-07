package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.BiPredicate;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableSequenceEqual<T> extends Flowable<Boolean> {
    final Publisher<? extends T> b;
    final Publisher<? extends T> c;
    final BiPredicate<? super T, ? super T> d;
    final int e;

    interface EqualCoordinatorHelper {
        void a(Throwable th);

        void b();
    }

    public FlowableSequenceEqual(Publisher<? extends T> publisher, Publisher<? extends T> publisher2, BiPredicate<? super T, ? super T> biPredicate, int i) {
        this.b = publisher;
        this.c = publisher2;
        this.d = biPredicate;
        this.e = i;
    }

    @Override // io.reactivex.Flowable
    public void e(Subscriber<? super Boolean> subscriber) {
        EqualCoordinator equalCoordinator = new EqualCoordinator(subscriber, this.e, this.d);
        subscriber.onSubscribe(equalCoordinator);
        equalCoordinator.a(this.b, this.c);
    }

    static final class EqualCoordinator<T> extends DeferredScalarSubscription<Boolean> implements EqualCoordinatorHelper {
        private static final long serialVersionUID = -6178010334400373240L;
        final BiPredicate<? super T, ? super T> f;
        final EqualSubscriber<T> g;
        final EqualSubscriber<T> h;
        final AtomicThrowable i;
        final AtomicInteger j;
        T k;
        T l;

        EqualCoordinator(Subscriber<? super Boolean> subscriber, int i, BiPredicate<? super T, ? super T> biPredicate) {
            super(subscriber);
            this.f = biPredicate;
            this.j = new AtomicInteger();
            this.g = new EqualSubscriber<>(this, i);
            this.h = new EqualSubscriber<>(this, i);
            this.i = new AtomicThrowable();
        }

        void a(Publisher<? extends T> publisher, Publisher<? extends T> publisher2) {
            publisher.d(this.g);
            publisher2.d(this.h);
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
        public void cancel() {
            super.cancel();
            this.g.b();
            this.h.b();
            if (this.j.getAndIncrement() == 0) {
                this.g.c();
                this.h.c();
            }
        }

        void a() {
            this.g.b();
            this.g.c();
            this.h.b();
            this.h.c();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSequenceEqual.EqualCoordinatorHelper
        public void b() {
            if (this.j.getAndIncrement() != 0) {
                return;
            }
            int i = 1;
            while (true) {
                SimpleQueue<T> simpleQueue = this.g.e;
                SimpleQueue<T> simpleQueue2 = this.h.e;
                if (simpleQueue != null && simpleQueue2 != null) {
                    while (!isCancelled()) {
                        if (this.i.get() != null) {
                            a();
                            this.downstream.onError(this.i.terminate());
                            return;
                        }
                        boolean z = this.g.f;
                        T tPoll = this.k;
                        if (tPoll == null) {
                            try {
                                tPoll = simpleQueue.poll();
                                this.k = tPoll;
                            } catch (Throwable th) {
                                Exceptions.b(th);
                                a();
                                this.i.addThrowable(th);
                                this.downstream.onError(this.i.terminate());
                                return;
                            }
                        }
                        T t = tPoll;
                        boolean z2 = t == null;
                        boolean z3 = this.h.f;
                        T tPoll2 = this.l;
                        if (tPoll2 == null) {
                            try {
                                tPoll2 = simpleQueue2.poll();
                                this.l = tPoll2;
                            } catch (Throwable th2) {
                                Exceptions.b(th2);
                                a();
                                this.i.addThrowable(th2);
                                this.downstream.onError(this.i.terminate());
                                return;
                            }
                        }
                        T t2 = tPoll2;
                        boolean z4 = t2 == null;
                        if (z && z3 && z2 && z4) {
                            complete(true);
                            return;
                        }
                        if (z && z3 && z2 != z4) {
                            a();
                            complete(false);
                            return;
                        }
                        if (!z2 && !z4) {
                            try {
                                if (!this.f.a(t, t2)) {
                                    a();
                                    complete(false);
                                    return;
                                } else {
                                    this.k = null;
                                    this.l = null;
                                    this.g.a();
                                    this.h.a();
                                }
                            } catch (Throwable th3) {
                                Exceptions.b(th3);
                                a();
                                this.i.addThrowable(th3);
                                this.downstream.onError(this.i.terminate());
                                return;
                            }
                        }
                    }
                    this.g.c();
                    this.h.c();
                    return;
                }
                if (isCancelled()) {
                    this.g.c();
                    this.h.c();
                    return;
                } else if (this.i.get() != null) {
                    a();
                    this.downstream.onError(this.i.terminate());
                    return;
                }
                int iAddAndGet = this.j.addAndGet(-i);
                if (iAddAndGet == 0) {
                    return;
                } else {
                    i = iAddAndGet;
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSequenceEqual.EqualCoordinatorHelper
        public void a(Throwable th) {
            if (this.i.addThrowable(th)) {
                b();
            } else {
                RxJavaPlugins.a(th);
            }
        }
    }

    static final class EqualSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T> {
        private static final long serialVersionUID = 4804128302091633067L;
        final EqualCoordinatorHelper a;
        final int b;
        final int c;
        long d;
        volatile SimpleQueue<T> e;
        volatile boolean f;
        int g;

        EqualSubscriber(EqualCoordinatorHelper equalCoordinatorHelper, int i) {
            this.a = equalCoordinatorHelper;
            this.c = i - (i >> 2);
            this.b = i;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.setOnce(this, subscription)) {
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int iRequestFusion = queueSubscription.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.g = iRequestFusion;
                        this.e = queueSubscription;
                        this.f = true;
                        this.a.b();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.g = iRequestFusion;
                        this.e = queueSubscription;
                        subscription.request(this.b);
                        return;
                    }
                }
                this.e = new SpscArrayQueue(this.b);
                subscription.request(this.b);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.g == 0 && !this.e.offer(t)) {
                onError(new MissingBackpressureException());
            } else {
                this.a.b();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.a.a(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f = true;
            this.a.b();
        }

        public void a() {
            if (this.g != 1) {
                long j = 1 + this.d;
                if (j >= this.c) {
                    this.d = 0L;
                    get().request(j);
                } else {
                    this.d = j;
                }
            }
        }

        public void b() {
            SubscriptionHelper.cancel(this);
        }

        void c() {
            SimpleQueue<T> simpleQueue = this.e;
            if (simpleQueue != null) {
                simpleQueue.clear();
            }
        }
    }
}
