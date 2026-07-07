package com.tencent.bugly.crashreport.crash;

import android.content.Context;
import android.os.Build;
import com.tencent.bugly.BuglyStrategy;
import com.tencent.bugly.crashreport.common.info.AppInfo;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.crashreport.crash.jni.NativeCrashHandler;
import com.tencent.bugly.proguard.ae;
import com.tencent.bugly.proguard.ag;
import com.tencent.bugly.proguard.ak;
import com.tencent.bugly.proguard.am;
import com.tencent.bugly.proguard.an;
import com.tencent.bugly.proguard.aq;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class c {
    public static int a = 0;
    public static boolean b = false;
    public static int c = 2;
    public static boolean d = true;
    public static int e = 20480;
    public static int f = 20480;
    public static long g = 604800000;
    public static String h = null;
    public static boolean i = false;
    public static String j = null;
    public static int k = 5000;
    public static boolean l = true;
    public static boolean m = false;
    public static String n = null;
    public static String o = null;
    private static c v;
    public final b p;
    public final com.tencent.bugly.crashreport.common.strategy.a q;
    public final am r;
    public BuglyStrategy.a s;
    public f t;
    private final Context u;
    private final e w;
    private final NativeCrashHandler x;
    private final com.tencent.bugly.crashreport.crash.anr.b y;
    private Boolean z;

    protected c(int i2, Context context, am amVar, boolean z, BuglyStrategy.a aVar, f fVar, String str) {
        a = i2;
        Context contextA = aq.a(context);
        this.u = contextA;
        this.q = com.tencent.bugly.crashreport.common.strategy.a.a();
        this.r = amVar;
        this.s = aVar;
        this.t = fVar;
        ak akVarA = ak.a();
        ae aeVarA = ae.a();
        this.p = new b(i2, contextA, akVarA, aeVarA, this.q, aVar, fVar);
        com.tencent.bugly.crashreport.common.info.a aVarA = com.tencent.bugly.crashreport.common.info.a.a(contextA);
        this.w = new e(contextA, this.p, this.q, aVarA);
        this.x = NativeCrashHandler.getInstance(contextA, aVarA, this.p, this.q, amVar, z, str);
        aVarA.M = this.x;
        this.y = new com.tencent.bugly.crashreport.crash.anr.b(contextA, this.q, aVarA, amVar, aeVarA, this.p, aVar);
    }

    public static synchronized c a(int i2, Context context, boolean z, BuglyStrategy.a aVar, f fVar, String str) {
        if (v == null) {
            v = new c(i2, context, am.a(), z, aVar, fVar, str);
        }
        return v;
    }

    public static synchronized c a() {
        return v;
    }

    public void a(StrategyBean strategyBean) {
        this.w.a(strategyBean);
        this.x.onStrategyChanged(strategyBean);
        this.y.a(strategyBean);
        a(3000L);
    }

    public boolean b() {
        Boolean bool = this.z;
        if (bool != null) {
            return bool.booleanValue();
        }
        String str = com.tencent.bugly.crashreport.common.info.a.b().e;
        List<ag> listA = ae.a().a(1);
        ArrayList arrayList = new ArrayList();
        if (listA != null && listA.size() > 0) {
            for (ag agVar : listA) {
                if (str.equals(agVar.c)) {
                    this.z = true;
                    arrayList.add(agVar);
                }
            }
            if (arrayList.size() > 0) {
                ae.a().a(arrayList);
            }
            return true;
        }
        this.z = false;
        return false;
    }

    public synchronized void c() {
        f();
        h();
        i();
    }

    public synchronized void d() {
        e();
        g();
        j();
    }

    public void e() {
        this.w.b();
    }

    public void f() {
        this.w.a();
    }

    public void g() {
        this.x.setUserOpened(false);
    }

    public void h() {
        this.x.setUserOpened(true);
    }

    public void i() {
        if (Build.VERSION.SDK_INT <= 19) {
            this.y.b(true);
        } else {
            this.y.h();
        }
    }

    public void j() {
        if (Build.VERSION.SDK_INT < 19) {
            this.y.b(false);
        } else {
            this.y.i();
        }
    }

    public synchronized void a(boolean z, boolean z2, boolean z3) {
        this.x.testNativeCrash(z, z2, z3);
    }

    public synchronized void k() {
        this.y.g();
    }

    public boolean l() {
        return this.y.a();
    }

    public void a(final Thread thread, final Throwable th, final boolean z, final String str, final byte[] bArr, final boolean z2) {
        this.r.a(new Runnable() { // from class: com.tencent.bugly.crashreport.crash.c.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    an.c("post a throwable %b", Boolean.valueOf(z));
                    c.this.w.b(thread, th, false, str, bArr);
                    if (z2) {
                        an.a("clear user datas", new Object[0]);
                        com.tencent.bugly.crashreport.common.info.a.a(c.this.u).C();
                    }
                } catch (Throwable th2) {
                    if (!an.b(th2)) {
                        th2.printStackTrace();
                    }
                    an.e("java catch error: %s", th.toString());
                }
            }
        });
    }

    public void a(CrashDetailBean crashDetailBean) {
        this.p.e(crashDetailBean);
    }

    public void a(long j2) {
        am.a().a(new Thread() { // from class: com.tencent.bugly.crashreport.crash.c.2
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() throws Throwable {
                List<CrashDetailBean> arrayList;
                if (aq.a(c.this.u, "local_crash_lock", 10000L)) {
                    List<CrashDetailBean> listA = c.this.p.a();
                    if (listA != null && listA.size() > 0) {
                        an.c("Size of crash list: %s", Integer.valueOf(listA.size()));
                        int size = listA.size();
                        if (size > 100) {
                            arrayList = new ArrayList<>();
                            Collections.sort(listA);
                            for (int i2 = 0; i2 < 100; i2++) {
                                arrayList.add(listA.get((size - 1) - i2));
                            }
                        } else {
                            arrayList = listA;
                        }
                        c.this.p.a(arrayList, 0L, false, false, false);
                    }
                    aq.c(c.this.u, "local_crash_lock");
                }
            }
        }, j2);
    }

    public void m() {
        this.x.checkUploadRecordCrash();
    }

    public void n() {
        if (com.tencent.bugly.crashreport.common.info.a.b().e.equals(AppInfo.a(this.u))) {
            this.x.removeEmptyNativeRecordFiles();
        }
    }
}
