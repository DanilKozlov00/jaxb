package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.processors.UnicastProcessor;
import io.reactivex.subscribers.DisposableSubscriber;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableWindowBoundarySupplier<T, B> extends AbstractFlowableWithUpstream<T, Flowable<T>> {
    final Callable<? extends Publisher<B>> c;
    final int d;

    public FlowableWindowBoundarySupplier(Flowable<T> flowable, Callable<? extends Publisher<B>> callable, int i) {
        super(flowable);
        this.c = callable;
        this.d = i;
    }

    @Override // io.reactivex.Flowable
    protected void e(Subscriber<? super Flowable<T>> subscriber) {
        this.b.a((FlowableSubscriber) new WindowBoundaryMainSubscriber(subscriber, this.d, this.c));
    }

    static final class WindowBoundaryMainSubscriber<T, B> extends AtomicInteger implements FlowableSubscriber<T>, Runnable, Subscription {
        static final WindowBoundaryInnerSubscriber<Object, Object> d = new WindowBoundaryInnerSubscriber<>(null);
        static final Object j = new Object();
        private static final long serialVersionUID = 2233020065421370272L;
        final Subscriber<? super Flowable<T>> a;
        final int b;
        final Callable<? extends Publisher<B>> i;
        Subscription l;
        volatile boolean m;
        UnicastProcessor<T> n;
        long o;
        final AtomicReference<WindowBoundaryInnerSubscriber<T, B>> c = new AtomicReference<>();
        final AtomicInteger e = new AtomicInteger(1);
        final MpscLinkedQueue<Object> f = new MpscLinkedQueue<>();
        final AtomicThrowable g = new AtomicThrowable();
        final AtomicBoolean h = new AtomicBoolean();
        final AtomicLong k = new AtomicLong();

        WindowBoundaryMainSubscriber(Subscriber<? super Flowable<T>> subscriber, int i, Callable<? extends Publisher<B>> callable) {
            this.a = subscriber;
            this.b = i;
            this.i = callable;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.l, subscription)) {
                this.l = subscription;
                this.a.onSubscribe(this);
                this.f.offer(j);
                c();
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            this.f.offer(t);
            c();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            a();
            if (this.g.addThrowable(th)) {
                this.m = true;
                c();
            } else {
                RxJavaPlugins.a(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            a();
            this.m = true;
            c();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.h.compareAndSet(false, true)) {
                a();
                if (this.e.decrementAndGet() == 0) {
                    this.l.cancel();
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j2) {
            BackpressureHelper.a(this.k, j2);
        }

        void a() {
            WindowBoundaryInnerSubscriber<T, B> andSet = this.c.getAndSet((WindowBoundaryInnerSubscriber<T, B>) d);
            if (andSet != null && andSet != d) {
                andSet.dispose();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.e.decrementAndGet() == 0) {
                this.l.cancel();
            }
        }

        void a(WindowBoundaryInnerSubscriber<T, B> windowBoundaryInnerSubscriber) {
            this.c.compareAndSet(windowBoundaryInnerSubscriber, null);
            this.f.offer(j);
            c();
        }

        void a(Throwable th) {
            this.l.cancel();
            if (this.g.addThrowable(th)) {
                this.m = true;
                c();
            } else {
                RxJavaPlugins.a(th);
            }
        }

        void b() {
            this.l.cancel();
            this.m = true;
            c();
        }

        void c() {
            if (getAndIncrement() == 0) {
                Subscriber<? super Flowable<T>> subscriber = this.a;
                MpscLinkedQueue<Object> mpscLinkedQueue = this.f;
                AtomicThrowable atomicThrowable = this.g;
                long j2 = this.o;
                int i = 1;
                while (this.e.get() != 0) {
                    UnicastProcessor<T> unicastProcessor = this.n;
                    boolean z = this.m;
                    if (z && atomicThrowable.get() != null) {
                        mpscLinkedQueue.clear();
                        Throwable thTerminate = atomicThrowable.terminate();
                        if (unicastProcessor != null) {
                            this.n = null;
                            unicastProcessor.onError(thTerminate);
                        }
                        subscriber.onError(thTerminate);
                        return;
                    }
                    Object objPoll = mpscLinkedQueue.poll();
                    boolean z2 = objPoll == null;
                    if (z && z2) {
                        Throwable thTerminate2 = atomicThrowable.terminate();
                        if (thTerminate2 == null) {
                            if (unicastProcessor != null) {
                                this.n = null;
                                unicastProcessor.onComplete();
                            }
                            subscriber.onComplete();
                            return;
                        }
                        if (unicastProcessor != null) {
                            this.n = null;
                            unicastProcessor.onError(thTerminate2);
                        }
                        subscriber.onError(thTerminate2);
                        return;
                    }
                    if (!z2) {
                        if (objPoll != j) {
                            unicastProcessor.onNext((T) objPoll);
                        } else {
                            if (unicastProcessor != null) {
                                this.n = null;
                                unicastProcessor.onComplete();
                            }
                            if (!this.h.get()) {
                                if (j2 != this.k.get()) {
                                    UnicastProcessor<T> unicastProcessorA = UnicastProcessor.a(this.b, (Runnable) this);
                                    this.n = unicastProcessorA;
                                    this.e.getAndIncrement();
                                    try {
                                        Publisher publisher = (Publisher) ObjectHelper.a(this.i.call(), "The other Callable returned a null Publisher");
                                        WindowBoundaryInnerSubscriber<T, B> windowBoundaryInnerSubscriber = new WindowBoundaryInnerSubscriber<>(this);
                                        if (this.c.compareAndSet(null, windowBoundaryInnerSubscriber)) {
                                            publisher.d(windowBoundaryInnerSubscriber);
                                            j2++;
                                            subscriber.onNext(unicastProcessorA);
                                        }
                                    } catch (Throwable th) {
                                        Exceptions.b(th);
                                        atomicThrowable.addThrowable(th);
                                        this.m = true;
                                    }
                                } else {
                                    this.l.cancel();
                                    a();
                                    atomicThrowable.addThrowable(new MissingBackpressureException("Could not deliver a window due to lack of requests"));
                                    this.m = true;
                                }
                            }
                            j2 = j2;
                        }
                    } else {
                        this.o = j2;
                        int iAddAndGet = addAndGet(-i);
                        if (iAddAndGet == 0) {
                            return;
                        } else {
                            i = iAddAndGet;
                        }
                    }
                }
                mpscLinkedQueue.clear();
                this.n = null;
            }
        }
    }

    static final class WindowBoundaryInnerSubscriber<T, B> extends DisposableSubscriber<B> {
        final WindowBoundaryMainSubscriber<T, B> a;
        boolean b;

        WindowBoundaryInnerSubscriber(WindowBoundaryMainSubscriber<T, B> windowBoundaryMainSubscriber) {
            this.a = windowBoundaryMainSubscriber;
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(B b) {
            if (!this.b) {
                this.b = true;
                dispose();
                this.a.a(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.b) {
                RxJavaPlugins.a(th);
            } else {
                this.b = true;
                this.a.a(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (!this.b) {
                this.b = true;
                this.a.b();
            }
        }
    }
}
