package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.QueueDrainObserver;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.observers.SerializedObserver;
import io.reactivex.subjects.UnicastSubject;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableWindowTimed<T> extends AbstractObservableWithUpstream<T, Observable<T>> {
    final long b;
    final long c;
    final TimeUnit d;
    final Scheduler e;
    final long f;
    final int g;
    final boolean h;

    public ObservableWindowTimed(ObservableSource<T> observableSource, long j, long j2, TimeUnit timeUnit, Scheduler scheduler, long j3, int i, boolean z) {
        super(observableSource);
        this.b = j;
        this.c = j2;
        this.d = timeUnit;
        this.e = scheduler;
        this.f = j3;
        this.g = i;
        this.h = z;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(Observer<? super Observable<T>> observer) {
        SerializedObserver serializedObserver = new SerializedObserver(observer);
        if (this.b != this.c) {
            this.a.subscribe(new WindowSkipObserver(serializedObserver, this.b, this.c, this.d, this.e.b(), this.g));
        } else if (this.f == Long.MAX_VALUE) {
            this.a.subscribe(new WindowExactUnboundedObserver(serializedObserver, this.b, this.d, this.e, this.g));
        } else {
            this.a.subscribe(new WindowExactBoundedObserver(serializedObserver, this.b, this.d, this.e, this.g, this.f, this.h));
        }
    }

    static final class WindowExactUnboundedObserver<T> extends QueueDrainObserver<T, Object, Observable<T>> implements Observer<T>, Disposable, Runnable {
        static final Object R = new Object();
        final long K;
        final TimeUnit L;
        final Scheduler M;
        final int N;
        Disposable O;
        UnicastSubject<T> P;
        final AtomicReference<Disposable> Q;
        volatile boolean S;

        WindowExactUnboundedObserver(Observer<? super Observable<T>> observer, long j, TimeUnit timeUnit, Scheduler scheduler, int i) {
            super(observer, new MpscLinkedQueue());
            this.Q = new AtomicReference<>();
            this.K = j;
            this.L = timeUnit;
            this.M = scheduler;
            this.N = i;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.validate(this.O, disposable)) {
                this.O = disposable;
                this.P = UnicastSubject.a(this.N);
                Observer<? super V> observer = this.a;
                observer.onSubscribe(this);
                observer.onNext(this.P);
                if (!this.c) {
                    DisposableHelper.replace(this.Q, this.M.a(this, this.K, this.K, this.L));
                }
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.Observer
        public void onNext(T t) {
            if (!this.S) {
                if (d()) {
                    this.P.onNext(t);
                    if (a(-1) == 0) {
                        return;
                    }
                } else {
                    this.b.offer((U) NotificationLite.next(t));
                    if (!c()) {
                        return;
                    }
                }
                g();
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.e = th;
            this.d = true;
            if (c()) {
                g();
            }
            f();
            this.a.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.d = true;
            if (c()) {
                g();
            }
            f();
            this.a.onComplete();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.c = true;
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.c;
        }

        void f() {
            DisposableHelper.dispose(this.Q);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // java.lang.Runnable
        public void run() {
            if (this.c) {
                this.S = true;
                f();
            }
            this.b.offer((U) R);
            if (c()) {
                g();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0026, code lost:
        
            r2.onError(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x002a, code lost:
        
            r2.onComplete();
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:?, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
        
            r7.P = null;
            r0.clear();
            f();
            r0 = r7.e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0024, code lost:
        
            if (r0 == null) goto L12;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [io.reactivex.subjects.UnicastSubject<T>] */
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
        void g() {
            /*
                r7 = this;
                io.reactivex.internal.fuseable.SimplePlainQueue<U> r0 = r7.b
                io.reactivex.internal.queue.MpscLinkedQueue r0 = (io.reactivex.internal.queue.MpscLinkedQueue) r0
                io.reactivex.Observer<? super V> r3 = r7.a
                io.reactivex.subjects.UnicastSubject<T> r2 = r7.P
                r1 = 1
            L9:
                boolean r4 = r7.S
                boolean r5 = r7.d
                java.lang.Object r6 = r0.poll()
                if (r5 == 0) goto L2e
                if (r6 == 0) goto L19
                java.lang.Object r5 = io.reactivex.internal.operators.observable.ObservableWindowTimed.WindowExactUnboundedObserver.R
                if (r6 != r5) goto L2e
            L19:
                r1 = 0
                r7.P = r1
                r0.clear()
                r7.f()
                java.lang.Throwable r0 = r7.e
                if (r0 == 0) goto L2a
                r2.onError(r0)
            L29:
                return
            L2a:
                r2.onComplete()
                goto L29
            L2e:
                if (r6 != 0) goto L38
                int r1 = -r1
                int r1 = r7.a(r1)
                if (r1 != 0) goto L9
                goto L29
            L38:
                java.lang.Object r5 = io.reactivex.internal.operators.observable.ObservableWindowTimed.WindowExactUnboundedObserver.R
                if (r6 != r5) goto L53
                r2.onComplete()
                if (r4 != 0) goto L4d
                int r2 = r7.N
                io.reactivex.subjects.UnicastSubject r2 = io.reactivex.subjects.UnicastSubject.a(r2)
                r7.P = r2
                r3.onNext(r2)
                goto L9
            L4d:
                io.reactivex.disposables.Disposable r4 = r7.O
                r4.dispose()
                goto L9
            L53:
                java.lang.Object r4 = io.reactivex.internal.util.NotificationLite.getValue(r6)
                r2.onNext(r4)
                goto L9
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableWindowTimed.WindowExactUnboundedObserver.g():void");
        }
    }

    static final class WindowExactBoundedObserver<T> extends QueueDrainObserver<T, Object, Observable<T>> implements Disposable {
        final long K;
        final TimeUnit L;
        final Scheduler M;
        final int N;
        final boolean O;
        final long P;
        final Scheduler.Worker Q;
        long R;
        long S;
        Disposable T;
        UnicastSubject<T> U;
        volatile boolean V;
        final AtomicReference<Disposable> W;

        WindowExactBoundedObserver(Observer<? super Observable<T>> observer, long j, TimeUnit timeUnit, Scheduler scheduler, int i, long j2, boolean z) {
            super(observer, new MpscLinkedQueue());
            this.W = new AtomicReference<>();
            this.K = j;
            this.L = timeUnit;
            this.M = scheduler;
            this.N = i;
            this.P = j2;
            this.O = z;
            if (z) {
                this.Q = scheduler.b();
            } else {
                this.Q = null;
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            Disposable disposableA;
            if (DisposableHelper.validate(this.T, disposable)) {
                this.T = disposable;
                Observer<? super V> observer = this.a;
                observer.onSubscribe(this);
                if (!this.c) {
                    UnicastSubject<T> unicastSubjectA = UnicastSubject.a(this.N);
                    this.U = unicastSubjectA;
                    observer.onNext(unicastSubjectA);
                    ConsumerIndexHolder consumerIndexHolder = new ConsumerIndexHolder(this.S, this);
                    if (this.O) {
                        disposableA = this.Q.a(consumerIndexHolder, this.K, this.K, this.L);
                    } else {
                        disposableA = this.M.a(consumerIndexHolder, this.K, this.K, this.L);
                    }
                    DisposableHelper.replace(this.W, disposableA);
                }
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.Observer
        public void onNext(T t) {
            if (!this.V) {
                if (d()) {
                    UnicastSubject<T> unicastSubject = this.U;
                    unicastSubject.onNext(t);
                    long j = this.R + 1;
                    if (j >= this.P) {
                        this.S++;
                        this.R = 0L;
                        unicastSubject.onComplete();
                        UnicastSubject<T> unicastSubjectA = UnicastSubject.a(this.N);
                        this.U = unicastSubjectA;
                        this.a.onNext(unicastSubjectA);
                        if (this.O) {
                            this.W.get().dispose();
                            DisposableHelper.replace(this.W, this.Q.a(new ConsumerIndexHolder(this.S, this), this.K, this.K, this.L));
                        }
                    } else {
                        this.R = j;
                    }
                    if (a(-1) == 0) {
                        return;
                    }
                } else {
                    this.b.offer((U) NotificationLite.next(t));
                    if (!c()) {
                        return;
                    }
                }
                g();
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.e = th;
            this.d = true;
            if (c()) {
                g();
            }
            this.a.onError(th);
            f();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.d = true;
            if (c()) {
                g();
            }
            this.a.onComplete();
            f();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.c = true;
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.c;
        }

        void f() {
            DisposableHelper.dispose(this.W);
            Scheduler.Worker worker = this.Q;
            if (worker != null) {
                worker.dispose();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        void g() {
            Object obj;
            MpscLinkedQueue mpscLinkedQueue = (MpscLinkedQueue) this.b;
            Observer<? super V> observer = this.a;
            UnicastSubject<T> unicastSubject = this.U;
            int i = 1;
            while (!this.V) {
                boolean z = this.d;
                Object objPoll = mpscLinkedQueue.poll();
                boolean z2 = objPoll == null;
                boolean z3 = objPoll instanceof ConsumerIndexHolder;
                if (z && (z2 || z3)) {
                    this.U = null;
                    mpscLinkedQueue.clear();
                    f();
                    Throwable th = this.e;
                    if (th != null) {
                        unicastSubject.onError(th);
                        return;
                    } else {
                        unicastSubject.onComplete();
                        return;
                    }
                }
                if (!z2) {
                    if (z3) {
                        ConsumerIndexHolder consumerIndexHolder = (ConsumerIndexHolder) objPoll;
                        if (this.O || this.S == consumerIndexHolder.a) {
                            unicastSubject.onComplete();
                            this.R = 0L;
                            UnicastSubject<T> unicastSubjectA = UnicastSubject.a(this.N);
                            this.U = unicastSubjectA;
                            observer.onNext(unicastSubjectA);
                            unicastSubject = unicastSubjectA;
                        }
                    } else {
                        unicastSubject.onNext(NotificationLite.getValue(objPoll));
                        long j = this.R + 1;
                        if (j >= this.P) {
                            this.S++;
                            this.R = 0L;
                            unicastSubject.onComplete();
                            UnicastSubject<T> unicastSubjectA2 = UnicastSubject.a(this.N);
                            this.U = unicastSubjectA2;
                            this.a.onNext(unicastSubjectA2);
                            if (this.O) {
                                Disposable disposable = this.W.get();
                                disposable.dispose();
                                Disposable disposableA = this.Q.a(new ConsumerIndexHolder(this.S, this), this.K, this.K, this.L);
                                if (!this.W.compareAndSet(disposable, disposableA)) {
                                    disposableA.dispose();
                                }
                                obj = unicastSubjectA2;
                            } else {
                                obj = unicastSubjectA2;
                            }
                        } else {
                            this.R = j;
                            obj = unicastSubject;
                        }
                        unicastSubject = (UnicastSubject<T>) obj;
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
            this.T.dispose();
            mpscLinkedQueue.clear();
            f();
        }

        static final class ConsumerIndexHolder implements Runnable {
            final long a;
            final WindowExactBoundedObserver<?> b;

            ConsumerIndexHolder(long j, WindowExactBoundedObserver<?> windowExactBoundedObserver) {
                this.a = j;
                this.b = windowExactBoundedObserver;
            }

            @Override // java.lang.Runnable
            public void run() {
                WindowExactBoundedObserver<?> windowExactBoundedObserver = this.b;
                if (!((WindowExactBoundedObserver) windowExactBoundedObserver).c) {
                    ((WindowExactBoundedObserver) windowExactBoundedObserver).b.offer(this);
                } else {
                    windowExactBoundedObserver.V = true;
                    windowExactBoundedObserver.f();
                }
                if (windowExactBoundedObserver.c()) {
                    windowExactBoundedObserver.g();
                }
            }
        }
    }

    static final class WindowSkipObserver<T> extends QueueDrainObserver<T, Object, Observable<T>> implements Disposable, Runnable {
        final long K;
        final long L;
        final TimeUnit M;
        final Scheduler.Worker N;
        final int O;
        final List<UnicastSubject<T>> P;
        Disposable Q;
        volatile boolean R;

        WindowSkipObserver(Observer<? super Observable<T>> observer, long j, long j2, TimeUnit timeUnit, Scheduler.Worker worker, int i) {
            super(observer, new MpscLinkedQueue());
            this.K = j;
            this.L = j2;
            this.M = timeUnit;
            this.N = worker;
            this.O = i;
            this.P = new LinkedList();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.validate(this.Q, disposable)) {
                this.Q = disposable;
                this.a.onSubscribe(this);
                if (!this.c) {
                    UnicastSubject<T> unicastSubjectA = UnicastSubject.a(this.O);
                    this.P.add(unicastSubjectA);
                    this.a.onNext(unicastSubjectA);
                    this.N.a(new CompletionTask(unicastSubjectA), this.K, this.M);
                    this.N.a(this, this.L, this.L, this.M);
                }
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.Observer
        public void onNext(T t) {
            if (d()) {
                Iterator<UnicastSubject<T>> it = this.P.iterator();
                while (it.hasNext()) {
                    it.next().onNext(t);
                }
                if (a(-1) == 0) {
                    return;
                }
            } else {
                this.b.offer((U) t);
                if (!c()) {
                    return;
                }
            }
            g();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.e = th;
            this.d = true;
            if (c()) {
                g();
            }
            this.a.onError(th);
            f();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.d = true;
            if (c()) {
                g();
            }
            this.a.onComplete();
            f();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.c = true;
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.c;
        }

        void f() {
            this.N.dispose();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        void a(UnicastSubject<T> unicastSubject) {
            this.b.offer((U) new SubjectWork(unicastSubject, false));
            if (c()) {
                g();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        void g() {
            MpscLinkedQueue mpscLinkedQueue = (MpscLinkedQueue) this.b;
            Observer<? super V> observer = this.a;
            List<UnicastSubject<T>> list = this.P;
            int i = 1;
            while (!this.R) {
                boolean z = this.d;
                Object objPoll = mpscLinkedQueue.poll();
                boolean z2 = objPoll == null;
                boolean z3 = objPoll instanceof SubjectWork;
                if (z && (z2 || z3)) {
                    mpscLinkedQueue.clear();
                    Throwable th = this.e;
                    if (th != null) {
                        Iterator<UnicastSubject<T>> it = list.iterator();
                        while (it.hasNext()) {
                            it.next().onError(th);
                        }
                    } else {
                        Iterator<UnicastSubject<T>> it2 = list.iterator();
                        while (it2.hasNext()) {
                            it2.next().onComplete();
                        }
                    }
                    f();
                    list.clear();
                    return;
                }
                if (!z2) {
                    if (z3) {
                        SubjectWork subjectWork = (SubjectWork) objPoll;
                        if (subjectWork.b) {
                            if (!this.c) {
                                UnicastSubject<T> unicastSubjectA = UnicastSubject.a(this.O);
                                list.add(unicastSubjectA);
                                observer.onNext(unicastSubjectA);
                                this.N.a(new CompletionTask(unicastSubjectA), this.K, this.M);
                            }
                        } else {
                            list.remove(subjectWork.a);
                            subjectWork.a.onComplete();
                            if (list.isEmpty() && this.c) {
                                this.R = true;
                            }
                        }
                    } else {
                        Iterator<UnicastSubject<T>> it3 = list.iterator();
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
            this.Q.dispose();
            f();
            mpscLinkedQueue.clear();
            list.clear();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // java.lang.Runnable
        public void run() {
            Object subjectWork = new SubjectWork(UnicastSubject.a(this.O), true);
            if (!this.c) {
                this.b.offer((U) subjectWork);
            }
            if (c()) {
                g();
            }
        }

        static final class SubjectWork<T> {
            final UnicastSubject<T> a;
            final boolean b;

            SubjectWork(UnicastSubject<T> unicastSubject, boolean z) {
                this.a = unicastSubject;
                this.b = z;
            }
        }

        final class CompletionTask implements Runnable {
            private final UnicastSubject<T> b;

            CompletionTask(UnicastSubject<T> unicastSubject) {
                this.b = unicastSubject;
            }

            @Override // java.lang.Runnable
            public void run() {
                WindowSkipObserver.this.a(this.b);
            }
        }
    }
}
