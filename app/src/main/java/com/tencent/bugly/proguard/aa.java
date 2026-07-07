package com.tencent.bugly.proguard;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public final class aa extends m implements Cloneable {
    static bk c;
    static y d;
    static final /* synthetic */ boolean e;
    public bk a = null;
    public y b = null;

    static {
        e = !aa.class.desiredAssertionStatus();
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        aa aaVar = (aa) obj;
        return n.a(this.a, aaVar.a) && n.a(this.b, aaVar.b);
    }

    public int hashCode() {
        try {
            throw new Exception("Need define key first!");
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e2) {
            if (e) {
                return null;
            }
            throw new AssertionError();
        }
    }

    @Override // com.tencent.bugly.proguard.m
    public void a(l lVar) {
        if (this.a != null) {
            lVar.a((m) this.a, 0);
        }
        if (this.b != null) {
            lVar.a((m) this.b, 1);
        }
    }

    @Override // com.tencent.bugly.proguard.m
    public void a(k kVar) {
        if (c == null) {
            c = new bk();
        }
        this.a = (bk) kVar.a((m) c, 0, false);
        if (d == null) {
            d = new y();
        }
        this.b = (y) kVar.a((m) d, 1, false);
    }

    @Override // com.tencent.bugly.proguard.m
    public void a(StringBuilder sb, int i) {
        i iVar = new i(sb, i);
        iVar.a((m) this.a, "baseStrategy");
        iVar.a((m) this.b, "grayStrategy");
    }
}
