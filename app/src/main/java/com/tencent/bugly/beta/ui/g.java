package com.tencent.bugly.beta.ui;

import android.app.Activity;
import android.app.ActivityManager;
import android.os.Build;
import android.support.v4.os.EnvironmentCompat;
import android.text.TextUtils;
import com.tencent.bugly.proguard.an;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class g {
    public static final Map<Integer, b> a = new ConcurrentHashMap();
    public static final Map<Integer, com.tencent.bugly.beta.global.d> b = new ConcurrentHashMap();
    public static final Map<Integer, com.tencent.bugly.beta.global.d> c = new ConcurrentHashMap();
    private static com.tencent.bugly.beta.global.d d;

    public static synchronized void a(b bVar, boolean z) {
        if (Build.VERSION.SDK_INT >= 14) {
            a(bVar, z, false, 5000L);
        } else {
            try {
                ActivityManager activityManager = (ActivityManager) com.tencent.bugly.beta.global.e.E.s.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
                if (activityManager != null) {
                    activityManager.getRunningTasks(1);
                    a(bVar, z, false, 5000L);
                }
            } catch (SecurityException e) {
                if (z) {
                    a(bVar, z, true, 0L);
                } else {
                    an.e("无法获取GET_TASK权限，将在通知栏提醒升级，如需弹窗提醒，请在AndroidManifest.xml中添加GET_TASKS权限：\n<uses-permission android:name=\"android.permission.GET_TASKS\" />\n", new Object[0]);
                    if (com.tencent.bugly.beta.upgrade.c.a.b != null && com.tencent.bugly.beta.upgrade.c.a.b.a != null) {
                        c.a.a(com.tencent.bugly.beta.upgrade.c.a.b.a, bVar);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00f8 A[Catch: all -> 0x0099, TryCatch #0 {, blocks: (B:5:0x0006, B:9:0x000e, B:11:0x0016, B:13:0x0025, B:15:0x0052, B:17:0x0058, B:19:0x0066, B:20:0x0091, B:25:0x009c, B:27:0x00ad, B:29:0x00b7, B:31:0x00c5, B:32:0x00f0, B:33:0x00f8, B:35:0x0126, B:37:0x012a, B:38:0x0130, B:39:0x0135, B:40:0x013b), top: B:42:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0126 A[Catch: all -> 0x0099, TryCatch #0 {, blocks: (B:5:0x0006, B:9:0x000e, B:11:0x0016, B:13:0x0025, B:15:0x0052, B:17:0x0058, B:19:0x0066, B:20:0x0091, B:25:0x009c, B:27:0x00ad, B:29:0x00b7, B:31:0x00c5, B:32:0x00f0, B:33:0x00f8, B:35:0x0126, B:37:0x012a, B:38:0x0130, B:39:0x0135, B:40:0x013b), top: B:42:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x013b A[Catch: all -> 0x0099, TRY_LEAVE, TryCatch #0 {, blocks: (B:5:0x0006, B:9:0x000e, B:11:0x0016, B:13:0x0025, B:15:0x0052, B:17:0x0058, B:19:0x0066, B:20:0x0091, B:25:0x009c, B:27:0x00ad, B:29:0x00b7, B:31:0x00c5, B:32:0x00f0, B:33:0x00f8, B:35:0x0126, B:37:0x012a, B:38:0x0130, B:39:0x0135, B:40:0x013b), top: B:42:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized void a(com.tencent.bugly.beta.ui.b r9, boolean r10, boolean r11, long r12) {
        /*
            Method dump skipped, instruction units count: 320
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.beta.ui.g.a(com.tencent.bugly.beta.ui.b, boolean, boolean, long):void");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0041 -> B:22:0x000d). Please report as a decompilation issue!!! */
    public static String a() {
        String className;
        List<ActivityManager.RunningTaskInfo> runningTasks;
        try {
        } catch (SecurityException e) {
            an.e("无法获取Activity信息，请在AndroidManifest.xml中添加GET_TASKS权限：\n<uses-permission android:name=\"android.permission.GET_TASKS\" />\n", new Object[0]);
        } catch (Exception e2) {
            if (!an.b(e2)) {
                e2.printStackTrace();
            }
        }
        if (Build.VERSION.SDK_INT >= 14) {
            className = com.tencent.bugly.crashreport.common.info.a.b().v;
        } else {
            ActivityManager activityManager = (ActivityManager) com.tencent.bugly.beta.global.e.E.s.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
            if (activityManager != null && (runningTasks = activityManager.getRunningTasks(1)) != null && !runningTasks.isEmpty()) {
                className = runningTasks.get(0).topActivity.getClassName();
            } else {
                className = null;
            }
        }
        return className;
    }

    public static synchronized boolean b() throws ClassNotFoundException {
        boolean z;
        Class<?> cls;
        String strA = a();
        if (strA == null || strA.equals("background") || strA.equals(EnvironmentCompat.MEDIA_UNKNOWN)) {
            z = false;
        } else {
            try {
                cls = Class.forName(strA);
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
                cls = null;
            }
            if (!com.tencent.bugly.beta.global.e.E.m.isEmpty()) {
                for (Class<? extends Activity> cls2 : com.tencent.bugly.beta.global.e.E.m) {
                    if (TextUtils.equals(cls2.getName(), strA) || (cls != null && cls2.isAssignableFrom(cls))) {
                        z = true;
                        break;
                    }
                }
                z = false;
            } else if (com.tencent.bugly.beta.global.e.E.n.isEmpty()) {
                z = true;
            } else {
                for (Class<? extends Activity> cls3 : com.tencent.bugly.beta.global.e.E.n) {
                    if (TextUtils.equals(cls3.getName(), strA) || (cls != null && cls3.isAssignableFrom(cls))) {
                        z = false;
                        break;
                    }
                }
                z = true;
            }
        }
        return z;
    }
}
