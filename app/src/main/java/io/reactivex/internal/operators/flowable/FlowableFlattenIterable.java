package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.annotations.Nullable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableFlattenIterable<T, R> extends AbstractFlowableWithUpstream<T, R> {
    final Function<? super T, ? extends Iterable<? extends R>> c;
    final int d;

    public FlowableFlattenIterable(Flowable<T> flowable, Function<? super T, ? extends Iterable<? extends R>> function, int i) {
        super(flowable);
        this.c = function;
        this.d = i;
    }

    @Override // io.reactivex.Flowable
    public void e(Subscriber<? super R> subscriber) {
        if (this.b instanceof Callable) {
            try {
                Object objCall = ((Callable) this.b).call();
                if (objCall == null) {
                    EmptySubscription.complete(subscriber);
                    return;
                }
                try {
                    FlowableFromIterable.a((Subscriber) subscriber, (Iterator) this.c.apply(objCall).iterator());
                    return;
                } catch (Throwable th) {
                    Exceptions.b(th);
                    EmptySubscription.error(th, subscriber);
                    return;
                }
            } catch (Throwable th2) {
                Exceptions.b(th2);
                EmptySubscription.error(th2, subscriber);
                return;
            }
        }
        this.b.a((FlowableSubscriber) new FlattenIterableSubscriber(subscriber, this.c, this.d));
    }

    static final class FlattenIterableSubscriber<T, R> extends BasicIntQueueSubscription<R> implements FlowableSubscriber<T> {
        private static final long serialVersionUID = -3096000382929934955L;
        final Subscriber<? super R> f;
        final Function<? super T, ? extends Iterable<? extends R>> g;
        final int h;
        final int i;
        Subscription k;
        SimpleQueue<T> l;
        volatile boolean m;
        volatile boolean n;
        Iterator<? extends R> p;
        int q;
        int r;
        final AtomicReference<Throwable> o = new AtomicReference<>();
        final AtomicLong j = new AtomicLong();

        FlattenIterableSubscriber(Subscriber<? super R> subscriber, Function<? super T, ? extends Iterable<? extends R>> function, int i) {
            this.f = subscriber;
            this.g = function;
            this.h = i;
            this.i = i - (i >> 2);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.k, subscription)) {
                this.k = subscription;
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int iRequestFusion = queueSubscription.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.r = iRequestFusion;
                        this.l = queueSubscription;
                        this.m = true;
                        this.f.onSubscribe(this);
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.r = iRequestFusion;
                        this.l = queueSubscription;
                        this.f.onSubscribe(this);
                        subscription.request(this.h);
                        return;
                    }
                }
                this.l = new SpscArrayQueue(this.h);
                this.f.onSubscribe(this);
                subscription.request(this.h);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (!this.m) {
                if (this.r == 0 && !this.l.offer(t)) {
                    onError(new MissingBackpressureException("Queue is full?!"));
                } else {
                    a();
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (!this.m && ExceptionHelper.a(this.o, th)) {
                this.m = true;
                a();
            } else {
                RxJavaPlugins.a(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (!this.m) {
                this.m = true;
                a();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                BackpressureHelper.a(this.j, j);
                a();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (!this.n) {
                this.n = true;
                this.k.cancel();
                if (getAndIncrement() == 0) {
                    this.l.clear();
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x007f  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x00ef  */
        /* JADX WARN: Removed duplicated region for block: B:78:0x00e8 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:83:0x0006 A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        void a() {
            /*
                Method dump skipped, instruction units count: 305
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableFlattenIterable.FlattenIterableSubscriber.a():void");
        }

        void a(boolean z) {
            if (z) {
                int i = this.q + 1;
                if (i == this.i) {
                    this.q = 0;
                    this.k.request(i);
                } else {
                    this.q = i;
                }
            }
        }

        boolean a(boolean z, boolean z2, Subscriber<?> subscriber, SimpleQueue<?> simpleQueue) {
            if (this.n) {
                this.p = null;
                simpleQueue.clear();
                return true;
            }
            if (z) {
                if (this.o.get() != null) {
                    Throwable thA = ExceptionHelper.a(this.o);
                    this.p = null;
                    simpleQueue.clear();
                    subscriber.onError(thA);
                    return true;
                }
                if (z2) {
                    subscriber.onComplete();
                    return true;
                }
            }
            return false;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.p = null;
            this.l.clear();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.p == null && this.l.isEmpty();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public R poll() throws Exception {
            Iterator<? extends R> it = this.p;
            while (true) {
                if (it == null) {
                    T tPoll = this.l.poll();
                    if (tPoll != null) {
                        it = this.g.apply(tPoll).iterator();
                        if (it.hasNext()) {
                            this.p = it;
                            break;
                        }
                        it = null;
                    } else {
                        return null;
                    }
                } else {
                    break;
                }
            }
            R r = (R) ObjectHelper.a(it.next(), "The iterator returned a null value");
            if (!it.hasNext()) {
                this.p = null;
            }
            return r;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int i) {
            return ((i & 1) == 0 || this.r != 1) ? 0 : 1;
        }
    }
}
