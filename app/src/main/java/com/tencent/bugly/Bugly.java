package com.tencent.bugly;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.bugly.beta.Beta;
import com.tencent.bugly.crashreport.CrashReport;
import com.tencent.bugly.proguard.ad;
import com.tencent.bugly.proguard.ae;
import com.tencent.bugly.proguard.an;
import com.tencent.bugly.proguard.aq;
import java.util.Map;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class Bugly {
    private static boolean a;
    public static boolean enable = true;
    public static Context applicationContext = null;

    public static void init(Context context, String str, boolean z) {
        init(context, str, z, null);
    }

    public static synchronized void init(Context context, String str, boolean z, BuglyStrategy buglyStrategy) {
        if (!a) {
            a = true;
            applicationContext = aq.a(context);
            if (applicationContext == null) {
                Log.e(an.b, "init arg 'context' should not be null!");
            } else {
                b.a(CrashModule.getInstance());
                b.a(Beta.getInstance());
                b.a = enable;
                b.a(applicationContext, str, z, buglyStrategy);
            }
        }
    }

    public static synchronized String getAppChannel() {
        ae aeVarA;
        Map<String, byte[]> mapA;
        byte[] bArr;
        String str = null;
        synchronized (Bugly.class) {
            com.tencent.bugly.crashreport.common.info.a aVarB = com.tencent.bugly.crashreport.common.info.a.b();
            if (aVarB != null) {
                if (TextUtils.isEmpty(aVarB.r) && (aeVarA = ae.a()) != null && (mapA = aeVarA.a(556, (ad) null, true)) != null && (bArr = mapA.get("app_channel")) != null) {
                    str = new String(bArr);
                } else {
                    str = aVarB.r;
                }
            }
        }
        return str;
    }

    public static void setIsDevelopmentDevice(Context context, boolean z) {
        CrashReport.setIsDevelopmentDevice(context, z);
    }

    public static void setAppChannel(Context context, String str) {
        CrashReport.setAppChannel(context, str);
    }

    public static void setUserId(Context context, String str) {
        CrashReport.setUserId(context, str);
    }

    public static void setUserTag(Context context, int i) {
        CrashReport.setUserSceneTag(context, i);
    }

    public static void putUserData(Context context, String str, String str2) {
        CrashReport.putUserData(context, str, str2);
    }
}
