package com.ecarx.config_plugin.utils.impl;

import com.ecarx.config_plugin.utils.config.Http;

/* JADX INFO: loaded from: classes.dex */
public class ConfigImplUtils {
    private static final String[] a = {"XE1115H"};

    public static String a() {
        return c() ? Http.Host.b : "api.xchanger.cn";
    }

    public static String b() {
        return SysApiImplUtils.c();
    }

    public static boolean c() {
        String strN = SysApiImplUtils.n();
        for (String str : a) {
            if (str.equalsIgnoreCase(strN)) {
                return true;
            }
        }
        return false;
    }
}
