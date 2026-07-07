package com.tencent.bugly.proguard;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public final class u extends m implements Cloneable {
    static final /* synthetic */ boolean f;
    public String a;
    public String b;
    public String c;
    public long d;
    public String e;

    static {
        f = !u.class.desiredAssertionStatus();
    }

    public String a() {
        return this.b;
    }

    public u() {
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = 0L;
        this.e = "";
    }

    public u(String str, String str2, String str3, long j, String str4) {
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = 0L;
        this.e = "";
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = str4;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        u uVar = (u) obj;
        return n.a(this.a, uVar.a) && n.a(this.b, uVar.b) && n.a(this.c, uVar.c) && n.a(this.d, uVar.d) && n.a(this.e, uVar.e);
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
            if (f) {
                return null;
            }
            throw new AssertionError();
        }
    }

    @Override // com.tencent.bugly.proguard.m
    public void a(l lVar) {
        lVar.a(this.a, 0);
        lVar.a(this.b, 1);
        if (this.c != null) {
            lVar.a(this.c, 2);
        }
        lVar.a(this.d, 3);
        if (this.e != null) {
            lVar.a(this.e, 4);
        }
    }

    @Override // com.tencent.bugly.proguard.m
    public void a(k kVar) {
        this.a = kVar.a(0, true);
        this.b = kVar.a(1, true);
        this.c = kVar.a(2, false);
        this.d = kVar.a(this.d, 3, true);
        this.e = kVar.a(4, false);
    }

    @Override // com.tencent.bugly.proguard.m
    public void a(StringBuilder sb, int i) {
        i iVar = new i(sb, i);
        iVar.a(this.a, "apkMd5");
        iVar.a(this.b, "apkUrl");
        iVar.a(this.c, "manifestMd5");
        iVar.a(this.d, "fileSize");
        iVar.a(this.e, "signatureMd5");
    }
}
