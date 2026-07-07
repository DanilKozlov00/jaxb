package com.tencent.bugly;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.bugly.proguard.ac;
import com.tencent.bugly.proguard.ad;
import com.tencent.bugly.proguard.ae;
import com.tencent.bugly.proguard.ak;
import com.tencent.bugly.proguard.an;
import com.tencent.bugly.proguard.ap;
import com.tencent.bugly.proguard.aq;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class b {
    public static boolean a = true;
    public static List<a> b = new ArrayList();
    public static boolean c;
    private static ae d;
    private static boolean e;

    private static boolean a(com.tencent.bugly.crashreport.common.info.a aVar) {
        String str;
        List<String> list = aVar.u;
        aVar.getClass();
        if ("".equals("")) {
            str = "bugly";
        } else {
            aVar.getClass();
            str = "";
        }
        if (list != null && list.contains(str)) {
            return true;
        }
        return false;
    }

    public static synchronized void a(Context context) {
        a(context, (BuglyStrategy) null);
    }

    public static synchronized void a(Context context, BuglyStrategy buglyStrategy) {
        if (e) {
            an.d("[init] initial Multi-times, ignore this.", new Object[0]);
        } else if (context == null) {
            Log.w(an.b, "[init] context of init() is null, check it.");
        } else {
            com.tencent.bugly.crashreport.common.info.a aVarA = com.tencent.bugly.crashreport.common.info.a.a(context);
            if (a(aVarA)) {
                a = false;
            } else {
                String strF = aVarA.f();
                if (strF == null) {
                    Log.e(an.b, "[init] meta data of BUGLY_APPID in AndroidManifest.xml should be set.");
                } else {
                    a(context, strF, aVarA.A, buglyStrategy);
                }
            }
        }
    }

    public static synchronized void a(Context context, String str, boolean z, BuglyStrategy buglyStrategy) {
        int i = 0;
        synchronized (b.class) {
            if (e) {
                an.d("[init] initial Multi-times, ignore this.", new Object[0]);
            } else if (context == null) {
                Log.w(an.b, "[init] context is null, check it.");
            } else if (str == null) {
                Log.e(an.b, "init arg 'crashReportAppID' should not be null!");
            } else {
                e = true;
                if (z) {
                    c = true;
                    an.c = true;
                    an.d("Bugly debug模式开启，请在发布时把isDebug关闭。 -- Running in debug model for 'isDebug' is enabled. Please disable it when you release.", new Object[0]);
                    an.e("--------------------------------------------------------------------------------------------", new Object[0]);
                    an.d("Bugly debug模式将有以下行为特性 -- The following list shows the behaviour of debug model: ", new Object[0]);
                    an.d("[1] 输出详细的Bugly SDK的Log -- More detailed log of Bugly SDK will be output to logcat;", new Object[0]);
                    an.d("[2] 每一条Crash都会被立即上报 -- Every crash caught by Bugly will be uploaded immediately.", new Object[0]);
                    an.d("[3] 自定义日志将会在Logcat中输出 -- Custom log will be output to logcat.", new Object[0]);
                    an.e("--------------------------------------------------------------------------------------------", new Object[0]);
                    an.b("[init] Open debug mode of Bugly.", new Object[0]);
                }
                an.a("[init] Bugly version: v%s", "2.6.5");
                an.a(" crash report start initializing...", new Object[0]);
                an.b("[init] Bugly start initializing...", new Object[0]);
                an.a("[init] Bugly complete version: v%s", "2.6.5(1.4.0)");
                Context contextA = aq.a(context);
                com.tencent.bugly.crashreport.common.info.a aVarA = com.tencent.bugly.crashreport.common.info.a.a(contextA);
                aVarA.t();
                ap.a(contextA);
                d = ae.a(contextA, b);
                ak.a(contextA);
                com.tencent.bugly.crashreport.common.strategy.a aVarA2 = com.tencent.bugly.crashreport.common.strategy.a.a(contextA, b);
                ac acVarA = ac.a(contextA);
                if (a(aVarA)) {
                    a = false;
                } else {
                    aVarA.a(str);
                    an.a("[param] Set APP ID:%s", str);
                    a(buglyStrategy, aVarA);
                    com.tencent.bugly.crashreport.biz.b.a(contextA, buglyStrategy);
                    while (true) {
                        int i2 = i;
                        if (i2 >= b.size()) {
                            break;
                        }
                        try {
                            if (acVarA.a(b.get(i2).id)) {
                                b.get(i2).init(contextA, z, buglyStrategy);
                            }
                        } catch (Throwable th) {
                            if (!an.a(th)) {
                                th.printStackTrace();
                            }
                        }
                        i = i2 + 1;
                    }
                    aVarA2.a(buglyStrategy != null ? buglyStrategy.getAppReportDelay() : 0L);
                    an.b("[init] Bugly initialization finished.", new Object[0]);
                }
            }
        }
    }

    private static void a(BuglyStrategy buglyStrategy, com.tencent.bugly.crashreport.common.info.a aVar) {
        String strSubstring;
        String strSubstring2;
        byte[] bArr;
        String str;
        String strSubstring3;
        if (buglyStrategy != null) {
            String appVersion = buglyStrategy.getAppVersion();
            if (!TextUtils.isEmpty(appVersion)) {
                if (appVersion.length() > 100) {
                    strSubstring3 = appVersion.substring(0, 100);
                    an.d("appVersion %s length is over limit %d substring to %s", appVersion, 100, strSubstring3);
                } else {
                    strSubstring3 = appVersion;
                }
                aVar.p = strSubstring3;
                an.a("[param] Set App version: %s", buglyStrategy.getAppVersion());
            }
            try {
                if (buglyStrategy.isReplaceOldChannel()) {
                    String appChannel = buglyStrategy.getAppChannel();
                    if (!TextUtils.isEmpty(appChannel)) {
                        if (appChannel.length() > 100) {
                            String strSubstring4 = appChannel.substring(0, 100);
                            an.d("appChannel %s length is over limit %d substring to %s", appChannel, 100, strSubstring4);
                            str = strSubstring4;
                        } else {
                            str = appChannel;
                        }
                        d.a(556, "app_channel", str.getBytes(), (ad) null, false);
                        aVar.r = str;
                    }
                } else {
                    Map<String, byte[]> mapA = d.a(556, (ad) null, true);
                    if (mapA != null && (bArr = mapA.get("app_channel")) != null) {
                        aVar.r = new String(bArr);
                    }
                }
                an.a("[param] Set App channel: %s", aVar.r);
            } catch (Exception e2) {
                if (c) {
                    e2.printStackTrace();
                }
            }
            String appPackageName = buglyStrategy.getAppPackageName();
            if (!TextUtils.isEmpty(appPackageName)) {
                if (appPackageName.length() > 100) {
                    strSubstring2 = appPackageName.substring(0, 100);
                    an.d("appPackageName %s length is over limit %d substring to %s", appPackageName, 100, strSubstring2);
                } else {
                    strSubstring2 = appPackageName;
                }
                aVar.d = strSubstring2;
                an.a("[param] Set App package: %s", buglyStrategy.getAppPackageName());
            }
            String deviceID = buglyStrategy.getDeviceID();
            if (deviceID != null) {
                if (deviceID.length() > 100) {
                    strSubstring = deviceID.substring(0, 100);
                    an.d("deviceId %s length is over limit %d substring to %s", deviceID, 100, strSubstring);
                } else {
                    strSubstring = deviceID;
                }
                aVar.c(strSubstring);
                an.a("[param] Set device ID: %s", strSubstring);
            }
            aVar.h = buglyStrategy.isUploadProcess();
            ap.a = buglyStrategy.isBuglyLogUpload();
        }
    }

    public static synchronized void a(a aVar) {
        if (!b.contains(aVar)) {
            b.add(aVar);
        }
    }
}
