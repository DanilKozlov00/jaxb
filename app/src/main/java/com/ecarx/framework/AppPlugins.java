package com.ecarx.framework;

import android.app.Application;
import android.content.Context;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class AppPlugins {
    private static Application a;

    public static void a(Application application) {
        a = application;
        ConfigCompat.a();
    }

    public static Context a() {
        return a.getApplicationContext();
    }

    public static void a(String str, Throwable th) {
        Log.e(str, "" + th);
    }
}
