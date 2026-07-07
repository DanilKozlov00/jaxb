package com.tencent.bugly.proguard;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class au {
    private static aw a = null;
    private static ax b = null;

    public static av a(int i) {
        if (i == 1) {
            return b();
        }
        if (i != 2) {
            return null;
        }
        return a();
    }

    public static av a() {
        return new aw();
    }

    public static av b() {
        return new ax();
    }
}
