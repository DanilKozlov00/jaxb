package com.tencent.bugly.crashreport.common.info;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.os.Process;
import android.support.v4.os.EnvironmentCompat;
import com.tencent.bugly.proguard.an;
import com.tencent.bugly.proguard.aq;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class a {
    private static a an = null;
    public boolean F;
    public SharedPreferences N;
    private final Context O;
    private String P;
    private String Q;
    public final String b;
    public String d;
    public final String e;
    public String f;
    public String g;
    public final String l;
    public final String m;
    public final String n;
    public String q;
    public boolean h = true;
    public final String i = "com.tencent.bugly";
    public final String j = "2.6.5";
    public final String k = "";
    private String R = EnvironmentCompat.MEDIA_UNKNOWN;
    private String S = EnvironmentCompat.MEDIA_UNKNOWN;
    private String T = "";
    public long o = 0;
    private String U = null;
    private String V = null;
    private String W = null;
    private String X = null;
    private long Y = -1;
    private long Z = -1;
    private long aa = -1;
    private String ab = null;
    private String ac = null;
    private Map<String, PlugInBean> ad = null;
    private boolean ae = true;
    private String af = null;
    public String p = null;
    private String ag = null;
    public String r = null;
    private Boolean ah = null;
    private String ai = null;
    private String aj = null;
    private String ak = null;
    public String s = null;
    public String t = null;
    private Map<String, PlugInBean> al = null;
    private Map<String, PlugInBean> am = null;
    public List<String> u = null;
    private int ao = -1;
    private int ap = -1;
    private Map<String, String> aq = new HashMap();
    private Map<String, String> ar = new HashMap();
    private Map<String, String> as = new HashMap();
    private boolean at = true;
    public String v = EnvironmentCompat.MEDIA_UNKNOWN;
    public long w = 0;
    public long x = 0;
    public long y = 0;
    public long z = 0;
    public boolean A = false;
    public String B = null;
    public String C = null;
    public String D = null;
    public boolean E = false;
    public Boolean G = null;
    public Boolean H = null;
    public HashMap<String, String> I = new HashMap<>();
    private String au = null;
    private String av = null;
    private String aw = null;
    private String ax = null;
    private String ay = null;
    public boolean J = true;
    public List<String> K = new ArrayList();
    public boolean L = false;
    public com.tencent.bugly.crashreport.a M = null;
    private final Object az = new Object();
    private final Object aA = new Object();
    private final Object aB = new Object();
    private final Object aC = new Object();
    private final Object aD = new Object();
    private final Object aE = new Object();
    private final Object aF = new Object();
    public final long a = System.currentTimeMillis();
    public final byte c = 1;

    private a(Context context) {
        this.q = null;
        this.F = false;
        this.O = aq.a(context);
        b(context);
        this.d = AppInfo.a(context);
        this.e = AppInfo.a(context, Process.myPid());
        this.l = b.m();
        this.m = b.a();
        this.q = AppInfo.c(context);
        this.n = "Android " + b.b() + ",level " + b.c();
        this.b = this.m + ";" + this.n;
        c(context);
        try {
            if (!context.getDatabasePath("bugly_db_").exists()) {
                this.F = true;
                an.c("App is first time to be installed on the device.", new Object[0]);
            }
        } catch (Throwable th) {
            if (com.tencent.bugly.b.c) {
                th.printStackTrace();
            }
        }
        this.N = aq.a("BUGLY_COMMON_VALUES", context);
        an.c("com info create end", new Object[0]);
    }

    private void b(Context context) {
        PackageInfo packageInfoB = AppInfo.b(context);
        if (packageInfoB != null) {
            try {
                this.p = packageInfoB.versionName;
                this.B = this.p;
                this.C = Integer.toString(packageInfoB.versionCode);
            } catch (Throwable th) {
                if (!an.a(th)) {
                    th.printStackTrace();
                }
            }
        }
    }

    private void c(Context context) {
        Map<String, String> mapD = AppInfo.d(context);
        if (mapD != null) {
            try {
                this.u = AppInfo.a(mapD);
                String str = mapD.get("BUGLY_APPID");
                if (str != null) {
                    this.ag = str;
                    c("APP_ID", this.ag);
                }
                String str2 = mapD.get("BUGLY_APP_VERSION");
                if (str2 != null) {
                    this.p = str2;
                }
                String str3 = mapD.get("BUGLY_APP_CHANNEL");
                if (str3 != null) {
                    this.r = str3;
                }
                String str4 = mapD.get("BUGLY_ENABLE_DEBUG");
                if (str4 != null) {
                    this.A = str4.equalsIgnoreCase("true");
                }
                String str5 = mapD.get("com.tencent.rdm.uuid");
                if (str5 != null) {
                    this.D = str5;
                }
            } catch (Throwable th) {
                if (!an.a(th)) {
                    th.printStackTrace();
                }
            }
        }
    }

    public boolean a() {
        return this.at;
    }

    public void a(boolean z) {
        this.at = z;
        if (this.M != null) {
            this.M.setNativeIsAppForeground(z);
        }
    }

    public static synchronized a a(Context context) {
        if (an == null) {
            an = new a(context);
        }
        return an;
    }

    public static synchronized a b() {
        return an;
    }

    public String c() {
        return "2.6.5";
    }

    public void d() {
        synchronized (this.az) {
            this.P = UUID.randomUUID().toString();
        }
    }

    public String e() {
        String str;
        synchronized (this.az) {
            if (this.P == null) {
                d();
            }
            str = this.P;
        }
        return str;
    }

    public String f() {
        return !aq.a(this.f) ? this.f : this.ag;
    }

    public void a(String str) {
        this.ag = str;
        c("APP_ID", str);
    }

    public String g() {
        String str;
        synchronized (this.aE) {
            str = this.R;
        }
        return str;
    }

    public void b(String str) {
        synchronized (this.aE) {
            if (str == null) {
                str = "10000";
            }
            this.R = "" + str;
        }
    }

    public void b(boolean z) {
        this.ae = z;
    }

    public String h() {
        if (this.Q != null) {
            return this.Q;
        }
        this.Q = k() + "|" + m() + "|" + n();
        return this.Q;
    }

    public void c(String str) {
        this.Q = str;
        synchronized (this.aF) {
            this.ar.put("E8", str);
        }
    }

    public synchronized String i() {
        return this.S;
    }

    public synchronized void d(String str) {
        this.S = "" + str;
    }

    public synchronized String j() {
        return this.T;
    }

    public synchronized void e(String str) {
        this.T = "" + str;
    }

    public String k() {
        if (!this.ae) {
            return "";
        }
        if (this.U == null) {
            this.U = b.a(this.O);
        }
        return this.U;
    }

    public String l() {
        if (!this.ae) {
            return "";
        }
        if (this.V == null || !this.V.contains(":")) {
            this.V = b.d(this.O);
        }
        return this.V;
    }

    public String m() {
        if (!this.ae) {
            return "";
        }
        if (this.W == null) {
            this.W = b.b(this.O);
        }
        return this.W;
    }

    public String n() {
        if (!this.ae) {
            return "";
        }
        if (this.X == null) {
            this.X = b.c(this.O);
        }
        return this.X;
    }

    public long o() {
        if (this.Y <= 0) {
            this.Y = b.f();
        }
        return this.Y;
    }

    public long p() {
        if (this.Z <= 0) {
            this.Z = b.h();
        }
        return this.Z;
    }

    public long q() {
        if (this.aa <= 0) {
            this.aa = b.j();
        }
        return this.aa;
    }

    public String r() {
        if (this.ab == null) {
            this.ab = b.a(this.O, true);
        }
        return this.ab;
    }

    public String s() {
        if (this.ac == null) {
            this.ac = b.h(this.O);
        }
        return this.ac;
    }

    public void a(String str, String str2) {
        if (str != null && str2 != null) {
            synchronized (this.aA) {
                this.I.put(str, str2);
            }
        }
    }

    public String t() {
        try {
            Map<String, ?> all = this.O.getSharedPreferences("BuglySdkInfos", 0).getAll();
            if (!all.isEmpty()) {
                synchronized (this.aA) {
                    for (Map.Entry<String, ?> entry : all.entrySet()) {
                        try {
                            this.I.put(entry.getKey(), entry.getValue().toString());
                        } catch (Throwable th) {
                            an.a(th);
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            an.a(th2);
        }
        if (this.I.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry2 : this.I.entrySet()) {
            sb.append("[");
            sb.append(entry2.getKey());
            sb.append(",");
            sb.append(entry2.getValue());
            sb.append("] ");
        }
        c("SDK_INFO", sb.toString());
        return sb.toString();
    }

    public String u() {
        if (this.ay == null) {
            this.ay = AppInfo.e(this.O);
        }
        return this.ay;
    }

    public synchronized Map<String, PlugInBean> v() {
        HashMap map;
        if (this.ad == null || this.ad.size() <= 0) {
            map = null;
        } else {
            map = new HashMap(this.ad.size());
            map.putAll(this.ad);
        }
        return map;
    }

    public String w() {
        if (this.af == null) {
            this.af = b.l();
        }
        return this.af;
    }

    public Boolean x() {
        if (this.ah == null) {
            this.ah = Boolean.valueOf(b.n());
        }
        return this.ah;
    }

    public String y() {
        if (this.ai == null) {
            this.ai = "" + b.g(this.O);
            an.a("ROM ID: %s", this.ai);
        }
        return this.ai;
    }

    public String z() {
        if (this.aj == null) {
            this.aj = "" + b.e(this.O);
            an.a("SIM serial number: %s", this.aj);
        }
        return this.aj;
    }

    public String A() {
        if (this.ak == null) {
            this.ak = "" + b.d();
            an.a("Hardware serial number: %s", this.ak);
        }
        return this.ak;
    }

    public Map<String, String> B() {
        HashMap map;
        synchronized (this.aB) {
            map = this.aq.size() <= 0 ? null : new HashMap(this.aq);
        }
        return map;
    }

    public String f(String str) {
        String strRemove;
        if (aq.a(str)) {
            an.d("key should not be empty %s", "" + str);
            return null;
        }
        synchronized (this.aB) {
            strRemove = this.aq.remove(str);
        }
        return strRemove;
    }

    public void C() {
        synchronized (this.aB) {
            this.aq.clear();
        }
    }

    public String g(String str) {
        String str2;
        if (aq.a(str)) {
            an.d("key should not be empty %s", "" + str);
            return null;
        }
        synchronized (this.aB) {
            str2 = this.aq.get(str);
        }
        return str2;
    }

    public void b(String str, String str2) {
        if (aq.a(str) || aq.a(str2)) {
            an.d("key&value should not be empty %s %s", "" + str, "" + str2);
            return;
        }
        synchronized (this.aB) {
            this.aq.put(str, str2);
        }
    }

    public int D() {
        int size;
        synchronized (this.aB) {
            size = this.aq.size();
        }
        return size;
    }

    public Set<String> E() {
        Set<String> setKeySet;
        synchronized (this.aB) {
            setKeySet = this.aq.keySet();
        }
        return setKeySet;
    }

    public Map<String, String> F() {
        HashMap map;
        synchronized (this.aF) {
            map = this.ar.size() <= 0 ? null : new HashMap(this.ar);
        }
        return map;
    }

    public void c(String str, String str2) {
        if (aq.a(str) || aq.a(str2)) {
            an.d("server key&value should not be empty %s %s", "" + str, "" + str2);
            return;
        }
        synchronized (this.aC) {
            this.as.put(str, str2);
        }
    }

    public Map<String, String> G() {
        HashMap map;
        synchronized (this.aC) {
            map = this.as.size() <= 0 ? null : new HashMap(this.as);
        }
        return map;
    }

    public void a(int i) {
        synchronized (this.aD) {
            int i2 = this.ao;
            if (i2 != i) {
                this.ao = i;
                an.a("user scene tag %d changed to tag %d", Integer.valueOf(i2), Integer.valueOf(this.ao));
            }
        }
    }

    public int H() {
        int i;
        synchronized (this.aD) {
            i = this.ao;
        }
        return i;
    }

    public void b(int i) {
        int i2 = this.ap;
        if (i2 != i) {
            this.ap = i;
            an.a("server scene tag %d changed to tag %d", Integer.valueOf(i2), Integer.valueOf(this.ap));
        }
    }

    public int I() {
        return this.ap;
    }

    public synchronized Map<String, PlugInBean> J() {
        Map<String, PlugInBean> map;
        map = this.al;
        if (this.am != null) {
            map.putAll(this.am);
        }
        return map;
    }

    public int K() {
        return b.c();
    }

    public String L() {
        if (this.au == null) {
            this.au = b.o();
        }
        return this.au;
    }

    public String M() {
        if (this.av == null) {
            this.av = b.i(this.O);
        }
        return this.av;
    }

    public String N() {
        if (this.aw == null) {
            this.aw = b.j(this.O);
        }
        return this.aw;
    }

    public String O() {
        return b.k(this.O);
    }

    public String P() {
        if (this.ax == null) {
            this.ax = b.l(this.O);
        }
        return this.ax;
    }

    public long Q() {
        return b.m(this.O);
    }

    public boolean R() {
        if (this.G == null) {
            this.G = Boolean.valueOf(b.n(this.O));
            an.a("Is it a virtual machine? " + this.G, new Object[0]);
        }
        return this.G.booleanValue();
    }

    public boolean S() {
        if (this.H == null) {
            this.H = Boolean.valueOf(b.p(this.O));
            an.a("Does it has hook frame? " + this.H, new Object[0]);
        }
        return this.H.booleanValue();
    }

    public String T() {
        if (this.g == null) {
            this.g = AppInfo.g(this.O);
            an.a("Beacon channel " + this.g, new Object[0]);
        }
        return this.g;
    }
}
