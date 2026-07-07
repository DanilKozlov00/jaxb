package com.tencent.bugly.crashreport.biz;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.os.EnvironmentCompat;
import com.tencent.bugly.BuglyStrategy;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.proguard.am;
import com.tencent.bugly.proguard.an;
import com.tencent.bugly.proguard.aq;
import java.util.List;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class b {
    public static boolean a;
    public static a b;
    private static int g;
    private static long h;
    private static long i;
    private static int c = 10;
    private static long d = 300000;
    private static long e = 30000;
    private static long f = 0;
    private static long j = 0;
    private static Application.ActivityLifecycleCallbacks k = null;
    private static Class<?> l = null;
    private static boolean m = true;

    static /* synthetic */ int g() {
        int i2 = g;
        g = i2 + 1;
        return i2;
    }

    private static void m() {
        com.tencent.bugly.crashreport.common.info.a aVarB = com.tencent.bugly.crashreport.common.info.a.b();
        if (aVarB != null) {
            String className = null;
            boolean z = false;
            for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                if (stackTraceElement.getMethodName().equals("onCreate")) {
                    className = stackTraceElement.getClassName();
                }
                if (stackTraceElement.getClassName().equals("android.app.Activity")) {
                    z = true;
                }
            }
            if (className != null) {
                if (z) {
                    aVarB.a(true);
                } else {
                    className = "background";
                }
            } else {
                className = EnvironmentCompat.MEDIA_UNKNOWN;
            }
            aVarB.v = className;
        }
    }

    private static boolean b(Context context) {
        com.tencent.bugly.crashreport.common.info.a aVarA = com.tencent.bugly.crashreport.common.info.a.a(context);
        List<UserInfoBean> listA = b.a(aVarA.e);
        if (listA == null) {
            return true;
        }
        for (int i2 = 0; i2 < listA.size(); i2++) {
            UserInfoBean userInfoBean = listA.get(i2);
            if (userInfoBean.n.equals(aVarA.p) && userInfoBean.b == 1) {
                long jB = aq.b();
                if (jB <= 0) {
                    return true;
                }
                if (userInfoBean.e >= jB) {
                    if (userInfoBean.f > 0) {
                        return false;
                    }
                    b.b();
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Context context, BuglyStrategy buglyStrategy) {
        boolean zRecordUserInfoOnceADay;
        boolean z = false;
        boolean zIsEnableUserInfo = true;
        if (buglyStrategy != null) {
            zRecordUserInfoOnceADay = buglyStrategy.recordUserInfoOnceADay();
            zIsEnableUserInfo = buglyStrategy.isEnableUserInfo();
        } else {
            zRecordUserInfoOnceADay = false;
        }
        if (!zRecordUserInfoOnceADay) {
            z = zIsEnableUserInfo;
        } else if (!b(context)) {
            return;
        }
        m();
        if (z) {
            c(context);
        }
        if (m) {
            n();
            b.a();
            b.b(21600000L);
        }
    }

    public static void a(final Context context, final BuglyStrategy buglyStrategy) {
        long appReportDelay;
        if (!a) {
            m = com.tencent.bugly.crashreport.common.info.a.a(context).h;
            b = new a(context, m);
            a = true;
            if (buglyStrategy != null) {
                l = buglyStrategy.getUserInfoActivity();
                appReportDelay = buglyStrategy.getAppReportDelay();
            } else {
                appReportDelay = 0;
            }
            if (appReportDelay <= 0) {
                c(context, buglyStrategy);
            } else {
                am.a().a(new Runnable() { // from class: com.tencent.bugly.crashreport.biz.b.1
                    @Override // java.lang.Runnable
                    public void run() {
                        b.c(context, buglyStrategy);
                    }
                }, appReportDelay);
            }
        }
    }

    public static void a(long j2) {
        if (j2 < 0) {
            j2 = com.tencent.bugly.crashreport.common.strategy.a.a().c().q;
        }
        f = j2;
    }

    public static void a(StrategyBean strategyBean, boolean z) {
        if (b != null && !z) {
            b.b();
        }
        if (strategyBean != null) {
            if (strategyBean.q > 0) {
                e = strategyBean.q;
            }
            if (strategyBean.w > 0) {
                c = strategyBean.w;
            }
            if (strategyBean.x > 0) {
                d = strategyBean.x;
            }
        }
    }

    private static void n() {
        i = System.currentTimeMillis();
        b.a(1, false, 0L);
        an.a("[session] launch app, new start", new Object[0]);
    }

    public static void a() {
        if (b != null) {
            b.a(2, false, 0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(String str, String str2) {
        return aq.a() + "  " + str + "  " + str2 + "\n";
    }

    @TargetApi(14)
    private static void c(Context context) {
        Application application = null;
        if (Build.VERSION.SDK_INT >= 14) {
            if (context.getApplicationContext() instanceof Application) {
                application = (Application) context.getApplicationContext();
            }
            if (application != null) {
                try {
                    if (k == null) {
                        k = new Application.ActivityLifecycleCallbacks() { // from class: com.tencent.bugly.crashreport.biz.b.2
                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public void onActivityStopped(Activity activity) {
                            }

                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public void onActivityStarted(Activity activity) {
                            }

                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                            }

                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public void onActivityResumed(Activity activity) {
                                String name = EnvironmentCompat.MEDIA_UNKNOWN;
                                if (activity != null) {
                                    name = activity.getClass().getName();
                                }
                                if (b.l == null || b.l.getName().equals(name)) {
                                    an.c(">>> %s onResumed <<<", name);
                                    com.tencent.bugly.crashreport.common.info.a aVarB = com.tencent.bugly.crashreport.common.info.a.b();
                                    if (aVarB != null) {
                                        aVarB.K.add(b.b(name, "onResumed"));
                                        aVarB.a(true);
                                        aVarB.v = name;
                                        aVarB.w = System.currentTimeMillis();
                                        aVarB.z = aVarB.w - b.i;
                                        long j2 = aVarB.w - b.h;
                                        if (j2 > (b.f > 0 ? b.f : b.e)) {
                                            aVarB.d();
                                            b.g();
                                            an.a("[session] launch app one times (app in background %d seconds and over %d seconds)", Long.valueOf(j2 / 1000), Long.valueOf(b.e / 1000));
                                            if (b.g % b.c == 0) {
                                                b.b.a(4, b.m, 0L);
                                                return;
                                            }
                                            b.b.a(4, false, 0L);
                                            long jCurrentTimeMillis = System.currentTimeMillis();
                                            if (jCurrentTimeMillis - b.j > b.d) {
                                                long unused = b.j = jCurrentTimeMillis;
                                                an.a("add a timer to upload hot start user info", new Object[0]);
                                                if (b.m) {
                                                    b.b.a(b.d);
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public void onActivityPaused(Activity activity) {
                                String name = EnvironmentCompat.MEDIA_UNKNOWN;
                                if (activity != null) {
                                    name = activity.getClass().getName();
                                }
                                if (b.l == null || b.l.getName().equals(name)) {
                                    an.c(">>> %s onPaused <<<", name);
                                    com.tencent.bugly.crashreport.common.info.a aVarB = com.tencent.bugly.crashreport.common.info.a.b();
                                    if (aVarB != null) {
                                        aVarB.K.add(b.b(name, "onPaused"));
                                        aVarB.a(false);
                                        aVarB.x = System.currentTimeMillis();
                                        aVarB.y = aVarB.x - aVarB.w;
                                        long unused = b.h = aVarB.x;
                                        if (aVarB.y < 0) {
                                            aVarB.y = 0L;
                                        }
                                        if (activity != null) {
                                            aVarB.v = "background";
                                        } else {
                                            aVarB.v = EnvironmentCompat.MEDIA_UNKNOWN;
                                        }
                                    }
                                }
                            }

                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public void onActivityDestroyed(Activity activity) {
                                String name = EnvironmentCompat.MEDIA_UNKNOWN;
                                if (activity != null) {
                                    name = activity.getClass().getName();
                                }
                                if (b.l == null || b.l.getName().equals(name)) {
                                    an.c(">>> %s onDestroyed <<<", name);
                                    com.tencent.bugly.crashreport.common.info.a aVarB = com.tencent.bugly.crashreport.common.info.a.b();
                                    if (aVarB != null) {
                                        aVarB.K.add(b.b(name, "onDestroyed"));
                                    }
                                }
                            }

                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public void onActivityCreated(Activity activity, Bundle bundle) {
                                String name = EnvironmentCompat.MEDIA_UNKNOWN;
                                if (activity != null) {
                                    name = activity.getClass().getName();
                                }
                                if (b.l == null || b.l.getName().equals(name)) {
                                    an.c(">>> %s onCreated <<<", name);
                                    com.tencent.bugly.crashreport.common.info.a aVarB = com.tencent.bugly.crashreport.common.info.a.b();
                                    if (aVarB != null) {
                                        aVarB.K.add(b.b(name, "onCreated"));
                                    }
                                }
                            }
                        };
                    }
                    application.registerActivityLifecycleCallbacks(k);
                } catch (Exception e2) {
                    if (!an.a(e2)) {
                        e2.printStackTrace();
                    }
                }
            }
        }
    }

    @TargetApi(14)
    private static void d(Context context) {
        Application application = null;
        if (Build.VERSION.SDK_INT >= 14) {
            if (context.getApplicationContext() instanceof Application) {
                application = (Application) context.getApplicationContext();
            }
            if (application != null) {
                try {
                    if (k != null) {
                        application.unregisterActivityLifecycleCallbacks(k);
                    }
                } catch (Exception e2) {
                    if (!an.a(e2)) {
                        e2.printStackTrace();
                    }
                }
            }
        }
    }

    public static void a(Context context) {
        if (a && context != null) {
            d(context);
            a = false;
        }
    }
}
