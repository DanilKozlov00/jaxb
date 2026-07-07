package com.ecarx.config_plugin.utils.impl;

import com.ecarx.config_plugin.utils.base.EncryptUtils;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public class AppApiImplUtils {
    public static String a() {
        return String.valueOf(Calendar.getInstance().getTimeInMillis());
    }

    public static String b() {
        return EncryptUtils.b(EncryptUtils.a(24) + String.valueOf(Calendar.getInstance().getTimeInMillis()));
    }
}
