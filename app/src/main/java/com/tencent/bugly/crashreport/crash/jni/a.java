package com.tencent.bugly.crashreport.crash.jni;

import android.content.Context;
import com.tencent.bugly.crashreport.common.info.AppInfo;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import com.tencent.bugly.crashreport.crash.c;
import com.tencent.bugly.proguard.an;
import com.tencent.bugly.proguard.ap;
import com.tencent.bugly.proguard.aq;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class a implements NativeExceptionHandler {
    private final Context a;
    private final com.tencent.bugly.crashreport.crash.b b;
    private final com.tencent.bugly.crashreport.common.info.a c;
    private final com.tencent.bugly.crashreport.common.strategy.a d;

    public a(Context context, com.tencent.bugly.crashreport.common.info.a aVar, com.tencent.bugly.crashreport.crash.b bVar, com.tencent.bugly.crashreport.common.strategy.a aVar2) {
        this.a = context;
        this.b = bVar;
        this.c = aVar;
        this.d = aVar2;
    }

    @Override // com.tencent.bugly.crashreport.crash.jni.NativeExceptionHandler
    public CrashDetailBean packageCrashDatas(String str, String str2, long j, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, byte[] bArr, Map<String, String> map, boolean z, boolean z2) {
        int length;
        String str12;
        int iIndexOf;
        boolean zL = c.a().l();
        if (zL) {
            an.e("This Crash Caused By ANR , PLS To Fix ANR , This Trace May Be Not Useful!", new Object[0]);
        }
        CrashDetailBean crashDetailBean = new CrashDetailBean();
        crashDetailBean.b = 1;
        crashDetailBean.e = this.c.h();
        crashDetailBean.f = this.c.p;
        crashDetailBean.g = this.c.w();
        crashDetailBean.m = this.c.g();
        crashDetailBean.n = str3;
        crashDetailBean.o = zL ? " This Crash Caused By ANR , PLS To Fix ANR , This Trace May Be Not Useful![Bugly]" : "";
        crashDetailBean.p = str4;
        if (str5 == null) {
            str5 = "";
        }
        crashDetailBean.q = str5;
        crashDetailBean.r = j;
        crashDetailBean.u = aq.b(crashDetailBean.q.getBytes());
        crashDetailBean.A = str;
        crashDetailBean.B = str2;
        crashDetailBean.I = this.c.y();
        crashDetailBean.h = this.c.v();
        crashDetailBean.i = this.c.J();
        crashDetailBean.v = str8;
        String dumpFilePath = null;
        NativeCrashHandler nativeCrashHandler = NativeCrashHandler.getInstance();
        if (nativeCrashHandler != null) {
            dumpFilePath = nativeCrashHandler.getDumpFilePath();
        }
        String strA = b.a(dumpFilePath, str8);
        if (!aq.a(strA)) {
            crashDetailBean.V = strA;
        }
        crashDetailBean.W = b.c(dumpFilePath);
        crashDetailBean.w = b.a(str9, c.e, c.h, c.m);
        crashDetailBean.x = b.a(str10, c.e, null, true);
        crashDetailBean.K = str7;
        crashDetailBean.L = str6;
        crashDetailBean.M = str11;
        crashDetailBean.F = this.c.p();
        crashDetailBean.G = this.c.o();
        crashDetailBean.H = this.c.q();
        if (z) {
            crashDetailBean.C = com.tencent.bugly.crashreport.common.info.b.i();
            crashDetailBean.D = com.tencent.bugly.crashreport.common.info.b.g();
            crashDetailBean.E = com.tencent.bugly.crashreport.common.info.b.k();
            if (crashDetailBean.w == null) {
                crashDetailBean.w = aq.a(this.a, c.e, c.h);
            }
            crashDetailBean.y = ap.a();
            crashDetailBean.N = this.c.a;
            crashDetailBean.O = this.c.a();
            crashDetailBean.Q = this.c.H();
            crashDetailBean.R = this.c.I();
            crashDetailBean.S = this.c.B();
            crashDetailBean.T = this.c.G();
            crashDetailBean.z = aq.a(c.f, false);
            int iIndexOf2 = crashDetailBean.q.indexOf("java:\n");
            if (iIndexOf2 > 0 && (length = iIndexOf2 + "java:\n".length()) < crashDetailBean.q.length()) {
                String strSubstring = crashDetailBean.q.substring(length, crashDetailBean.q.length() - 1);
                if (strSubstring.length() > 0 && crashDetailBean.z.containsKey(crashDetailBean.B) && (iIndexOf = (str12 = crashDetailBean.z.get(crashDetailBean.B)).indexOf(strSubstring)) > 0) {
                    String strSubstring2 = str12.substring(iIndexOf);
                    crashDetailBean.z.put(crashDetailBean.B, strSubstring2);
                    crashDetailBean.q = crashDetailBean.q.substring(0, length);
                    crashDetailBean.q += strSubstring2;
                }
            }
            if (str == null) {
                crashDetailBean.A = this.c.e;
            }
            this.b.c(crashDetailBean);
        } else {
            crashDetailBean.C = -1L;
            crashDetailBean.D = -1L;
            crashDetailBean.E = -1L;
            if (crashDetailBean.w == null) {
                crashDetailBean.w = "this crash is occurred at last process! Log is miss, when get an terrible ABRT Native Exception etc.";
            }
            crashDetailBean.N = -1L;
            crashDetailBean.Q = -1;
            crashDetailBean.R = -1;
            crashDetailBean.S = map;
            crashDetailBean.T = this.c.G();
            crashDetailBean.z = null;
            if (str == null) {
                crashDetailBean.A = "unknown(record)";
            }
            if (bArr != null) {
                crashDetailBean.y = bArr;
            }
        }
        return crashDetailBean;
    }

    @Override // com.tencent.bugly.crashreport.crash.jni.NativeExceptionHandler
    public void handleNativeException(int i, int i2, long j, long j2, String str, String str2, String str3, String str4, int i3, String str5, int i4, int i5, int i6, String str6, String str7) {
        an.a("Native Crash Happen v1", new Object[0]);
        handleNativeException2(i, i2, j, j2, str, str2, str3, str4, i3, str5, i4, i5, i6, str6, str7, null);
    }

    @Override // com.tencent.bugly.crashreport.crash.jni.NativeExceptionHandler
    public void handleNativeException2(int i, int i2, long j, long j2, String str, String str2, String str3, String str4, int i3, String str5, int i4, int i5, int i6, String str6, String str7, String[] strArr) {
        String str8;
        String str9;
        String str10;
        String str11;
        boolean z;
        an.a("Native Crash Happen v2", new Object[0]);
        try {
            String strB = b.b(str3);
            String strA = "UNKNOWN";
            if (i3 > 0) {
                str8 = "KERNEL";
                str9 = str + "(" + str5 + ")";
            } else {
                if (i4 > 0) {
                    strA = AppInfo.a(this.a, i4);
                }
                if (strA.equals(String.valueOf(i4))) {
                    str8 = str5;
                    str9 = str;
                } else {
                    strA = strA + "(" + i4 + ")";
                    str8 = str5;
                    str9 = str;
                }
            }
            HashMap map = new HashMap();
            if (strArr != null) {
                for (int i7 = 0; i7 < strArr.length; i7++) {
                    String str12 = strArr[i7];
                    if (str12 != null) {
                        an.a("Extra message[%d]: %s", Integer.valueOf(i7), str12);
                        String[] strArrSplit = str12.split("=");
                        if (strArrSplit.length == 2) {
                            map.put(strArrSplit[0], strArrSplit[1]);
                        } else {
                            an.d("bad extraMsg %s", str12);
                        }
                    }
                }
            } else {
                an.c("not found extraMsg", new Object[0]);
            }
            boolean z2 = false;
            String str13 = (String) map.get("HasPendingException");
            if (str13 != null && str13.equals("true")) {
                an.a("Native crash happened with a Java pending exception.", new Object[0]);
                z2 = true;
            }
            String str14 = (String) map.get("ExceptionProcessName");
            if (str14 == null || str14.length() == 0) {
                str10 = this.c.e;
            } else {
                an.c("Name of crash process: %s", str14);
                str10 = str14;
            }
            String str15 = (String) map.get("ExceptionThreadName");
            if (str15 == null || str15.length() == 0) {
                Thread threadCurrentThread = Thread.currentThread();
                str11 = threadCurrentThread.getName() + "(" + threadCurrentThread.getId() + ")";
            } else {
                an.c("Name of crash thread: %s", str15);
                Iterator<Thread> it = Thread.getAllStackTraces().keySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        str11 = str15;
                        break;
                    } else {
                        Thread next = it.next();
                        if (next.getName().equals(str15)) {
                            str11 = str15 + "(" + next.getId() + ")";
                            z = true;
                            break;
                        }
                    }
                }
                if (!z) {
                    str11 = str11 + "(" + i2 + ")";
                }
            }
            long j3 = (j2 / 1000) + (1000 * j);
            String str16 = (String) map.get("SysLogPath");
            String str17 = (String) map.get("JniLogPath");
            if (!this.d.b()) {
                an.d("no remote but still store!", new Object[0]);
            }
            if (!this.d.c().g && this.d.b()) {
                an.e("crash report was closed by remote , will not upload to Bugly , print local for helpful!", new Object[0]);
                com.tencent.bugly.crashreport.crash.b.a("NATIVE_CRASH", aq.a(), str10, str11, str9 + "\n" + str2 + "\n" + strB, null);
                aq.b(str4);
                return;
            }
            CrashDetailBean crashDetailBeanPackageCrashDatas = packageCrashDatas(str10, str11, j3, str9, str2, strB, str8, strA, str4, str16, str17, str7, null, null, true, z2);
            if (crashDetailBeanPackageCrashDatas == null) {
                an.e("pkg crash datas fail!", new Object[0]);
                return;
            }
            com.tencent.bugly.crashreport.crash.b.a("NATIVE_CRASH", aq.a(), str10, str11, str9 + "\n" + str2 + "\n" + strB, crashDetailBeanPackageCrashDatas);
            boolean z3 = !this.b.a(crashDetailBeanPackageCrashDatas, i3);
            String dumpFilePath = null;
            NativeCrashHandler nativeCrashHandler = NativeCrashHandler.getInstance();
            if (nativeCrashHandler != null) {
                dumpFilePath = nativeCrashHandler.getDumpFilePath();
            }
            b.a(true, dumpFilePath);
            if (z3) {
                this.b.a(crashDetailBeanPackageCrashDatas, 3000L, true);
            }
            this.b.b(crashDetailBeanPackageCrashDatas);
        } catch (Throwable th) {
            if (!an.a(th)) {
                th.printStackTrace();
            }
        }
    }
}
