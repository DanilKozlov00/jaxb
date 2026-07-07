package io.reactivex.internal.disposables;

import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ListCompositeDisposable implements Disposable, DisposableContainer {
    List<Disposable> a;
    volatile boolean b;

    public ListCompositeDisposable() {
    }

    public ListCompositeDisposable(Disposable... disposableArr) {
        ObjectHelper.a(disposableArr, "resources is null");
        this.a = new LinkedList();
        for (Disposable disposable : disposableArr) {
            ObjectHelper.a(disposable, "Disposable item is null");
            this.a.add(disposable);
        }
    }

    public ListCompositeDisposable(Iterable<? extends Disposable> iterable) {
        ObjectHelper.a(iterable, "resources is null");
        this.a = new LinkedList();
        for (Disposable disposable : iterable) {
            ObjectHelper.a(disposable, "Disposable item is null");
            this.a.add(disposable);
        }
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        if (!this.b) {
            synchronized (this) {
                if (!this.b) {
                    this.b = true;
                    List<Disposable> list = this.a;
                    this.a = null;
                    a(list);
                }
            }
        }
    }

    @Override // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return this.b;
    }

    @Override // io.reactivex.internal.disposables.DisposableContainer
    public boolean a(Disposable disposable) {
        ObjectHelper.a(disposable, "d is null");
        if (!this.b) {
            synchronized (this) {
                if (!this.b) {
                    List linkedList = this.a;
                    if (linkedList == null) {
                        linkedList = new LinkedList();
                        this.a = linkedList;
                    }
                    linkedList.add(disposable);
                    return true;
                }
            }
        }
        disposable.dispose();
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0034 A[LOOP:1: B:18:0x0032->B:19:0x0034, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(io.reactivex.disposables.Disposable... r6) {
        /*
            r5 = this;
            r0 = 0
            java.lang.String r1 = "ds is null"
            io.reactivex.internal.functions.ObjectHelper.a(r6, r1)
            boolean r1 = r5.b
            if (r1 != 0) goto L30
            monitor-enter(r5)
            boolean r1 = r5.b     // Catch: java.lang.Throwable -> L3c
            if (r1 != 0) goto L2f
            java.util.List<io.reactivex.disposables.Disposable> r1 = r5.a     // Catch: java.lang.Throwable -> L3c
            if (r1 != 0) goto L1b
            java.util.LinkedList r1 = new java.util.LinkedList     // Catch: java.lang.Throwable -> L3c
            r1.<init>()     // Catch: java.lang.Throwable -> L3c
            r5.a = r1     // Catch: java.lang.Throwable -> L3c
        L1b:
            int r2 = r6.length     // Catch: java.lang.Throwable -> L3c
        L1c:
            if (r0 >= r2) goto L2c
            r3 = r6[r0]     // Catch: java.lang.Throwable -> L3c
            java.lang.String r4 = "d is null"
            io.reactivex.internal.functions.ObjectHelper.a(r3, r4)     // Catch: java.lang.Throwable -> L3c
            r1.add(r3)     // Catch: java.lang.Throwable -> L3c
            int r0 = r0 + 1
            goto L1c
        L2c:
            r0 = 1
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
        L2e:
            return r0
        L2f:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
        L30:
            int r2 = r6.length
            r1 = r0
        L32:
            if (r1 >= r2) goto L2e
            r3 = r6[r1]
            r3.dispose()
            int r1 = r1 + 1
            goto L32
        L3c:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.disposables.ListCompositeDisposable.a(io.reactivex.disposables.Disposable[]):boolean");
    }

    @Override // io.reactivex.internal.disposables.DisposableContainer
    public boolean b(Disposable disposable) {
        if (!c(disposable)) {
            return false;
        }
        disposable.dispose();
        return true;
    }

    @Override // io.reactivex.internal.disposables.DisposableContainer
    public boolean c(Disposable disposable) {
        boolean z = false;
        ObjectHelper.a(disposable, "Disposable item is null");
        if (!this.b) {
            synchronized (this) {
                if (!this.b) {
                    List<Disposable> list = this.a;
                    if (list != null && list.remove(disposable)) {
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
                    List<Disposable> list = this.a;
                    this.a = null;
                    a(list);
                }
            }
        }
    }

    void a(List<Disposable> list) {
        if (list != null) {
            ArrayList arrayList = null;
            Iterator<Disposable> it = list.iterator();
            while (it.hasNext()) {
                try {
                    it.next().dispose();
                } catch (Throwable th) {
                    Exceptions.b(th);
                    ArrayList arrayList2 = arrayList == null ? new ArrayList() : arrayList;
                    arrayList2.add(th);
                    arrayList = arrayList2;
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
