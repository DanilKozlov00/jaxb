package io.reactivex.subjects;

import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class ReplaySubject<T> extends Subject<T> {
    static final ReplayDisposable[] c = new ReplayDisposable[0];
    static final ReplayDisposable[] d = new ReplayDisposable[0];
    private static final Object[] f = new Object[0];
    final ReplayBuffer<T> a;
    final AtomicReference<ReplayDisposable<T>[]> b = new AtomicReference<>(c);
    boolean e;

    interface ReplayBuffer<T> {
        int a();

        void a(ReplayDisposable<T> replayDisposable);

        void a(T t);

        T[] a(T[] tArr);

        @Nullable
        T b();

        void b(Object obj);

        void c();

        boolean compareAndSet(Object obj, Object obj2);

        Object get();
    }

    @CheckReturnValue
    @NonNull
    public static <T> ReplaySubject<T> a() {
        return new ReplaySubject<>(new UnboundedReplayBuffer(16));
    }

    @CheckReturnValue
    @NonNull
    public static <T> ReplaySubject<T> a(int i) {
        return new ReplaySubject<>(new UnboundedReplayBuffer(i));
    }

    @CheckReturnValue
    @NonNull
    public static <T> ReplaySubject<T> b(int i) {
        return new ReplaySubject<>(new SizeBoundReplayBuffer(i));
    }

    static <T> ReplaySubject<T> f() {
        return new ReplaySubject<>(new SizeBoundReplayBuffer(Integer.MAX_VALUE));
    }

    @CheckReturnValue
    @NonNull
    public static <T> ReplaySubject<T> a(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return new ReplaySubject<>(new SizeAndTimeBoundReplayBuffer(Integer.MAX_VALUE, j, timeUnit, scheduler));
    }

    @CheckReturnValue
    @NonNull
    public static <T> ReplaySubject<T> a(long j, TimeUnit timeUnit, Scheduler scheduler, int i) {
        return new ReplaySubject<>(new SizeAndTimeBoundReplayBuffer(i, j, timeUnit, scheduler));
    }

    ReplaySubject(ReplayBuffer<T> replayBuffer) {
        this.a = replayBuffer;
    }

    @Override // io.reactivex.Observable
    protected void subscribeActual(Observer<? super T> observer) {
        ReplayDisposable<T> replayDisposable = new ReplayDisposable<>(observer, this);
        observer.onSubscribe(replayDisposable);
        if (!replayDisposable.d) {
            if (a((ReplayDisposable) replayDisposable) && replayDisposable.d) {
                b(replayDisposable);
            } else {
                this.a.a((ReplayDisposable) replayDisposable);
            }
        }
    }

    @Override // io.reactivex.Observer
    public void onSubscribe(Disposable disposable) {
        if (this.e) {
            disposable.dispose();
        }
    }

    @Override // io.reactivex.Observer
    public void onNext(T t) {
        ObjectHelper.a((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.e) {
            ReplayBuffer<T> replayBuffer = this.a;
            replayBuffer.a(t);
            for (ReplayDisposable<T> replayDisposable : this.b.get()) {
                replayBuffer.a((ReplayDisposable) replayDisposable);
            }
        }
    }

    @Override // io.reactivex.Observer
    public void onError(Throwable th) {
        ObjectHelper.a(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.e) {
            RxJavaPlugins.a(th);
            return;
        }
        this.e = true;
        Object objError = NotificationLite.error(th);
        ReplayBuffer<T> replayBuffer = this.a;
        replayBuffer.b(objError);
        ReplayDisposable<T>[] replayDisposableArrA = a(objError);
        for (ReplayDisposable<T> replayDisposable : replayDisposableArrA) {
            replayBuffer.a((ReplayDisposable) replayDisposable);
        }
    }

    @Override // io.reactivex.Observer
    public void onComplete() {
        if (!this.e) {
            this.e = true;
            Object objComplete = NotificationLite.complete();
            ReplayBuffer<T> replayBuffer = this.a;
            replayBuffer.b(objComplete);
            ReplayDisposable<T>[] replayDisposableArrA = a(objComplete);
            for (ReplayDisposable<T> replayDisposable : replayDisposableArrA) {
                replayBuffer.a((ReplayDisposable) replayDisposable);
            }
        }
    }

    @Override // io.reactivex.subjects.Subject
    public boolean b() {
        return this.b.get().length != 0;
    }

    int g() {
        return this.b.get().length;
    }

    @Override // io.reactivex.subjects.Subject
    @Nullable
    public Throwable e() {
        Object obj = this.a.get();
        if (NotificationLite.isError(obj)) {
            return NotificationLite.getError(obj);
        }
        return null;
    }

    @Nullable
    public T h() {
        return this.a.b();
    }

    public void i() {
        this.a.c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Object[] j() {
        Object[] objArrA = a(f);
        if (objArrA == f) {
            return new Object[0];
        }
        return objArrA;
    }

    public T[] a(T[] tArr) {
        return this.a.a((Object[]) tArr);
    }

    @Override // io.reactivex.subjects.Subject
    public boolean d() {
        return NotificationLite.isComplete(this.a.get());
    }

    @Override // io.reactivex.subjects.Subject
    public boolean c() {
        return NotificationLite.isError(this.a.get());
    }

    public boolean k() {
        return this.a.a() != 0;
    }

    int l() {
        return this.a.a();
    }

    boolean a(ReplayDisposable<T> replayDisposable) {
        ReplayDisposable<T>[] replayDisposableArr;
        ReplayDisposable<T>[] replayDisposableArr2;
        do {
            replayDisposableArr = this.b.get();
            if (replayDisposableArr == d) {
                return false;
            }
            int length = replayDisposableArr.length;
            replayDisposableArr2 = new ReplayDisposable[length + 1];
            System.arraycopy(replayDisposableArr, 0, replayDisposableArr2, 0, length);
            replayDisposableArr2[length] = replayDisposable;
        } while (!this.b.compareAndSet(replayDisposableArr, replayDisposableArr2));
        return true;
    }

    void b(ReplayDisposable<T> replayDisposable) {
        ReplayDisposable<T>[] replayDisposableArr;
        ReplayDisposable<T>[] replayDisposableArr2;
        do {
            replayDisposableArr = this.b.get();
            if (replayDisposableArr != d && replayDisposableArr != c) {
                int length = replayDisposableArr.length;
                int i = -1;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    if (replayDisposableArr[i2] == replayDisposable) {
                        i = i2;
                        break;
                    }
                    i2++;
                }
                if (i >= 0) {
                    if (length == 1) {
                        replayDisposableArr2 = c;
                    } else {
                        replayDisposableArr2 = new ReplayDisposable[length - 1];
                        System.arraycopy(replayDisposableArr, 0, replayDisposableArr2, 0, i);
                        System.arraycopy(replayDisposableArr, i + 1, replayDisposableArr2, i, (length - i) - 1);
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!this.b.compareAndSet(replayDisposableArr, replayDisposableArr2));
    }

    ReplayDisposable<T>[] a(Object obj) {
        return this.a.compareAndSet(null, obj) ? this.b.getAndSet(d) : d;
    }

    static final class ReplayDisposable<T> extends AtomicInteger implements Disposable {
        private static final long serialVersionUID = 466549804534799122L;
        final Observer<? super T> a;
        final ReplaySubject<T> b;
        Object c;
        volatile boolean d;

        ReplayDisposable(Observer<? super T> observer, ReplaySubject<T> replaySubject) {
            this.a = observer;
            this.b = replaySubject;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (!this.d) {
                this.d = true;
                this.b.b(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.d;
        }
    }

    static final class UnboundedReplayBuffer<T> extends AtomicReference<Object> implements ReplayBuffer<T> {
        private static final long serialVersionUID = -733876083048047795L;
        final List<Object> a;
        volatile boolean b;
        volatile int c;

        UnboundedReplayBuffer(int i) {
            this.a = new ArrayList(ObjectHelper.a(i, "capacityHint"));
        }

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public void a(T t) {
            this.a.add(t);
            this.c++;
        }

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public void b(Object obj) {
            this.a.add(obj);
            c();
            this.c++;
            this.b = true;
        }

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public void c() {
        }

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        @Nullable
        public T b() {
            int i = this.c;
            if (i == 0) {
                return null;
            }
            List<Object> list = this.a;
            T t = (T) list.get(i - 1);
            if (NotificationLite.isComplete(t) || NotificationLite.isError(t)) {
                if (i == 1) {
                    return null;
                }
                return (T) list.get(i - 2);
            }
            return t;
        }

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public T[] a(T[] tArr) {
            int i = this.c;
            if (i == 0) {
                if (tArr.length != 0) {
                    tArr[0] = null;
                    return tArr;
                }
                return tArr;
            }
            List<Object> list = this.a;
            Object obj = list.get(i - 1);
            if ((NotificationLite.isComplete(obj) || NotificationLite.isError(obj)) && i - 1 == 0) {
                if (tArr.length != 0) {
                    tArr[0] = null;
                    return tArr;
                }
                return tArr;
            }
            int i2 = i;
            Object[] objArr = tArr.length < i2 ? (Object[]) Array.newInstance(tArr.getClass().getComponentType(), i2) : tArr;
            for (int i3 = 0; i3 < i2; i3++) {
                objArr[i3] = list.get(i3);
            }
            if (objArr.length > i2) {
                objArr[i2] = null;
            }
            return (T[]) objArr;
        }

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public void a(ReplayDisposable<T> replayDisposable) {
            int iIntValue;
            int i;
            if (replayDisposable.getAndIncrement() == 0) {
                List<Object> list = this.a;
                Observer<? super T> observer = replayDisposable.a;
                Integer num = (Integer) replayDisposable.c;
                if (num != null) {
                    iIntValue = num.intValue();
                    i = 1;
                } else {
                    replayDisposable.c = 0;
                    iIntValue = 0;
                    i = 1;
                }
                while (!replayDisposable.d) {
                    int i2 = this.c;
                    while (i2 != iIntValue) {
                        if (replayDisposable.d) {
                            replayDisposable.c = null;
                            return;
                        }
                        Object obj = list.get(iIntValue);
                        if (this.b && iIntValue + 1 == i2 && iIntValue + 1 == (i2 = this.c)) {
                            if (NotificationLite.isComplete(obj)) {
                                observer.onComplete();
                            } else {
                                observer.onError(NotificationLite.getError(obj));
                            }
                            replayDisposable.c = null;
                            replayDisposable.d = true;
                            return;
                        }
                        observer.onNext(obj);
                        iIntValue++;
                    }
                    if (iIntValue == this.c) {
                        replayDisposable.c = Integer.valueOf(iIntValue);
                        int iAddAndGet = replayDisposable.addAndGet(-i);
                        if (iAddAndGet == 0) {
                            return;
                        } else {
                            i = iAddAndGet;
                        }
                    }
                }
                replayDisposable.c = null;
            }
        }

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public int a() {
            int i = this.c;
            if (i == 0) {
                return 0;
            }
            Object obj = this.a.get(i - 1);
            if (NotificationLite.isComplete(obj) || NotificationLite.isError(obj)) {
                return i - 1;
            }
            return i;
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

    static final class SizeBoundReplayBuffer<T> extends AtomicReference<Object> implements ReplayBuffer<T> {
        private static final long serialVersionUID = 1107649250281456395L;
        final int a;
        int b;
        volatile Node<Object> c;
        Node<Object> d;
        volatile boolean e;

        SizeBoundReplayBuffer(int i) {
            this.a = ObjectHelper.a(i, "maxSize");
            Node<Object> node = new Node<>(null);
            this.d = node;
            this.c = node;
        }

        void d() {
            if (this.b > this.a) {
                this.b--;
                this.c = this.c.get();
            }
        }

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public void a(T t) {
            Node<Object> node = new Node<>(t);
            Node<Object> node2 = this.d;
            this.d = node;
            this.b++;
            node2.set(node);
            d();
        }

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public void b(Object obj) {
            Node<Object> node = new Node<>(obj);
            Node<Object> node2 = this.d;
            this.d = node;
            this.b++;
            node2.lazySet(node);
            c();
            this.e = true;
        }

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public void c() {
            Node<Object> node = this.c;
            if (node.a != null) {
                Node<Object> node2 = new Node<>(null);
                node2.lazySet(node.get());
                this.c = node2;
            }
        }

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        @Nullable
        public T b() {
            Node<Object> node = this.c;
            Node<Object> node2 = null;
            while (true) {
                Node<T> node3 = node.get();
                if (node3 == null) {
                    break;
                }
                node2 = node;
                node = node3;
            }
            T t = (T) node.a;
            if (t == null) {
                return null;
            }
            return (NotificationLite.isComplete(t) || NotificationLite.isError(t)) ? (T) node2.a : t;
        }

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public T[] a(T[] tArr) {
            Node<Object> node = this.c;
            int iA = a();
            if (iA == 0) {
                if (tArr.length != 0) {
                    tArr[0] = null;
                }
            } else {
                if (tArr.length < iA) {
                    tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), iA));
                }
                Node<T> node2 = node;
                for (int i = 0; i != iA; i++) {
                    node2 = node2.get();
                    tArr[i] = node2.a;
                }
                if (tArr.length > iA) {
                    tArr[iA] = null;
                }
            }
            return tArr;
        }

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public void a(ReplayDisposable<T> replayDisposable) {
            Node<Object> node;
            int i;
            if (replayDisposable.getAndIncrement() == 0) {
                Observer<? super T> observer = replayDisposable.a;
                Node<Object> node2 = (Node) replayDisposable.c;
                if (node2 == null) {
                    node = this.c;
                    i = 1;
                } else {
                    node = node2;
                    i = 1;
                }
                while (!replayDisposable.d) {
                    Node<T> node3 = node.get();
                    if (node3 != null) {
                        T t = node3.a;
                        if (this.e && node3.get() == null) {
                            if (NotificationLite.isComplete(t)) {
                                observer.onComplete();
                            } else {
                                observer.onError(NotificationLite.getError(t));
                            }
                            replayDisposable.c = null;
                            replayDisposable.d = true;
                            return;
                        }
                        observer.onNext(t);
                        node = node3;
                    } else if (node.get() == null) {
                        replayDisposable.c = node;
                        int iAddAndGet = replayDisposable.addAndGet(-i);
                        if (iAddAndGet == 0) {
                            return;
                        } else {
                            i = iAddAndGet;
                        }
                    } else {
                        continue;
                    }
                }
                replayDisposable.c = null;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:?, code lost:
        
            return r1;
         */
        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int a() {
            /*
                r3 = this;
                r1 = 0
                io.reactivex.subjects.ReplaySubject$Node<java.lang.Object> r0 = r3.c
                r2 = r0
            L4:
                r0 = 2147483647(0x7fffffff, float:NaN)
                if (r1 == r0) goto L26
                java.lang.Object r0 = r2.get()
                io.reactivex.subjects.ReplaySubject$Node r0 = (io.reactivex.subjects.ReplaySubject.Node) r0
                if (r0 != 0) goto L22
                T r0 = r2.a
                boolean r2 = io.reactivex.internal.util.NotificationLite.isComplete(r0)
                if (r2 != 0) goto L1f
                boolean r0 = io.reactivex.internal.util.NotificationLite.isError(r0)
                if (r0 == 0) goto L26
            L1f:
                int r0 = r1 + (-1)
            L21:
                return r0
            L22:
                int r1 = r1 + 1
                r2 = r0
                goto L4
            L26:
                r0 = r1
                goto L21
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.SizeBoundReplayBuffer.a():int");
        }
    }

    static final class SizeAndTimeBoundReplayBuffer<T> extends AtomicReference<Object> implements ReplayBuffer<T> {
        private static final long serialVersionUID = -8056260896137901749L;
        final int a;
        final long b;
        final TimeUnit c;
        final Scheduler d;
        int e;
        volatile TimedNode<Object> f;
        TimedNode<Object> g;
        volatile boolean h;

        SizeAndTimeBoundReplayBuffer(int i, long j, TimeUnit timeUnit, Scheduler scheduler) {
            this.a = ObjectHelper.a(i, "maxSize");
            this.b = ObjectHelper.a(j, "maxAge");
            this.c = (TimeUnit) ObjectHelper.a(timeUnit, "unit is null");
            this.d = (Scheduler) ObjectHelper.a(scheduler, "scheduler is null");
            TimedNode<Object> timedNode = new TimedNode<>(null, 0L);
            this.g = timedNode;
            this.f = timedNode;
        }

        void d() {
            TimedNode<Object> timedNode;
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

        void e() {
            TimedNode<Object> timedNode;
            long jA = this.d.a(this.c) - this.b;
            TimedNode<T> timedNode2 = this.f;
            do {
                timedNode = timedNode2;
                timedNode2 = timedNode.get();
                if (timedNode2.get() == null) {
                    if (timedNode.a != null) {
                        TimedNode<Object> timedNode3 = new TimedNode<>(null, 0L);
                        timedNode3.lazySet(timedNode.get());
                        this.f = timedNode3;
                        return;
                    }
                    this.f = timedNode;
                    return;
                }
            } while (timedNode2.b <= jA);
            if (timedNode.a != null) {
                TimedNode<Object> timedNode4 = new TimedNode<>(null, 0L);
                timedNode4.lazySet(timedNode.get());
                this.f = timedNode4;
                return;
            }
            this.f = timedNode;
        }

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public void a(T t) {
            TimedNode<Object> timedNode = new TimedNode<>(t, this.d.a(this.c));
            TimedNode<Object> timedNode2 = this.g;
            this.g = timedNode;
            this.e++;
            timedNode2.set(timedNode);
            d();
        }

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public void b(Object obj) {
            TimedNode<Object> timedNode = new TimedNode<>(obj, Long.MAX_VALUE);
            TimedNode<Object> timedNode2 = this.g;
            this.g = timedNode;
            this.e++;
            timedNode2.lazySet(timedNode);
            e();
            this.h = true;
        }

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public void c() {
            TimedNode<Object> timedNode = this.f;
            if (timedNode.a != null) {
                TimedNode<Object> timedNode2 = new TimedNode<>(null, 0L);
                timedNode2.lazySet(timedNode.get());
                this.f = timedNode2;
            }
        }

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        @Nullable
        public T b() {
            T t;
            TimedNode<Object> timedNode = this.f;
            TimedNode<Object> timedNode2 = null;
            while (true) {
                TimedNode<T> timedNode3 = timedNode.get();
                if (timedNode3 == null) {
                    break;
                }
                timedNode2 = timedNode;
                timedNode = timedNode3;
            }
            if (timedNode.b >= this.d.a(this.c) - this.b && (t = (T) timedNode.a) != null) {
                return (NotificationLite.isComplete(t) || NotificationLite.isError(t)) ? (T) timedNode2.a : t;
            }
            return null;
        }

        TimedNode<Object> f() {
            TimedNode<Object> timedNode = this.f;
            long jA = this.d.a(this.c) - this.b;
            for (TimedNode<T> timedNode2 = timedNode.get(); timedNode2 != null && timedNode2.b <= jA; timedNode2 = timedNode2.get()) {
                timedNode = timedNode2;
            }
            return timedNode;
        }

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public T[] a(T[] tArr) {
            TimedNode<Object> timedNodeF = f();
            int iA = a(timedNodeF);
            if (iA == 0) {
                if (tArr.length != 0) {
                    tArr[0] = null;
                }
            } else {
                if (tArr.length < iA) {
                    tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), iA));
                }
                TimedNode<T> timedNode = timedNodeF;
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

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0034, code lost:
        
            if (r1.get() == null) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0036, code lost:
        
            r0 = r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x005a, code lost:
        
            r8.c = r1;
            r2 = r8.addAndGet(-r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0061, code lost:
        
            if (r2 == 0) goto L39;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0063, code lost:
        
            r0 = r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:?, code lost:
        
            return;
         */
        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void a(io.reactivex.subjects.ReplaySubject.ReplayDisposable<T> r8) {
            /*
                r7 = this;
                r3 = 1
                r6 = 0
                int r0 = r8.getAndIncrement()
                if (r0 == 0) goto L9
            L8:
                return
            L9:
                io.reactivex.Observer<? super T> r4 = r8.a
                java.lang.Object r0 = r8.c
                io.reactivex.subjects.ReplaySubject$TimedNode r0 = (io.reactivex.subjects.ReplaySubject.TimedNode) r0
                if (r0 != 0) goto L67
                io.reactivex.subjects.ReplaySubject$TimedNode r0 = r7.f()
                r2 = r3
            L16:
                boolean r1 = r8.d
                if (r1 == 0) goto L65
                r8.c = r6
                goto L8
            L1d:
                r4.onNext(r1)
                r1 = r0
            L21:
                boolean r0 = r8.d
                if (r0 == 0) goto L28
                r8.c = r6
                goto L8
            L28:
                java.lang.Object r0 = r1.get()
                io.reactivex.subjects.ReplaySubject$TimedNode r0 = (io.reactivex.subjects.ReplaySubject.TimedNode) r0
                if (r0 != 0) goto L38
                java.lang.Object r0 = r1.get()
                if (r0 == 0) goto L5a
                r0 = r1
                goto L16
            L38:
                T r1 = r0.a
                boolean r5 = r7.h
                if (r5 == 0) goto L1d
                java.lang.Object r5 = r0.get()
                if (r5 != 0) goto L1d
                boolean r0 = io.reactivex.internal.util.NotificationLite.isComplete(r1)
                if (r0 == 0) goto L52
                r4.onComplete()
            L4d:
                r8.c = r6
                r8.d = r3
                goto L8
            L52:
                java.lang.Throwable r0 = io.reactivex.internal.util.NotificationLite.getError(r1)
                r4.onError(r0)
                goto L4d
            L5a:
                r8.c = r1
                int r0 = -r2
                int r2 = r8.addAndGet(r0)
                if (r2 == 0) goto L8
                r0 = r1
                goto L16
            L65:
                r1 = r0
                goto L21
            L67:
                r2 = r3
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.SizeAndTimeBoundReplayBuffer.a(io.reactivex.subjects.ReplaySubject$ReplayDisposable):void");
        }

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public int a() {
            return a(f());
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:?, code lost:
        
            return r1;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        int a(io.reactivex.subjects.ReplaySubject.TimedNode<java.lang.Object> r4) {
            /*
                r3 = this;
                r1 = 0
            L1:
                r0 = 2147483647(0x7fffffff, float:NaN)
                if (r1 == r0) goto L23
                java.lang.Object r0 = r4.get()
                io.reactivex.subjects.ReplaySubject$TimedNode r0 = (io.reactivex.subjects.ReplaySubject.TimedNode) r0
                if (r0 != 0) goto L1f
                T r0 = r4.a
                boolean r2 = io.reactivex.internal.util.NotificationLite.isComplete(r0)
                if (r2 != 0) goto L1c
                boolean r0 = io.reactivex.internal.util.NotificationLite.isError(r0)
                if (r0 == 0) goto L23
            L1c:
                int r0 = r1 + (-1)
            L1e:
                return r0
            L1f:
                int r1 = r1 + 1
                r4 = r0
                goto L1
            L23:
                r0 = r1
                goto L1e
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.SizeAndTimeBoundReplayBuffer.a(io.reactivex.subjects.ReplaySubject$TimedNode):int");
        }
    }
}
