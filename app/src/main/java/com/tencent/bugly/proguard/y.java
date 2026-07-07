package com.tencent.bugly.proguard;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public final class y extends m implements Cloneable {
    static v q;
    static u r;
    static u s;
    static Map<String, String> t;
    static final /* synthetic */ boolean u;
    public String a;
    public String b;
    public long c;
    public int d;
    public v e;
    public u f;
    public byte g;
    public int h;
    public long i;
    public u j;
    public String k;
    public Map<String, String> l;
    public String m;
    public int n;
    public long o;
    public int p;

    static {
        u = !y.class.desiredAssertionStatus();
    }

    public long a() {
        return this.c;
    }

    public u b() {
        return this.f;
    }

    public y() {
        this.a = "";
        this.b = "";
        this.c = 0L;
        this.d = 0;
        this.e = null;
        this.f = null;
        this.g = (byte) 0;
        this.h = 0;
        this.i = 0L;
        this.j = null;
        this.k = "";
        this.l = null;
        this.m = "";
        this.n = 0;
        this.o = 0L;
        this.p = 0;
    }

    public y(String str, String str2, long j, int i, v vVar, u uVar, byte b, int i2, long j2, u uVar2, String str3, Map<String, String> map, String str4, int i3, long j3, int i4) {
        this.a = "";
        this.b = "";
        this.c = 0L;
        this.d = 0;
        this.e = null;
        this.f = null;
        this.g = (byte) 0;
        this.h = 0;
        this.i = 0L;
        this.j = null;
        this.k = "";
        this.l = null;
        this.m = "";
        this.n = 0;
        this.o = 0L;
        this.p = 0;
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = i;
        this.e = vVar;
        this.f = uVar;
        this.g = b;
        this.h = i2;
        this.i = j2;
        this.j = uVar2;
        this.k = str3;
        this.l = map;
        this.m = str4;
        this.n = i3;
        this.o = j3;
        this.p = i4;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        y yVar = (y) obj;
        return n.a(this.a, yVar.a) && n.a(this.b, yVar.b) && n.a(this.c, yVar.c) && n.a(this.d, yVar.d) && n.a(this.e, yVar.e) && n.a(this.f, yVar.f) && n.a(this.g, yVar.g) && n.a(this.h, yVar.h) && n.a(this.i, yVar.i) && n.a(this.j, yVar.j) && n.a(this.k, yVar.k) && n.a(this.l, yVar.l) && n.a(this.m, yVar.m) && n.a(this.n, yVar.n) && n.a(this.o, yVar.o) && n.a(this.p, yVar.p);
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
            if (u) {
                return null;
            }
            throw new AssertionError();
        }
    }

    @Override // com.tencent.bugly.proguard.m
    public void a(l lVar) {
        lVar.a(this.a, 0);
        lVar.a(this.b, 1);
        lVar.a(this.c, 2);
        lVar.a(this.d, 3);
        lVar.a((m) this.e, 4);
        lVar.a((m) this.f, 5);
        lVar.b(this.g, 6);
        lVar.a(this.h, 7);
        lVar.a(this.i, 8);
        if (this.j != null) {
            lVar.a((m) this.j, 9);
        }
        if (this.k != null) {
            lVar.a(this.k, 10);
        }
        if (this.l != null) {
            lVar.a((Map) this.l, 11);
        }
        if (this.m != null) {
            lVar.a(this.m, 12);
        }
        lVar.a(this.n, 13);
        lVar.a(this.o, 14);
        lVar.a(this.p, 15);
    }

    @Override // com.tencent.bugly.proguard.m
    public void a(k kVar) {
        this.a = kVar.a(0, true);
        this.b = kVar.a(1, true);
        this.c = kVar.a(this.c, 2, true);
        this.d = kVar.a(this.d, 3, true);
        if (q == null) {
            q = new v();
        }
        this.e = (v) kVar.a((m) q, 4, true);
        if (r == null) {
            r = new u();
        }
        this.f = (u) kVar.a((m) r, 5, true);
        this.g = kVar.a(this.g, 6, true);
        this.h = kVar.a(this.h, 7, false);
        this.i = kVar.a(this.i, 8, false);
        if (s == null) {
            s = new u();
        }
        this.j = (u) kVar.a((m) s, 9, false);
        this.k = kVar.a(10, false);
        if (t == null) {
            t = new HashMap();
            t.put("", "");
        }
        this.l = (Map) kVar.a(t, 11, false);
        this.m = kVar.a(12, false);
        this.n = kVar.a(this.n, 13, false);
        this.o = kVar.a(this.o, 14, false);
        this.p = kVar.a(this.p, 15, false);
    }

    @Override // com.tencent.bugly.proguard.m
    public void a(StringBuilder sb, int i) {
        i iVar = new i(sb, i);
        iVar.a(this.a, "title");
        iVar.a(this.b, "newFeature");
        iVar.a(this.c, "publishTime");
        iVar.a(this.d, "publishType");
        iVar.a((m) this.e, "appBasicInfo");
        iVar.a((m) this.f, "apkBaseInfo");
        iVar.a(this.g, "updateStrategy");
        iVar.a(this.h, "popTimes");
        iVar.a(this.i, "popInterval");
        iVar.a((m) this.j, "diffApkInfo");
        iVar.a(this.k, "netType");
        iVar.a((Map) this.l, "reserved");
        iVar.a(this.m, "strategyId");
        iVar.a(this.n, "status");
        iVar.a(this.o, "updateTime");
        iVar.a(this.p, "updateType");
    }
}
