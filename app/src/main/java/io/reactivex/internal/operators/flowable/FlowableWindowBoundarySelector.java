package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscribers.QueueDrainSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.processors.UnicastProcessor;
import io.reactivex.subscribers.DisposableSubscriber;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableWindowBoundarySelector<T, B, V> extends AbstractFlowableWithUpstream<T, Flowable<T>> {
    final Publisher<B> c;
    final Function<? super B, ? extends Publisher<V>> d;
    final int e;

    public FlowableWindowBoundarySelector(Flowable<T> flowable, Publisher<B> publisher, Function<? super B, ? extends Publisher<V>> function, int i) {
        super(flowable);
        this.c = publisher;
        this.d = function;
        this.e = i;
    }

    @Override // io.reactivex.Flowable
    protected void e(Subscriber<? super Flowable<T>> subscriber) {
        this.b.a((FlowableSubscriber) new WindowBoundaryMainSubscriber(new SerializedSubscriber(subscriber), this.c, this.d, this.e));
    }

    static final class WindowBoundaryMainSubscriber<T, B, V> extends QueueDrainSubscriber<T, Object, Flowable<T>> implements Subscription {
        final Publisher<B> a;
        final Function<? super B, ? extends Publisher<V>> b;
        final int c;
        final CompositeDisposable d;
        Subscription e;
        final AtomicReference<Disposable> f;
        final List<UnicastProcessor<T>> g;
        final AtomicLong h;
        final AtomicBoolean i;

        WindowBoundaryMainSubscriber(Subscriber<? super Flowable<T>> subscriber, Publisher<B> publisher, Function<? super B, ? extends Publisher<V>> function, int i) {
            super(subscriber, new MpscLinkedQueue());
            this.f = new AtomicReference<>();
            this.h = new AtomicLong();
            this.i = new AtomicBoolean();
            this.a = publisher;
            this.b = function;
            this.c = i;
            this.d = new CompositeDisposable();
            this.g = new ArrayList();
            this.h.lazySet(1L);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.e, subscription)) {
                this.e = subscription;
                this.n.onSubscribe(this);
                if (!this.i.get()) {
                    OperatorWindowBoundaryOpenSubscriber operatorWindowBoundaryOpenSubscriber = new OperatorWindowBoundaryOpenSubscriber(this);
                    if (this.f.compareAndSet(null, operatorWindowBoundaryOpenSubscriber)) {
                        subscription.request(Long.MAX_VALUE);
                        this.a.d(operatorWindowBoundaryOpenSubscriber);
                    }
                }
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (!this.q) {
                if (f()) {
                    Iterator<UnicastProcessor<T>> it = this.g.iterator();
                    while (it.hasNext()) {
                        it.next().onNext(t);
                    }
                    if (a(-1) == 0) {
                        return;
                    }
                } else {
                    this.o.offer((U) NotificationLite.next(t));
                    if (!e()) {
                        return;
                    }
                }
                b();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.q) {
                RxJavaPlugins.a(th);
                return;
            }
            this.r = th;
            this.q = true;
            if (e()) {
                b();
            }
            if (this.h.decrementAndGet() == 0) {
                this.d.dispose();
            }
            this.n.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (!this.q) {
                this.q = true;
                if (e()) {
                    b();
                }
                if (this.h.decrementAndGet() == 0) {
                    this.d.dispose();
                }
                this.n.onComplete();
            }
        }

        void a(Throwable th) {
            this.e.cancel();
            this.d.dispose();
            DisposableHelper.dispose(this.f);
            this.n.onError(th);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            b(j);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.i.compareAndSet(false, true)) {
                DisposableHelper.dispose(this.f);
                if (this.h.decrementAndGet() == 0) {
                    this.e.cancel();
                }
            }
        }

        void a() {
            this.d.dispose();
            DisposableHelper.dispose(this.f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        void b() {
            SimpleQueue simpleQueue = this.o;
            Subscriber<? super V> subscriber = this.n;
            List<UnicastProcessor<T>> list = this.g;
            int i = 1;
            while (true) {
                boolean z = this.q;
                Object objPoll = simpleQueue.poll();
                boolean z2 = objPoll == null;
                if (z && z2) {
                    a();
                    Throwable th = this.r;
                    if (th != null) {
                        Iterator<UnicastProcessor<T>> it = list.iterator();
                        while (it.hasNext()) {
                            it.next().onError(th);
                        }
                    } else {
                        Iterator<UnicastProcessor<T>> it2 = list.iterator();
                        while (it2.hasNext()) {
                            it2.next().onComplete();
                        }
                    }
                    list.clear();
                    return;
                }
                if (!z2) {
                    if (objPoll instanceof WindowOperation) {
                        WindowOperation windowOperation = (WindowOperation) objPoll;
                        if (windowOperation.a != null) {
                            if (list.remove(windowOperation.a)) {
                                windowOperation.a.onComplete();
                                if (this.h.decrementAndGet() == 0) {
                                    a();
                                    return;
                                }
                            } else {
                                continue;
                            }
                        } else if (!this.i.get()) {
                            UnicastProcessor<T> unicastProcessorM = UnicastProcessor.m(this.c);
                            long jH = h();
                            if (jH != 0) {
                                list.add(unicastProcessorM);
                                subscriber.onNext(unicastProcessorM);
                                if (jH != Long.MAX_VALUE) {
                                    a(1L);
                                }
                                try {
                                    Publisher publisher = (Publisher) ObjectHelper.a(this.b.apply(windowOperation.b), "The publisher supplied is null");
                                    OperatorWindowBoundaryCloseSubscriber operatorWindowBoundaryCloseSubscriber = new OperatorWindowBoundaryCloseSubscriber(this, unicastProcessorM);
                                    if (this.d.a(operatorWindowBoundaryCloseSubscriber)) {
                                        this.h.getAndIncrement();
                                        publisher.d(operatorWindowBoundaryCloseSubscriber);
                                    }
                                } catch (Throwable th2) {
                                    cancel();
                                    subscriber.onError(th2);
                                }
                            } else {
                                cancel();
                                subscriber.onError(new MissingBackpressureException("Could not deliver new window due to lack of requests"));
                            }
                        }
                    } else {
                        Iterator<UnicastProcessor<T>> it3 = list.iterator();
                        while (it3.hasNext()) {
                            it3.next().onNext(NotificationLite.getValue(objPoll));
                        }
                    }
                } else {
                    int iA = a(-i);
                    if (iA == 0) {
                        return;
                    } else {
                        i = iA;
                    }
                }
            }
        }

        @Override // io.reactivex.internal.subscribers.QueueDrainSubscriber, io.reactivex.internal.util.QueueDrain
        public boolean a(Subscriber<? super Flowable<T>> subscriber, Object obj) {
            return false;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        void a(B b) {
            this.o.offer((U) new WindowOperation(null, b));
            if (e()) {
                b();
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        void a(OperatorWindowBoundaryCloseSubscriber<T, V> operatorWindowBoundaryCloseSubscriber) {
            this.d.c(operatorWindowBoundaryCloseSubscriber);
            this.o.offer((U) new WindowOperation(operatorWindowBoundaryCloseSubscriber.b, null));
            if (e()) {
                b();
            }
        }
    }

    static final class WindowOperation<T, B> {
        final UnicastProcessor<T> a;
        final B b;

        WindowOperation(UnicastProcessor<T> unicastProcessor, B b) {
            this.a = unicastProcessor;
            this.b = b;
        }
    }

    static final class OperatorWindowBoundaryOpenSubscriber<T, B> extends DisposableSubscriber<B> {
        final WindowBoundaryMainSubscriber<T, B, ?> a;

        OperatorWindowBoundaryOpenSubscriber(WindowBoundaryMainSubscriber<T, B, ?> windowBoundaryMainSubscriber) {
            this.a = windowBoundaryMainSubscriber;
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(B b) {
            this.a.a(b);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.a.a(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.a.onComplete();
        }
    }

    static final class OperatorWindowBoundaryCloseSubscriber<T, V> extends DisposableSubscriber<V> {
        final WindowBoundaryMainSubscriber<T, ?, V> a;
        final UnicastProcessor<T> b;
        boolean c;

        OperatorWindowBoundaryCloseSubscriber(WindowBoundaryMainSubscriber<T, ?, V> windowBoundaryMainSubscriber, UnicastProcessor<T> unicastProcessor) {
            this.a = windowBoundaryMainSubscriber;
            this.b = unicastProcessor;
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(V v) {
            d();
            onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.c) {
                RxJavaPlugins.a(th);
            } else {
                this.c = true;
                this.a.a(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (!this.c) {
                this.c = true;
                this.a.a((OperatorWindowBoundaryCloseSubscriber) this);
            }
        }
    }
}
