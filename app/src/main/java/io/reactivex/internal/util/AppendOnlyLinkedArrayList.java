package io.reactivex.internal.util;

import io.reactivex.functions.BiPredicate;
import io.reactivex.functions.Predicate;

/* JADX INFO: loaded from: classes.dex */
public class AppendOnlyLinkedArrayList<T> {
    final int a;
    final Object[] b;
    Object[] c;
    int d;

    public interface NonThrowingPredicate<T> extends Predicate<T> {
        @Override // io.reactivex.functions.Predicate
        boolean a(T t);
    }

    public AppendOnlyLinkedArrayList(int i) {
        this.a = i;
        this.b = new Object[i + 1];
        this.c = this.b;
    }

    public void a(T t) {
        int i = this.a;
        int i2 = this.d;
        if (i2 == i) {
            Object[] objArr = new Object[i + 1];
            this.c[i] = objArr;
            this.c = objArr;
            i2 = 0;
        }
        this.c[i2] = t;
        this.d = i2 + 1;
    }

    public void b(T t) {
        this.b[0] = t;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x000e, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(io.reactivex.internal.util.AppendOnlyLinkedArrayList.NonThrowingPredicate<? super T> r5) {
        /*
            r4 = this;
            java.lang.Object[] r0 = r4.b
            int r2 = r4.a
            r1 = r0
        L5:
            if (r1 == 0) goto L1c
            r0 = 0
        L8:
            if (r0 >= r2) goto Le
            r3 = r1[r0]
            if (r3 != 0) goto L16
        Le:
            r0 = r1[r2]
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            r1 = r0
            goto L5
        L16:
            boolean r3 = r5.a(r3)
            if (r3 == 0) goto L1d
        L1c:
            return
        L1d:
            int r0 = r0 + 1
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.AppendOnlyLinkedArrayList.a(io.reactivex.internal.util.AppendOnlyLinkedArrayList$NonThrowingPredicate):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x000f, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <U> boolean a(org.reactivestreams.Subscriber<? super U> r6) {
        /*
            r5 = this;
            r1 = 0
            java.lang.Object[] r0 = r5.b
            int r3 = r5.a
            r2 = r0
        L6:
            if (r2 == 0) goto L22
            r0 = r1
        L9:
            if (r0 >= r3) goto Lf
            r4 = r2[r0]
            if (r4 != 0) goto L17
        Lf:
            r0 = r2[r3]
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            r2 = r0
            goto L6
        L17:
            boolean r4 = io.reactivex.internal.util.NotificationLite.acceptFull(r4, r6)
            if (r4 == 0) goto L1f
            r0 = 1
        L1e:
            return r0
        L1f:
            int r0 = r0 + 1
            goto L9
        L22:
            r0 = r1
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.AppendOnlyLinkedArrayList.a(org.reactivestreams.Subscriber):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x000f, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <U> boolean a(io.reactivex.Observer<? super U> r6) {
        /*
            r5 = this;
            r1 = 0
            java.lang.Object[] r0 = r5.b
            int r3 = r5.a
            r2 = r0
        L6:
            if (r2 == 0) goto L22
            r0 = r1
        L9:
            if (r0 >= r3) goto Lf
            r4 = r2[r0]
            if (r4 != 0) goto L17
        Lf:
            r0 = r2[r3]
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            r2 = r0
            goto L6
        L17:
            boolean r4 = io.reactivex.internal.util.NotificationLite.acceptFull(r4, r6)
            if (r4 == 0) goto L1f
            r0 = 1
        L1e:
            return r0
        L1f:
            int r0 = r0 + 1
            goto L9
        L22:
            r0 = r1
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.AppendOnlyLinkedArrayList.a(io.reactivex.Observer):boolean");
    }

    public <S> void a(S s, BiPredicate<? super S, ? super T> biPredicate) throws Exception {
        Object[] objArr = this.b;
        int i = this.a;
        while (true) {
            for (int i2 = 0; i2 < i; i2++) {
                Object obj = objArr[i2];
                if (obj == null || biPredicate.a(s, obj)) {
                    return;
                }
            }
            objArr = (Object[]) objArr[i];
        }
    }
}
