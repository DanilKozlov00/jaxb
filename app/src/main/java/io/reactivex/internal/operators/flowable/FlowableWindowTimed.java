package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscribers.QueueDrainSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.processors.UnicastProcessor;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableWindowTimed<T> extends AbstractFlowableWithUpstream<T, Flowable<T>> {
    final long c;
    final long d;
    final TimeUnit e;
    final Scheduler f;
    final long g;
    final int h;
    final boolean i;

    public FlowableWindowTimed(Flowable<T> flowable, long j, long j2, TimeUnit timeUnit, Scheduler scheduler, long j3, int i, boolean z) {
        super(flowable);
        this.c = j;
        this.d = j2;
        this.e = timeUnit;
        this.f = scheduler;
        this.g = j3;
        this.h = i;
        this.i = z;
    }

    @Override // io.reactivex.Flowable
    protected void e(Subscriber<? super Flowable<T>> subscriber) {
        SerializedSubscriber serializedSubscriber = new SerializedSubscriber(subscriber);
        if (this.c != this.d) {
            this.b.a((FlowableSubscriber) new WindowSkipSubscriber(serializedSubscriber, this.c, this.d, this.e, this.f.b(), this.h));
        } else if (this.g == Long.MAX_VALUE) {
            this.b.a((FlowableSubscriber) new WindowExactUnboundedSubscriber(serializedSubscriber, this.c, this.e, this.f, this.h));
        } else {
            this.b.a((FlowableSubscriber) new WindowExactBoundedSubscriber(serializedSubscriber, this.c, this.e, this.f, this.h, this.g, this.i));
        }
    }

    static final class WindowExactUnboundedSubscriber<T> extends QueueDrainSubscriber<T, Object, Flowable<T>> implements FlowableSubscriber<T>, Runnable, Subscription {
        static final Object h = new Object();
        final long a;
        final TimeUnit b;
        final Scheduler c;
        final int d;
        Subscription e;
        UnicastProcessor<T> f;
        final SequentialDisposable g;
        volatile boolean i;

        WindowExactUnboundedSubscriber(Subscriber<? super Flowable<T>> subscriber, long j, TimeUnit timeUnit, Scheduler scheduler, int i) {
            super(subscriber, new MpscLinkedQueue());
            this.g = new SequentialDisposable();
            this.a = j;
            this.b = timeUnit;
            this.c = scheduler;
            this.d = i;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.e, subscription)) {
                this.e = subscription;
                this.f = UnicastProcessor.m(this.d);
                Subscriber<? super V> subscriber = this.n;
                subscriber.onSubscribe(this);
                long jH = h();
                if (jH != 0) {
                    subscriber.onNext(this.f);
                    if (jH != Long.MAX_VALUE) {
                        a(1L);
                    }
                    if (!this.p && this.g.replace(this.c.a(this, this.a, this.a, this.b))) {
                        subscription.request(Long.MAX_VALUE);
                        return;
                    }
                    return;
                }
                this.p = true;
                subscription.cancel();
                subscriber.onError(new MissingBackpressureException("Could not deliver first window due to lack of requests."));
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (!this.i) {
                if (f()) {
                    this.f.onNext(t);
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
            this.r = th;
            this.q = true;
            if (e()) {
                b();
            }
            this.n.onError(th);
            a();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.q = true;
            if (e()) {
                b();
            }
            this.n.onComplete();
            a();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            b(j);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.p = true;
        }

        public void a() {
            DisposableHelper.dispose(this.g);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // java.lang.Runnable
        public void run() {
            if (this.p) {
                this.i = true;
                a();
            }
            this.o.offer((U) h);
            if (e()) {
                b();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0024, code lost:
        
            r1.onError(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0028, code lost:
        
            r1.onComplete();
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:?, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
        
            r9.f = null;
            r2.clear();
            a();
            r0 = r9.r;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
        
            if (r0 == null) goto L12;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [io.reactivex.processors.UnicastProcessor<T>] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        void b() {
            /*
                r9 = this;
                r8 = 0
                io.reactivex.internal.fuseable.SimplePlainQueue<U> r2 = r9.o
                org.reactivestreams.Subscriber<? super V> r3 = r9.n
                io.reactivex.processors.UnicastProcessor<T> r1 = r9.f
                r0 = 1
            L8:
                boolean r4 = r9.i
                boolean r5 = r9.q
                java.lang.Object r6 = r2.poll()
                if (r5 == 0) goto L2c
                if (r6 == 0) goto L18
                java.lang.Object r5 = io.reactivex.internal.operators.flowable.FlowableWindowTimed.WindowExactUnboundedSubscriber.h
                if (r6 != r5) goto L2c
            L18:
                r9.f = r8
                r2.clear()
                r9.a()
                java.lang.Throwable r0 = r9.r
                if (r0 == 0) goto L28
                r1.onError(r0)
            L27:
                return
            L28:
                r1.onComplete()
                goto L27
            L2c:
                if (r6 != 0) goto L36
                int r0 = -r0
                int r0 = r9.a(r0)
                if (r0 != 0) goto L8
                goto L27
            L36:
                java.lang.Object r5 = io.reactivex.internal.operators.flowable.FlowableWindowTimed.WindowExactUnboundedSubscriber.h
                if (r6 != r5) goto L84
                r1.onComplete()
                if (r4 != 0) goto L7e
                int r1 = r9.d
                io.reactivex.processors.UnicastProcessor r1 = io.reactivex.processors.UnicastProcessor.m(r1)
                r9.f = r1
                long r4 = r9.h()
                r6 = 0
                int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r6 == 0) goto L63
                r3.onNext(r1)
                r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r4 == 0) goto L8
                r4 = 1
                r9.a(r4)
                goto L8
            L63:
                r9.f = r8
                io.reactivex.internal.fuseable.SimplePlainQueue<U> r0 = r9.o
                r0.clear()
                org.reactivestreams.Subscription r0 = r9.e
                r0.cancel()
                r9.a()
                io.reactivex.exceptions.MissingBackpressureException r0 = new io.reactivex.exceptions.MissingBackpressureException
                java.lang.String r1 = "Could not deliver first window due to lack of requests."
                r0.<init>(r1)
                r3.onError(r0)
                goto L27
            L7e:
                org.reactivestreams.Subscription r4 = r9.e
                r4.cancel()
                goto L8
            L84:
                java.lang.Object r4 = io.reactivex.internal.util.NotificationLite.getValue(r6)
                r1.onNext(r4)
                goto L8
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableWindowTimed.WindowExactUnboundedSubscriber.b():void");
        }
    }

    static final class WindowExactBoundedSubscriber<T> extends QueueDrainSubscriber<T, Object, Flowable<T>> implements Subscription {
        final long a;
        final TimeUnit b;
        final Scheduler c;
        final int d;
        final boolean e;
        final long f;
        final Scheduler.Worker g;
        long h;
        long i;
        Subscription j;
        UnicastProcessor<T> k;
        volatile boolean l;
        final SequentialDisposable m;

        WindowExactBoundedSubscriber(Subscriber<? super Flowable<T>> subscriber, long j, TimeUnit timeUnit, Scheduler scheduler, int i, long j2, boolean z) {
            super(subscriber, new MpscLinkedQueue());
            this.m = new SequentialDisposable();
            this.a = j;
            this.b = timeUnit;
            this.c = scheduler;
            this.d = i;
            this.f = j2;
            this.e = z;
            if (z) {
                this.g = scheduler.b();
            } else {
                this.g = null;
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            Disposable disposableA;
            if (SubscriptionHelper.validate(this.j, subscription)) {
                this.j = subscription;
                Subscriber<? super V> subscriber = this.n;
                subscriber.onSubscribe(this);
                if (!this.p) {
                    UnicastProcessor<T> unicastProcessorM = UnicastProcessor.m(this.d);
                    this.k = unicastProcessorM;
                    long jH = h();
                    if (jH != 0) {
                        subscriber.onNext(unicastProcessorM);
                        if (jH != Long.MAX_VALUE) {
                            a(1L);
                        }
                        ConsumerIndexHolder consumerIndexHolder = new ConsumerIndexHolder(this.i, this);
                        if (this.e) {
                            disposableA = this.g.a(consumerIndexHolder, this.a, this.a, this.b);
                        } else {
                            disposableA = this.c.a(consumerIndexHolder, this.a, this.a, this.b);
                        }
                        if (this.m.replace(disposableA)) {
                            subscription.request(Long.MAX_VALUE);
                            return;
                        }
                        return;
                    }
                    this.p = true;
                    subscription.cancel();
                    subscriber.onError(new MissingBackpressureException("Could not deliver initial window due to lack of requests."));
                }
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (!this.l) {
                if (f()) {
                    UnicastProcessor<T> unicastProcessor = this.k;
                    unicastProcessor.onNext(t);
                    long j = this.h + 1;
                    if (j >= this.f) {
                        this.i++;
                        this.h = 0L;
                        unicastProcessor.onComplete();
                        long jH = h();
                        if (jH != 0) {
                            UnicastProcessor<T> unicastProcessorM = UnicastProcessor.m(this.d);
                            this.k = unicastProcessorM;
                            this.n.onNext(unicastProcessorM);
                            if (jH != Long.MAX_VALUE) {
                                a(1L);
                            }
                            if (this.e) {
                                this.m.get().dispose();
                                this.m.replace(this.g.a(new ConsumerIndexHolder(this.i, this), this.a, this.a, this.b));
                            }
                        } else {
                            this.k = null;
                            this.j.cancel();
                            this.n.onError(new MissingBackpressureException("Could not deliver window due to lack of requests"));
                            a();
                            return;
                        }
                    } else {
                        this.h = j;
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
            this.r = th;
            this.q = true;
            if (e()) {
                b();
            }
            this.n.onError(th);
            a();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.q = true;
            if (e()) {
                b();
            }
            this.n.onComplete();
            a();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            b(j);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.p = true;
        }

        public void a() {
            DisposableHelper.dispose(this.m);
            Scheduler.Worker worker = this.g;
            if (worker != null) {
                worker.dispose();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        void b() {
            Object obj;
            SimpleQueue simpleQueue = this.o;
            Subscriber<? super V> subscriber = this.n;
            UnicastProcessor<T> unicastProcessor = this.k;
            int i = 1;
            while (!this.l) {
                boolean z = this.q;
                Object objPoll = simpleQueue.poll();
                boolean z2 = objPoll == null;
                boolean z3 = objPoll instanceof ConsumerIndexHolder;
                if (z && (z2 || z3)) {
                    this.k = null;
                    simpleQueue.clear();
                    Throwable th = this.r;
                    if (th != null) {
                        unicastProcessor.onError(th);
                    } else {
                        unicastProcessor.onComplete();
                    }
                    a();
                    return;
                }
                if (!z2) {
                    if (z3) {
                        ConsumerIndexHolder consumerIndexHolder = (ConsumerIndexHolder) objPoll;
                        if (this.e || this.i == consumerIndexHolder.a) {
                            unicastProcessor.onComplete();
                            this.h = 0L;
                            UnicastProcessor<T> unicastProcessorM = UnicastProcessor.m(this.d);
                            this.k = unicastProcessorM;
                            long jH = h();
                            if (jH != 0) {
                                subscriber.onNext(unicastProcessorM);
                                if (jH != Long.MAX_VALUE) {
                                    a(1L);
                                }
                                unicastProcessor = unicastProcessorM;
                            } else {
                                this.k = null;
                                this.o.clear();
                                this.j.cancel();
                                subscriber.onError(new MissingBackpressureException("Could not deliver first window due to lack of requests."));
                                a();
                                return;
                            }
                        }
                    } else {
                        unicastProcessor.onNext(NotificationLite.getValue(objPoll));
                        long j = this.h + 1;
                        if (j >= this.f) {
                            this.i++;
                            this.h = 0L;
                            unicastProcessor.onComplete();
                            long jH2 = h();
                            if (jH2 != 0) {
                                UnicastProcessor<T> unicastProcessorM2 = UnicastProcessor.m(this.d);
                                this.k = unicastProcessorM2;
                                this.n.onNext(unicastProcessorM2);
                                if (jH2 != Long.MAX_VALUE) {
                                    a(1L);
                                }
                                if (this.e) {
                                    this.m.get().dispose();
                                    this.m.replace(this.g.a(new ConsumerIndexHolder(this.i, this), this.a, this.a, this.b));
                                }
                                obj = unicastProcessorM2;
                            } else {
                                this.k = null;
                                this.j.cancel();
                                this.n.onError(new MissingBackpressureException("Could not deliver window due to lack of requests"));
                                a();
                                return;
                            }
                        } else {
                            this.h = j;
                            obj = unicastProcessor;
                        }
                        unicastProcessor = (UnicastProcessor<T>) obj;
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
            this.j.cancel();
            simpleQueue.clear();
            a();
        }

        static final class ConsumerIndexHolder implements Runnable {
            final long a;
            final WindowExactBoundedSubscriber<?> b;

            ConsumerIndexHolder(long j, WindowExactBoundedSubscriber<?> windowExactBoundedSubscriber) {
                this.a = j;
                this.b = windowExactBoundedSubscriber;
            }

            @Override // java.lang.Runnable
            public void run() {
                WindowExactBoundedSubscriber<?> windowExactBoundedSubscriber = this.b;
                if (!((WindowExactBoundedSubscriber) windowExactBoundedSubscriber).p) {
                    ((WindowExactBoundedSubscriber) windowExactBoundedSubscriber).o.offer(this);
                } else {
                    windowExactBoundedSubscriber.l = true;
                    windowExactBoundedSubscriber.a();
                }
                if (windowExactBoundedSubscriber.e()) {
                    windowExactBoundedSubscriber.b();
                }
            }
        }
    }

    static final class WindowSkipSubscriber<T> extends QueueDrainSubscriber<T, Object, Flowable<T>> implements Runnable, Subscription {
        final long a;
        final long b;
        final TimeUnit c;
        final Scheduler.Worker d;
        final int e;
        final List<UnicastProcessor<T>> f;
        Subscription g;
        volatile boolean h;

        WindowSkipSubscriber(Subscriber<? super Flowable<T>> subscriber, long j, long j2, TimeUnit timeUnit, Scheduler.Worker worker, int i) {
            super(subscriber, new MpscLinkedQueue());
            this.a = j;
            this.b = j2;
            this.c = timeUnit;
            this.d = worker;
            this.e = i;
            this.f = new LinkedList();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.g, subscription)) {
                this.g = subscription;
                this.n.onSubscribe(this);
                if (!this.p) {
                    long jH = h();
                    if (jH != 0) {
                        UnicastProcessor<T> unicastProcessorM = UnicastProcessor.m(this.e);
                        this.f.add(unicastProcessorM);
                        this.n.onNext(unicastProcessorM);
                        if (jH != Long.MAX_VALUE) {
                            a(1L);
                        }
                        this.d.a(new Completion(unicastProcessorM), this.a, this.c);
                        this.d.a(this, this.b, this.b, this.c);
                        subscription.request(Long.MAX_VALUE);
                        return;
                    }
                    subscription.cancel();
                    this.n.onError(new MissingBackpressureException("Could not emit the first window due to lack of requests"));
                }
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (f()) {
                Iterator<UnicastProcessor<T>> it = this.f.iterator();
                while (it.hasNext()) {
                    it.next().onNext(t);
                }
                if (a(-1) == 0) {
                    return;
                }
            } else {
                this.o.offer((U) t);
                if (!e()) {
                    return;
                }
            }
            b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.r = th;
            this.q = true;
            if (e()) {
                b();
            }
            this.n.onError(th);
            a();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.q = true;
            if (e()) {
                b();
            }
            this.n.onComplete();
            a();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            b(j);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.p = true;
        }

        public void a() {
            this.d.dispose();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        void a(UnicastProcessor<T> unicastProcessor) {
            this.o.offer((U) new SubjectWork(unicastProcessor, false));
            if (e()) {
                b();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        void b() {
            SimpleQueue simpleQueue = this.o;
            Subscriber<? super V> subscriber = this.n;
            List<UnicastProcessor<T>> list = this.f;
            int i = 1;
            while (!this.h) {
                boolean z = this.q;
                Object objPoll = simpleQueue.poll();
                boolean z2 = objPoll == null;
                boolean z3 = objPoll instanceof SubjectWork;
                if (z && (z2 || z3)) {
                    simpleQueue.clear();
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
                    a();
                    return;
                }
                if (!z2) {
                    if (z3) {
                        SubjectWork subjectWork = (SubjectWork) objPoll;
                        if (subjectWork.b) {
                            if (!this.p) {
                                long jH = h();
                                if (jH != 0) {
                                    UnicastProcessor<T> unicastProcessorM = UnicastProcessor.m(this.e);
                                    list.add(unicastProcessorM);
                                    subscriber.onNext(unicastProcessorM);
                                    if (jH != Long.MAX_VALUE) {
                                        a(1L);
                                    }
                                    this.d.a(new Completion(unicastProcessorM), this.a, this.c);
                                } else {
                                    subscriber.onError(new MissingBackpressureException("Can't emit window due to lack of requests"));
                                }
                            }
                        } else {
                            list.remove(subjectWork.a);
                            subjectWork.a.onComplete();
                            if (list.isEmpty() && this.p) {
                                this.h = true;
                            }
                        }
                    } else {
                        Iterator<UnicastProcessor<T>> it3 = list.iterator();
                        while (it3.hasNext()) {
                            it3.next().onNext(objPoll);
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
            this.g.cancel();
            a();
            simpleQueue.clear();
            list.clear();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // java.lang.Runnable
        public void run() {
            Object subjectWork = new SubjectWork(UnicastProcessor.m(this.e), true);
            if (!this.p) {
                this.o.offer((U) subjectWork);
            }
            if (e()) {
                b();
            }
        }

        static final class SubjectWork<T> {
            final UnicastProcessor<T> a;
            final boolean b;

            SubjectWork(UnicastProcessor<T> unicastProcessor, boolean z) {
                this.a = unicastProcessor;
                this.b = z;
            }
        }

        final class Completion implements Runnable {
            private final UnicastProcessor<T> b;

            Completion(UnicastProcessor<T> unicastProcessor) {
                this.b = unicastProcessor;
            }

            @Override // java.lang.Runnable
            public void run() {
                WindowSkipSubscriber.this.a(this.b);
            }
        }
    }
}
