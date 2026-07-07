package com.tencent.bugly.proguard;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public final class w extends m implements Cloneable {
    static v i;
    static Map<String, String> j;
    static final /* synthetic */ boolean k;
    public String a;
    public long b;
    public byte c;
    public long d;
    public v e;
    public String f;
    public int g;
    public Map<String, String> h;

    static {
        k = !w.class.desiredAssertionStatus();
    }

    public w() {
        this.a = "";
        this.b = 0L;
        this.c = (byte) 0;
        this.d = 0L;
        this.e = null;
        this.f = "";
        this.g = 0;
        this.h = null;
    }

    public w(String str, long j2, byte b, long j3, v vVar, String str2, int i2, Map<String, String> map) {
        this.a = "";
        this.b = 0L;
        this.c = (byte) 0;
        this.d = 0L;
        this.e = null;
        this.f = "";
        this.g = 0;
        this.h = null;
        this.a = str;
        this.b = j2;
        this.c = b;
        this.d = j3;
        this.e = vVar;
        this.f = str2;
        this.g = i2;
        this.h = map;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        w wVar = (w) obj;
        return n.a(this.a, wVar.a) && n.a(this.b, wVar.b) && n.a(this.c, wVar.c) && n.a(this.d, wVar.d) && n.a(this.e, wVar.e) && n.a(this.f, wVar.f) && n.a(this.g, wVar.g) && n.a(this.h, wVar.h);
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
            if (k) {
                return null;
            }
            throw new AssertionError();
        }
    }

    @Override // com.tencent.bugly.proguard.m
    public void a(l lVar) {
        lVar.a(this.a, 0);
        lVar.a(this.b, 1);
        lVar.b(this.c, 2);
        lVar.a(this.d, 3);
        if (this.e != null) {
            lVar.a((m) this.e, 4);
        }
        if (this.f != null) {
            lVar.a(this.f, 5);
        }
        lVar.a(this.g, 6);
        if (this.h != null) {
            lVar.a((Map) this.h, 7);
        }
    }

    @Override // com.tencent.bugly.proguard.m
    public void a(k kVar) {
        this.a = kVar.a(0, true);
        this.b = kVar.a(this.b, 1, true);
        this.c = kVar.a(this.c, 2, true);
        this.d = kVar.a(this.d, 3, false);
        if (i == null) {
            i = new v();
        }
        this.e = (v) kVar.a((m) i, 4, false);
        this.f = kVar.a(5, false);
        this.g = kVar.a(this.g, 6, false);
        if (j == null) {
            j = new HashMap();
            j.put("", "");
        }
        this.h = (Map) kVar.a(j, 7, false);
    }

    @Override // com.tencent.bugly.proguard.m
    public void a(StringBuilder sb, int i2) {
        i iVar = new i(sb, i2);
        iVar.a(this.a, "eventType");
        iVar.a(this.b, "eventTime");
        iVar.a(this.c, "eventResult");
        iVar.a(this.d, "eventElapse");
        iVar.a((m) this.e, "destAppInfo");
        iVar.a(this.f, "strategyId");
        iVar.a(this.g, "updateType");
        iVar.a((Map) this.h, "reserved");
    }
}
