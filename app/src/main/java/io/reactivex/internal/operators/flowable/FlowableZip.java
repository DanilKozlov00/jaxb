package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableZip<T, R> extends Flowable<R> {
    final Publisher<? extends T>[] b;
    final Iterable<? extends Publisher<? extends T>> c;
    final Function<? super Object[], ? extends R> d;
    final int e;
    final boolean f;

    public FlowableZip(Publisher<? extends T>[] publisherArr, Iterable<? extends Publisher<? extends T>> iterable, Function<? super Object[], ? extends R> function, int i, boolean z) {
        this.b = publisherArr;
        this.c = iterable;
        this.d = function;
        this.e = i;
        this.f = z;
    }

    @Override // io.reactivex.Flowable
    public void e(Subscriber<? super R> subscriber) {
        int length;
        Publisher<? extends T>[] publisherArr;
        Publisher<? extends T>[] publisherArr2 = this.b;
        if (publisherArr2 == null) {
            int i = 0;
            Publisher<? extends T>[] publisherArr3 = new Publisher[8];
            for (Publisher<? extends T> publisher : this.c) {
                if (i == publisherArr3.length) {
                    Publisher<? extends T>[] publisherArr4 = new Publisher[(i >> 2) + i];
                    System.arraycopy(publisherArr3, 0, publisherArr4, 0, i);
                    publisherArr3 = publisherArr4;
                }
                publisherArr3[i] = publisher;
                i++;
            }
            length = i;
            publisherArr = publisherArr3;
        } else {
            length = publisherArr2.length;
            publisherArr = publisherArr2;
        }
        if (length == 0) {
            EmptySubscription.complete(subscriber);
            return;
        }
        ZipCoordinator zipCoordinator = new ZipCoordinator(subscriber, this.d, length, this.e, this.f);
        subscriber.onSubscribe(zipCoordinator);
        zipCoordinator.a(publisherArr, length);
    }

    static final class ZipCoordinator<T, R> extends AtomicInteger implements Subscription {
        private static final long serialVersionUID = -2434867452883857743L;
        final Subscriber<? super R> a;
        final ZipSubscriber<T, R>[] b;
        final Function<? super Object[], ? extends R> c;
        final AtomicLong d;
        final AtomicThrowable e;
        final boolean f;
        volatile boolean g;
        final Object[] h;

        ZipCoordinator(Subscriber<? super R> subscriber, Function<? super Object[], ? extends R> function, int i, int i2, boolean z) {
            this.a = subscriber;
            this.c = function;
            this.f = z;
            ZipSubscriber<T, R>[] zipSubscriberArr = new ZipSubscriber[i];
            for (int i3 = 0; i3 < i; i3++) {
                zipSubscriberArr[i3] = new ZipSubscriber<>(this, i2);
            }
            this.h = new Object[i];
            this.b = zipSubscriberArr;
            this.d = new AtomicLong();
            this.e = new AtomicThrowable();
        }

        void a(Publisher<? extends T>[] publisherArr, int i) {
            ZipSubscriber<T, R>[] zipSubscriberArr = this.b;
            for (int i2 = 0; i2 < i && !this.g; i2++) {
                if (this.f || this.e.get() == null) {
                    publisherArr[i2].d(zipSubscriberArr[i2]);
                } else {
                    return;
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                BackpressureHelper.a(this.d, j);
                b();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (!this.g) {
                this.g = true;
                a();
            }
        }

        void a(ZipSubscriber<T, R> zipSubscriber, Throwable th) {
            if (this.e.addThrowable(th)) {
                zipSubscriber.f = true;
                b();
            } else {
                RxJavaPlugins.a(th);
            }
        }

        void a() {
            for (ZipSubscriber<T, R> zipSubscriber : this.b) {
                zipSubscriber.cancel();
            }
        }

        void b() {
            long j;
            if (getAndIncrement() == 0) {
                Subscriber<? super R> subscriber = this.a;
                ZipSubscriber<T, R>[] zipSubscriberArr = this.b;
                int length = zipSubscriberArr.length;
                Object[] objArr = this.h;
                int iAddAndGet = 1;
                do {
                    int i = iAddAndGet;
                    long j2 = this.d.get();
                    long j3 = 0;
                    while (true) {
                        j = j3;
                        if (j2 == j) {
                            break;
                        }
                        if (!this.g) {
                            if (!this.f && this.e.get() != null) {
                                a();
                                subscriber.onError(this.e.terminate());
                                return;
                            }
                            boolean z = false;
                            for (int i2 = 0; i2 < length; i2++) {
                                ZipSubscriber<T, R> zipSubscriber = zipSubscriberArr[i2];
                                if (objArr[i2] == null) {
                                    try {
                                        boolean z2 = zipSubscriber.f;
                                        SimpleQueue<T> simpleQueue = zipSubscriber.d;
                                        T tPoll = simpleQueue != null ? simpleQueue.poll() : null;
                                        boolean z3 = tPoll == null;
                                        if (z2 && z3) {
                                            a();
                                            if (this.e.get() != null) {
                                                subscriber.onError(this.e.terminate());
                                                return;
                                            } else {
                                                subscriber.onComplete();
                                                return;
                                            }
                                        }
                                        if (!z3) {
                                            objArr[i2] = tPoll;
                                        } else {
                                            z = true;
                                        }
                                    } catch (Throwable th) {
                                        Exceptions.b(th);
                                        this.e.addThrowable(th);
                                        if (!this.f) {
                                            a();
                                            subscriber.onError(this.e.terminate());
                                            return;
                                        }
                                        z = true;
                                    }
                                }
                            }
                            if (z) {
                                break;
                            }
                            try {
                                subscriber.onNext((Object) ObjectHelper.a(this.c.apply(objArr.clone()), "The zipper returned a null value"));
                                j3 = 1 + j;
                                Arrays.fill(objArr, (Object) null);
                            } catch (Throwable th2) {
                                Exceptions.b(th2);
                                a();
                                this.e.addThrowable(th2);
                                subscriber.onError(this.e.terminate());
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    if (j2 == j) {
                        if (!this.g) {
                            if (!this.f && this.e.get() != null) {
                                a();
                                subscriber.onError(this.e.terminate());
                                return;
                            }
                            for (int i3 = 0; i3 < length; i3++) {
                                ZipSubscriber<T, R> zipSubscriber2 = zipSubscriberArr[i3];
                                if (objArr[i3] == null) {
                                    try {
                                        boolean z4 = zipSubscriber2.f;
                                        SimpleQueue<T> simpleQueue2 = zipSubscriber2.d;
                                        T tPoll2 = simpleQueue2 != null ? simpleQueue2.poll() : null;
                                        boolean z5 = tPoll2 == null;
                                        if (z4 && z5) {
                                            a();
                                            if (this.e.get() != null) {
                                                subscriber.onError(this.e.terminate());
                                                return;
                                            } else {
                                                subscriber.onComplete();
                                                return;
                                            }
                                        }
                                        if (!z5) {
                                            objArr[i3] = tPoll2;
                                        }
                                    } catch (Throwable th3) {
                                        Exceptions.b(th3);
                                        this.e.addThrowable(th3);
                                        if (!this.f) {
                                            a();
                                            subscriber.onError(this.e.terminate());
                                            return;
                                        }
                                    }
                                }
                            }
                        } else {
                            return;
                        }
                    }
                    if (j != 0) {
                        for (ZipSubscriber<T, R> zipSubscriber3 : zipSubscriberArr) {
                            zipSubscriber3.request(j);
                        }
                        if (j2 != Long.MAX_VALUE) {
                            this.d.addAndGet(-j);
                        }
                    }
                    iAddAndGet = addAndGet(-i);
                } while (iAddAndGet != 0);
            }
        }
    }

    static final class ZipSubscriber<T, R> extends AtomicReference<Subscription> implements FlowableSubscriber<T>, Subscription {
        private static final long serialVersionUID = -4627193790118206028L;
        final ZipCoordinator<T, R> a;
        final int b;
        final int c;
        SimpleQueue<T> d;
        long e;
        volatile boolean f;
        int g;

        ZipSubscriber(ZipCoordinator<T, R> zipCoordinator, int i) {
            this.a = zipCoordinator;
            this.b = i;
            this.c = i - (i >> 2);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.setOnce(this, subscription)) {
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int iRequestFusion = queueSubscription.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.g = iRequestFusion;
                        this.d = queueSubscription;
                        this.f = true;
                        this.a.b();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.g = iRequestFusion;
                        this.d = queueSubscription;
                        subscription.request(this.b);
                        return;
                    }
                }
                this.d = new SpscArrayQueue(this.b);
                subscription.request(this.b);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.g != 2) {
                this.d.offer(t);
            }
            this.a.b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.a.a(this, th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f = true;
            this.a.b();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            SubscriptionHelper.cancel(this);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (this.g != 1) {
                long j2 = this.e + j;
                if (j2 >= this.c) {
                    this.e = 0L;
                    get().request(j2);
                } else {
                    this.e = j2;
                }
            }
        }
    }
}
