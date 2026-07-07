package io.reactivex.observers;

import ecarx.content.IntentHelper;
import io.reactivex.Notification;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.VolatileSizeArrayList;
import io.reactivex.observers.BaseTestConsumer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseTestConsumer<T, U extends BaseTestConsumer<T, U>> implements Disposable {
    protected long d;
    protected Thread e;
    protected boolean f;
    protected int g;
    protected int h;
    protected CharSequence i;
    protected boolean j;
    protected final List<T> b = new VolatileSizeArrayList();
    protected final List<Throwable> c = new VolatileSizeArrayList();
    protected final CountDownLatch a = new CountDownLatch(1);

    public abstract U q();

    public abstract U r();

    public final Thread a() {
        return this.e;
    }

    public final List<T> b() {
        return this.b;
    }

    public final List<Throwable> c() {
        return this.c;
    }

    public final long d() {
        return this.d;
    }

    public final boolean e() {
        return this.a.getCount() == 0;
    }

    public final int f() {
        return this.b.size();
    }

    public final int g() {
        return this.c.size();
    }

    protected final AssertionError a(String str) {
        StringBuilder sb = new StringBuilder(str.length() + 64);
        sb.append(str);
        sb.append(" (").append("latch = ").append(this.a.getCount()).append(", ").append("values = ").append(this.b.size()).append(", ").append("errors = ").append(this.c.size()).append(", ").append("completions = ").append(this.d);
        if (this.j) {
            sb.append(", timeout!");
        }
        if (isDisposed()) {
            sb.append(", disposed!");
        }
        CharSequence charSequence = this.i;
        if (charSequence != null) {
            sb.append(", tag = ").append(charSequence);
        }
        sb.append(')');
        AssertionError assertionError = new AssertionError(sb.toString());
        if (!this.c.isEmpty()) {
            if (this.c.size() == 1) {
                assertionError.initCause(this.c.get(0));
            } else {
                assertionError.initCause(new CompositeException(this.c));
            }
        }
        return assertionError;
    }

    public final U h() throws InterruptedException {
        if (this.a.getCount() != 0) {
            this.a.await();
        }
        return this;
    }

    public final boolean a(long j, TimeUnit timeUnit) throws InterruptedException {
        boolean z = this.a.getCount() == 0 || this.a.await(j, timeUnit);
        this.j = z ? false : true;
        return z;
    }

    public final U i() {
        long j = this.d;
        if (j == 0) {
            throw a("Not completed");
        }
        if (j > 1) {
            throw a("Multiple completions: " + j);
        }
        return this;
    }

    public final U j() {
        long j = this.d;
        if (j == 1) {
            throw a("Completed!");
        }
        if (j > 1) {
            throw a("Multiple completions: " + j);
        }
        return this;
    }

    public final U k() {
        if (this.c.size() != 0) {
            throw a("Error(s) present: " + this.c);
        }
        return this;
    }

    public final U a(Throwable th) {
        return (U) a(Functions.c(th));
    }

    public final U a(Class<? extends Throwable> cls) {
        return (U) a(Functions.b((Class) cls));
    }

    public final U a(Predicate<Throwable> predicate) {
        boolean z;
        int size = this.c.size();
        if (size == 0) {
            throw a("No errors");
        }
        Iterator<Throwable> it = this.c.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            try {
                if (predicate.a(it.next())) {
                    z = true;
                    break;
                }
            } catch (Exception e) {
                throw ExceptionHelper.a(e);
            }
        }
        if (z) {
            if (size != 1) {
                throw a("Error present but other errors as well");
            }
            return this;
        }
        throw a("Error not present");
    }

    public final U a(T t) {
        if (this.b.size() != 1) {
            throw a("expected: " + c(t) + " but was: " + this.b);
        }
        T t2 = this.b.get(0);
        if (!ObjectHelper.a(t, t2)) {
            throw a("expected: " + c(t) + " but was: " + c(t2));
        }
        return this;
    }

    public final U b(T t) {
        int size = this.b.size();
        for (int i = 0; i < size; i++) {
            if (ObjectHelper.a(this.b.get(i), t)) {
                throw a("Value at position " + i + " is equal to " + c(t) + "; Expected them to be different");
            }
        }
        return this;
    }

    public final U b(Predicate<T> predicate) {
        a(0, (Predicate) predicate);
        if (this.b.size() > 1) {
            throw a("Value present but other values as well");
        }
        return this;
    }

    public final U c(Predicate<? super T> predicate) {
        int size = this.b.size();
        for (int i = 0; i < size; i++) {
            try {
                if (predicate.a(this.b.get(i))) {
                    throw a("Value at position " + i + " matches predicate " + predicate.toString() + ", which was not expected.");
                }
            } catch (Exception e) {
                throw ExceptionHelper.a(e);
            }
        }
        return this;
    }

    public final U a(int i, T t) {
        int size = this.b.size();
        if (size == 0) {
            throw a("No values");
        }
        if (i >= size) {
            throw a("Invalid index: " + i);
        }
        T t2 = this.b.get(i);
        if (!ObjectHelper.a(t, t2)) {
            throw a("expected: " + c(t) + " but was: " + c(t2));
        }
        return this;
    }

    public final U a(int i, Predicate<T> predicate) {
        if (this.b.size() == 0) {
            throw a("No values");
        }
        if (i >= this.b.size()) {
            throw a("Invalid index: " + i);
        }
        boolean z = false;
        try {
            if (predicate.a(this.b.get(i))) {
                z = true;
            }
            if (!z) {
                throw a("Value not present");
            }
            return this;
        } catch (Exception e) {
            throw ExceptionHelper.a(e);
        }
    }

    public static String c(Object obj) {
        return obj != null ? obj + " (class: " + obj.getClass().getSimpleName() + ")" : IntentHelper.bB;
    }

    public final U a(int i) {
        int size = this.b.size();
        if (size != i) {
            throw a("Value counts differ; expected: " + i + " but was: " + size);
        }
        return this;
    }

    public final U l() {
        return (U) a(0);
    }

    public final U a(T... tArr) {
        int size = this.b.size();
        if (size != tArr.length) {
            throw a("Value count differs; expected: " + tArr.length + " " + Arrays.toString(tArr) + " but was: " + size + " " + this.b);
        }
        for (int i = 0; i < size; i++) {
            T t = this.b.get(i);
            T t2 = tArr[i];
            if (!ObjectHelper.a(t2, t)) {
                throw a("Values at position " + i + " differ; expected: " + c(t2) + " but was: " + c(t));
            }
        }
        return this;
    }

    public final U b(T... tArr) {
        return (U) q().a((Object[]) tArr).k().j();
    }

    public final U a(Collection<? extends T> collection) {
        if (collection.isEmpty()) {
            l();
        } else {
            for (T t : this.b) {
                if (!collection.contains(t)) {
                    throw a("Value not in the expected collection: " + c(t));
                }
            }
        }
        return this;
    }

    public final U b(Collection<? extends T> collection) {
        return (U) q().a((Collection) collection).k().j();
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0081, code lost:
    
        if (r3 == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00a2, code lost:
    
        throw a("Fewer values received than expected (" + r0 + ")");
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00a3, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0017, code lost:
    
        if (r4 == false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0038, code lost:
    
        throw a("More values received than expected (" + r0 + ")");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final U a(java.lang.Iterable<? extends T> r7) {
        /*
            r6 = this;
            r0 = 0
            java.util.List<T> r1 = r6.b
            java.util.Iterator r1 = r1.iterator()
            java.util.Iterator r2 = r7.iterator()
        Lb:
            boolean r3 = r2.hasNext()
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L17
            if (r3 != 0) goto L39
        L17:
            if (r4 == 0) goto L81
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "More values received than expected ("
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r1 = ")"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.AssertionError r0 = r6.a(r0)
            throw r0
        L39:
            java.lang.Object r3 = r2.next()
            java.lang.Object r4 = r1.next()
            boolean r5 = io.reactivex.internal.functions.ObjectHelper.a(r3, r4)
            if (r5 != 0) goto L7e
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Values at position "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r1 = " differ; expected: "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = c(r3)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = " but was: "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = c(r4)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.AssertionError r0 = r6.a(r0)
            throw r0
        L7e:
            int r0 = r0 + 1
            goto Lb
        L81:
            if (r3 == 0) goto La3
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Fewer values received than expected ("
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r1 = ")"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.AssertionError r0 = r6.a(r0)
            throw r0
        La3:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.observers.BaseTestConsumer.a(java.lang.Iterable):io.reactivex.observers.BaseTestConsumer");
    }

    public final U b(Iterable<? extends T> iterable) {
        return (U) q().a((Iterable) iterable).k().j();
    }

    public final U m() {
        if (this.a.getCount() != 0) {
            throw a("Subscriber still running!");
        }
        long j = this.d;
        if (j > 1) {
            throw a("Terminated with multiple completions: " + j);
        }
        int size = this.c.size();
        if (size > 1) {
            throw a("Terminated with multiple errors: " + size);
        }
        if (j != 0 && size != 0) {
            throw a("Terminated with multiple completions and errors: " + j);
        }
        return this;
    }

    public final U n() {
        if (this.a.getCount() == 0) {
            throw a("Subscriber terminated!");
        }
        return this;
    }

    public final boolean o() {
        try {
            h();
            return true;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        }
    }

    public final boolean b(long j, TimeUnit timeUnit) {
        try {
            return a(j, timeUnit);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        }
    }

    public final U b(String str) {
        int size = this.c.size();
        if (size == 0) {
            throw a("No errors");
        }
        if (size == 1) {
            String message = this.c.get(0).getMessage();
            if (!ObjectHelper.a((Object) str, (Object) message)) {
                throw a("Error message differs; exptected: " + str + " but was: " + message);
            }
            return this;
        }
        throw a("Multiple errors");
    }

    public final List<List<Object>> p() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(b());
        arrayList.add(c());
        ArrayList arrayList2 = new ArrayList();
        for (long j = 0; j < this.d; j++) {
            arrayList2.add(Notification.f());
        }
        arrayList.add(arrayList2);
        return arrayList;
    }

    public final U c(T... tArr) {
        return (U) q().a((Object[]) tArr).k().i();
    }

    public final U a(Class<? extends Throwable> cls, T... tArr) {
        return (U) q().a((Object[]) tArr).a(cls).j();
    }

    public final U a(Predicate<Throwable> predicate, T... tArr) {
        return (U) q().a((Object[]) tArr).a(predicate).j();
    }

    public final U a(Class<? extends Throwable> cls, String str, T... tArr) {
        return (U) q().a((Object[]) tArr).a(cls).b(str).j();
    }

    public final U c(long j, TimeUnit timeUnit) {
        try {
            if (!this.a.await(j, timeUnit)) {
                this.j = true;
                dispose();
            }
            return this;
        } catch (InterruptedException e) {
            dispose();
            throw ExceptionHelper.a(e);
        }
    }

    public final U s() {
        return (U) q().l().k().j();
    }

    public final U a(CharSequence charSequence) {
        this.i = charSequence;
        return this;
    }

    public enum TestWaitStrategy implements Runnable {
        SPIN { // from class: io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.1
            @Override // io.reactivex.observers.BaseTestConsumer.TestWaitStrategy, java.lang.Runnable
            public void run() {
            }
        },
        YIELD { // from class: io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.2
            @Override // io.reactivex.observers.BaseTestConsumer.TestWaitStrategy, java.lang.Runnable
            public void run() {
                Thread.yield();
            }
        },
        SLEEP_1MS { // from class: io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.3
            @Override // io.reactivex.observers.BaseTestConsumer.TestWaitStrategy, java.lang.Runnable
            public void run() {
                sleep(1);
            }
        },
        SLEEP_10MS { // from class: io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.4
            @Override // io.reactivex.observers.BaseTestConsumer.TestWaitStrategy, java.lang.Runnable
            public void run() {
                sleep(10);
            }
        },
        SLEEP_100MS { // from class: io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.5
            @Override // io.reactivex.observers.BaseTestConsumer.TestWaitStrategy, java.lang.Runnable
            public void run() {
                sleep(100);
            }
        },
        SLEEP_1000MS { // from class: io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.6
            @Override // io.reactivex.observers.BaseTestConsumer.TestWaitStrategy, java.lang.Runnable
            public void run() {
                sleep(1000);
            }
        };

        @Override // java.lang.Runnable
        public abstract void run();

        static void sleep(int i) {
            try {
                Thread.sleep(i);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public final U b(int i) {
        return (U) a(i, TestWaitStrategy.SLEEP_10MS, 5000L);
    }

    public final U a(int i, Runnable runnable) {
        return (U) a(i, runnable, 5000L);
    }

    public final U a(int i, Runnable runnable, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (true) {
            if (j > 0 && System.currentTimeMillis() - jCurrentTimeMillis >= j) {
                this.j = true;
                break;
            }
            if (this.a.getCount() == 0 || this.b.size() >= i) {
                break;
            }
            runnable.run();
        }
        return this;
    }

    public final boolean t() {
        return this.j;
    }

    public final U u() {
        this.j = false;
        return this;
    }

    public final U v() {
        if (!this.j) {
            throw a("No timeout?!");
        }
        return this;
    }

    public final U w() {
        if (this.j) {
            throw a("Timeout?!");
        }
        return this;
    }
}
