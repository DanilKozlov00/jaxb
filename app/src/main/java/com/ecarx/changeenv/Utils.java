package com.ecarx.changeenv;

import com.ecarx.framework.AppPlugins;

/* JADX INFO: loaded from: classes.dex */
public class Utils {
    public static final String a = "persist.sys.tsp_env";

    public static boolean a(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            cls.getMethod("set", String.class, String.class).invoke(cls, str, str2);
            return true;
        } catch (Exception e) {
            AppPlugins.a(Utils.class.getName(), e);
            return false;
        }
    }

    public static String a(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Exception e) {
            AppPlugins.a(Utils.class.getName(), e);
            return null;
        }
    }
}
