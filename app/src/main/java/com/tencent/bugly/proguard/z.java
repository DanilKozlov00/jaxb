package com.tencent.bugly.proguard;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public final class z extends m implements Cloneable {
    static Map<String, String> e;
    static final /* synthetic */ boolean f;
    public int a;
    public String b;
    public long c;
    public Map<String, String> d;

    static {
        f = !z.class.desiredAssertionStatus();
    }

    public z() {
        this.a = 0;
        this.b = "";
        this.c = 0L;
        this.d = null;
    }

    public z(int i, String str, long j, Map<String, String> map) {
        this.a = 0;
        this.b = "";
        this.c = 0L;
        this.d = null;
        this.a = i;
        this.b = str;
        this.c = j;
        this.d = map;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        z zVar = (z) obj;
        return n.a(this.a, zVar.a) && n.a(this.b, zVar.b) && n.a(this.c, zVar.c) && n.a(this.d, zVar.d);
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
            if (f) {
                return null;
            }
            throw new AssertionError();
        }
    }

    @Override // com.tencent.bugly.proguard.m
    public void a(l lVar) {
        lVar.a(this.a, 0);
        if (this.b != null) {
            lVar.a(this.b, 1);
        }
        lVar.a(this.c, 2);
        if (this.d != null) {
            lVar.a((Map) this.d, 3);
        }
    }

    @Override // com.tencent.bugly.proguard.m
    public void a(k kVar) {
        this.a = kVar.a(this.a, 0, false);
        this.b = kVar.a(1, false);
        this.c = kVar.a(this.c, 2, false);
        if (e == null) {
            e = new HashMap();
            e.put("", "");
        }
        this.d = (Map) kVar.a(e, 3, false);
    }

    @Override // com.tencent.bugly.proguard.m
    public void a(StringBuilder sb, int i) {
        i iVar = new i(sb, i);
        iVar.a(this.a, "flag");
        iVar.a(this.b, "localStrategyId");
        iVar.a(this.c, "localStrategyTime");
        iVar.a((Map) this.d, "reserved");
    }
}
