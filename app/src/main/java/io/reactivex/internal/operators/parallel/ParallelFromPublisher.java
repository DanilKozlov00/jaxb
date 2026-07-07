package io.reactivex.internal.operators.parallel;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.parallel.ParallelFlowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongArray;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class ParallelFromPublisher<T> extends ParallelFlowable<T> {
    final Publisher<? extends T> a;
    final int b;
    final int c;

    public ParallelFromPublisher(Publisher<? extends T> publisher, int i, int i2) {
        this.a = publisher;
        this.b = i;
        this.c = i2;
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    public int a() {
        return this.b;
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    public void a(Subscriber<? super T>[] subscriberArr) {
        if (b(subscriberArr)) {
            this.a.d(new ParallelDispatcher(subscriberArr, this.c));
        }
    }

    static final class ParallelDispatcher<T> extends AtomicInteger implements FlowableSubscriber<T> {
        private static final long serialVersionUID = -4470634016609963609L;
        final Subscriber<? super T>[] a;
        final AtomicLongArray b;
        final long[] c;
        final int d;
        final int e;
        Subscription f;
        SimpleQueue<T> g;
        Throwable h;
        volatile boolean i;
        int j;
        volatile boolean k;
        final AtomicInteger l = new AtomicInteger();
        int m;
        int n;

        ParallelDispatcher(Subscriber<? super T>[] subscriberArr, int i) {
            this.a = subscriberArr;
            this.d = i;
            this.e = i - (i >> 2);
            int length = subscriberArr.length;
            this.b = new AtomicLongArray(length + length + 1);
            this.b.lazySet(length + length, length);
            this.c = new long[length];
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f, subscription)) {
                this.f = subscription;
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int iRequestFusion = queueSubscription.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.n = iRequestFusion;
                        this.g = queueSubscription;
                        this.i = true;
                        a();
                        d();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.n = iRequestFusion;
                        this.g = queueSubscription;
                        a();
                        subscription.request(this.d);
                        return;
                    }
                }
                this.g = new SpscArrayQueue(this.d);
                a();
                subscription.request(this.d);
            }
        }

        void a() {
            Subscriber<? super T>[] subscriberArr = this.a;
            int length = subscriberArr.length;
            for (int i = 0; i < length && !this.k; i++) {
                this.l.lazySet(i + 1);
                subscriberArr[i].onSubscribe(new RailSubscription(i, length));
            }
        }

        final class RailSubscription implements Subscription {
            final int a;
            final int b;

            RailSubscription(int i, int i2) {
                this.a = i;
                this.b = i2;
            }

            @Override // org.reactivestreams.Subscription
            public void request(long j) {
                long j2;
                if (SubscriptionHelper.validate(j)) {
                    AtomicLongArray atomicLongArray = ParallelDispatcher.this.b;
                    do {
                        j2 = atomicLongArray.get(this.a);
                        if (j2 != Long.MAX_VALUE) {
                        } else {
                            return;
                        }
                    } while (!atomicLongArray.compareAndSet(this.a, j2, BackpressureHelper.a(j2, j)));
                    if (ParallelDispatcher.this.l.get() == this.b) {
                        ParallelDispatcher.this.d();
                    }
                }
            }

            @Override // org.reactivestreams.Subscription
            public void cancel() {
                if (ParallelDispatcher.this.b.compareAndSet(this.b + this.a, 0L, 1L)) {
                    ParallelDispatcher.this.a(this.b + this.b);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.n == 0 && !this.g.offer(t)) {
                this.f.cancel();
                onError(new MissingBackpressureException("Queue is full?"));
            } else {
                d();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.h = th;
            this.i = true;
            d();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.i = true;
            d();
        }

        void a(int i) {
            if (this.b.decrementAndGet(i) == 0) {
                this.k = true;
                this.f.cancel();
                if (getAndIncrement() == 0) {
                    this.g.clear();
                }
            }
        }

        void b() {
            int i;
            Throwable th;
            int iAddAndGet = 1;
            SimpleQueue<T> simpleQueue = this.g;
            Subscriber<? super T>[] subscriberArr = this.a;
            AtomicLongArray atomicLongArray = this.b;
            long[] jArr = this.c;
            int length = jArr.length;
            int i2 = this.j;
            int i3 = this.m;
            while (true) {
                int i4 = 0;
                int i5 = i3;
                while (!this.k) {
                    boolean z = this.i;
                    if (z && (th = this.h) != null) {
                        simpleQueue.clear();
                        for (Subscriber<? super T> subscriber : subscriberArr) {
                            subscriber.onError(th);
                        }
                        return;
                    }
                    boolean zIsEmpty = simpleQueue.isEmpty();
                    if (z && zIsEmpty) {
                        for (Subscriber<? super T> subscriber2 : subscriberArr) {
                            subscriber2.onComplete();
                        }
                        return;
                    }
                    if (zIsEmpty) {
                        i3 = i5;
                    } else {
                        long j = atomicLongArray.get(i2);
                        long j2 = jArr[i2];
                        if (j != j2 && atomicLongArray.get(length + i2) == 0) {
                            try {
                                T tPoll = simpleQueue.poll();
                                if (tPoll == null) {
                                    i3 = i5;
                                } else {
                                    subscriberArr[i2].onNext(tPoll);
                                    jArr[i2] = 1 + j2;
                                    int i6 = i5 + 1;
                                    if (i6 == this.e) {
                                        this.f.request(i6);
                                        i6 = 0;
                                    }
                                    i = 0;
                                    i5 = i6;
                                }
                            } catch (Throwable th2) {
                                Exceptions.b(th2);
                                this.f.cancel();
                                for (Subscriber<? super T> subscriber3 : subscriberArr) {
                                    subscriber3.onError(th2);
                                }
                                return;
                            }
                        } else {
                            i = i4 + 1;
                        }
                        i2++;
                        if (i2 == length) {
                            i2 = 0;
                        }
                        if (i == length) {
                            i3 = i5;
                        } else {
                            i4 = i;
                        }
                    }
                    int i7 = get();
                    if (i7 == iAddAndGet) {
                        this.j = i2;
                        this.m = i3;
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    } else {
                        iAddAndGet = i7;
                    }
                }
                simpleQueue.clear();
                return;
            }
        }

        void c() {
            int iAddAndGet = 1;
            SimpleQueue<T> simpleQueue = this.g;
            Subscriber<? super T>[] subscriberArr = this.a;
            AtomicLongArray atomicLongArray = this.b;
            long[] jArr = this.c;
            int length = jArr.length;
            int i = this.j;
            while (true) {
                int i2 = 0;
                while (!this.k) {
                    if (simpleQueue.isEmpty()) {
                        for (Subscriber<? super T> subscriber : subscriberArr) {
                            subscriber.onComplete();
                        }
                        return;
                    }
                    long j = atomicLongArray.get(i);
                    long j2 = jArr[i];
                    if (j != j2 && atomicLongArray.get(length + i) == 0) {
                        try {
                            T tPoll = simpleQueue.poll();
                            if (tPoll == null) {
                                for (Subscriber<? super T> subscriber2 : subscriberArr) {
                                    subscriber2.onComplete();
                                }
                                return;
                            }
                            subscriberArr[i].onNext(tPoll);
                            jArr[i] = 1 + j2;
                            i2 = 0;
                        } catch (Throwable th) {
                            Exceptions.b(th);
                            this.f.cancel();
                            for (Subscriber<? super T> subscriber3 : subscriberArr) {
                                subscriber3.onError(th);
                            }
                            return;
                        }
                    } else {
                        i2++;
                    }
                    i++;
                    if (i == length) {
                        i = 0;
                    }
                    if (i2 == length) {
                        int i3 = get();
                        if (i3 == iAddAndGet) {
                            this.j = i;
                            iAddAndGet = addAndGet(-iAddAndGet);
                            if (iAddAndGet == 0) {
                                return;
                            }
                        } else {
                            iAddAndGet = i3;
                        }
                    }
                }
                simpleQueue.clear();
                return;
            }
        }

        void d() {
            if (getAndIncrement() == 0) {
                if (this.n == 1) {
                    c();
                } else {
                    b();
                }
            }
        }
    }
}
