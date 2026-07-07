package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.annotations.Nullable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableObserveOn<T> extends AbstractFlowableWithUpstream<T, T> {
    final Scheduler c;
    final boolean d;
    final int e;

    public FlowableObserveOn(Flowable<T> flowable, Scheduler scheduler, boolean z, int i) {
        super(flowable);
        this.c = scheduler;
        this.d = z;
        this.e = i;
    }

    @Override // io.reactivex.Flowable
    public void e(Subscriber<? super T> subscriber) {
        Scheduler.Worker workerB = this.c.b();
        if (subscriber instanceof ConditionalSubscriber) {
            this.b.a((FlowableSubscriber) new ObserveOnConditionalSubscriber((ConditionalSubscriber) subscriber, workerB, this.d, this.e));
        } else {
            this.b.a((FlowableSubscriber) new ObserveOnSubscriber(subscriber, workerB, this.d, this.e));
        }
    }

    static abstract class BaseObserveOnSubscriber<T> extends BasicIntQueueSubscription<T> implements FlowableSubscriber<T>, Runnable {
        private static final long serialVersionUID = -8241002408341274697L;
        final Scheduler.Worker f;
        final boolean g;
        final int h;
        final int i;
        final AtomicLong j = new AtomicLong();
        Subscription k;
        SimpleQueue<T> l;
        volatile boolean m;
        volatile boolean n;
        Throwable o;
        int p;
        long q;
        boolean r;

        abstract void b();

        abstract void c();

        abstract void d();

        BaseObserveOnSubscriber(Scheduler.Worker worker, boolean z, int i) {
            this.f = worker;
            this.g = z;
            this.h = i;
            this.i = i - (i >> 2);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (!this.n) {
                if (this.p == 2) {
                    a();
                    return;
                }
                if (!this.l.offer(t)) {
                    this.k.cancel();
                    this.o = new MissingBackpressureException("Queue is full?!");
                    this.n = true;
                }
                a();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.n) {
                RxJavaPlugins.a(th);
                return;
            }
            this.o = th;
            this.n = true;
            a();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (!this.n) {
                this.n = true;
                a();
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                BackpressureHelper.a(this.j, j);
                a();
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (!this.m) {
                this.m = true;
                this.k.cancel();
                this.f.dispose();
                if (getAndIncrement() == 0) {
                    this.l.clear();
                }
            }
        }

        final void a() {
            if (getAndIncrement() == 0) {
                this.f.a(this);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.r) {
                b();
            } else if (this.p == 1) {
                c();
            } else {
                d();
            }
        }

        final boolean a(boolean z, boolean z2, Subscriber<?> subscriber) {
            if (this.m) {
                clear();
                return true;
            }
            if (z) {
                if (this.g) {
                    if (z2) {
                        this.m = true;
                        Throwable th = this.o;
                        if (th != null) {
                            subscriber.onError(th);
                        } else {
                            subscriber.onComplete();
                        }
                        this.f.dispose();
                        return true;
                    }
                } else {
                    Throwable th2 = this.o;
                    if (th2 != null) {
                        this.m = true;
                        clear();
                        subscriber.onError(th2);
                        this.f.dispose();
                        return true;
                    }
                    if (z2) {
                        this.m = true;
                        subscriber.onComplete();
                        this.f.dispose();
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public final int requestFusion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.r = true;
            return 2;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            this.l.clear();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
            return this.l.isEmpty();
        }
    }

    static final class ObserveOnSubscriber<T> extends BaseObserveOnSubscriber<T> implements FlowableSubscriber<T> {
        private static final long serialVersionUID = -4547113800637756442L;
        final Subscriber<? super T> s;

        ObserveOnSubscriber(Subscriber<? super T> subscriber, Scheduler.Worker worker, boolean z, int i) {
            super(worker, z, i);
            this.s = subscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.k, subscription)) {
                this.k = subscription;
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int iRequestFusion = queueSubscription.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.p = 1;
                        this.l = queueSubscription;
                        this.n = true;
                        this.s.onSubscribe(this);
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.p = 2;
                        this.l = queueSubscription;
                        this.s.onSubscribe(this);
                        subscription.request(this.h);
                        return;
                    }
                }
                this.l = new SpscArrayQueue(this.h);
                this.s.onSubscribe(this);
                subscription.request(this.h);
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        void c() {
            Subscriber<? super T> subscriber = this.s;
            SimpleQueue<T> simpleQueue = this.l;
            long j = this.q;
            int iAddAndGet = 1;
            while (true) {
                long j2 = this.j.get();
                while (j != j2) {
                    try {
                        T tPoll = simpleQueue.poll();
                        if (!this.m) {
                            if (tPoll == null) {
                                this.m = true;
                                subscriber.onComplete();
                                this.f.dispose();
                                return;
                            }
                            subscriber.onNext(tPoll);
                            j++;
                        } else {
                            return;
                        }
                    } catch (Throwable th) {
                        Exceptions.b(th);
                        this.m = true;
                        this.k.cancel();
                        subscriber.onError(th);
                        this.f.dispose();
                        return;
                    }
                }
                if (!this.m) {
                    if (simpleQueue.isEmpty()) {
                        this.m = true;
                        subscriber.onComplete();
                        this.f.dispose();
                        return;
                    } else {
                        int i = get();
                        if (iAddAndGet == i) {
                            this.q = j;
                            iAddAndGet = addAndGet(-iAddAndGet);
                            if (iAddAndGet == 0) {
                                return;
                            }
                        } else {
                            iAddAndGet = i;
                        }
                    }
                } else {
                    return;
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        void d() {
            Subscriber<? super T> subscriber = this.s;
            SimpleQueue<T> simpleQueue = this.l;
            long j = this.q;
            int iAddAndGet = 1;
            while (true) {
                long j2 = this.j.get();
                while (j != j2) {
                    boolean z = this.n;
                    try {
                        T tPoll = simpleQueue.poll();
                        boolean z2 = tPoll == null;
                        if (!a(z, z2, subscriber)) {
                            if (z2) {
                                break;
                            }
                            subscriber.onNext(tPoll);
                            long j3 = 1 + j;
                            if (j3 == this.i) {
                                long jAddAndGet = j2 != Long.MAX_VALUE ? this.j.addAndGet(-j3) : j2;
                                this.k.request(j3);
                                j3 = 0;
                                j2 = jAddAndGet;
                            }
                            j = j3;
                        } else {
                            return;
                        }
                    } catch (Throwable th) {
                        Exceptions.b(th);
                        this.m = true;
                        this.k.cancel();
                        simpleQueue.clear();
                        subscriber.onError(th);
                        this.f.dispose();
                        return;
                    }
                }
                if (j != j2 || !a(this.n, simpleQueue.isEmpty(), subscriber)) {
                    int i = get();
                    if (iAddAndGet == i) {
                        this.q = j;
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    } else {
                        iAddAndGet = i;
                    }
                } else {
                    return;
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        void b() {
            int iAddAndGet = 1;
            while (!this.m) {
                boolean z = this.n;
                this.s.onNext(null);
                if (z) {
                    this.m = true;
                    Throwable th = this.o;
                    if (th != null) {
                        this.s.onError(th);
                    } else {
                        this.s.onComplete();
                    }
                    this.f.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public T poll() throws Exception {
            T tPoll = this.l.poll();
            if (tPoll != null && this.p != 1) {
                long j = this.q + 1;
                if (j == this.i) {
                    this.q = 0L;
                    this.k.request(j);
                } else {
                    this.q = j;
                }
            }
            return tPoll;
        }
    }

    static final class ObserveOnConditionalSubscriber<T> extends BaseObserveOnSubscriber<T> {
        private static final long serialVersionUID = 644624475404284533L;
        final ConditionalSubscriber<? super T> s;
        long t;

        ObserveOnConditionalSubscriber(ConditionalSubscriber<? super T> conditionalSubscriber, Scheduler.Worker worker, boolean z, int i) {
            super(worker, z, i);
            this.s = conditionalSubscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.k, subscription)) {
                this.k = subscription;
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int iRequestFusion = queueSubscription.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.p = 1;
                        this.l = queueSubscription;
                        this.n = true;
                        this.s.onSubscribe(this);
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.p = 2;
                        this.l = queueSubscription;
                        this.s.onSubscribe(this);
                        subscription.request(this.h);
                        return;
                    }
                }
                this.l = new SpscArrayQueue(this.h);
                this.s.onSubscribe(this);
                subscription.request(this.h);
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        void c() {
            ConditionalSubscriber<? super T> conditionalSubscriber = this.s;
            SimpleQueue<T> simpleQueue = this.l;
            long j = this.q;
            int iAddAndGet = 1;
            while (true) {
                long j2 = this.j.get();
                while (j != j2) {
                    try {
                        T tPoll = simpleQueue.poll();
                        if (!this.m) {
                            if (tPoll == null) {
                                this.m = true;
                                conditionalSubscriber.onComplete();
                                this.f.dispose();
                                return;
                            } else if (conditionalSubscriber.a(tPoll)) {
                                j++;
                            }
                        } else {
                            return;
                        }
                    } catch (Throwable th) {
                        Exceptions.b(th);
                        this.m = true;
                        this.k.cancel();
                        conditionalSubscriber.onError(th);
                        this.f.dispose();
                        return;
                    }
                }
                if (!this.m) {
                    if (simpleQueue.isEmpty()) {
                        this.m = true;
                        conditionalSubscriber.onComplete();
                        this.f.dispose();
                        return;
                    } else {
                        int i = get();
                        if (iAddAndGet == i) {
                            this.q = j;
                            iAddAndGet = addAndGet(-iAddAndGet);
                            if (iAddAndGet == 0) {
                                return;
                            }
                        } else {
                            iAddAndGet = i;
                        }
                    }
                } else {
                    return;
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        void d() {
            int iAddAndGet = 1;
            ConditionalSubscriber<? super T> conditionalSubscriber = this.s;
            SimpleQueue<T> simpleQueue = this.l;
            long j = this.q;
            long j2 = this.t;
            while (true) {
                long j3 = this.j.get();
                while (j != j3) {
                    boolean z = this.n;
                    try {
                        T tPoll = simpleQueue.poll();
                        boolean z2 = tPoll == null;
                        if (!a(z, z2, conditionalSubscriber)) {
                            if (z2) {
                                break;
                            }
                            if (conditionalSubscriber.a(tPoll)) {
                                j++;
                            }
                            j2++;
                            if (j2 == this.i) {
                                this.k.request(j2);
                                j2 = 0;
                            }
                        } else {
                            return;
                        }
                    } catch (Throwable th) {
                        Exceptions.b(th);
                        this.m = true;
                        this.k.cancel();
                        simpleQueue.clear();
                        conditionalSubscriber.onError(th);
                        this.f.dispose();
                        return;
                    }
                }
                if (j != j3 || !a(this.n, simpleQueue.isEmpty(), conditionalSubscriber)) {
                    int i = get();
                    if (iAddAndGet == i) {
                        this.q = j;
                        this.t = j2;
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    } else {
                        iAddAndGet = i;
                    }
                } else {
                    return;
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        void b() {
            int iAddAndGet = 1;
            while (!this.m) {
                boolean z = this.n;
                this.s.onNext(null);
                if (z) {
                    this.m = true;
                    Throwable th = this.o;
                    if (th != null) {
                        this.s.onError(th);
                    } else {
                        this.s.onComplete();
                    }
                    this.f.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public T poll() throws Exception {
            T tPoll = this.l.poll();
            if (tPoll != null && this.p != 1) {
                long j = this.t + 1;
                if (j == this.i) {
                    this.t = 0L;
                    this.k.request(j);
                } else {
                    this.t = j;
                }
            }
            return tPoll;
        }
    }
}
