package io.reactivex.disposables;

import io.reactivex.annotations.NonNull;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableContainer;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.OpenHashSet;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CompositeDisposable implements Disposable, DisposableContainer {
    OpenHashSet<Disposable> a;
    volatile boolean b;

    public CompositeDisposable() {
    }

    public CompositeDisposable(@NonNull Disposable... disposableArr) {
        ObjectHelper.a(disposableArr, "disposables is null");
        this.a = new OpenHashSet<>(disposableArr.length + 1);
        for (Disposable disposable : disposableArr) {
            ObjectHelper.a(disposable, "A Disposable in the disposables array is null");
            this.a.a(disposable);
        }
    }

    public CompositeDisposable(@NonNull Iterable<? extends Disposable> iterable) {
        ObjectHelper.a(iterable, "disposables is null");
        this.a = new OpenHashSet<>();
        for (Disposable disposable : iterable) {
            ObjectHelper.a(disposable, "A Disposable item in the disposables sequence is null");
            this.a.a(disposable);
        }
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        if (!this.b) {
            synchronized (this) {
                if (!this.b) {
                    this.b = true;
                    OpenHashSet<Disposable> openHashSet = this.a;
                    this.a = null;
                    a(openHashSet);
                }
            }
        }
    }

    @Override // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return this.b;
    }

    @Override // io.reactivex.internal.disposables.DisposableContainer
    public boolean a(@NonNull Disposable disposable) {
        ObjectHelper.a(disposable, "disposable is null");
        if (!this.b) {
            synchronized (this) {
                if (!this.b) {
                    OpenHashSet<Disposable> openHashSet = this.a;
                    if (openHashSet == null) {
                        openHashSet = new OpenHashSet<>();
                        this.a = openHashSet;
                    }
                    openHashSet.a(disposable);
                    return true;
                }
            }
        }
        disposable.dispose();
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0037 A[LOOP:1: B:18:0x0035->B:19:0x0037, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(@io.reactivex.annotations.NonNull io.reactivex.disposables.Disposable... r6) {
        /*
            r5 = this;
            r0 = 0
            java.lang.String r1 = "disposables is null"
            io.reactivex.internal.functions.ObjectHelper.a(r6, r1)
            boolean r1 = r5.b
            if (r1 != 0) goto L33
            monitor-enter(r5)
            boolean r1 = r5.b     // Catch: java.lang.Throwable -> L3f
            if (r1 != 0) goto L32
            io.reactivex.internal.util.OpenHashSet<io.reactivex.disposables.Disposable> r1 = r5.a     // Catch: java.lang.Throwable -> L3f
            if (r1 != 0) goto L1e
            io.reactivex.internal.util.OpenHashSet r1 = new io.reactivex.internal.util.OpenHashSet     // Catch: java.lang.Throwable -> L3f
            int r2 = r6.length     // Catch: java.lang.Throwable -> L3f
            int r2 = r2 + 1
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L3f
            r5.a = r1     // Catch: java.lang.Throwable -> L3f
        L1e:
            int r2 = r6.length     // Catch: java.lang.Throwable -> L3f
        L1f:
            if (r0 >= r2) goto L2f
            r3 = r6[r0]     // Catch: java.lang.Throwable -> L3f
            java.lang.String r4 = "A Disposable in the disposables array is null"
            io.reactivex.internal.functions.ObjectHelper.a(r3, r4)     // Catch: java.lang.Throwable -> L3f
            r1.a(r3)     // Catch: java.lang.Throwable -> L3f
            int r0 = r0 + 1
            goto L1f
        L2f:
            r0 = 1
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3f
        L31:
            return r0
        L32:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3f
        L33:
            int r2 = r6.length
            r1 = r0
        L35:
            if (r1 >= r2) goto L31
            r3 = r6[r1]
            r3.dispose()
            int r1 = r1 + 1
            goto L35
        L3f:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3f
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.disposables.CompositeDisposable.a(io.reactivex.disposables.Disposable[]):boolean");
    }

    @Override // io.reactivex.internal.disposables.DisposableContainer
    public boolean b(@NonNull Disposable disposable) {
        if (!c(disposable)) {
            return false;
        }
        disposable.dispose();
        return true;
    }

    @Override // io.reactivex.internal.disposables.DisposableContainer
    public boolean c(@NonNull Disposable disposable) {
        boolean z = false;
        ObjectHelper.a(disposable, "disposables is null");
        if (!this.b) {
            synchronized (this) {
                if (!this.b) {
                    OpenHashSet<Disposable> openHashSet = this.a;
                    if (openHashSet != null && openHashSet.b(disposable)) {
                        z = true;
                    }
                }
            }
        }
        return z;
    }

    public void a() {
        if (!this.b) {
            synchronized (this) {
                if (!this.b) {
                    OpenHashSet<Disposable> openHashSet = this.a;
                    this.a = null;
                    a(openHashSet);
                }
            }
        }
    }

    public int b() {
        if (!this.b) {
            synchronized (this) {
                if (!this.b) {
                    OpenHashSet<Disposable> openHashSet = this.a;
                    iC = openHashSet != null ? openHashSet.c() : 0;
                }
            }
        }
        return iC;
    }

    void a(OpenHashSet<Disposable> openHashSet) {
        if (openHashSet != null) {
            ArrayList arrayList = null;
            for (Object obj : openHashSet.b()) {
                if (obj instanceof Disposable) {
                    try {
                        ((Disposable) obj).dispose();
                    } catch (Throwable th) {
                        Exceptions.b(th);
                        ArrayList arrayList2 = arrayList == null ? new ArrayList() : arrayList;
                        arrayList2.add(th);
                        arrayList = arrayList2;
                    }
                }
            }
            if (arrayList != null) {
                if (arrayList.size() == 1) {
                    throw ExceptionHelper.a((Throwable) arrayList.get(0));
                }
                throw new CompositeException(arrayList);
            }
        }
    }
}
