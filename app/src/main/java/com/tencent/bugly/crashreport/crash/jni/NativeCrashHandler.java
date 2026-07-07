package com.tencent.bugly.crashreport.crash.jni;

import android.annotation.SuppressLint;
import android.content.Context;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import com.tencent.bugly.crashreport.crash.c;
import com.tencent.bugly.proguard.am;
import com.tencent.bugly.proguard.an;
import com.tencent.bugly.proguard.aq;
import java.io.File;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class NativeCrashHandler implements com.tencent.bugly.crashreport.a {
    private static NativeCrashHandler a;
    private static boolean l = false;
    private static boolean m = false;
    private static boolean o = true;
    private final Context b;
    private final com.tencent.bugly.crashreport.common.info.a c;
    private final am d;
    private NativeExceptionHandler e;
    private String f;
    private final boolean g;
    private boolean h = false;
    private boolean i = false;
    private boolean j = false;
    private boolean k = false;
    private com.tencent.bugly.crashreport.crash.b n;

    protected native boolean appendNativeLog(String str, String str2, String str3);

    protected native boolean appendWholeNativeLog(String str);

    protected native String getNativeKeyValueList();

    protected native String getNativeLog();

    protected native boolean putNativeKeyValue(String str, String str2);

    protected native String regist(String str, boolean z, int i);

    protected native String removeNativeKeyValue(String str);

    protected native void setNativeInfo(int i, String str);

    protected native void testCrash();

    protected native String unregist();

    private static void a(String str) {
        an.c("[Native] Check extra jni for Bugly NDK v%s", str);
        String strReplace = "2.1.1".replace(".", "");
        String strReplace2 = "2.3.0".replace(".", "");
        String strReplace3 = str.replace(".", "");
        if (strReplace3.length() == 2) {
            strReplace3 = strReplace3 + "0";
        } else if (strReplace3.length() == 1) {
            strReplace3 = strReplace3 + "00";
        }
        try {
            if (Integer.parseInt(strReplace3) >= Integer.parseInt(strReplace)) {
                l = true;
            }
            if (Integer.parseInt(strReplace3) >= Integer.parseInt(strReplace2)) {
                m = true;
            }
        } catch (Throwable th) {
        }
        if (m) {
            an.a("[Native] Info setting jni can be accessed.", new Object[0]);
        } else {
            an.d("[Native] Info setting jni can not be accessed.", new Object[0]);
        }
        if (l) {
            an.a("[Native] Extra jni can be accessed.", new Object[0]);
        } else {
            an.d("[Native] Extra jni can not be accessed.", new Object[0]);
        }
    }

    @SuppressLint({"SdCardPath"})
    protected NativeCrashHandler(Context context, com.tencent.bugly.crashreport.common.info.a aVar, com.tencent.bugly.crashreport.crash.b bVar, com.tencent.bugly.crashreport.common.strategy.a aVar2, am amVar, boolean z, String str) {
        this.b = aq.a(context);
        try {
            if (aq.a(str)) {
                str = context.getDir("bugly", 0).getAbsolutePath();
            }
        } catch (Throwable th) {
            str = "/data/data/" + com.tencent.bugly.crashreport.common.info.a.a(context).d + "/app_bugly";
        }
        this.n = bVar;
        this.f = str;
        this.c = aVar;
        this.d = amVar;
        this.g = z;
        this.e = new a(context, aVar, bVar, com.tencent.bugly.crashreport.common.strategy.a.a());
    }

    public static synchronized NativeCrashHandler getInstance(Context context, com.tencent.bugly.crashreport.common.info.a aVar, com.tencent.bugly.crashreport.crash.b bVar, com.tencent.bugly.crashreport.common.strategy.a aVar2, am amVar, boolean z, String str) {
        if (a == null) {
            a = new NativeCrashHandler(context, aVar, bVar, aVar2, amVar, z, str);
        }
        return a;
    }

    public static synchronized NativeCrashHandler getInstance() {
        return a;
    }

    public synchronized String getDumpFilePath() {
        return this.f;
    }

    public synchronized void setDumpFilePath(String str) {
        this.f = str;
    }

    public static void setShouldHandleInJava(boolean z) {
        o = z;
        if (a != null) {
            a.a(999, "" + z);
        }
    }

    public static boolean isShouldHandleInJava() {
        return o;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0041 A[Catch: all -> 0x0048, TRY_LEAVE, TryCatch #1 {, blocks: (B:4:0x0002, B:6:0x0006, B:9:0x0011, B:11:0x0015, B:13:0x001e, B:17:0x0041, B:22:0x004b, B:24:0x004f, B:27:0x0083, B:29:0x0099, B:31:0x00db, B:33:0x0101, B:34:0x010c, B:37:0x012c, B:16:0x0038), top: B:45:0x0002, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected synchronized void a(boolean r10) {
        /*
            Method dump skipped, instruction units count: 338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.crashreport.crash.jni.NativeCrashHandler.a(boolean):void");
    }

    public synchronized void startNativeMonitor() {
        if (this.i || this.h) {
            a(this.g);
        } else {
            String string = "Bugly";
            boolean z = !aq.a(this.c.s);
            if (c.b) {
                this.i = a(z ? this.c.s : "Bugly-rqd", z);
                if (!this.i && !z) {
                    this.h = a("NativeRQD", false);
                }
            } else {
                String str = this.c.s;
                if (z) {
                    string = str;
                } else {
                    this.c.getClass();
                    if ("".length() > 0) {
                        this.c.getClass();
                        if (!"".contains("@")) {
                            StringBuilder sbAppend = new StringBuilder().append("Bugly").append("-");
                            this.c.getClass();
                            string = sbAppend.append("").toString();
                        }
                    }
                }
                this.i = a(string, z);
            }
            if (this.i || this.h) {
                a(this.g);
                if (l) {
                    setNativeAppVersion(this.c.p);
                    setNativeAppChannel(this.c.r);
                    setNativeAppPackage(this.c.d);
                    setNativeUserId(this.c.g());
                    setNativeIsAppForeground(this.c.a());
                    setNativeLaunchTime(this.c.a);
                }
            }
        }
    }

    public void checkUploadRecordCrash() {
        this.d.a(new Runnable() { // from class: com.tencent.bugly.crashreport.crash.jni.NativeCrashHandler.1
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                if (aq.a(NativeCrashHandler.this.b, "native_record_lock", 10000L)) {
                    if (!NativeCrashHandler.o) {
                        NativeCrashHandler.this.a(999, "false");
                    }
                    CrashDetailBean crashDetailBeanA = b.a(NativeCrashHandler.this.b, NativeCrashHandler.this.f, NativeCrashHandler.this.e);
                    if (crashDetailBeanA != null) {
                        an.a("[Native] Get crash from native record.", new Object[0]);
                        if (!NativeCrashHandler.this.n.a(crashDetailBeanA)) {
                            NativeCrashHandler.this.n.a(crashDetailBeanA, 3000L, false);
                        }
                        b.a(false, NativeCrashHandler.this.f);
                    }
                    NativeCrashHandler.this.b();
                    aq.c(NativeCrashHandler.this.b, "native_record_lock");
                    return;
                }
                an.a("[Native] Failed to lock file for handling native crash record.", new Object[0]);
            }
        });
    }

    private boolean a(String str, boolean z) {
        boolean z2;
        try {
            an.a("[Native] Trying to load so: %s", str);
            if (z) {
                System.load(str);
            } else {
                System.loadLibrary(str);
            }
        } catch (Throwable th) {
            th = th;
            z2 = false;
        }
        try {
            an.a("[Native] Successfully loaded SO: %s", str);
            return true;
        } catch (Throwable th2) {
            th = th2;
            z2 = true;
            an.d(th.getMessage(), new Object[0]);
            an.d("[Native] Failed to load so: %s", str);
            return z2;
        }
    }

    protected synchronized void a() {
        if (!this.j) {
            an.d("[Native] Native crash report has already unregistered.", new Object[0]);
        } else {
            try {
                if (unregist() != null) {
                    an.a("[Native] Successfully closed native crash report.", new Object[0]);
                    this.j = false;
                }
            } catch (Throwable th) {
                an.c("[Native] Failed to close native crash report.", new Object[0]);
            }
            try {
                aq.a("com.tencent.feedback.eup.jni.NativeExceptionUpload", "enableHandler", null, new Class[]{Boolean.TYPE}, new Object[]{false});
                this.j = false;
                an.a("[Native] Successfully closed native crash report.", new Object[0]);
            } catch (Throwable th2) {
                an.c("[Native] Failed to close native crash report.", new Object[0]);
                this.i = false;
                this.h = false;
            }
        }
    }

    public void testNativeCrash() {
        if (!this.i) {
            an.d("[Native] Bugly SO file has not been load.", new Object[0]);
        } else {
            testCrash();
        }
    }

    public void testNativeCrash(boolean z, boolean z2, boolean z3) {
        a(16, "" + z);
        a(17, "" + z2);
        a(18, "" + z3);
        testNativeCrash();
    }

    public NativeExceptionHandler getNativeExceptionHandler() {
        return this.e;
    }

    protected void b() {
        long jB = aq.b() - c.g;
        long jB2 = 86400000 + aq.b();
        File file = new File(this.f);
        if (file.exists() && file.isDirectory()) {
            try {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                    int i = 0;
                    int i2 = 0;
                    for (File file2 : fileArrListFiles) {
                        long jLastModified = file2.lastModified();
                        if (jLastModified < jB || jLastModified >= jB2) {
                            an.a("[Native] Delete record file: %s", file2.getAbsolutePath());
                            i2++;
                            if (file2.delete()) {
                                i++;
                            }
                        }
                    }
                    an.c("[Native] Number of record files overdue: %d, has deleted: %d", Integer.valueOf(i2), Integer.valueOf(i));
                }
            } catch (Throwable th) {
                an.a(th);
            }
        }
    }

    public void removeEmptyNativeRecordFiles() {
        b.d(this.f);
    }

    protected synchronized void b(boolean z) {
        if (z) {
            startNativeMonitor();
        } else {
            a();
        }
    }

    public synchronized boolean isUserOpened() {
        return this.k;
    }

    private synchronized void c(boolean z) {
        if (this.k != z) {
            an.a("user change native %b", Boolean.valueOf(z));
            this.k = z;
        }
    }

    public synchronized void setUserOpened(boolean z) {
        boolean z2 = true;
        synchronized (this) {
            c(z);
            boolean zIsUserOpened = isUserOpened();
            com.tencent.bugly.crashreport.common.strategy.a aVarA = com.tencent.bugly.crashreport.common.strategy.a.a();
            if (aVarA == null) {
                z2 = zIsUserOpened;
            } else if (!zIsUserOpened || !aVarA.c().g) {
                z2 = false;
            }
            if (z2 != this.j) {
                an.a("native changed to %b", Boolean.valueOf(z2));
                b(z2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031 A[Catch: all -> 0x0048, TRY_LEAVE, TryCatch #0 {, blocks: (B:5:0x0005, B:7:0x000b, B:8:0x001d, B:10:0x0029, B:12:0x002d, B:14:0x0031), top: B:21:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void onStrategyChanged(com.tencent.bugly.crashreport.common.strategy.StrategyBean r7) {
        /*
            r6 = this;
            r0 = 1
            r1 = 0
            monitor-enter(r6)
            if (r7 == 0) goto L1d
            boolean r2 = r7.g     // Catch: java.lang.Throwable -> L48
            boolean r3 = r6.j     // Catch: java.lang.Throwable -> L48
            if (r2 == r3) goto L1d
            java.lang.String r2 = "server native changed to %b"
            r3 = 1
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L48
            r4 = 0
            boolean r5 = r7.g     // Catch: java.lang.Throwable -> L48
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)     // Catch: java.lang.Throwable -> L48
            r3[r4] = r5     // Catch: java.lang.Throwable -> L48
            com.tencent.bugly.proguard.an.d(r2, r3)     // Catch: java.lang.Throwable -> L48
        L1d:
            com.tencent.bugly.crashreport.common.strategy.a r2 = com.tencent.bugly.crashreport.common.strategy.a.a()     // Catch: java.lang.Throwable -> L48
            com.tencent.bugly.crashreport.common.strategy.StrategyBean r2 = r2.c()     // Catch: java.lang.Throwable -> L48
            boolean r2 = r2.g     // Catch: java.lang.Throwable -> L48
            if (r2 == 0) goto L46
            boolean r2 = r6.k     // Catch: java.lang.Throwable -> L48
            if (r2 == 0) goto L46
        L2d:
            boolean r1 = r6.j     // Catch: java.lang.Throwable -> L48
            if (r0 == r1) goto L44
            java.lang.String r1 = "native changed to %b"
            r2 = 1
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L48
            r3 = 0
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L48
            r2[r3] = r4     // Catch: java.lang.Throwable -> L48
            com.tencent.bugly.proguard.an.a(r1, r2)     // Catch: java.lang.Throwable -> L48
            r6.b(r0)     // Catch: java.lang.Throwable -> L48
        L44:
            monitor-exit(r6)
            return
        L46:
            r0 = r1
            goto L2d
        L48:
            r0 = move-exception
            monitor-exit(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.crashreport.crash.jni.NativeCrashHandler.onStrategyChanged(com.tencent.bugly.crashreport.common.strategy.StrategyBean):void");
    }

    @Override // com.tencent.bugly.crashreport.a
    public boolean appendLogToNative(String str, String str2, String str3) {
        if ((!this.h && !this.i) || !l || str == null || str2 == null || str3 == null) {
            return false;
        }
        try {
            if (this.i) {
                return appendNativeLog(str, str2, str3);
            }
            Boolean bool = (Boolean) aq.a("com.tencent.feedback.eup.jni.NativeExceptionUpload", "appendNativeLog", null, new Class[]{String.class, String.class, String.class}, new Object[]{str, str2, str3});
            return bool != null ? bool.booleanValue() : false;
        } catch (UnsatisfiedLinkError e) {
            l = false;
            return false;
        } catch (Throwable th) {
            if (an.a(th)) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }

    @Override // com.tencent.bugly.crashreport.a
    public String getLogFromNative() {
        String nativeLog;
        if ((this.h || this.i) && l) {
            try {
                if (this.i) {
                    nativeLog = getNativeLog();
                } else {
                    nativeLog = (String) aq.a("com.tencent.feedback.eup.jni.NativeExceptionUpload", "getNativeLog", null, null, null);
                }
                return nativeLog;
            } catch (UnsatisfiedLinkError e) {
                l = false;
                return null;
            } catch (Throwable th) {
                if (!an.a(th)) {
                    th.printStackTrace();
                }
                return null;
            }
        }
        return null;
    }

    public boolean putKeyValueToNative(String str, String str2) {
        if ((!this.h && !this.i) || !l || str == null || str2 == null) {
            return false;
        }
        try {
            if (this.i) {
                return putNativeKeyValue(str, str2);
            }
            Boolean bool = (Boolean) aq.a("com.tencent.feedback.eup.jni.NativeExceptionUpload", "putNativeKeyValue", null, new Class[]{String.class, String.class}, new Object[]{str, str2});
            return bool != null ? bool.booleanValue() : false;
        } catch (UnsatisfiedLinkError e) {
            l = false;
            return false;
        } catch (Throwable th) {
            if (an.a(th)) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(int i, String str) {
        if (!this.i || !m) {
            return false;
        }
        try {
            setNativeInfo(i, str);
            return true;
        } catch (UnsatisfiedLinkError e) {
            m = false;
            return false;
        } catch (Throwable th) {
            if (an.a(th)) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }

    public boolean filterSigabrtSysLog() {
        return a(998, "true");
    }

    public boolean setNativeAppVersion(String str) {
        return a(10, str);
    }

    public boolean setNativeAppChannel(String str) {
        return a(12, str);
    }

    public boolean setNativeAppPackage(String str) {
        return a(13, str);
    }

    public boolean setNativeUserId(String str) {
        return a(11, str);
    }

    @Override // com.tencent.bugly.crashreport.a
    public boolean setNativeIsAppForeground(boolean z) {
        return a(14, z ? "true" : "false");
    }

    public boolean setNativeLaunchTime(long j) {
        try {
            return a(15, String.valueOf(j));
        } catch (NumberFormatException e) {
            if (!an.a(e)) {
                e.printStackTrace();
            }
            return false;
        }
    }
}
