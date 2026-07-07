package io.reactivex.processors;

import io.reactivex.Scheduler;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class ReplayProcessor<T> extends FlowableProcessor<T> {
    final ReplayBuffer<T> b;
    boolean c;
    final AtomicReference<ReplaySubscription<T>[]> d = new AtomicReference<>(e);
    private static final Object[] g = new Object[0];
    static final ReplaySubscription[] e = new ReplaySubscription[0];
    static final ReplaySubscription[] f = new ReplaySubscription[0];

    interface ReplayBuffer<T> {
        void a();

        void a(ReplaySubscription<T> replaySubscription);

        void a(T t);

        void a(Throwable th);

        T[] a(T[] tArr);

        int b();

        @Nullable
        T c();

        boolean d();

        Throwable e();

        void f();
    }

    @CheckReturnValue
    @NonNull
    public static <T> ReplayProcessor<T> T() {
        return new ReplayProcessor<>(new UnboundedReplayBuffer(16));
    }

    @CheckReturnValue
    @NonNull
    public static <T> ReplayProcessor<T> m(int i) {
        return new ReplayProcessor<>(new UnboundedReplayBuffer(i));
    }

    @CheckReturnValue
    @NonNull
    public static <T> ReplayProcessor<T> n(int i) {
        return new ReplayProcessor<>(new SizeBoundReplayBuffer(i));
    }

    static <T> ReplayProcessor<T> Y() {
        return new ReplayProcessor<>(new SizeBoundReplayBuffer(Integer.MAX_VALUE));
    }

    @CheckReturnValue
    @NonNull
    public static <T> ReplayProcessor<T> s(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return new ReplayProcessor<>(new SizeAndTimeBoundReplayBuffer(Integer.MAX_VALUE, j, timeUnit, scheduler));
    }

    @CheckReturnValue
    @NonNull
    public static <T> ReplayProcessor<T> b(long j, TimeUnit timeUnit, Scheduler scheduler, int i) {
        return new ReplayProcessor<>(new SizeAndTimeBoundReplayBuffer(i, j, timeUnit, scheduler));
    }

    ReplayProcessor(ReplayBuffer<T> replayBuffer) {
        this.b = replayBuffer;
    }

    @Override // io.reactivex.Flowable
    protected void e(Subscriber<? super T> subscriber) {
        ReplaySubscription<T> replaySubscription = new ReplaySubscription<>(subscriber, this);
        subscriber.onSubscribe(replaySubscription);
        if (a((ReplaySubscription) replaySubscription) && replaySubscription.e) {
            b((ReplaySubscription) replaySubscription);
        } else {
            this.b.a((ReplaySubscription) replaySubscription);
        }
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription) {
        if (this.c) {
            subscription.cancel();
        } else {
            subscription.request(Long.MAX_VALUE);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(T t) {
        ObjectHelper.a((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.c) {
            ReplayBuffer<T> replayBuffer = this.b;
            replayBuffer.a(t);
            for (ReplaySubscription<T> replaySubscription : this.d.get()) {
                replayBuffer.a((ReplaySubscription) replaySubscription);
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th) {
        ObjectHelper.a(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.c) {
            RxJavaPlugins.a(th);
            return;
        }
        this.c = true;
        ReplayBuffer<T> replayBuffer = this.b;
        replayBuffer.a(th);
        for (ReplaySubscription<T> replaySubscription : this.d.getAndSet(f)) {
            replayBuffer.a((ReplaySubscription) replaySubscription);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        if (!this.c) {
            this.c = true;
            ReplayBuffer<T> replayBuffer = this.b;
            replayBuffer.a();
            for (ReplaySubscription<T> replaySubscription : this.d.getAndSet(f)) {
                replayBuffer.a((ReplaySubscription) replaySubscription);
            }
        }
    }

    @Override // io.reactivex.processors.FlowableProcessor
    public boolean U() {
        return this.d.get().length != 0;
    }

    int Z() {
        return this.d.get().length;
    }

    @Override // io.reactivex.processors.FlowableProcessor
    @Nullable
    public Throwable X() {
        ReplayBuffer<T> replayBuffer = this.b;
        if (replayBuffer.d()) {
            return replayBuffer.e();
        }
        return null;
    }

    public void aa() {
        this.b.f();
    }

    public T ab() {
        return this.b.c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Object[] ad() {
        Object[] objArrC = c(g);
        if (objArrC == g) {
            return new Object[0];
        }
        return objArrC;
    }

    public T[] c(T[] tArr) {
        return this.b.a((Object[]) tArr);
    }

    @Override // io.reactivex.processors.FlowableProcessor
    public boolean W() {
        ReplayBuffer<T> replayBuffer = this.b;
        return replayBuffer.d() && replayBuffer.e() == null;
    }

    @Override // io.reactivex.processors.FlowableProcessor
    public boolean V() {
        ReplayBuffer<T> replayBuffer = this.b;
        return replayBuffer.d() && replayBuffer.e() != null;
    }

    public boolean ae() {
        return this.b.b() != 0;
    }

    int af() {
        return this.b.b();
    }

    boolean a(ReplaySubscription<T> replaySubscription) {
        ReplaySubscription<T>[] replaySubscriptionArr;
        ReplaySubscription<T>[] replaySubscriptionArr2;
        do {
            replaySubscriptionArr = this.d.get();
            if (replaySubscriptionArr == f) {
                return false;
            }
            int length = replaySubscriptionArr.length;
            replaySubscriptionArr2 = new ReplaySubscription[length + 1];
            System.arraycopy(replaySubscriptionArr, 0, replaySubscriptionArr2, 0, length);
            replaySubscriptionArr2[length] = replaySubscription;
        } while (!this.d.compareAndSet(replaySubscriptionArr, replaySubscriptionArr2));
        return true;
    }

    void b(ReplaySubscription<T> replaySubscription) {
        ReplaySubscription<T>[] replaySubscriptionArr;
        ReplaySubscription<T>[] replaySubscriptionArr2;
        do {
            replaySubscriptionArr = this.d.get();
            if (replaySubscriptionArr != f && replaySubscriptionArr != e) {
                int length = replaySubscriptionArr.length;
                int i = -1;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    if (replaySubscriptionArr[i2] == replaySubscription) {
                        i = i2;
                        break;
                    }
                    i2++;
                }
                if (i >= 0) {
                    if (length == 1) {
                        replaySubscriptionArr2 = e;
                    } else {
                        replaySubscriptionArr2 = new ReplaySubscription[length - 1];
                        System.arraycopy(replaySubscriptionArr, 0, replaySubscriptionArr2, 0, i);
                        System.arraycopy(replaySubscriptionArr, i + 1, replaySubscriptionArr2, i, (length - i) - 1);
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!this.d.compareAndSet(replaySubscriptionArr, replaySubscriptionArr2));
    }

    static final class ReplaySubscription<T> extends AtomicInteger implements Subscription {
        private static final long serialVersionUID = 466549804534799122L;
        final Subscriber<? super T> a;
        final ReplayProcessor<T> b;
        Object c;
        final AtomicLong d = new AtomicLong();
        volatile boolean e;
        long f;

        ReplaySubscription(Subscriber<? super T> subscriber, ReplayProcessor<T> replayProcessor) {
            this.a = subscriber;
            this.b = replayProcessor;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                BackpressureHelper.a(this.d, j);
                this.b.b.a((ReplaySubscription) this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (!this.e) {
                this.e = true;
                this.b.b((ReplaySubscription) this);
            }
        }
    }

    static final class UnboundedReplayBuffer<T> implements ReplayBuffer<T> {
        final List<T> a;
        Throwable b;
        volatile boolean c;
        volatile int d;

        UnboundedReplayBuffer(int i) {
            this.a = new ArrayList(ObjectHelper.a(i, "capacityHint"));
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        public void a(T t) {
            this.a.add(t);
            this.d++;
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        public void a(Throwable th) {
            this.b = th;
            this.c = true;
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        public void a() {
            this.c = true;
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        public void f() {
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        @Nullable
        public T c() {
            int i = this.d;
            if (i == 0) {
                return null;
            }
            return this.a.get(i - 1);
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        public T[] a(T[] tArr) {
            int i = this.d;
            if (i == 0) {
                if (tArr.length != 0) {
                    tArr[0] = null;
                    return tArr;
                }
                return tArr;
            }
            List<T> list = this.a;
            Object[] objArr = tArr.length < i ? (Object[]) Array.newInstance(tArr.getClass().getComponentType(), i) : tArr;
            for (int i2 = 0; i2 < i; i2++) {
                objArr[i2] = list.get(i2);
            }
            if (objArr.length > i) {
                objArr[i] = null;
            }
            return (T[]) objArr;
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        public void a(ReplaySubscription<T> replaySubscription) {
            int iIntValue;
            if (replaySubscription.getAndIncrement() == 0) {
                List<T> list = this.a;
                Subscriber<? super T> subscriber = replaySubscription.a;
                Integer num = (Integer) replaySubscription.c;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    replaySubscription.c = 0;
                    iIntValue = 0;
                }
                long j = replaySubscription.f;
                int i = iIntValue;
                int iAddAndGet = 1;
                while (true) {
                    long j2 = replaySubscription.d.get();
                    long j3 = j;
                    while (j3 != j2) {
                        if (replaySubscription.e) {
                            replaySubscription.c = null;
                            return;
                        }
                        boolean z = this.c;
                        int i2 = this.d;
                        if (z && i == i2) {
                            replaySubscription.c = null;
                            replaySubscription.e = true;
                            Throwable th = this.b;
                            if (th == null) {
                                subscriber.onComplete();
                                return;
                            } else {
                                subscriber.onError(th);
                                return;
                            }
                        }
                        if (i == i2) {
                            break;
                        }
                        subscriber.onNext(list.get(i));
                        i++;
                        j3++;
                    }
                    if (j3 == j2) {
                        if (replaySubscription.e) {
                            replaySubscription.c = null;
                            return;
                        }
                        boolean z2 = this.c;
                        int i3 = this.d;
                        if (z2 && i == i3) {
                            replaySubscription.c = null;
                            replaySubscription.e = true;
                            Throwable th2 = this.b;
                            if (th2 == null) {
                                subscriber.onComplete();
                                return;
                            } else {
                                subscriber.onError(th2);
                                return;
                            }
                        }
                    }
                    replaySubscription.c = Integer.valueOf(i);
                    replaySubscription.f = j3;
                    iAddAndGet = replaySubscription.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    } else {
                        j = j3;
                    }
                }
            }
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        public int b() {
            return this.d;
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        public boolean d() {
            return this.c;
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        public Throwable e() {
            return this.b;
        }
    }

    static final class Node<T> extends AtomicReference<Node<T>> {
        private static final long serialVersionUID = 6404226426336033100L;
        final T a;

        Node(T t) {
            this.a = t;
        }
    }

    static final class TimedNode<T> extends AtomicReference<TimedNode<T>> {
        private static final long serialVersionUID = 6404226426336033100L;
        final T a;
        final long b;

        TimedNode(T t, long j) {
            this.a = t;
            this.b = j;
        }
    }

    static final class SizeBoundReplayBuffer<T> implements ReplayBuffer<T> {
        final int a;
        int b;
        volatile Node<T> c;
        Node<T> d;
        Throwable e;
        volatile boolean f;

        SizeBoundReplayBuffer(int i) {
            this.a = ObjectHelper.a(i, "maxSize");
            Node<T> node = new Node<>(null);
            this.d = node;
            this.c = node;
        }

        void g() {
            if (this.b > this.a) {
                this.b--;
                this.c = this.c.get();
            }
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        public void a(T t) {
            Node<T> node = new Node<>(t);
            Node<T> node2 = this.d;
            this.d = node;
            this.b++;
            node2.set(node);
            g();
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        public void a(Throwable th) {
            this.e = th;
            f();
            this.f = true;
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        public void a() {
            f();
            this.f = true;
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        public void f() {
            if (this.c.a != null) {
                Node<T> node = new Node<>(null);
                node.lazySet(this.c.get());
                this.c = node;
            }
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        public boolean d() {
            return this.f;
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        public Throwable e() {
            return this.e;
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        public T c() {
            Node<T> node;
            Node<T> node2 = this.c;
            do {
                node = node2;
                node2 = node.get();
            } while (node2 != null);
            return node.a;
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        public T[] a(T[] tArr) {
            int i = 0;
            Node<T> node = this.c;
            Node<T> node2 = node;
            int i2 = 0;
            while (true) {
                node2 = node2.get();
                if (node2 == null) {
                    break;
                }
                i2++;
            }
            if (tArr.length < i2) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i2));
            }
            while (i < i2) {
                Node<T> node3 = node.get();
                tArr[i] = node3.a;
                i++;
                node = node3;
            }
            if (tArr.length > i2) {
                tArr[i2] = null;
            }
            return tArr;
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x004d, code lost:
        
            if (r2 != r8) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0051, code lost:
        
            if (r14.e == false) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0053, code lost:
        
            r14.c = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0062, code lost:
        
            if (r13.f == false) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0068, code lost:
        
            if (r1.get() != null) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x006a, code lost:
        
            r14.c = null;
            r14.e = true;
            r0 = r13.e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0070, code lost:
        
            if (r0 != null) goto L39;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0072, code lost:
        
            r7.onComplete();
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x0076, code lost:
        
            r7.onError(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x007a, code lost:
        
            r14.c = r1;
            r14.f = r2;
            r4 = r14.addAndGet(-r4);
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x0083, code lost:
        
            if (r4 == 0) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:?, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:?, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:?, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:?, code lost:
        
            return;
         */
        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void a(io.reactivex.processors.ReplayProcessor.ReplaySubscription<T> r14) {
            /*
                r13 = this;
                r12 = 0
                r5 = 1
                int r0 = r14.getAndIncrement()
                if (r0 == 0) goto L9
            L8:
                return
            L9:
                org.reactivestreams.Subscriber<? super T> r7 = r14.a
                java.lang.Object r0 = r14.c
                io.reactivex.processors.ReplayProcessor$Node r0 = (io.reactivex.processors.ReplayProcessor.Node) r0
                if (r0 != 0) goto L13
                io.reactivex.processors.ReplayProcessor$Node<T> r0 = r13.c
            L13:
                long r2 = r14.f
                r4 = r5
            L16:
                java.util.concurrent.atomic.AtomicLong r1 = r14.d
                long r8 = r1.get()
                r1 = r0
            L1d:
                int r0 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
                if (r0 == 0) goto L4b
                boolean r0 = r14.e
                if (r0 == 0) goto L28
                r14.c = r12
                goto L8
            L28:
                boolean r10 = r13.f
                java.lang.Object r0 = r1.get()
                io.reactivex.processors.ReplayProcessor$Node r0 = (io.reactivex.processors.ReplayProcessor.Node) r0
                if (r0 != 0) goto L43
                r6 = r5
            L33:
                if (r10 == 0) goto L49
                if (r6 == 0) goto L49
                r14.c = r12
                r14.e = r5
                java.lang.Throwable r0 = r13.e
                if (r0 != 0) goto L45
                r7.onComplete()
                goto L8
            L43:
                r6 = 0
                goto L33
            L45:
                r7.onError(r0)
                goto L8
            L49:
                if (r6 == 0) goto L56
            L4b:
                int r0 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
                if (r0 != 0) goto L7a
                boolean r0 = r14.e
                if (r0 == 0) goto L60
                r14.c = r12
                goto L8
            L56:
                T r1 = r0.a
                r7.onNext(r1)
                r10 = 1
                long r2 = r2 + r10
                r1 = r0
                goto L1d
            L60:
                boolean r0 = r13.f
                if (r0 == 0) goto L7a
                java.lang.Object r0 = r1.get()
                if (r0 != 0) goto L7a
                r14.c = r12
                r14.e = r5
                java.lang.Throwable r0 = r13.e
                if (r0 != 0) goto L76
                r7.onComplete()
                goto L8
            L76:
                r7.onError(r0)
                goto L8
            L7a:
                r14.c = r1
                r14.f = r2
                int r0 = -r4
                int r4 = r14.addAndGet(r0)
                if (r4 == 0) goto L8
                r0 = r1
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.processors.ReplayProcessor.SizeBoundReplayBuffer.a(io.reactivex.processors.ReplayProcessor$ReplaySubscription):void");
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        public int b() {
            int i = 0;
            Node<T> node = this.c;
            while (i != Integer.MAX_VALUE && (node = node.get()) != null) {
                i++;
            }
            return i;
        }
    }

    static final class SizeAndTimeBoundReplayBuffer<T> implements ReplayBuffer<T> {
        final int a;
        final long b;
        final TimeUnit c;
        final Scheduler d;
        int e;
        volatile TimedNode<T> f;
        TimedNode<T> g;
        Throwable h;
        volatile boolean i;

        SizeAndTimeBoundReplayBuffer(int i, long j, TimeUnit timeUnit, Scheduler scheduler) {
            this.a = ObjectHelper.a(i, "maxSize");
            this.b = ObjectHelper.a(j, "maxAge");
            this.c = (TimeUnit) ObjectHelper.a(timeUnit, "unit is null");
            this.d = (Scheduler) ObjectHelper.a(scheduler, "scheduler is null");
            TimedNode<T> timedNode = new TimedNode<>(null, 0L);
            this.g = timedNode;
            this.f = timedNode;
        }

        void g() {
            TimedNode<T> timedNode;
            if (this.e > this.a) {
                this.e--;
                this.f = this.f.get();
            }
            long jA = this.d.a(this.c) - this.b;
            TimedNode<T> timedNode2 = this.f;
            do {
                timedNode = timedNode2;
                timedNode2 = timedNode.get();
                if (timedNode2 == null) {
                    this.f = timedNode;
                    return;
                }
            } while (timedNode2.b <= jA);
            this.f = timedNode;
        }

        void h() {
            TimedNode<T> timedNode;
            long jA = this.d.a(this.c) - this.b;
            TimedNode<T> timedNode2 = this.f;
            do {
                timedNode = timedNode2;
                timedNode2 = timedNode.get();
                if (timedNode2 == null) {
                    if (timedNode.a != null) {
                        this.f = new TimedNode<>(null, 0L);
                        return;
                    } else {
                        this.f = timedNode;
                        return;
                    }
                }
            } while (timedNode2.b <= jA);
            if (timedNode.a != null) {
                TimedNode<T> timedNode3 = new TimedNode<>(null, 0L);
                timedNode3.lazySet(timedNode.get());
                this.f = timedNode3;
                return;
            }
            this.f = timedNode;
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        public void f() {
            if (this.f.a != null) {
                TimedNode<T> timedNode = new TimedNode<>(null, 0L);
                timedNode.lazySet(this.f.get());
                this.f = timedNode;
            }
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        public void a(T t) {
            TimedNode<T> timedNode = new TimedNode<>(t, this.d.a(this.c));
            TimedNode<T> timedNode2 = this.g;
            this.g = timedNode;
            this.e++;
            timedNode2.set(timedNode);
            g();
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        public void a(Throwable th) {
            h();
            this.h = th;
            this.i = true;
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        public void a() {
            h();
            this.i = true;
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        @Nullable
        public T c() {
            TimedNode<T> timedNode;
            TimedNode<T> timedNode2 = this.f;
            do {
                timedNode = timedNode2;
                timedNode2 = timedNode.get();
            } while (timedNode2 != null);
            if (timedNode.b < this.d.a(this.c) - this.b) {
                return null;
            }
            return timedNode.a;
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        public T[] a(T[] tArr) {
            TimedNode<T> timedNodeI = i();
            int iA = a((TimedNode) timedNodeI);
            if (iA == 0) {
                if (tArr.length != 0) {
                    tArr[0] = null;
                }
            } else {
                if (tArr.length < iA) {
                    tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), iA));
                }
                TimedNode<T> timedNode = timedNodeI;
                for (int i = 0; i != iA; i++) {
                    timedNode = timedNode.get();
                    tArr[i] = timedNode.a;
                }
                if (tArr.length > iA) {
                    tArr[iA] = null;
                }
            }
            return tArr;
        }

        TimedNode<T> i() {
            TimedNode<T> timedNode = this.f;
            long jA = this.d.a(this.c) - this.b;
            for (TimedNode<T> timedNode2 = timedNode.get(); timedNode2 != null && timedNode2.b <= jA; timedNode2 = timedNode2.get()) {
                timedNode = timedNode2;
            }
            return timedNode;
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x004f, code lost:
        
            if (r2 != r8) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0053, code lost:
        
            if (r14.e == false) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0055, code lost:
        
            r14.c = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
        
            if (r13.i == false) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x006a, code lost:
        
            if (r1.get() != null) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x006c, code lost:
        
            r14.c = null;
            r14.e = true;
            r0 = r13.h;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0072, code lost:
        
            if (r0 != null) goto L39;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0074, code lost:
        
            r7.onComplete();
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x0078, code lost:
        
            r7.onError(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x007c, code lost:
        
            r14.c = r1;
            r14.f = r2;
            r4 = r14.addAndGet(-r4);
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x0085, code lost:
        
            if (r4 == 0) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:?, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:?, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:?, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:?, code lost:
        
            return;
         */
        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void a(io.reactivex.processors.ReplayProcessor.ReplaySubscription<T> r14) {
            /*
                r13 = this;
                r12 = 0
                r5 = 1
                int r0 = r14.getAndIncrement()
                if (r0 == 0) goto L9
            L8:
                return
            L9:
                org.reactivestreams.Subscriber<? super T> r7 = r14.a
                java.lang.Object r0 = r14.c
                io.reactivex.processors.ReplayProcessor$TimedNode r0 = (io.reactivex.processors.ReplayProcessor.TimedNode) r0
                if (r0 != 0) goto L15
                io.reactivex.processors.ReplayProcessor$TimedNode r0 = r13.i()
            L15:
                long r2 = r14.f
                r4 = r5
            L18:
                java.util.concurrent.atomic.AtomicLong r1 = r14.d
                long r8 = r1.get()
                r1 = r0
            L1f:
                int r0 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
                if (r0 == 0) goto L4d
                boolean r0 = r14.e
                if (r0 == 0) goto L2a
                r14.c = r12
                goto L8
            L2a:
                boolean r10 = r13.i
                java.lang.Object r0 = r1.get()
                io.reactivex.processors.ReplayProcessor$TimedNode r0 = (io.reactivex.processors.ReplayProcessor.TimedNode) r0
                if (r0 != 0) goto L45
                r6 = r5
            L35:
                if (r10 == 0) goto L4b
                if (r6 == 0) goto L4b
                r14.c = r12
                r14.e = r5
                java.lang.Throwable r0 = r13.h
                if (r0 != 0) goto L47
                r7.onComplete()
                goto L8
            L45:
                r6 = 0
                goto L35
            L47:
                r7.onError(r0)
                goto L8
            L4b:
                if (r6 == 0) goto L58
            L4d:
                int r0 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
                if (r0 != 0) goto L7c
                boolean r0 = r14.e
                if (r0 == 0) goto L62
                r14.c = r12
                goto L8
            L58:
                T r1 = r0.a
                r7.onNext(r1)
                r10 = 1
                long r2 = r2 + r10
                r1 = r0
                goto L1f
            L62:
                boolean r0 = r13.i
                if (r0 == 0) goto L7c
                java.lang.Object r0 = r1.get()
                if (r0 != 0) goto L7c
                r14.c = r12
                r14.e = r5
                java.lang.Throwable r0 = r13.h
                if (r0 != 0) goto L78
                r7.onComplete()
                goto L8
            L78:
                r7.onError(r0)
                goto L8
            L7c:
                r14.c = r1
                r14.f = r2
                int r0 = -r4
                int r4 = r14.addAndGet(r0)
                if (r4 == 0) goto L8
                r0 = r1
                goto L18
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.processors.ReplayProcessor.SizeAndTimeBoundReplayBuffer.a(io.reactivex.processors.ReplayProcessor$ReplaySubscription):void");
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        public int b() {
            return a((TimedNode) i());
        }

        int a(TimedNode<T> timedNode) {
            TimedNode<T> timedNode2;
            int i = 0;
            while (i != Integer.MAX_VALUE && (timedNode2 = timedNode.get()) != null) {
                i++;
                timedNode = timedNode2;
            }
            return i;
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        public Throwable e() {
            return this.h;
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        public boolean d() {
            return this.i;
        }
    }
}
