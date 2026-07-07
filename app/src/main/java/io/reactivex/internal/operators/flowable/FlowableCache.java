package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableCache<T> extends AbstractFlowableWithUpstream<T, T> implements FlowableSubscriber<T> {
    static final CacheSubscription[] f = new CacheSubscription[0];
    static final CacheSubscription[] g = new CacheSubscription[0];
    final AtomicBoolean c;
    final int d;
    final AtomicReference<CacheSubscription<T>[]> e;
    volatile long h;
    final Node<T> i;
    Node<T> j;
    int k;
    Throwable l;
    volatile boolean m;

    public FlowableCache(Flowable<T> flowable, int i) {
        super(flowable);
        this.d = i;
        this.c = new AtomicBoolean();
        Node<T> node = new Node<>(i);
        this.i = node;
        this.j = node;
        this.e = new AtomicReference<>(f);
    }

    @Override // io.reactivex.Flowable
    protected void e(Subscriber<? super T> subscriber) {
        CacheSubscription<T> cacheSubscription = new CacheSubscription<>(subscriber, this);
        subscriber.onSubscribe(cacheSubscription);
        a((CacheSubscription) cacheSubscription);
        if (!this.c.get() && this.c.compareAndSet(false, true)) {
            this.b.a((FlowableSubscriber) this);
        } else {
            c((CacheSubscription) cacheSubscription);
        }
    }

    boolean T() {
        return this.c.get();
    }

    boolean U() {
        return this.e.get().length != 0;
    }

    long V() {
        return this.h;
    }

    void a(CacheSubscription<T> cacheSubscription) {
        CacheSubscription<T>[] cacheSubscriptionArr;
        CacheSubscription<T>[] cacheSubscriptionArr2;
        do {
            cacheSubscriptionArr = this.e.get();
            if (cacheSubscriptionArr != g) {
                int length = cacheSubscriptionArr.length;
                cacheSubscriptionArr2 = new CacheSubscription[length + 1];
                System.arraycopy(cacheSubscriptionArr, 0, cacheSubscriptionArr2, 0, length);
                cacheSubscriptionArr2[length] = cacheSubscription;
            } else {
                return;
            }
        } while (!this.e.compareAndSet(cacheSubscriptionArr, cacheSubscriptionArr2));
    }

    void b(CacheSubscription<T> cacheSubscription) {
        CacheSubscription<T>[] cacheSubscriptionArr;
        CacheSubscription<T>[] cacheSubscriptionArr2;
        do {
            cacheSubscriptionArr = this.e.get();
            int length = cacheSubscriptionArr.length;
            if (length != 0) {
                int i = -1;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    if (cacheSubscriptionArr[i2] == cacheSubscription) {
                        i = i2;
                        break;
                    }
                    i2++;
                }
                if (i >= 0) {
                    if (length == 1) {
                        cacheSubscriptionArr2 = f;
                    } else {
                        cacheSubscriptionArr2 = new CacheSubscription[length - 1];
                        System.arraycopy(cacheSubscriptionArr, 0, cacheSubscriptionArr2, 0, i);
                        System.arraycopy(cacheSubscriptionArr, i + 1, cacheSubscriptionArr2, i, (length - i) - 1);
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!this.e.compareAndSet(cacheSubscriptionArr, cacheSubscriptionArr2));
    }

    void c(CacheSubscription<T> cacheSubscription) {
        if (cacheSubscription.getAndIncrement() == 0) {
            int iAddAndGet = 1;
            long j = cacheSubscription.f;
            int i = cacheSubscription.e;
            Node<T> node = cacheSubscription.d;
            AtomicLong atomicLong = cacheSubscription.c;
            Subscriber<? super T> subscriber = cacheSubscription.a;
            int i2 = this.d;
            while (true) {
                boolean z = this.m;
                boolean z2 = this.h == j;
                if (z && z2) {
                    cacheSubscription.d = null;
                    Throwable th = this.l;
                    if (th != null) {
                        subscriber.onError(th);
                        return;
                    } else {
                        subscriber.onComplete();
                        return;
                    }
                }
                if (!z2) {
                    long j2 = atomicLong.get();
                    if (j2 == Long.MIN_VALUE) {
                        cacheSubscription.d = null;
                        return;
                    } else if (j2 != j) {
                        if (i == i2) {
                            node = node.b;
                            i = 0;
                        }
                        subscriber.onNext(node.a[i]);
                        i++;
                        j++;
                    }
                }
                cacheSubscription.f = j;
                cacheSubscription.e = i;
                cacheSubscription.d = node;
                iAddAndGet = cacheSubscription.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription) {
        subscription.request(Long.MAX_VALUE);
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(T t) {
        int i = this.k;
        if (i == this.d) {
            Node<T> node = new Node<>(i);
            node.a[0] = t;
            this.k = 1;
            this.j.b = node;
            this.j = node;
        } else {
            this.j.a[i] = t;
            this.k = i + 1;
        }
        this.h++;
        for (CacheSubscription<T> cacheSubscription : this.e.get()) {
            c((CacheSubscription) cacheSubscription);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th) {
        if (this.m) {
            RxJavaPlugins.a(th);
            return;
        }
        this.l = th;
        this.m = true;
        for (CacheSubscription<T> cacheSubscription : this.e.getAndSet(g)) {
            c((CacheSubscription) cacheSubscription);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        this.m = true;
        for (CacheSubscription<T> cacheSubscription : this.e.getAndSet(g)) {
            c((CacheSubscription) cacheSubscription);
        }
    }

    static final class CacheSubscription<T> extends AtomicInteger implements Subscription {
        private static final long serialVersionUID = 6770240836423125754L;
        final Subscriber<? super T> a;
        final FlowableCache<T> b;
        final AtomicLong c = new AtomicLong();
        Node<T> d;
        int e;
        long f;

        CacheSubscription(Subscriber<? super T> subscriber, FlowableCache<T> flowableCache) {
            this.a = subscriber;
            this.b = flowableCache;
            this.d = flowableCache.i;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                BackpressureHelper.b(this.c, j);
                this.b.c((CacheSubscription) this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.c.getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.b.b((CacheSubscription) this);
            }
        }
    }

    static final class Node<T> {
        final T[] a;
        volatile Node<T> b;

        Node(int i) {
            this.a = (T[]) new Object[i];
        }
    }
}
