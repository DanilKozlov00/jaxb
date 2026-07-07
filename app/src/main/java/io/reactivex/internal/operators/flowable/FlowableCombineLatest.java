package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.flowable.FlowableMap;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableCombineLatest<T, R> extends Flowable<R> {

    @Nullable
    final Publisher<? extends T>[] b;

    @Nullable
    final Iterable<? extends Publisher<? extends T>> c;
    final Function<? super Object[], ? extends R> d;
    final int e;
    final boolean f;

    public FlowableCombineLatest(@NonNull Publisher<? extends T>[] publisherArr, @NonNull Function<? super Object[], ? extends R> function, int i, boolean z) {
        this.b = publisherArr;
        this.c = null;
        this.d = function;
        this.e = i;
        this.f = z;
    }

    public FlowableCombineLatest(@NonNull Iterable<? extends Publisher<? extends T>> iterable, @NonNull Function<? super Object[], ? extends R> function, int i, boolean z) {
        this.b = null;
        this.c = iterable;
        this.d = function;
        this.e = i;
        this.f = z;
    }

    @Override // io.reactivex.Flowable
    public void e(Subscriber<? super R> subscriber) {
        int length;
        Publisher<? extends T>[] publisherArr;
        Publisher<? extends T>[] publisherArr2;
        Publisher<? extends T>[] publisherArr3 = this.b;
        if (publisherArr3 == null) {
            Publisher<? extends T>[] publisherArr4 = new Publisher[8];
            try {
                Iterator it = (Iterator) ObjectHelper.a(this.c.iterator(), "The iterator returned is null");
                length = 0;
                while (it.hasNext()) {
                    try {
                        try {
                            Publisher<? extends T> publisher = (Publisher) ObjectHelper.a(it.next(), "The publisher returned by the iterator is null");
                            if (length == publisherArr4.length) {
                                publisherArr2 = new Publisher[(length >> 2) + length];
                                System.arraycopy(publisherArr4, 0, publisherArr2, 0, length);
                            } else {
                                publisherArr2 = publisherArr4;
                            }
                            publisherArr2[length] = publisher;
                            length++;
                            publisherArr4 = publisherArr2;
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
                publisherArr = publisherArr4;
            } catch (Throwable th3) {
                Exceptions.b(th3);
                EmptySubscription.error(th3, subscriber);
                return;
            }
        } else {
            length = publisherArr3.length;
            publisherArr = publisherArr3;
        }
        if (length == 0) {
            EmptySubscription.complete(subscriber);
        } else {
            if (length == 1) {
                publisherArr[0].d(new FlowableMap.MapSubscriber(subscriber, new SingletonArrayFunc()));
                return;
            }
            CombineLatestCoordinator combineLatestCoordinator = new CombineLatestCoordinator(subscriber, this.d, length, this.e, this.f);
            subscriber.onSubscribe(combineLatestCoordinator);
            combineLatestCoordinator.a(publisherArr, length);
        }
    }

    static final class CombineLatestCoordinator<T, R> extends BasicIntQueueSubscription<R> {
        private static final long serialVersionUID = -5082275438355852221L;
        final Subscriber<? super R> f;
        final Function<? super Object[], ? extends R> g;
        final CombineLatestInnerSubscriber<T>[] h;
        final SpscLinkedArrayQueue<Object> i;
        final Object[] j;
        final boolean k;
        boolean l;
        int m;
        int n;
        volatile boolean o;
        final AtomicLong p;
        volatile boolean q;
        final AtomicReference<Throwable> r;

        CombineLatestCoordinator(Subscriber<? super R> subscriber, Function<? super Object[], ? extends R> function, int i, int i2, boolean z) {
            this.f = subscriber;
            this.g = function;
            CombineLatestInnerSubscriber<T>[] combineLatestInnerSubscriberArr = new CombineLatestInnerSubscriber[i];
            for (int i3 = 0; i3 < i; i3++) {
                combineLatestInnerSubscriberArr[i3] = new CombineLatestInnerSubscriber<>(this, i3, i2);
            }
            this.h = combineLatestInnerSubscriberArr;
            this.j = new Object[i];
            this.i = new SpscLinkedArrayQueue<>(i2);
            this.p = new AtomicLong();
            this.r = new AtomicReference<>();
            this.k = z;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                BackpressureHelper.a(this.p, j);
                c();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.o = true;
            d();
        }

        void a(Publisher<? extends T>[] publisherArr, int i) {
            CombineLatestInnerSubscriber<T>[] combineLatestInnerSubscriberArr = this.h;
            for (int i2 = 0; i2 < i && !this.q && !this.o; i2++) {
                publisherArr[i2].d(combineLatestInnerSubscriberArr[i2]);
            }
        }

        void a(int i, T t) {
            boolean z;
            synchronized (this) {
                Object[] objArr = this.j;
                int i2 = this.m;
                if (objArr[i] == null) {
                    i2++;
                    this.m = i2;
                }
                objArr[i] = t;
                if (objArr.length == i2) {
                    this.i.offer(this.h[i], objArr.clone());
                    z = false;
                } else {
                    z = true;
                }
            }
            if (z) {
                this.h[i].b();
            } else {
                c();
            }
        }

        void a(int i) {
            synchronized (this) {
                Object[] objArr = this.j;
                if (objArr[i] != null) {
                    int i2 = this.n + 1;
                    if (i2 == objArr.length) {
                        this.q = true;
                    } else {
                        this.n = i2;
                        return;
                    }
                } else {
                    this.q = true;
                }
                c();
            }
        }

        void a(int i, Throwable th) {
            if (ExceptionHelper.a(this.r, th)) {
                if (!this.k) {
                    d();
                    this.q = true;
                    c();
                    return;
                }
                a(i);
                return;
            }
            RxJavaPlugins.a(th);
        }

        void a() {
            Subscriber<? super R> subscriber = this.f;
            SpscLinkedArrayQueue<Object> spscLinkedArrayQueue = this.i;
            int iAddAndGet = 1;
            do {
                int i = iAddAndGet;
                if (this.o) {
                    spscLinkedArrayQueue.clear();
                    return;
                }
                Throwable th = this.r.get();
                if (th != null) {
                    spscLinkedArrayQueue.clear();
                    subscriber.onError(th);
                    return;
                }
                boolean z = this.q;
                boolean zIsEmpty = spscLinkedArrayQueue.isEmpty();
                if (!zIsEmpty) {
                    subscriber.onNext(null);
                }
                if (z && zIsEmpty) {
                    subscriber.onComplete();
                    return;
                }
                iAddAndGet = addAndGet(-i);
            } while (iAddAndGet != 0);
        }

        void b() {
            Subscriber<? super R> subscriber = this.f;
            SpscLinkedArrayQueue<?> spscLinkedArrayQueue = this.i;
            int i = 1;
            while (true) {
                long j = this.p.get();
                long j2 = 0;
                while (j2 != j) {
                    boolean z = this.q;
                    Object objPoll = spscLinkedArrayQueue.poll();
                    boolean z2 = objPoll == null;
                    if (!a(z, z2, subscriber, spscLinkedArrayQueue)) {
                        if (z2) {
                            break;
                        }
                        try {
                            subscriber.onNext((Object) ObjectHelper.a(this.g.apply((Object[]) spscLinkedArrayQueue.poll()), "The combiner returned a null value"));
                            ((CombineLatestInnerSubscriber) objPoll).b();
                            j2 = 1 + j2;
                        } catch (Throwable th) {
                            Exceptions.b(th);
                            d();
                            ExceptionHelper.a(this.r, th);
                            subscriber.onError(ExceptionHelper.a(this.r));
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (j2 != j || !a(this.q, spscLinkedArrayQueue.isEmpty(), subscriber, spscLinkedArrayQueue)) {
                    if (j2 != 0 && j != Long.MAX_VALUE) {
                        this.p.addAndGet(-j2);
                    }
                    int iAddAndGet = addAndGet(-i);
                    if (iAddAndGet == 0) {
                        return;
                    } else {
                        i = iAddAndGet;
                    }
                } else {
                    return;
                }
            }
        }

        void c() {
            if (getAndIncrement() == 0) {
                if (this.l) {
                    a();
                } else {
                    b();
                }
            }
        }

        boolean a(boolean z, boolean z2, Subscriber<?> subscriber, SpscLinkedArrayQueue<?> spscLinkedArrayQueue) {
            if (this.o) {
                d();
                spscLinkedArrayQueue.clear();
                return true;
            }
            if (z) {
                if (this.k) {
                    if (z2) {
                        d();
                        Throwable thA = ExceptionHelper.a(this.r);
                        if (thA != null && thA != ExceptionHelper.a) {
                            subscriber.onError(thA);
                            return true;
                        }
                        subscriber.onComplete();
                        return true;
                    }
                } else {
                    Throwable thA2 = ExceptionHelper.a(this.r);
                    if (thA2 != null && thA2 != ExceptionHelper.a) {
                        d();
                        spscLinkedArrayQueue.clear();
                        subscriber.onError(thA2);
                        return true;
                    }
                    if (z2) {
                        d();
                        subscriber.onComplete();
                        return true;
                    }
                }
            }
            return false;
        }

        void d() {
            for (CombineLatestInnerSubscriber<T> combineLatestInnerSubscriber : this.h) {
                combineLatestInnerSubscriber.a();
            }
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int i) {
            if ((i & 4) != 0) {
                return 0;
            }
            int i2 = i & 2;
            this.l = i2 != 0;
            return i2;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public R poll() throws Exception {
            Object objPoll = this.i.poll();
            if (objPoll == null) {
                return null;
            }
            R r = (R) ObjectHelper.a(this.g.apply((Object[]) this.i.poll()), "The combiner returned a null value");
            ((CombineLatestInnerSubscriber) objPoll).b();
            return r;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.i.clear();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.i.isEmpty();
        }
    }

    static final class CombineLatestInnerSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T> {
        private static final long serialVersionUID = -8730235182291002949L;
        final CombineLatestCoordinator<T, ?> a;
        final int b;
        final int c;
        final int d;
        int e;

        CombineLatestInnerSubscriber(CombineLatestCoordinator<T, ?> combineLatestCoordinator, int i, int i2) {
            this.a = combineLatestCoordinator;
            this.b = i;
            this.c = i2;
            this.d = i2 - (i2 >> 2);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            SubscriptionHelper.setOnce(this, subscription, this.c);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            this.a.a(this.b, t);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.a.a(this.b, th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.a.a(this.b);
        }

        public void a() {
            SubscriptionHelper.cancel(this);
        }

        public void b() {
            int i = this.e + 1;
            if (i == this.d) {
                this.e = 0;
                get().request(i);
            } else {
                this.e = i;
            }
        }
    }

    final class SingletonArrayFunc implements Function<T, R> {
        SingletonArrayFunc() {
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.lang.Object[]] */
        @Override // io.reactivex.functions.Function
        public R apply(T t) throws Exception {
            return FlowableCombineLatest.this.d.apply(new Object[]{t});
        }
    }
}
