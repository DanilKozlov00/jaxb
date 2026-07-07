package io.reactivex.internal.util;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class LinkedArrayList {
    final int a;
    Object[] b;
    Object[] c;
    volatile int d;
    int e;

    public LinkedArrayList(int i) {
        this.a = i;
    }

    public void a(Object obj) {
        if (this.d == 0) {
            this.b = new Object[this.a + 1];
            this.c = this.b;
            this.b[0] = obj;
            this.e = 1;
            this.d = 1;
            return;
        }
        if (this.e == this.a) {
            Object[] objArr = new Object[this.a + 1];
            objArr[0] = obj;
            this.c[this.a] = objArr;
            this.c = objArr;
            this.e = 1;
            this.d++;
            return;
        }
        this.c[this.e] = obj;
        this.e++;
        this.d++;
    }

    public Object[] a() {
        return this.b;
    }

    public int b() {
        return this.d;
    }

    public String toString() {
        int i = this.a;
        int i2 = this.d;
        ArrayList arrayList = new ArrayList(i2 + 1);
        int i3 = 0;
        int i4 = 0;
        Object[] objArrA = a();
        while (i4 < i2) {
            arrayList.add(objArrA[i3]);
            i4++;
            int i5 = i3 + 1;
            if (i5 == i) {
                i3 = 0;
                objArrA = objArrA[i];
            } else {
                i3 = i5;
            }
        }
        return arrayList.toString();
    }
}
