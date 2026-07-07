package io.reactivex.internal.queue;

import io.reactivex.annotations.Nullable;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.util.Pow2;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes.dex */
public final class SpscLinkedArrayQueue<T> implements SimplePlainQueue<T> {
    static final int a = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();
    private static final Object j = new Object();
    int c;
    long d;
    final int e;
    AtomicReferenceArray<Object> f;
    final int g;
    AtomicReferenceArray<Object> h;
    final AtomicLong b = new AtomicLong();
    final AtomicLong i = new AtomicLong();

    public SpscLinkedArrayQueue(int i) {
        int iA = Pow2.a(Math.max(8, i));
        int i2 = iA - 1;
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(iA + 1);
        this.f = atomicReferenceArray;
        this.e = i2;
        a(iA);
        this.h = atomicReferenceArray;
        this.g = i2;
        this.d = i2 - 1;
        a(0L);
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean offer(T t) {
        if (t == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        AtomicReferenceArray<Object> atomicReferenceArray = this.f;
        long jE = e();
        int i = this.e;
        int iA = a(jE, i);
        if (jE < this.d) {
            return a(atomicReferenceArray, t, jE, iA);
        }
        int i2 = this.c;
        if (b(atomicReferenceArray, a(((long) i2) + jE, i)) == null) {
            this.d = (((long) i2) + jE) - 1;
            return a(atomicReferenceArray, t, jE, iA);
        }
        if (b(atomicReferenceArray, a(1 + jE, i)) == null) {
            return a(atomicReferenceArray, t, jE, iA);
        }
        a(atomicReferenceArray, jE, iA, t, i);
        return true;
    }

    private boolean a(AtomicReferenceArray<Object> atomicReferenceArray, T t, long j2, int i) {
        a(atomicReferenceArray, i, t);
        a(1 + j2);
        return true;
    }

    private void a(AtomicReferenceArray<Object> atomicReferenceArray, long j2, int i, T t, long j3) {
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.f = atomicReferenceArray2;
        this.d = (j2 + j3) - 1;
        a(atomicReferenceArray2, i, t);
        a(atomicReferenceArray, atomicReferenceArray2);
        a(atomicReferenceArray, i, j);
        a(j2 + 1);
    }

    private void a(AtomicReferenceArray<Object> atomicReferenceArray, AtomicReferenceArray<Object> atomicReferenceArray2) {
        a(atomicReferenceArray, b(atomicReferenceArray.length() - 1), atomicReferenceArray2);
    }

    private AtomicReferenceArray<Object> a(AtomicReferenceArray<Object> atomicReferenceArray, int i) {
        int iB = b(i);
        AtomicReferenceArray<Object> atomicReferenceArray2 = (AtomicReferenceArray) b(atomicReferenceArray, iB);
        a(atomicReferenceArray, iB, (Object) null);
        return atomicReferenceArray2;
    }

    @Override // io.reactivex.internal.fuseable.SimplePlainQueue, io.reactivex.internal.fuseable.SimpleQueue
    @Nullable
    public T poll() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.h;
        long jF = f();
        int i = this.g;
        int iA = a(jF, i);
        T t = (T) b(atomicReferenceArray, iA);
        boolean z = t == j;
        if (t != null && !z) {
            a(atomicReferenceArray, iA, (Object) null);
            b(1 + jF);
            return t;
        }
        if (z) {
            return a(a(atomicReferenceArray, i + 1), jF, i);
        }
        return null;
    }

    private T a(AtomicReferenceArray<Object> atomicReferenceArray, long j2, int i) {
        this.h = atomicReferenceArray;
        int iA = a(j2, i);
        T t = (T) b(atomicReferenceArray, iA);
        if (t != null) {
            a(atomicReferenceArray, iA, (Object) null);
            b(1 + j2);
        }
        return t;
    }

    public T a() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.h;
        long jF = f();
        int i = this.g;
        T t = (T) b(atomicReferenceArray, a(jF, i));
        if (t == j) {
            return b(a(atomicReferenceArray, i + 1), jF, i);
        }
        return t;
    }

    private T b(AtomicReferenceArray<Object> atomicReferenceArray, long j2, int i) {
        this.h = atomicReferenceArray;
        return (T) b(atomicReferenceArray, a(j2, i));
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    public int b() {
        long jD = d();
        while (true) {
            long jC = c();
            long jD2 = d();
            if (jD == jD2) {
                return (int) (jC - jD2);
            }
            jD = jD2;
        }
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean isEmpty() {
        return c() == d();
    }

    private void a(int i) {
        this.c = Math.min(i / 4, a);
    }

    private long c() {
        return this.b.get();
    }

    private long d() {
        return this.i.get();
    }

    private long e() {
        return this.b.get();
    }

    private long f() {
        return this.i.get();
    }

    private void a(long j2) {
        this.b.lazySet(j2);
    }

    private void b(long j2) {
        this.i.lazySet(j2);
    }

    private static int a(long j2, int i) {
        return b(((int) j2) & i);
    }

    private static int b(int i) {
        return i;
    }

    private static void a(AtomicReferenceArray<Object> atomicReferenceArray, int i, Object obj) {
        atomicReferenceArray.lazySet(i, obj);
    }

    private static <E> Object b(AtomicReferenceArray<Object> atomicReferenceArray, int i) {
        return atomicReferenceArray.get(i);
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean offer(T t, T t2) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f;
        long jC = c();
        int i = this.e;
        if (b(atomicReferenceArray, a(jC + 2, i)) == null) {
            int iA = a(jC, i);
            a(atomicReferenceArray, iA + 1, t2);
            a(atomicReferenceArray, iA, t);
            a(jC + 2);
            return true;
        }
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.f = atomicReferenceArray2;
        int iA2 = a(jC, i);
        a(atomicReferenceArray2, iA2 + 1, t2);
        a(atomicReferenceArray2, iA2, t);
        a(atomicReferenceArray, atomicReferenceArray2);
        a(atomicReferenceArray, iA2, j);
        a(jC + 2);
        return true;
    }
}
