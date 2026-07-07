package com.ecarx.config_plugin.utils.base;

import android.annotation.SuppressLint;
import android.app.Application;

/* JADX INFO: loaded from: classes.dex */
public final class ContextUtils {

    @SuppressLint({"StaticFieldLeak"})
    private static Application a;

    public static void a(Application application) {
        a = application;
    }

    public static Application a() {
        return a;
    }
}
