package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.QueueDrain;
import io.reactivex.internal.util.QueueDrainHelper;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes.dex */
public abstract class QueueDrainSubscriber<T, U, V> extends QueueDrainSubscriberPad4 implements FlowableSubscriber<T>, QueueDrain<U, V> {
    protected final Subscriber<? super V> n;
    protected final SimplePlainQueue<U> o;
    protected volatile boolean p;
    protected volatile boolean q;
    protected Throwable r;

    public QueueDrainSubscriber(Subscriber<? super V> subscriber, SimplePlainQueue<U> simplePlainQueue) {
        this.n = subscriber;
        this.o = simplePlainQueue;
    }

    @Override // io.reactivex.internal.util.QueueDrain
    public final boolean c() {
        return this.p;
    }

    @Override // io.reactivex.internal.util.QueueDrain
    public final boolean d() {
        return this.q;
    }

    @Override // io.reactivex.internal.util.QueueDrain
    public final boolean e() {
        return this.am.getAndIncrement() == 0;
    }

    public final boolean f() {
        return this.am.get() == 0 && this.am.compareAndSet(0, 1);
    }

    protected final void a(U u, boolean z, Disposable disposable) {
        Subscriber<? super V> subscriber = this.n;
        SimplePlainQueue<U> simplePlainQueue = this.o;
        if (f()) {
            long j = this.W.get();
            if (j != 0) {
                if (a(subscriber, u) && j != Long.MAX_VALUE) {
                    a(1L);
                }
                if (a(-1) == 0) {
                    return;
                }
            } else {
                disposable.dispose();
                subscriber.onError(new MissingBackpressureException("Could not emit buffer due to lack of requests"));
                return;
            }
        } else {
            simplePlainQueue.offer(u);
            if (!e()) {
                return;
            }
        }
        QueueDrainHelper.a(simplePlainQueue, subscriber, z, disposable, this);
    }

    protected final void b(U u, boolean z, Disposable disposable) {
        Subscriber<? super V> subscriber = this.n;
        SimplePlainQueue<U> simplePlainQueue = this.o;
        if (f()) {
            long j = this.W.get();
            if (j != 0) {
                if (simplePlainQueue.isEmpty()) {
                    if (a(subscriber, u) && j != Long.MAX_VALUE) {
                        a(1L);
                    }
                    if (a(-1) == 0) {
                        return;
                    }
                } else {
                    simplePlainQueue.offer(u);
                }
            } else {
                this.p = true;
                disposable.dispose();
                subscriber.onError(new MissingBackpressureException("Could not emit buffer due to lack of requests"));
                return;
            }
        } else {
            simplePlainQueue.offer(u);
            if (!e()) {
                return;
            }
        }
        QueueDrainHelper.a(simplePlainQueue, subscriber, z, disposable, this);
    }

    public boolean a(Subscriber<? super V> subscriber, U u) {
        return false;
    }

    @Override // io.reactivex.internal.util.QueueDrain
    public final Throwable g() {
        return this.r;
    }

    @Override // io.reactivex.internal.util.QueueDrain
    public final int a(int i) {
        return this.am.addAndGet(i);
    }

    @Override // io.reactivex.internal.util.QueueDrain
    public final long h() {
        return this.W.get();
    }

    @Override // io.reactivex.internal.util.QueueDrain
    public final long a(long j) {
        return this.W.addAndGet(-j);
    }

    public final void b(long j) {
        if (SubscriptionHelper.validate(j)) {
            BackpressureHelper.a(this.W, j);
        }
    }
}
