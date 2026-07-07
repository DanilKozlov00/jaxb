package com.tencent.bugly.proguard;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public final class bm extends m implements Cloneable {
    static ArrayList<bl> f;
    static Map<String, String> g;
    public byte a = 0;
    public String b = "";
    public String c = "";
    public ArrayList<bl> d = null;
    public Map<String, String> e = null;

    @Override // com.tencent.bugly.proguard.m
    public void a(l lVar) {
        lVar.b(this.a, 0);
        if (this.b != null) {
            lVar.a(this.b, 1);
        }
        if (this.c != null) {
            lVar.a(this.c, 2);
        }
        if (this.d != null) {
            lVar.a((Collection) this.d, 3);
        }
        if (this.e != null) {
            lVar.a((Map) this.e, 4);
        }
    }

    @Override // com.tencent.bugly.proguard.m
    public void a(k kVar) {
        this.a = kVar.a(this.a, 0, true);
        this.b = kVar.a(1, false);
        this.c = kVar.a(2, false);
        if (f == null) {
            f = new ArrayList<>();
            f.add(new bl());
        }
        this.d = (ArrayList) kVar.a(f, 3, false);
        if (g == null) {
            g = new HashMap();
            g.put("", "");
        }
        this.e = (Map) kVar.a(g, 4, false);
    }

    @Override // com.tencent.bugly.proguard.m
    public void a(StringBuilder sb, int i) {
    }
}
