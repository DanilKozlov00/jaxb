package com.tencent.bugly.proguard;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public final class bg extends m implements Cloneable {
    static ArrayList<bf> b;
    public ArrayList<bf> a = null;

    @Override // com.tencent.bugly.proguard.m
    public void a(l lVar) {
        lVar.a((Collection) this.a, 0);
    }

    @Override // com.tencent.bugly.proguard.m
    public void a(k kVar) {
        if (b == null) {
            b = new ArrayList<>();
            b.add(new bf());
        }
        this.a = (ArrayList) kVar.a(b, 0, true);
    }

    @Override // com.tencent.bugly.proguard.m
    public void a(StringBuilder sb, int i) {
    }
}
