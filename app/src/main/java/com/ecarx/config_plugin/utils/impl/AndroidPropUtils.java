package com.ecarx.config_plugin.utils.impl;

import android.content.res.Resources;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.ecarx.framework.AppPlugins;

/* JADX INFO: loaded from: classes.dex */
public class AndroidPropUtils {
    public static String a() {
        return "android";
    }

    public static String b() {
        return "ihu";
    }

    public static String c() {
        return Build.PRODUCT;
    }

    public static String d() {
        return Build.MANUFACTURER;
    }

    public static String e() {
        return Build.BRAND;
    }

    public static String f() {
        return Build.MODEL;
    }

    public static String g() {
        return Build.BOARD;
    }

    public static String h() {
        return Build.DEVICE;
    }

    public static String i() {
        return Build.ID;
    }

    public static String j() {
        return Build.DISPLAY;
    }

    public static String k() {
        return String.valueOf(Build.TIME);
    }

    public static String l() {
        return Build.VERSION.RELEASE;
    }

    public static String m() {
        return String.valueOf(Build.VERSION.SDK_INT);
    }

    private static DisplayMetrics r() {
        Display defaultDisplay = ((WindowManager) AppPlugins.a().getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        return displayMetrics;
    }

    public static String n() {
        DisplayMetrics displayMetricsR = r();
        return String.valueOf(displayMetricsR.heightPixels) + "x" + String.valueOf(displayMetricsR.widthPixels);
    }

    public static String o() {
        return String.valueOf(r().densityDpi);
    }

    public static String p() {
        Resources resources = AppPlugins.a().getResources();
        int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
        return identifier > 0 ? String.valueOf(resources.getDimensionPixelSize(identifier)) : "0";
    }

    public static String q() {
        Resources resources = AppPlugins.a().getResources();
        int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
        return identifier > 0 ? String.valueOf(resources.getDimensionPixelSize(identifier)) : "0";
    }
}
