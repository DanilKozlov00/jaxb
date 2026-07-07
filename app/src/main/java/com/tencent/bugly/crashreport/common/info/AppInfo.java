package com.tencent.bugly.crashreport.common.info;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.support.v4.os.EnvironmentCompat;
import com.tencent.bugly.proguard.an;
import com.tencent.bugly.proguard.aq;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.io.ByteArrayInputStream;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.Principal;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class AppInfo {
    public static final String[] a = "@buglyAllChannel@".split(",");
    public static final String[] b = "@buglyAllChannelPriority@".split(",");
    private static ActivityManager c;

    public static String a(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return context.getPackageName();
        } catch (Throwable th) {
            if (!an.a(th)) {
                th.printStackTrace();
            }
            return "fail";
        }
    }

    public static PackageInfo b(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(a(context), 0);
        } catch (Throwable th) {
            if (!an.a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    public static boolean a(Context context, String str) {
        if (context == null || str == null || str.trim().length() <= 0) {
            return false;
        }
        try {
            String[] strArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions;
            if (strArr == null) {
                return false;
            }
            for (String str2 : strArr) {
                if (str.equals(str2)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            if (an.a(th)) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x005e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String a(android.content.Context r5, int r6) throws java.lang.Throwable {
        /*
            r0 = 0
            r2 = 0
            java.io.FileReader r1 = new java.io.FileReader     // Catch: java.lang.Throwable -> L43 java.lang.Throwable -> L5a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L43 java.lang.Throwable -> L5a
            r3.<init>()     // Catch: java.lang.Throwable -> L43 java.lang.Throwable -> L5a
            java.lang.String r4 = "/proc/"
            java.lang.StringBuilder r3 = r3.append(r4)     // Catch: java.lang.Throwable -> L43 java.lang.Throwable -> L5a
            java.lang.StringBuilder r3 = r3.append(r6)     // Catch: java.lang.Throwable -> L43 java.lang.Throwable -> L5a
            java.lang.String r4 = "/cmdline"
            java.lang.StringBuilder r3 = r3.append(r4)     // Catch: java.lang.Throwable -> L43 java.lang.Throwable -> L5a
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L43 java.lang.Throwable -> L5a
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L43 java.lang.Throwable -> L5a
            r2 = 512(0x200, float:7.17E-43)
            char[] r2 = new char[r2]     // Catch: java.lang.Throwable -> L66 java.lang.Throwable -> L68
            r1.read(r2)     // Catch: java.lang.Throwable -> L66 java.lang.Throwable -> L68
        L29:
            int r3 = r2.length     // Catch: java.lang.Throwable -> L66 java.lang.Throwable -> L68
            if (r0 >= r3) goto L30
            char r3 = r2[r0]     // Catch: java.lang.Throwable -> L66 java.lang.Throwable -> L68
            if (r3 != 0) goto L40
        L30:
            java.lang.String r3 = new java.lang.String     // Catch: java.lang.Throwable -> L66 java.lang.Throwable -> L68
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L66 java.lang.Throwable -> L68
            r2 = 0
            java.lang.String r0 = r3.substring(r2, r0)     // Catch: java.lang.Throwable -> L66 java.lang.Throwable -> L68
            if (r1 == 0) goto L3f
            r1.close()     // Catch: java.lang.Throwable -> L62
        L3f:
            return r0
        L40:
            int r0 = r0 + 1
            goto L29
        L43:
            r0 = move-exception
            r1 = r2
        L45:
            boolean r2 = com.tencent.bugly.proguard.an.a(r0)     // Catch: java.lang.Throwable -> L66
            if (r2 != 0) goto L4e
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L66
        L4e:
            java.lang.String r0 = java.lang.String.valueOf(r6)     // Catch: java.lang.Throwable -> L66
            if (r1 == 0) goto L3f
            r1.close()     // Catch: java.lang.Throwable -> L58
            goto L3f
        L58:
            r1 = move-exception
            goto L3f
        L5a:
            r0 = move-exception
            r1 = r2
        L5c:
            if (r1 == 0) goto L61
            r1.close()     // Catch: java.lang.Throwable -> L64
        L61:
            throw r0
        L62:
            r1 = move-exception
            goto L3f
        L64:
            r1 = move-exception
            goto L61
        L66:
            r0 = move-exception
            goto L5c
        L68:
            r0 = move-exception
            goto L45
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.crashreport.common.info.AppInfo.a(android.content.Context, int):java.lang.String");
    }

    public static String c(Context context) {
        CharSequence applicationLabel;
        if (context == null) {
            return null;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            if (packageManager == null || applicationInfo == null || (applicationLabel = packageManager.getApplicationLabel(applicationInfo)) == null) {
                return null;
            }
            return applicationLabel.toString();
        } catch (Throwable th) {
            if (an.a(th)) {
                return null;
            }
            th.printStackTrace();
            return null;
        }
    }

    public static Map<String, String> d(Context context) {
        HashMap map;
        if (context == null) {
            return null;
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo.metaData != null) {
                map = new HashMap();
                Object obj = applicationInfo.metaData.get("BUGLY_DISABLE");
                if (obj != null) {
                    map.put("BUGLY_DISABLE", obj.toString());
                }
                Object obj2 = applicationInfo.metaData.get("BUGLY_APPID");
                if (obj2 != null) {
                    map.put("BUGLY_APPID", obj2.toString());
                }
                Object obj3 = applicationInfo.metaData.get("BUGLY_APP_CHANNEL");
                if (obj3 != null) {
                    map.put("BUGLY_APP_CHANNEL", obj3.toString());
                }
                Object obj4 = applicationInfo.metaData.get("BUGLY_APP_VERSION");
                if (obj4 != null) {
                    map.put("BUGLY_APP_VERSION", obj4.toString());
                }
                Object obj5 = applicationInfo.metaData.get("BUGLY_ENABLE_DEBUG");
                if (obj5 != null) {
                    map.put("BUGLY_ENABLE_DEBUG", obj5.toString());
                }
                Object obj6 = applicationInfo.metaData.get("com.tencent.rdm.uuid");
                if (obj6 != null) {
                    map.put("com.tencent.rdm.uuid", obj6.toString());
                }
            } else {
                map = null;
            }
            return map;
        } catch (Throwable th) {
            if (an.a(th)) {
                return null;
            }
            th.printStackTrace();
            return null;
        }
    }

    public static List<String> a(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        try {
            String str = map.get("BUGLY_DISABLE");
            if (str == null || str.length() == 0) {
                return null;
            }
            String[] strArrSplit = str.split(",");
            for (int i = 0; i < strArrSplit.length; i++) {
                strArrSplit[i] = strArrSplit[i].trim();
            }
            return Arrays.asList(strArrSplit);
        } catch (Throwable th) {
            if (!an.a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    public static String a(byte[] bArr) {
        X509Certificate x509Certificate;
        StringBuilder sb = new StringBuilder();
        if (bArr != null && bArr.length > 0) {
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                if (certificateFactory != null && (x509Certificate = (X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArr))) != null) {
                    sb.append("Issuer|");
                    Principal issuerDN = x509Certificate.getIssuerDN();
                    if (issuerDN != null) {
                        sb.append(issuerDN.toString());
                    } else {
                        sb.append(EnvironmentCompat.MEDIA_UNKNOWN);
                    }
                    sb.append("\n");
                    sb.append("SerialNumber|");
                    BigInteger serialNumber = x509Certificate.getSerialNumber();
                    if (issuerDN != null) {
                        sb.append(serialNumber.toString(16));
                    } else {
                        sb.append(EnvironmentCompat.MEDIA_UNKNOWN);
                    }
                    sb.append("\n");
                    sb.append("NotBefore|");
                    Date notBefore = x509Certificate.getNotBefore();
                    if (issuerDN != null) {
                        sb.append(notBefore.toString());
                    } else {
                        sb.append(EnvironmentCompat.MEDIA_UNKNOWN);
                    }
                    sb.append("\n");
                    sb.append("NotAfter|");
                    Date notAfter = x509Certificate.getNotAfter();
                    if (issuerDN != null) {
                        sb.append(notAfter.toString());
                    } else {
                        sb.append(EnvironmentCompat.MEDIA_UNKNOWN);
                    }
                    sb.append("\n");
                    sb.append("SHA1|");
                    String strA = aq.a(MessageDigest.getInstance("SHA1").digest(x509Certificate.getEncoded()));
                    if (strA != null && strA.length() > 0) {
                        sb.append(strA.toString());
                    } else {
                        sb.append(EnvironmentCompat.MEDIA_UNKNOWN);
                    }
                    sb.append("\n");
                    sb.append("MD5|");
                    String strA2 = aq.a(MessageDigest.getInstance("MD5").digest(x509Certificate.getEncoded()));
                    if (strA2 != null && strA2.length() > 0) {
                        sb.append(strA2.toString());
                    } else {
                        sb.append(EnvironmentCompat.MEDIA_UNKNOWN);
                    }
                }
                return null;
            } catch (CertificateException e) {
                if (!an.a(e)) {
                    e.printStackTrace();
                }
            } catch (Throwable th) {
                if (!an.a(th)) {
                    th.printStackTrace();
                }
            }
        }
        if (sb.length() == 0) {
            return EnvironmentCompat.MEDIA_UNKNOWN;
        }
        return sb.toString();
    }

    public static String e(Context context) {
        Signature[] signatureArr;
        String strA = a(context);
        if (strA == null) {
            return null;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(strA, 64);
            if (packageInfo == null || (signatureArr = packageInfo.signatures) == null || signatureArr.length == 0) {
                return null;
            }
            return a(packageInfo.signatures[0].toByteArray());
        } catch (PackageManager.NameNotFoundException e) {
            return null;
        }
    }

    public static boolean f(Context context) {
        if (context == null) {
            return false;
        }
        if (c == null) {
            c = (ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        }
        try {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            c.getMemoryInfo(memoryInfo);
            if (!memoryInfo.lowMemory) {
                return false;
            }
            an.c("Memory is low.", new Object[0]);
            return true;
        } catch (Throwable th) {
            if (!an.a(th)) {
                th.printStackTrace();
            }
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0086 A[PHI: r0 r1
  0x0086: PHI (r0v4 java.lang.String) = (r0v0 java.lang.String), (r0v5 java.lang.String) binds: [B:7:0x003f, B:9:0x0079] A[DONT_GENERATE, DONT_INLINE]
  0x0086: PHI (r1v7 'e' ??) = (r1v12 'e' ?? I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), (r1v13 'e' ??) binds: [B:7:0x003f, B:9:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.Properties] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String h(android.content.Context r5) {
        /*
            java.lang.String r0 = ""
            java.lang.String r1 = "DENGTA_META"
            android.content.SharedPreferences r2 = com.tencent.bugly.proguard.aq.a(r1, r5)
            r1 = 0
            java.lang.String r3 = "key_channelpath"
            java.lang.String r4 = ""
            java.lang.String r2 = r2.getString(r3, r4)     // Catch: java.lang.Exception -> L91 java.lang.Throwable -> La6
            boolean r3 = com.tencent.bugly.proguard.aq.a(r2)     // Catch: java.lang.Exception -> L91 java.lang.Throwable -> La6
            if (r3 == 0) goto L1e
            java.lang.String r2 = "channel.ini"
        L1e:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L91 java.lang.Throwable -> La6
            r3.<init>()     // Catch: java.lang.Exception -> L91 java.lang.Throwable -> La6
            java.lang.String r4 = "[AppInfo] Beacon channel file path: "
            java.lang.StringBuilder r3 = r3.append(r4)     // Catch: java.lang.Exception -> L91 java.lang.Throwable -> La6
            java.lang.StringBuilder r3 = r3.append(r2)     // Catch: java.lang.Exception -> L91 java.lang.Throwable -> La6
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Exception -> L91 java.lang.Throwable -> La6
            r4 = 0
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: java.lang.Exception -> L91 java.lang.Throwable -> La6
            com.tencent.bugly.proguard.an.a(r3, r4)     // Catch: java.lang.Exception -> L91 java.lang.Throwable -> La6
            java.lang.String r3 = ""
            boolean r3 = r2.equals(r3)     // Catch: java.lang.Exception -> L91 java.lang.Throwable -> La6
            if (r3 != 0) goto L86
            android.content.res.AssetManager r3 = r5.getAssets()     // Catch: java.lang.Exception -> L91 java.lang.Throwable -> La6
            java.io.InputStream r1 = r3.open(r2)     // Catch: java.lang.Exception -> L91 java.lang.Throwable -> La6
            java.util.Properties r2 = new java.util.Properties     // Catch: java.lang.Exception -> L91 java.lang.Throwable -> La6
            r2.<init>()     // Catch: java.lang.Exception -> L91 java.lang.Throwable -> La6
            r2.load(r1)     // Catch: java.lang.Exception -> L91 java.lang.Throwable -> La6
            java.lang.String r3 = "CHANNEL"
            java.lang.String r4 = ""
            java.lang.String r0 = r2.getProperty(r3, r4)     // Catch: java.lang.Exception -> L91 java.lang.Throwable -> La6
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L91 java.lang.Throwable -> La6
            r2.<init>()     // Catch: java.lang.Exception -> L91 java.lang.Throwable -> La6
            java.lang.String r3 = "[AppInfo] Beacon channel read from assert: "
            java.lang.StringBuilder r2 = r2.append(r3)     // Catch: java.lang.Exception -> L91 java.lang.Throwable -> La6
            java.lang.StringBuilder r2 = r2.append(r0)     // Catch: java.lang.Exception -> L91 java.lang.Throwable -> La6
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> L91 java.lang.Throwable -> La6
            r3 = 0
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Exception -> L91 java.lang.Throwable -> La6
            com.tencent.bugly.proguard.an.a(r2, r3)     // Catch: java.lang.Exception -> L91 java.lang.Throwable -> La6
            boolean r2 = com.tencent.bugly.proguard.aq.a(r0)     // Catch: java.lang.Exception -> L91 java.lang.Throwable -> La6
            if (r2 != 0) goto L86
            if (r1 == 0) goto L80
            r1.close()     // Catch: java.io.IOException -> L81
        L80:
            return r0
        L81:
            r1 = move-exception
            com.tencent.bugly.proguard.an.a(r1)
            goto L80
        L86:
            if (r1 == 0) goto L80
            r1.close()     // Catch: java.io.IOException -> L8c
            goto L80
        L8c:
            r1 = move-exception
            com.tencent.bugly.proguard.an.a(r1)
            goto L80
        L91:
            r2 = move-exception
            java.lang.String r2 = "[AppInfo] Failed to get get beacon channel"
            r3 = 0
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> La6
            com.tencent.bugly.proguard.an.d(r2, r3)     // Catch: java.lang.Throwable -> La6
            if (r1 == 0) goto L80
            r1.close()     // Catch: java.io.IOException -> La1
            goto L80
        La1:
            r1 = move-exception
            com.tencent.bugly.proguard.an.a(r1)
            goto L80
        La6:
            r0 = move-exception
            if (r1 == 0) goto Lac
            r1.close()     // Catch: java.io.IOException -> Lad
        Lac:
            throw r0
        Lad:
            r1 = move-exception
            com.tencent.bugly.proguard.an.a(r1)
            goto Lac
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.crashreport.common.info.AppInfo.h(android.content.Context):java.lang.String");
    }

    private static String i(Context context) {
        try {
            Object obj = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.get("CHANNEL_DENGTA");
            if (obj == null) {
                return "";
            }
            return obj.toString();
        } catch (Throwable th) {
            an.d("[AppInfo] Failed to read beacon channel from manifest.", new Object[0]);
            an.a(th);
            return "";
        }
    }

    public static String g(Context context) {
        if (context == null) {
            return "";
        }
        String strH = h(context);
        if (aq.a(strH)) {
            return i(context);
        }
        return strH;
    }
}
