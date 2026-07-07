package com.tencent.bugly.proguard;

import android.util.Log;
import ecarx.content.IntentHelper;
import java.util.Locale;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class an {
    public static String a = "CrashReportInfo";
    public static String b = "CrashReport";
    public static boolean c = false;

    private static String f(String str, Object... objArr) {
        if (str == null) {
            return IntentHelper.bB;
        }
        return (objArr == null || objArr.length == 0) ? str : String.format(Locale.US, str, objArr);
    }

    private static boolean a(int i, String str, Object... objArr) {
        if (!c) {
            return false;
        }
        String strF = f(str, objArr);
        switch (i) {
            case 0:
                Log.i(b, strF);
                return true;
            case 1:
                Log.d(b, strF);
                return true;
            case 2:
                Log.w(b, strF);
                return true;
            case 3:
                Log.e(b, strF);
                return true;
            case 4:
            default:
                return false;
            case 5:
                Log.i(a, strF);
                return true;
        }
    }

    private static boolean a(int i, Throwable th) {
        if (c) {
            return a(i, aq.a(th), new Object[0]);
        }
        return false;
    }

    public static boolean a(String str, Object... objArr) {
        return a(0, str, objArr);
    }

    public static boolean a(Class cls, String str, Object... objArr) {
        return a(0, String.format(Locale.US, "[%s] %s", cls.getSimpleName(), str), objArr);
    }

    public static boolean b(String str, Object... objArr) {
        return a(5, str, objArr);
    }

    public static boolean c(String str, Object... objArr) {
        return a(1, str, objArr);
    }

    public static boolean b(Class cls, String str, Object... objArr) {
        return a(1, String.format(Locale.US, "[%s] %s", cls.getSimpleName(), str), objArr);
    }

    public static boolean d(String str, Object... objArr) {
        return a(2, str, objArr);
    }

    public static boolean a(Throwable th) {
        return a(2, th);
    }

    public static boolean e(String str, Object... objArr) {
        return a(3, str, objArr);
    }

    public static boolean c(Class cls, String str, Object... objArr) {
        return a(3, String.format(Locale.US, "[%s] %s", cls.getSimpleName(), str), objArr);
    }

    public static boolean b(Throwable th) {
        return a(3, th);
    }
}
