package io.reactivex.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observers.BaseTestConsumer;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public class TestSubscriber<T> extends BaseTestConsumer<T, TestSubscriber<T>> implements FlowableSubscriber<T>, Disposable, Subscription {
    private final Subscriber<? super T> k;
    private volatile boolean l;
    private final AtomicReference<Subscription> m;
    private final AtomicLong n;
    private QueueSubscription<T> o;

    public static <T> TestSubscriber<T> x() {
        return new TestSubscriber<>();
    }

    public static <T> TestSubscriber<T> a(long j) {
        return new TestSubscriber<>(j);
    }

    public static <T> TestSubscriber<T> a(Subscriber<? super T> subscriber) {
        return new TestSubscriber<>(subscriber);
    }

    public TestSubscriber() {
        this(EmptySubscriber.INSTANCE, Long.MAX_VALUE);
    }

    public TestSubscriber(long j) {
        this(EmptySubscriber.INSTANCE, j);
    }

    public TestSubscriber(Subscriber<? super T> subscriber) {
        this(subscriber, Long.MAX_VALUE);
    }

    public TestSubscriber(Subscriber<? super T> subscriber, long j) {
        if (j < 0) {
            throw new IllegalArgumentException("Negative initial request not allowed");
        }
        this.k = subscriber;
        this.m = new AtomicReference<>();
        this.n = new AtomicLong(j);
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription) {
        this.e = Thread.currentThread();
        if (subscription == null) {
            this.c.add(new NullPointerException("onSubscribe received a null Subscription"));
            return;
        }
        if (!this.m.compareAndSet(null, subscription)) {
            subscription.cancel();
            if (this.m.get() != SubscriptionHelper.CANCELLED) {
                this.c.add(new IllegalStateException("onSubscribe received multiple subscriptions: " + subscription));
                return;
            }
            return;
        }
        if (this.g != 0 && (subscription instanceof QueueSubscription)) {
            this.o = (QueueSubscription) subscription;
            int iRequestFusion = this.o.requestFusion(this.g);
            this.h = iRequestFusion;
            if (iRequestFusion == 1) {
                this.f = true;
                this.e = Thread.currentThread();
                while (true) {
                    try {
                        T tPoll = this.o.poll();
                        if (tPoll != null) {
                            this.b.add(tPoll);
                        } else {
                            this.d++;
                            return;
                        }
                    } catch (Throwable th) {
                        this.c.add(th);
                        return;
                    }
                }
            }
        }
        this.k.onSubscribe(subscription);
        long andSet = this.n.getAndSet(0L);
        if (andSet != 0) {
            subscription.request(andSet);
        }
        y();
    }

    protected void y() {
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(T t) {
        if (!this.f) {
            this.f = true;
            if (this.m.get() == null) {
                this.c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        this.e = Thread.currentThread();
        if (this.h != 2) {
            this.b.add(t);
            if (t == null) {
                this.c.add(new NullPointerException("onNext received a null value"));
            }
            this.k.onNext(t);
            return;
        }
        while (true) {
            try {
                T tPoll = this.o.poll();
                if (tPoll != null) {
                    this.b.add(tPoll);
                } else {
                    return;
                }
            } catch (Throwable th) {
                this.c.add(th);
                this.o.cancel();
                return;
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th) {
        if (!this.f) {
            this.f = true;
            if (this.m.get() == null) {
                this.c.add(new NullPointerException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.e = Thread.currentThread();
            this.c.add(th);
            if (th == null) {
                this.c.add(new IllegalStateException("onError received a null Throwable"));
            }
            this.k.onError(th);
        } finally {
            this.a.countDown();
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        if (!this.f) {
            this.f = true;
            if (this.m.get() == null) {
                this.c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.e = Thread.currentThread();
            this.d++;
            this.k.onComplete();
        } finally {
            this.a.countDown();
        }
    }

    @Override // org.reactivestreams.Subscription
    public final void request(long j) {
        SubscriptionHelper.deferredRequest(this.m, this.n, j);
    }

    @Override // org.reactivestreams.Subscription
    public final void cancel() {
        if (!this.l) {
            this.l = true;
            SubscriptionHelper.cancel(this.m);
        }
    }

    public final boolean z() {
        return this.l;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        cancel();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.l;
    }

    public final boolean A() {
        return this.m.get() != null;
    }

    @Override // io.reactivex.observers.BaseTestConsumer
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public final TestSubscriber<T> q() {
        if (this.m.get() == null) {
            throw a("Not subscribed!");
        }
        return this;
    }

    @Override // io.reactivex.observers.BaseTestConsumer
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public final TestSubscriber<T> r() {
        if (this.m.get() != null) {
            throw a("Subscribed!");
        }
        if (!this.c.isEmpty()) {
            throw a("Not subscribed but errors found");
        }
        return this;
    }

    final TestSubscriber<T> c(int i) {
        this.g = i;
        return this;
    }

    final TestSubscriber<T> d(int i) {
        int i2 = this.h;
        if (i2 != i) {
            if (this.o != null) {
                throw new AssertionError("Fusion mode different. Expected: " + e(i) + ", actual: " + e(i2));
            }
            throw a("Upstream is not fuseable");
        }
        return this;
    }

    static String e(int i) {
        switch (i) {
            case 0:
                return "NONE";
            case 1:
                return "SYNC";
            case 2:
                return "ASYNC";
            default:
                return "Unknown(" + i + ")";
        }
    }

    final TestSubscriber<T> D() {
        if (this.o == null) {
            throw new AssertionError("Upstream is not fuseable.");
        }
        return this;
    }

    final TestSubscriber<T> E() {
        if (this.o != null) {
            throw new AssertionError("Upstream is fuseable.");
        }
        return this;
    }

    public final TestSubscriber<T> a(Consumer<? super TestSubscriber<T>> consumer) {
        try {
            consumer.accept(this);
            return this;
        } catch (Throwable th) {
            throw ExceptionHelper.a(th);
        }
    }

    public final TestSubscriber<T> b(long j) {
        request(j);
        return this;
    }

    enum EmptySubscriber implements FlowableSubscriber<Object> {
        INSTANCE;

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
        }
    }
}
