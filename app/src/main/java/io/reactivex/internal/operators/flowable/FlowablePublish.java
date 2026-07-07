package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.flowables.ConnectableFlowable;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.fuseable.HasUpstreamPublisher;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowablePublish<T> extends ConnectableFlowable<T> implements HasUpstreamPublisher<T> {
    static final long b = Long.MIN_VALUE;
    final Flowable<T> c;
    final AtomicReference<PublishSubscriber<T>> d;
    final int e;
    final Publisher<T> f;

    public static <T> ConnectableFlowable<T> a(Flowable<T> flowable, int i) {
        AtomicReference atomicReference = new AtomicReference();
        return RxJavaPlugins.a((ConnectableFlowable) new FlowablePublish(new FlowablePublisher(atomicReference, i), flowable, atomicReference, i));
    }

    private FlowablePublish(Publisher<T> publisher, Flowable<T> flowable, AtomicReference<PublishSubscriber<T>> atomicReference, int i) {
        this.f = publisher;
        this.c = flowable;
        this.d = atomicReference;
        this.e = i;
    }

    @Override // io.reactivex.internal.fuseable.HasUpstreamPublisher
    public Publisher<T> a_() {
        return this.c;
    }

    @Override // io.reactivex.Flowable
    protected void e(Subscriber<? super T> subscriber) {
        this.f.d(subscriber);
    }

    @Override // io.reactivex.flowables.ConnectableFlowable
    public void l(Consumer<? super Disposable> consumer) {
        PublishSubscriber<T> publishSubscriber;
        while (true) {
            publishSubscriber = this.d.get();
            if (publishSubscriber != null && !publishSubscriber.isDisposed()) {
                break;
            }
            PublishSubscriber<T> publishSubscriber2 = new PublishSubscriber<>(this.d, this.e);
            if (this.d.compareAndSet(publishSubscriber, publishSubscriber2)) {
                publishSubscriber = publishSubscriber2;
                break;
            }
        }
        boolean z = !publishSubscriber.f.get() && publishSubscriber.f.compareAndSet(false, true);
        try {
            consumer.accept(publishSubscriber);
            if (z) {
                this.c.a((FlowableSubscriber) publishSubscriber);
            }
        } catch (Throwable th) {
            Exceptions.b(th);
            throw ExceptionHelper.a(th);
        }
    }

    static final class PublishSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Disposable {
        static final InnerSubscriber[] a = new InnerSubscriber[0];
        static final InnerSubscriber[] b = new InnerSubscriber[0];
        private static final long serialVersionUID = -202316842419149694L;
        final AtomicReference<PublishSubscriber<T>> c;
        final int d;
        volatile Object h;
        int i;
        volatile SimpleQueue<T> j;
        final AtomicReference<Subscription> g = new AtomicReference<>();
        final AtomicReference<InnerSubscriber<T>[]> e = new AtomicReference<>(a);
        final AtomicBoolean f = new AtomicBoolean();

        PublishSubscriber(AtomicReference<PublishSubscriber<T>> atomicReference, int i) {
            this.c = atomicReference;
            this.d = i;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (this.e.get() != b && this.e.getAndSet(b) != b) {
                this.c.compareAndSet(this, null);
                SubscriptionHelper.cancel(this.g);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.e.get() == b;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) throws Exception {
            if (SubscriptionHelper.setOnce(this.g, subscription)) {
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int iRequestFusion = queueSubscription.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.i = iRequestFusion;
                        this.j = queueSubscription;
                        this.h = NotificationLite.complete();
                        a();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.i = iRequestFusion;
                        this.j = queueSubscription;
                        subscription.request(this.d);
                        return;
                    }
                }
                this.j = new SpscArrayQueue(this.d);
                subscription.request(this.d);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) throws Exception {
            if (this.i == 0 && !this.j.offer(t)) {
                onError(new MissingBackpressureException("Prefetch queue is full?!"));
            } else {
                a();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) throws Exception {
            if (this.h == null) {
                this.h = NotificationLite.error(th);
                a();
            } else {
                RxJavaPlugins.a(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() throws Exception {
            if (this.h == null) {
                this.h = NotificationLite.complete();
                a();
            }
        }

        boolean a(InnerSubscriber<T> innerSubscriber) {
            InnerSubscriber<T>[] innerSubscriberArr;
            InnerSubscriber<T>[] innerSubscriberArr2;
            do {
                innerSubscriberArr = this.e.get();
                if (innerSubscriberArr == b) {
                    return false;
                }
                int length = innerSubscriberArr.length;
                innerSubscriberArr2 = new InnerSubscriber[length + 1];
                System.arraycopy(innerSubscriberArr, 0, innerSubscriberArr2, 0, length);
                innerSubscriberArr2[length] = innerSubscriber;
            } while (!this.e.compareAndSet(innerSubscriberArr, innerSubscriberArr2));
            return true;
        }

        void b(InnerSubscriber<T> innerSubscriber) {
            InnerSubscriber<T>[] innerSubscriberArr;
            InnerSubscriber<T>[] innerSubscriberArr2;
            do {
                innerSubscriberArr = this.e.get();
                int length = innerSubscriberArr.length;
                if (length != 0) {
                    int i = -1;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            break;
                        }
                        if (innerSubscriberArr[i2].equals(innerSubscriber)) {
                            i = i2;
                            break;
                        }
                        i2++;
                    }
                    if (i >= 0) {
                        if (length == 1) {
                            innerSubscriberArr2 = a;
                        } else {
                            innerSubscriberArr2 = new InnerSubscriber[length - 1];
                            System.arraycopy(innerSubscriberArr, 0, innerSubscriberArr2, 0, i);
                            System.arraycopy(innerSubscriberArr, i + 1, innerSubscriberArr2, i, (length - i) - 1);
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } while (!this.e.compareAndSet(innerSubscriberArr, innerSubscriberArr2));
        }

        boolean a(Object obj, boolean z) {
            int i = 0;
            if (obj != null) {
                if (NotificationLite.isComplete(obj)) {
                    if (z) {
                        this.c.compareAndSet(this, null);
                        InnerSubscriber<T>[] andSet = this.e.getAndSet(b);
                        int length = andSet.length;
                        while (i < length) {
                            andSet[i].a.onComplete();
                            i++;
                        }
                        return true;
                    }
                } else {
                    Throwable error = NotificationLite.getError(obj);
                    this.c.compareAndSet(this, null);
                    InnerSubscriber<T>[] andSet2 = this.e.getAndSet(b);
                    if (andSet2.length != 0) {
                        int length2 = andSet2.length;
                        while (i < length2) {
                            andSet2[i].a.onError(error);
                            i++;
                        }
                    } else {
                        RxJavaPlugins.a(error);
                    }
                    return true;
                }
            }
            return false;
        }

        void a() throws Exception {
            T tPoll;
            T tPoll2;
            Object obj;
            boolean z;
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                AtomicReference<InnerSubscriber<T>[]> atomicReference = this.e;
                InnerSubscriber<T>[] innerSubscriberArr = atomicReference.get();
                while (true) {
                    Object obj2 = this.h;
                    SimpleQueue<T> simpleQueue = this.j;
                    boolean z2 = simpleQueue == null || simpleQueue.isEmpty();
                    if (!a(obj2, z2)) {
                        if (!z2) {
                            int length = innerSubscriberArr.length;
                            long jMin = Long.MAX_VALUE;
                            int i = 0;
                            for (InnerSubscriber<T> innerSubscriber : innerSubscriberArr) {
                                long j = innerSubscriber.get();
                                if (j != Long.MIN_VALUE) {
                                    jMin = Math.min(jMin, j - innerSubscriber.c);
                                } else {
                                    i++;
                                }
                            }
                            if (length == i) {
                                Object objError = this.h;
                                try {
                                    tPoll = simpleQueue.poll();
                                } catch (Throwable th) {
                                    Exceptions.b(th);
                                    this.g.get().cancel();
                                    objError = NotificationLite.error(th);
                                    this.h = objError;
                                    tPoll = null;
                                }
                                if (!a(objError, tPoll == null)) {
                                    if (this.i != 1) {
                                        this.g.get().request(1L);
                                    }
                                } else {
                                    return;
                                }
                            } else {
                                int i2 = 0;
                                boolean z3 = z2;
                                while (i2 < jMin) {
                                    Object obj3 = this.h;
                                    try {
                                        tPoll2 = simpleQueue.poll();
                                        obj = obj3;
                                    } catch (Throwable th2) {
                                        Exceptions.b(th2);
                                        this.g.get().cancel();
                                        Object objError2 = NotificationLite.error(th2);
                                        this.h = objError2;
                                        tPoll2 = null;
                                        obj = objError2;
                                    }
                                    z3 = tPoll2 == null;
                                    if (!a(obj, z3)) {
                                        if (z3) {
                                            break;
                                        }
                                        Object value = NotificationLite.getValue(tPoll2);
                                        boolean z4 = false;
                                        int length2 = innerSubscriberArr.length;
                                        int i3 = 0;
                                        while (i3 < length2) {
                                            InnerSubscriber<T> innerSubscriber2 = innerSubscriberArr[i3];
                                            long j2 = innerSubscriber2.get();
                                            if (j2 != Long.MIN_VALUE) {
                                                if (j2 != Long.MAX_VALUE) {
                                                    innerSubscriber2.c++;
                                                }
                                                innerSubscriber2.a.onNext(value);
                                                z = z4;
                                            } else {
                                                z = true;
                                            }
                                            i3++;
                                            z4 = z;
                                        }
                                        i2++;
                                        InnerSubscriber<T>[] innerSubscriberArr2 = atomicReference.get();
                                        if (z4 || innerSubscriberArr2 != innerSubscriberArr) {
                                            if (i2 == 0 || this.i == 1) {
                                                innerSubscriberArr = innerSubscriberArr2;
                                            } else {
                                                this.g.get().request(i2);
                                                innerSubscriberArr = innerSubscriberArr2;
                                            }
                                        }
                                    } else {
                                        return;
                                    }
                                }
                                if (i2 != 0 && this.i != 1) {
                                    this.g.get().request(i2);
                                }
                                if (jMin == 0 || z3) {
                                }
                            }
                        }
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet != 0) {
                            innerSubscriberArr = atomicReference.get();
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
            }
        }
    }

    static final class InnerSubscriber<T> extends AtomicLong implements Subscription {
        private static final long serialVersionUID = -4453897557930727610L;
        final Subscriber<? super T> a;
        volatile PublishSubscriber<T> b;
        long c;

        InnerSubscriber(Subscriber<? super T> subscriber) {
            this.a = subscriber;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) throws Exception {
            if (SubscriptionHelper.validate(j)) {
                BackpressureHelper.b(this, j);
                PublishSubscriber<T> publishSubscriber = this.b;
                if (publishSubscriber != null) {
                    publishSubscriber.a();
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() throws Exception {
            PublishSubscriber<T> publishSubscriber;
            if (get() != Long.MIN_VALUE && getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE && (publishSubscriber = this.b) != null) {
                publishSubscriber.b(this);
                publishSubscriber.a();
            }
        }
    }

    static final class FlowablePublisher<T> implements Publisher<T> {
        private final AtomicReference<PublishSubscriber<T>> a;
        private final int b;

        FlowablePublisher(AtomicReference<PublishSubscriber<T>> atomicReference, int i) {
            this.a = atomicReference;
            this.b = i;
        }

        @Override // org.reactivestreams.Publisher
        public void d(Subscriber<? super T> subscriber) throws Exception {
            PublishSubscriber<T> publishSubscriber;
            InnerSubscriber<T> innerSubscriber = new InnerSubscriber<>(subscriber);
            subscriber.onSubscribe(innerSubscriber);
            while (true) {
                publishSubscriber = this.a.get();
                if (publishSubscriber == null || publishSubscriber.isDisposed()) {
                    PublishSubscriber<T> publishSubscriber2 = new PublishSubscriber<>(this.a, this.b);
                    if (this.a.compareAndSet(publishSubscriber, publishSubscriber2)) {
                        publishSubscriber = publishSubscriber2;
                    } else {
                        continue;
                    }
                }
                if (publishSubscriber.a(innerSubscriber)) {
                    break;
                }
            }
            if (innerSubscriber.get() == Long.MIN_VALUE) {
                publishSubscriber.b(innerSubscriber);
            } else {
                innerSubscriber.b = publishSubscriber;
            }
            publishSubscriber.a();
        }
    }
}
