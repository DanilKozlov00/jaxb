package com.tencent.bugly.proguard;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public final class x extends m implements Cloneable {
    static ArrayList<w> b;
    static final /* synthetic */ boolean c;
    public ArrayList<w> a;

    static {
        c = !x.class.desiredAssertionStatus();
    }

    public x() {
        this.a = null;
    }

    public x(ArrayList<w> arrayList) {
        this.a = null;
        this.a = arrayList;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        return n.a(this.a, ((x) obj).a);
    }

    public int hashCode() {
        try {
            throw new Exception("Need define key first!");
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            if (c) {
                return null;
            }
            throw new AssertionError();
        }
    }

    @Override // com.tencent.bugly.proguard.m
    public void a(l lVar) {
        lVar.a((Collection) this.a, 0);
    }

    @Override // com.tencent.bugly.proguard.m
    public void a(k kVar) {
        if (b == null) {
            b = new ArrayList<>();
            b.add(new w());
        }
        this.a = (ArrayList) kVar.a(b, 0, true);
    }

    @Override // com.tencent.bugly.proguard.m
    public void a(StringBuilder sb, int i) {
        new i(sb, i).a((Collection) this.a, "events");
    }
}
