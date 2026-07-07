package io.reactivex.internal.operators.flowable;

import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.FlowableEmitter;
import io.reactivex.FlowableOnSubscribe;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Cancellable;
import io.reactivex.internal.disposables.CancellableDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableCreate<T> extends Flowable<T> {
    final FlowableOnSubscribe<T> b;
    final BackpressureStrategy c;

    public FlowableCreate(FlowableOnSubscribe<T> flowableOnSubscribe, BackpressureStrategy backpressureStrategy) {
        this.b = flowableOnSubscribe;
        this.c = backpressureStrategy;
    }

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
    @Override // io.reactivex.Flowable
    public void e(Subscriber<? super T> subscriber) {
        BaseEmitter latestAsyncEmitter;
        switch (this.c) {
            case MISSING:
                latestAsyncEmitter = new MissingEmitter(subscriber);
                break;
            case ERROR:
                latestAsyncEmitter = new ErrorAsyncEmitter(subscriber);
                break;
            case DROP:
                latestAsyncEmitter = new DropAsyncEmitter(subscriber);
                break;
            case LATEST:
                latestAsyncEmitter = new LatestAsyncEmitter(subscriber);
                break;
            default:
                latestAsyncEmitter = new BufferAsyncEmitter(subscriber, a());
                break;
        }
        subscriber.onSubscribe(latestAsyncEmitter);
        try {
            this.b.a(latestAsyncEmitter);
        } catch (Throwable th) {
            Exceptions.b(th);
            latestAsyncEmitter.a(th);
        }
    }

    static final class SerializedEmitter<T> extends AtomicInteger implements FlowableEmitter<T> {
        private static final long serialVersionUID = 4883307006032401862L;
        final BaseEmitter<T> a;
        final AtomicThrowable b = new AtomicThrowable();
        final SimplePlainQueue<T> c = new SpscLinkedArrayQueue(16);
        volatile boolean d;

        SerializedEmitter(BaseEmitter<T> baseEmitter) {
            this.a = baseEmitter;
        }

        @Override // io.reactivex.Emitter
        public void a(T t) {
            if (!this.a.c() && !this.d) {
                if (t == null) {
                    a((Throwable) new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                    return;
                }
                if (get() == 0 && compareAndSet(0, 1)) {
                    this.a.a(t);
                    if (decrementAndGet() == 0) {
                        return;
                    }
                } else {
                    SimplePlainQueue<T> simplePlainQueue = this.c;
                    synchronized (simplePlainQueue) {
                        simplePlainQueue.offer(t);
                    }
                    if (getAndIncrement() != 0) {
                        return;
                    }
                }
                f();
            }
        }

        @Override // io.reactivex.Emitter
        public void a(Throwable th) {
            if (!b(th)) {
                RxJavaPlugins.a(th);
            }
        }

        @Override // io.reactivex.FlowableEmitter
        public boolean b(Throwable th) {
            if (this.a.c() || this.d) {
                return false;
            }
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            if (!this.b.addThrowable(th)) {
                return false;
            }
            this.d = true;
            e();
            return true;
        }

        @Override // io.reactivex.Emitter
        public void a() {
            if (!this.a.c() && !this.d) {
                this.d = true;
                e();
            }
        }

        void e() {
            if (getAndIncrement() == 0) {
                f();
            }
        }

        void f() {
            BaseEmitter<T> baseEmitter = this.a;
            SimplePlainQueue<T> simplePlainQueue = this.c;
            AtomicThrowable atomicThrowable = this.b;
            int iAddAndGet = 1;
            while (!baseEmitter.c()) {
                if (atomicThrowable.get() != null) {
                    simplePlainQueue.clear();
                    baseEmitter.a(atomicThrowable.terminate());
                    return;
                }
                boolean z = this.d;
                T tPoll = simplePlainQueue.poll();
                boolean z2 = tPoll == null;
                if (z && z2) {
                    baseEmitter.a();
                    return;
                } else if (!z2) {
                    baseEmitter.a(tPoll);
                } else {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            simplePlainQueue.clear();
        }

        @Override // io.reactivex.FlowableEmitter
        public void a(Disposable disposable) {
            this.a.a(disposable);
        }

        @Override // io.reactivex.FlowableEmitter
        public void a(Cancellable cancellable) {
            this.a.a(cancellable);
        }

        @Override // io.reactivex.FlowableEmitter
        public long b() {
            return this.a.b();
        }

        @Override // io.reactivex.FlowableEmitter
        public boolean c() {
            return this.a.c();
        }

        @Override // io.reactivex.FlowableEmitter
        public FlowableEmitter<T> d() {
            return this;
        }

        @Override // java.util.concurrent.atomic.AtomicInteger
        public String toString() {
            return this.a.toString();
        }
    }

    static abstract class BaseEmitter<T> extends AtomicLong implements FlowableEmitter<T>, Subscription {
        private static final long serialVersionUID = 7326289992464377023L;
        final Subscriber<? super T> a;
        final SequentialDisposable b = new SequentialDisposable();

        BaseEmitter(Subscriber<? super T> subscriber) {
            this.a = subscriber;
        }

        @Override // io.reactivex.Emitter
        public void a() {
            e();
        }

        protected void e() {
            if (!c()) {
                try {
                    this.a.onComplete();
                } finally {
                    this.b.dispose();
                }
            }
        }

        @Override // io.reactivex.Emitter
        public final void a(Throwable th) {
            if (!b(th)) {
                RxJavaPlugins.a(th);
            }
        }

        @Override // io.reactivex.FlowableEmitter
        public boolean b(Throwable th) {
            return c(th);
        }

        protected boolean c(Throwable th) {
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            if (c()) {
                return false;
            }
            try {
                this.a.onError(th);
                this.b.dispose();
                return true;
            } catch (Throwable th2) {
                this.b.dispose();
                throw th2;
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.b.dispose();
            f();
        }

        void f() {
        }

        @Override // io.reactivex.FlowableEmitter
        public final boolean c() {
            return this.b.isDisposed();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                BackpressureHelper.a(this, j);
                g();
            }
        }

        void g() {
        }

        @Override // io.reactivex.FlowableEmitter
        public final void a(Disposable disposable) {
            this.b.update(disposable);
        }

        @Override // io.reactivex.FlowableEmitter
        public final void a(Cancellable cancellable) {
            a((Disposable) new CancellableDisposable(cancellable));
        }

        @Override // io.reactivex.FlowableEmitter
        public final long b() {
            return get();
        }

        @Override // io.reactivex.FlowableEmitter
        public final FlowableEmitter<T> d() {
            return new SerializedEmitter(this);
        }

        @Override // java.util.concurrent.atomic.AtomicLong
        public String toString() {
            return String.format("%s{%s}", getClass().getSimpleName(), super.toString());
        }
    }

    static final class MissingEmitter<T> extends BaseEmitter<T> {
        private static final long serialVersionUID = 3776720187248809713L;

        MissingEmitter(Subscriber<? super T> subscriber) {
            super(subscriber);
        }

        @Override // io.reactivex.Emitter
        public void a(T t) {
            long j;
            if (!c()) {
                if (t != null) {
                    this.a.onNext(t);
                    do {
                        j = get();
                        if (j == 0) {
                            return;
                        }
                    } while (!compareAndSet(j, j - 1));
                    return;
                }
                a((Throwable) new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            }
        }
    }

    static abstract class NoOverflowBaseAsyncEmitter<T> extends BaseEmitter<T> {
        private static final long serialVersionUID = 4127754106204442833L;

        abstract void h();

        NoOverflowBaseAsyncEmitter(Subscriber<? super T> subscriber) {
            super(subscriber);
        }

        @Override // io.reactivex.Emitter
        public final void a(T t) {
            if (!c()) {
                if (t == null) {
                    a((Throwable) new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                } else if (get() != 0) {
                    this.a.onNext(t);
                    BackpressureHelper.c(this, 1L);
                } else {
                    h();
                }
            }
        }
    }

    static final class DropAsyncEmitter<T> extends NoOverflowBaseAsyncEmitter<T> {
        private static final long serialVersionUID = 8360058422307496563L;

        DropAsyncEmitter(Subscriber<? super T> subscriber) {
            super(subscriber);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.NoOverflowBaseAsyncEmitter
        void h() {
        }
    }

    static final class ErrorAsyncEmitter<T> extends NoOverflowBaseAsyncEmitter<T> {
        private static final long serialVersionUID = 338953216916120960L;

        ErrorAsyncEmitter(Subscriber<? super T> subscriber) {
            super(subscriber);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.NoOverflowBaseAsyncEmitter
        void h() {
            a((Throwable) new MissingBackpressureException("create: could not emit value due to lack of requests"));
        }
    }

    static final class BufferAsyncEmitter<T> extends BaseEmitter<T> {
        private static final long serialVersionUID = 2427151001689639875L;
        final SpscLinkedArrayQueue<T> c;
        Throwable d;
        volatile boolean e;
        final AtomicInteger f;

        BufferAsyncEmitter(Subscriber<? super T> subscriber, int i) {
            super(subscriber);
            this.c = new SpscLinkedArrayQueue<>(i);
            this.f = new AtomicInteger();
        }

        @Override // io.reactivex.Emitter
        public void a(T t) {
            if (!this.e && !c()) {
                if (t == null) {
                    a((Throwable) new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                } else {
                    this.c.offer(t);
                    h();
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.BaseEmitter, io.reactivex.FlowableEmitter
        public boolean b(Throwable th) {
            if (this.e || c()) {
                return false;
            }
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            this.d = th;
            this.e = true;
            h();
            return true;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.BaseEmitter, io.reactivex.Emitter
        public void a() {
            this.e = true;
            h();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.BaseEmitter
        void g() {
            h();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.BaseEmitter
        void f() {
            if (this.f.getAndIncrement() == 0) {
                this.c.clear();
            }
        }

        void h() {
            if (this.f.getAndIncrement() == 0) {
                Subscriber<? super T> subscriber = this.a;
                SpscLinkedArrayQueue<T> spscLinkedArrayQueue = this.c;
                int iAddAndGet = 1;
                do {
                    long j = get();
                    long j2 = 0;
                    while (j2 != j) {
                        if (c()) {
                            spscLinkedArrayQueue.clear();
                            return;
                        }
                        boolean z = this.e;
                        T tPoll = spscLinkedArrayQueue.poll();
                        boolean z2 = tPoll == null;
                        if (z && z2) {
                            Throwable th = this.d;
                            if (th != null) {
                                c(th);
                                return;
                            } else {
                                e();
                                return;
                            }
                        }
                        if (z2) {
                            break;
                        }
                        subscriber.onNext(tPoll);
                        j2 = 1 + j2;
                    }
                    if (j2 == j) {
                        if (c()) {
                            spscLinkedArrayQueue.clear();
                            return;
                        }
                        boolean z3 = this.e;
                        boolean zIsEmpty = spscLinkedArrayQueue.isEmpty();
                        if (z3 && zIsEmpty) {
                            Throwable th2 = this.d;
                            if (th2 != null) {
                                c(th2);
                                return;
                            } else {
                                e();
                                return;
                            }
                        }
                    }
                    if (j2 != 0) {
                        BackpressureHelper.c(this, j2);
                    }
                    iAddAndGet = this.f.addAndGet(-iAddAndGet);
                } while (iAddAndGet != 0);
            }
        }
    }

    static final class LatestAsyncEmitter<T> extends BaseEmitter<T> {
        private static final long serialVersionUID = 4023437720691792495L;
        final AtomicReference<T> c;
        Throwable d;
        volatile boolean e;
        final AtomicInteger f;

        LatestAsyncEmitter(Subscriber<? super T> subscriber) {
            super(subscriber);
            this.c = new AtomicReference<>();
            this.f = new AtomicInteger();
        }

        @Override // io.reactivex.Emitter
        public void a(T t) {
            if (!this.e && !c()) {
                if (t == null) {
                    a((Throwable) new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                } else {
                    this.c.set(t);
                    h();
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.BaseEmitter, io.reactivex.FlowableEmitter
        public boolean b(Throwable th) {
            if (this.e || c()) {
                return false;
            }
            if (th == null) {
                a((Throwable) new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources."));
            }
            this.d = th;
            this.e = true;
            h();
            return true;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.BaseEmitter, io.reactivex.Emitter
        public void a() {
            this.e = true;
            h();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.BaseEmitter
        void g() {
            h();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.BaseEmitter
        void f() {
            if (this.f.getAndIncrement() == 0) {
                this.c.lazySet(null);
            }
        }

        void h() {
            if (this.f.getAndIncrement() == 0) {
                Subscriber<? super T> subscriber = this.a;
                AtomicReference<T> atomicReference = this.c;
                int iAddAndGet = 1;
                do {
                    long j = get();
                    long j2 = 0;
                    while (j2 != j) {
                        if (c()) {
                            atomicReference.lazySet(null);
                            return;
                        }
                        boolean z = this.e;
                        T andSet = atomicReference.getAndSet(null);
                        boolean z2 = andSet == null;
                        if (z && z2) {
                            Throwable th = this.d;
                            if (th != null) {
                                c(th);
                                return;
                            } else {
                                e();
                                return;
                            }
                        }
                        if (z2) {
                            break;
                        }
                        subscriber.onNext(andSet);
                        j2++;
                    }
                    if (j2 == j) {
                        if (c()) {
                            atomicReference.lazySet(null);
                            return;
                        }
                        boolean z3 = this.e;
                        boolean z4 = atomicReference.get() == null;
                        if (z3 && z4) {
                            Throwable th2 = this.d;
                            if (th2 != null) {
                                c(th2);
                                return;
                            } else {
                                e();
                                return;
                            }
                        }
                    }
                    if (j2 != 0) {
                        BackpressureHelper.c(this, j2);
                    }
                    iAddAndGet = this.f.addAndGet(-iAddAndGet);
                } while (iAddAndGet != 0);
            }
        }
    }
}
