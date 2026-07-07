package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.QueueDrainHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowablePublishMulticast<T, R> extends AbstractFlowableWithUpstream<T, R> {
    final Function<? super Flowable<T>, ? extends Publisher<? extends R>> c;
    final int d;
    final boolean e;

    public FlowablePublishMulticast(Flowable<T> flowable, Function<? super Flowable<T>, ? extends Publisher<? extends R>> function, int i, boolean z) {
        super(flowable);
        this.c = function;
        this.d = i;
        this.e = z;
    }

    @Override // io.reactivex.Flowable
    protected void e(Subscriber<? super R> subscriber) {
        MulticastProcessor multicastProcessor = new MulticastProcessor(this.d, this.e);
        try {
            ((Publisher) ObjectHelper.a(this.c.apply(multicastProcessor), "selector returned a null Publisher")).d(new OutputCanceller(subscriber, multicastProcessor));
            this.b.a((FlowableSubscriber) multicastProcessor);
        } catch (Throwable th) {
            Exceptions.b(th);
            EmptySubscription.error(th, subscriber);
        }
    }

    static final class OutputCanceller<R> implements FlowableSubscriber<R>, Subscription {
        final Subscriber<? super R> a;
        final MulticastProcessor<?> b;
        Subscription c;

        OutputCanceller(Subscriber<? super R> subscriber, MulticastProcessor<?> multicastProcessor) {
            this.a = subscriber;
            this.b = multicastProcessor;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.c, subscription)) {
                this.c = subscription;
                this.a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(R r) {
            this.a.onNext(r);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.a.onError(th);
            this.b.dispose();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.a.onComplete();
            this.b.dispose();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            this.c.request(j);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.c.cancel();
            this.b.dispose();
        }
    }

    static final class MulticastProcessor<T> extends Flowable<T> implements FlowableSubscriber<T>, Disposable {
        static final MulticastSubscription[] b = new MulticastSubscription[0];
        static final MulticastSubscription[] c = new MulticastSubscription[0];
        final int f;
        final int g;
        final boolean h;
        volatile SimpleQueue<T> j;
        int k;
        volatile boolean l;
        Throwable m;
        int n;
        final AtomicInteger d = new AtomicInteger();
        final AtomicReference<Subscription> i = new AtomicReference<>();
        final AtomicReference<MulticastSubscription<T>[]> e = new AtomicReference<>(b);

        MulticastProcessor(int i, boolean z) {
            this.f = i;
            this.g = i - (i >> 2);
            this.h = z;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.setOnce(this.i, subscription)) {
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int iRequestFusion = queueSubscription.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.k = iRequestFusion;
                        this.j = queueSubscription;
                        this.l = true;
                        T();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.k = iRequestFusion;
                        this.j = queueSubscription;
                        QueueDrainHelper.a(subscription, this.f);
                        return;
                    }
                }
                this.j = QueueDrainHelper.a(this.f);
                QueueDrainHelper.a(subscription, this.f);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            SimpleQueue<T> simpleQueue;
            SubscriptionHelper.cancel(this.i);
            if (this.d.getAndIncrement() == 0 && (simpleQueue = this.j) != null) {
                simpleQueue.clear();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.i.get() == SubscriptionHelper.CANCELLED;
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (!this.l) {
                if (this.k == 0 && !this.j.offer(t)) {
                    this.i.get().cancel();
                    onError(new MissingBackpressureException());
                } else {
                    T();
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.l) {
                RxJavaPlugins.a(th);
                return;
            }
            this.m = th;
            this.l = true;
            T();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (!this.l) {
                this.l = true;
                T();
            }
        }

        boolean a(MulticastSubscription<T> multicastSubscription) {
            MulticastSubscription<T>[] multicastSubscriptionArr;
            MulticastSubscription<T>[] multicastSubscriptionArr2;
            do {
                multicastSubscriptionArr = this.e.get();
                if (multicastSubscriptionArr == c) {
                    return false;
                }
                int length = multicastSubscriptionArr.length;
                multicastSubscriptionArr2 = new MulticastSubscription[length + 1];
                System.arraycopy(multicastSubscriptionArr, 0, multicastSubscriptionArr2, 0, length);
                multicastSubscriptionArr2[length] = multicastSubscription;
            } while (!this.e.compareAndSet(multicastSubscriptionArr, multicastSubscriptionArr2));
            return true;
        }

        void b(MulticastSubscription<T> multicastSubscription) {
            MulticastSubscription<T>[] multicastSubscriptionArr;
            MulticastSubscription<T>[] multicastSubscriptionArr2;
            do {
                multicastSubscriptionArr = this.e.get();
                int length = multicastSubscriptionArr.length;
                if (length != 0) {
                    int i = -1;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            break;
                        }
                        if (multicastSubscriptionArr[i2] == multicastSubscription) {
                            i = i2;
                            break;
                        }
                        i2++;
                    }
                    if (i >= 0) {
                        if (length == 1) {
                            multicastSubscriptionArr2 = b;
                        } else {
                            multicastSubscriptionArr2 = new MulticastSubscription[length - 1];
                            System.arraycopy(multicastSubscriptionArr, 0, multicastSubscriptionArr2, 0, i);
                            System.arraycopy(multicastSubscriptionArr, i + 1, multicastSubscriptionArr2, i, (length - i) - 1);
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } while (!this.e.compareAndSet(multicastSubscriptionArr, multicastSubscriptionArr2));
        }

        @Override // io.reactivex.Flowable
        protected void e(Subscriber<? super T> subscriber) {
            MulticastSubscription<T> multicastSubscription = new MulticastSubscription<>(subscriber, this);
            subscriber.onSubscribe(multicastSubscription);
            if (a((MulticastSubscription) multicastSubscription)) {
                if (multicastSubscription.a()) {
                    b((MulticastSubscription) multicastSubscription);
                    return;
                } else {
                    T();
                    return;
                }
            }
            Throwable th = this.m;
            if (th != null) {
                subscriber.onError(th);
            } else {
                subscriber.onComplete();
            }
        }

        void T() {
            Throwable th;
            boolean z;
            Throwable th2;
            if (this.d.getAndIncrement() == 0) {
                int iAddAndGet = 1;
                SimpleQueue<T> simpleQueue = this.j;
                int i = this.n;
                int i2 = this.g;
                boolean z2 = this.k != 1;
                AtomicReference<MulticastSubscription<T>[]> atomicReference = this.e;
                MulticastSubscription<T>[] multicastSubscriptionArr = atomicReference.get();
                while (true) {
                    MulticastSubscription<T>[] multicastSubscriptionArr2 = multicastSubscriptionArr;
                    int length = multicastSubscriptionArr2.length;
                    if (simpleQueue != null && length != 0) {
                        long j = Long.MAX_VALUE;
                        int length2 = multicastSubscriptionArr2.length;
                        int i3 = 0;
                        while (i3 < length2) {
                            MulticastSubscription<T> multicastSubscription = multicastSubscriptionArr2[i3];
                            long j2 = multicastSubscription.get() - multicastSubscription.c;
                            if (j2 == Long.MIN_VALUE) {
                                length--;
                                j2 = j;
                            } else if (j <= j2) {
                                j2 = j;
                            }
                            i3++;
                            j = j2;
                        }
                        if (length == 0) {
                            j = 0;
                        }
                        while (j != 0) {
                            if (isDisposed()) {
                                simpleQueue.clear();
                                return;
                            }
                            boolean z3 = this.l;
                            if (z3 && !this.h && (th2 = this.m) != null) {
                                b(th2);
                                return;
                            }
                            try {
                                T tPoll = simpleQueue.poll();
                                boolean z4 = tPoll == null;
                                if (z3 && z4) {
                                    Throwable th3 = this.m;
                                    if (th3 != null) {
                                        b(th3);
                                        return;
                                    } else {
                                        U();
                                        return;
                                    }
                                }
                                if (z4) {
                                    break;
                                }
                                boolean z5 = false;
                                int length3 = multicastSubscriptionArr2.length;
                                int i4 = 0;
                                while (i4 < length3) {
                                    MulticastSubscription<T> multicastSubscription2 = multicastSubscriptionArr2[i4];
                                    long j3 = multicastSubscription2.get();
                                    if (j3 != Long.MIN_VALUE) {
                                        if (j3 != Long.MAX_VALUE) {
                                            multicastSubscription2.c++;
                                        }
                                        multicastSubscription2.a.onNext(tPoll);
                                        z = z5;
                                    } else {
                                        z = true;
                                    }
                                    i4++;
                                    z5 = z;
                                }
                                j--;
                                if (z2 && (i = i + 1) == i2) {
                                    i = 0;
                                    this.i.get().request(i2);
                                }
                                multicastSubscriptionArr = atomicReference.get();
                                if (z5 || multicastSubscriptionArr != multicastSubscriptionArr2) {
                                    break;
                                }
                            } catch (Throwable th4) {
                                Exceptions.b(th4);
                                SubscriptionHelper.cancel(this.i);
                                b(th4);
                                return;
                            }
                        }
                        if (j == 0) {
                            if (isDisposed()) {
                                simpleQueue.clear();
                                return;
                            }
                            boolean z6 = this.l;
                            if (z6 && !this.h && (th = this.m) != null) {
                                b(th);
                                return;
                            }
                            if (z6 && simpleQueue.isEmpty()) {
                                Throwable th5 = this.m;
                                if (th5 != null) {
                                    b(th5);
                                    return;
                                } else {
                                    U();
                                    return;
                                }
                            }
                        }
                    }
                    this.n = i;
                    iAddAndGet = this.d.addAndGet(-iAddAndGet);
                    if (iAddAndGet != 0) {
                        if (simpleQueue == null) {
                            simpleQueue = this.j;
                        }
                        multicastSubscriptionArr = atomicReference.get();
                    } else {
                        return;
                    }
                }
            }
        }

        void b(Throwable th) {
            for (MulticastSubscription<T> multicastSubscription : this.e.getAndSet(c)) {
                if (multicastSubscription.get() != Long.MIN_VALUE) {
                    multicastSubscription.a.onError(th);
                }
            }
        }

        void U() {
            for (MulticastSubscription<T> multicastSubscription : this.e.getAndSet(c)) {
                if (multicastSubscription.get() != Long.MIN_VALUE) {
                    multicastSubscription.a.onComplete();
                }
            }
        }
    }

    static final class MulticastSubscription<T> extends AtomicLong implements Subscription {
        private static final long serialVersionUID = 8664815189257569791L;
        final Subscriber<? super T> a;
        final MulticastProcessor<T> b;
        long c;

        MulticastSubscription(Subscriber<? super T> subscriber, MulticastProcessor<T> multicastProcessor) {
            this.a = subscriber;
            this.b = multicastProcessor;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                BackpressureHelper.b(this, j);
                this.b.T();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.b.b((MulticastSubscription) this);
                this.b.T();
            }
        }

        public boolean a() {
            return get() == Long.MIN_VALUE;
        }
    }
}
