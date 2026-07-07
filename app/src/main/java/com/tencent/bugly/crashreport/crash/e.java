package com.tencent.bugly.crashreport.crash;

import android.content.Context;
import android.os.Process;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.proguard.an;
import com.tencent.bugly.proguard.ap;
import com.tencent.bugly.proguard.aq;
import java.lang.Thread;
import java.util.HashMap;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class e implements Thread.UncaughtExceptionHandler {
    private static String h = null;
    private static final Object i = new Object();
    protected final Context a;
    protected final b b;
    protected final com.tencent.bugly.crashreport.common.strategy.a c;
    protected final com.tencent.bugly.crashreport.common.info.a d;
    protected Thread.UncaughtExceptionHandler e;
    protected Thread.UncaughtExceptionHandler f;
    protected boolean g = false;
    private int j;

    public e(Context context, b bVar, com.tencent.bugly.crashreport.common.strategy.a aVar, com.tencent.bugly.crashreport.common.info.a aVar2) {
        this.a = context;
        this.b = bVar;
        this.c = aVar;
        this.d = aVar2;
    }

    public synchronized void a() {
        if (this.j >= 10) {
            an.a("java crash handler over %d, no need set.", 10);
        } else {
            this.g = true;
            Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            if (defaultUncaughtExceptionHandler != null) {
                if (!getClass().getName().equals(defaultUncaughtExceptionHandler.getClass().getName())) {
                    if ("com.android.internal.os.RuntimeInit$UncaughtHandler".equals(defaultUncaughtExceptionHandler.getClass().getName())) {
                        an.a("backup system java handler: %s", defaultUncaughtExceptionHandler.toString());
                        this.f = defaultUncaughtExceptionHandler;
                        this.e = defaultUncaughtExceptionHandler;
                    } else {
                        an.a("backup java handler: %s", defaultUncaughtExceptionHandler.toString());
                        this.e = defaultUncaughtExceptionHandler;
                    }
                    Thread.setDefaultUncaughtExceptionHandler(this);
                    this.j++;
                    an.a("registered java monitor: %s", toString());
                }
            } else {
                Thread.setDefaultUncaughtExceptionHandler(this);
                this.j++;
                an.a("registered java monitor: %s", toString());
            }
        }
    }

    public synchronized void b() {
        this.g = false;
        an.a("close java monitor!", new Object[0]);
        if (Thread.getDefaultUncaughtExceptionHandler().getClass().getName().contains("bugly")) {
            an.a("Java monitor to unregister: %s", toString());
            Thread.setDefaultUncaughtExceptionHandler(this.e);
            this.j--;
        }
    }

    protected void a(Thread thread, Throwable th) {
        an.e("current process die", new Object[0]);
        Process.killProcess(Process.myPid());
        System.exit(1);
    }

    public CrashDetailBean a(Thread thread, Throwable th, boolean z, String str, byte[] bArr) {
        String strA;
        if (th == null) {
            an.d("We can do nothing with a null throwable.", new Object[0]);
            return null;
        }
        boolean zL = c.a().l();
        String str2 = (zL && z) ? " This Crash Caused By ANR , PLS To Fix ANR , This Trace May Be Not Useful![Bugly]" : "";
        if (zL && z) {
            an.e("This Crash Caused By ANR , PLS To Fix ANR , This Trace May Be Not Useful!", new Object[0]);
        }
        CrashDetailBean crashDetailBean = new CrashDetailBean();
        crashDetailBean.C = com.tencent.bugly.crashreport.common.info.b.i();
        crashDetailBean.D = com.tencent.bugly.crashreport.common.info.b.g();
        crashDetailBean.E = com.tencent.bugly.crashreport.common.info.b.k();
        crashDetailBean.F = this.d.p();
        crashDetailBean.G = this.d.o();
        crashDetailBean.H = this.d.q();
        crashDetailBean.w = aq.a(this.a, c.e, c.h);
        crashDetailBean.y = ap.a();
        Object[] objArr = new Object[1];
        objArr[0] = Integer.valueOf(crashDetailBean.y == null ? 0 : crashDetailBean.y.length);
        an.a("user log size:%d", objArr);
        crashDetailBean.b = z ? 0 : 2;
        crashDetailBean.e = this.d.h();
        crashDetailBean.f = this.d.p;
        crashDetailBean.g = this.d.w();
        crashDetailBean.m = this.d.g();
        String name = th.getClass().getName();
        String strB = b(th, 1000);
        if (strB == null) {
            strB = "";
        }
        Object[] objArr2 = new Object[2];
        objArr2[0] = Integer.valueOf(th.getStackTrace().length);
        objArr2[1] = Boolean.valueOf(th.getCause() != null);
        an.e("stack frame :%d, has cause %b", objArr2);
        String string = "";
        if (th.getStackTrace().length > 0) {
            string = th.getStackTrace()[0].toString();
        }
        Throwable cause = th;
        while (cause != null && cause.getCause() != null) {
            cause = cause.getCause();
        }
        if (cause != null && cause != th) {
            crashDetailBean.n = cause.getClass().getName();
            crashDetailBean.o = b(cause, 1000);
            if (crashDetailBean.o == null) {
                crashDetailBean.o = "";
            }
            if (cause.getStackTrace().length > 0) {
                crashDetailBean.p = cause.getStackTrace()[0].toString();
            }
            StringBuilder sb = new StringBuilder();
            sb.append(name).append(":").append(strB).append("\n");
            sb.append(string);
            sb.append("\n......");
            sb.append("\nCaused by:\n");
            sb.append(crashDetailBean.n).append(":").append(crashDetailBean.o).append("\n");
            strA = a(cause, c.f);
            sb.append(strA);
            crashDetailBean.q = sb.toString();
        } else {
            crashDetailBean.n = name;
            crashDetailBean.o = strB + "" + str2;
            if (crashDetailBean.o == null) {
                crashDetailBean.o = "";
            }
            crashDetailBean.p = string;
            strA = a(th, c.f);
            crashDetailBean.q = strA;
        }
        crashDetailBean.r = System.currentTimeMillis();
        crashDetailBean.u = aq.b(crashDetailBean.q.getBytes());
        try {
            crashDetailBean.z = aq.a(c.f, false);
            crashDetailBean.A = this.d.e;
            crashDetailBean.B = thread.getName() + "(" + thread.getId() + ")";
            crashDetailBean.z.put(crashDetailBean.B, strA);
            crashDetailBean.I = this.d.y();
            crashDetailBean.h = this.d.v();
            crashDetailBean.i = this.d.J();
            crashDetailBean.N = this.d.a;
            crashDetailBean.O = this.d.a();
            crashDetailBean.Q = this.d.H();
            crashDetailBean.R = this.d.I();
            crashDetailBean.S = this.d.B();
            crashDetailBean.T = this.d.G();
        } catch (Throwable th2) {
            an.e("handle crash error %s", th2.toString());
        }
        if (z) {
            this.b.c(crashDetailBean);
        } else {
            boolean z2 = str != null && str.length() > 0;
            boolean z3 = bArr != null && bArr.length > 0;
            if (z2) {
                crashDetailBean.P = new HashMap(1);
                crashDetailBean.P.put("UserData", str);
            }
            if (z3) {
                crashDetailBean.U = bArr;
            }
        }
        return crashDetailBean;
    }

    private boolean a(Thread thread) {
        boolean z;
        synchronized (i) {
            if (h == null || !thread.getName().equals(h)) {
                h = thread.getName();
                z = false;
            } else {
                z = true;
            }
        }
        return z;
    }

    public void b(Thread thread, Throwable th, boolean z, String str, byte[] bArr) {
        if (z) {
            an.e("Java Crash Happen cause by %s(%d)", thread.getName(), Long.valueOf(thread.getId()));
            if (a(thread)) {
                an.a("this class has handled this exception", new Object[0]);
                if (this.f != null) {
                    an.a("call system handler", new Object[0]);
                    this.f.uncaughtException(thread, th);
                } else {
                    a(thread, th);
                }
            }
        } else {
            an.e("Java Catch Happen", new Object[0]);
        }
        try {
            try {
                if (!this.g) {
                    an.c("Java crash handler is disable. Just return.", new Object[0]);
                    if (z) {
                        if (this.e != null && a(this.e)) {
                            an.e("sys default last handle start!", new Object[0]);
                            this.e.uncaughtException(thread, th);
                            an.e("sys default last handle end!", new Object[0]);
                            return;
                        } else if (this.f != null) {
                            an.e("system handle start!", new Object[0]);
                            this.f.uncaughtException(thread, th);
                            an.e("system handle end!", new Object[0]);
                            return;
                        } else {
                            an.e("crashreport last handle start!", new Object[0]);
                            a(thread, th);
                            an.e("crashreport last handle end!", new Object[0]);
                            return;
                        }
                    }
                    return;
                }
                if (!this.c.b()) {
                    an.d("no remote but still store!", new Object[0]);
                }
                if (!this.c.c().g && this.c.b()) {
                    an.e("crash report was closed by remote , will not upload to Bugly , print local for helpful!", new Object[0]);
                    b.a(z ? "JAVA_CRASH" : "JAVA_CATCH", aq.a(), this.d.e, thread.getName(), aq.a(th), null);
                    if (z) {
                        if (this.e != null && a(this.e)) {
                            an.e("sys default last handle start!", new Object[0]);
                            this.e.uncaughtException(thread, th);
                            an.e("sys default last handle end!", new Object[0]);
                            return;
                        } else if (this.f != null) {
                            an.e("system handle start!", new Object[0]);
                            this.f.uncaughtException(thread, th);
                            an.e("system handle end!", new Object[0]);
                            return;
                        } else {
                            an.e("crashreport last handle start!", new Object[0]);
                            a(thread, th);
                            an.e("crashreport last handle end!", new Object[0]);
                            return;
                        }
                    }
                    return;
                }
                CrashDetailBean crashDetailBeanA = a(thread, th, z, str, bArr);
                if (crashDetailBeanA == null) {
                    an.e("pkg crash datas fail!", new Object[0]);
                    if (z) {
                        if (this.e != null && a(this.e)) {
                            an.e("sys default last handle start!", new Object[0]);
                            this.e.uncaughtException(thread, th);
                            an.e("sys default last handle end!", new Object[0]);
                            return;
                        } else if (this.f != null) {
                            an.e("system handle start!", new Object[0]);
                            this.f.uncaughtException(thread, th);
                            an.e("system handle end!", new Object[0]);
                            return;
                        } else {
                            an.e("crashreport last handle start!", new Object[0]);
                            a(thread, th);
                            an.e("crashreport last handle end!", new Object[0]);
                            return;
                        }
                    }
                    return;
                }
                b.a(z ? "JAVA_CRASH" : "JAVA_CATCH", aq.a(), this.d.e, thread.getName(), aq.a(th), crashDetailBeanA);
                if (!this.b.a(crashDetailBeanA)) {
                    this.b.a(crashDetailBeanA, 3000L, z);
                }
                if (z) {
                    this.b.b(crashDetailBeanA);
                }
                if (z) {
                    if (this.e != null && a(this.e)) {
                        an.e("sys default last handle start!", new Object[0]);
                        this.e.uncaughtException(thread, th);
                        an.e("sys default last handle end!", new Object[0]);
                    } else if (this.f != null) {
                        an.e("system handle start!", new Object[0]);
                        this.f.uncaughtException(thread, th);
                        an.e("system handle end!", new Object[0]);
                    } else {
                        an.e("crashreport last handle start!", new Object[0]);
                        a(thread, th);
                        an.e("crashreport last handle end!", new Object[0]);
                    }
                }
            } catch (Throwable th2) {
                if (!an.a(th2)) {
                    th2.printStackTrace();
                }
                if (z) {
                    if (this.e != null && a(this.e)) {
                        an.e("sys default last handle start!", new Object[0]);
                        this.e.uncaughtException(thread, th);
                        an.e("sys default last handle end!", new Object[0]);
                    } else if (this.f != null) {
                        an.e("system handle start!", new Object[0]);
                        this.f.uncaughtException(thread, th);
                        an.e("system handle end!", new Object[0]);
                    } else {
                        an.e("crashreport last handle start!", new Object[0]);
                        a(thread, th);
                        an.e("crashreport last handle end!", new Object[0]);
                    }
                }
            }
        } catch (Throwable th3) {
            if (z) {
                if (this.e != null && a(this.e)) {
                    an.e("sys default last handle start!", new Object[0]);
                    this.e.uncaughtException(thread, th);
                    an.e("sys default last handle end!", new Object[0]);
                } else if (this.f != null) {
                    an.e("system handle start!", new Object[0]);
                    this.f.uncaughtException(thread, th);
                    an.e("system handle end!", new Object[0]);
                } else {
                    an.e("crashreport last handle start!", new Object[0]);
                    a(thread, th);
                    an.e("crashreport last handle end!", new Object[0]);
                }
            }
            throw th3;
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        synchronized (i) {
            b(thread, th, true, null, null);
        }
    }

    private boolean a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        if (uncaughtExceptionHandler == null) {
            return true;
        }
        String name = uncaughtExceptionHandler.getClass().getName();
        for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
            String className = stackTraceElement.getClassName();
            String methodName = stackTraceElement.getMethodName();
            if (name.equals(className) && "uncaughtException".equals(methodName)) {
                return false;
            }
        }
        return true;
    }

    public synchronized void a(StrategyBean strategyBean) {
        if (strategyBean != null) {
            if (strategyBean.g != this.g) {
                an.a("java changed to %b", Boolean.valueOf(strategyBean.g));
                if (strategyBean.g) {
                    a();
                } else {
                    b();
                }
            }
        }
    }

    public static String a(Throwable th, int i2) {
        if (th == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        try {
            if (th.getStackTrace() != null) {
                for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                    if (i2 > 0 && sb.length() >= i2) {
                        sb.append("\n[Stack over limit size :" + i2 + " , has been cutted !]");
                        return sb.toString();
                    }
                    sb.append(stackTraceElement.toString()).append("\n");
                }
            }
        } catch (Throwable th2) {
            an.e("gen stack error %s", th2.toString());
        }
        return sb.toString();
    }

    public static String b(Throwable th, int i2) {
        if (th.getMessage() == null) {
            return "";
        }
        if (i2 < 0 || th.getMessage().length() <= i2) {
            return th.getMessage();
        }
        return th.getMessage().substring(0, i2) + "\n[Message over limit size:" + i2 + ", has been cutted!]";
    }
}
