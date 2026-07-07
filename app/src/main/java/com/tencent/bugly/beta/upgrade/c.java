package com.tencent.bugly.beta.upgrade;

import android.support.graphics.drawable.PathInterpolatorCompat;
import android.text.TextUtils;
import com.tencent.bugly.beta.Beta;
import com.tencent.bugly.beta.download.BetaReceiver;
import com.tencent.bugly.beta.download.DownloadListener;
import com.tencent.bugly.beta.download.DownloadTask;
import com.tencent.bugly.beta.global.d;
import com.tencent.bugly.beta.global.e;
import com.tencent.bugly.beta.global.f;
import com.tencent.bugly.beta.ui.h;
import com.tencent.bugly.proguard.ah;
import com.tencent.bugly.proguard.an;
import com.tencent.bugly.proguard.aq;
import com.tencent.bugly.proguard.bk;
import com.tencent.bugly.proguard.m;
import com.tencent.bugly.proguard.p;
import com.tencent.bugly.proguard.w;
import com.tencent.bugly.proguard.y;
import com.tencent.bugly.proguard.z;
import java.util.HashMap;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class c {
    public static c a = new c();
    public BetaGrayStrategy b;
    public DownloadTask c;
    public DownloadListener d;
    public UpgradeListener e;
    public UpgradeStateListener f;
    public boolean g;
    public d h;
    public d i;
    public int j;
    private final Object k = new Object();
    private final Object l = new Object();
    private DownloadListener m = new com.tencent.bugly.beta.download.a(3, this, 0);
    private a n = null;
    private d o;
    private boolean p;

    /* JADX WARN: Removed duplicated region for block: B:44:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0263 A[PHI: r0
  0x0263: PHI (r0v6 com.tencent.bugly.beta.upgrade.BetaGrayStrategy) = (r0v5 com.tencent.bugly.beta.upgrade.BetaGrayStrategy), (r0v57 com.tencent.bugly.beta.upgrade.BetaGrayStrategy) binds: [B:27:0x008a, B:41:0x00e7] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.bugly.beta.upgrade.BetaGrayStrategy a(com.tencent.bugly.proguard.y r15) {
        /*
            Method dump skipped, instruction units count: 618
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.beta.upgrade.c.a(com.tencent.bugly.proguard.y):com.tencent.bugly.beta.upgrade.BetaGrayStrategy");
    }

    public void a(boolean z, boolean z2, int i, y yVar, String str) {
        synchronized (this.k) {
            this.b = a(yVar);
            this.g = z;
            if (this.e != null) {
                an.a("你已放弃让SDK来处理策略", new Object[0]);
                this.j = 3;
                if (this.b == null) {
                    an.a("betaStrategy is null", new Object[0]);
                }
                if (this.b != null && this.c == null) {
                    this.c = e.E.p.a(this.b.a.f.b, e.E.t.getAbsolutePath(), null, this.b.a.f.a);
                }
                if (this.c == null) {
                    an.a("用户自定义activity，创建task失败 [strategy:%s]", this.b);
                    this.b = null;
                    com.tencent.bugly.beta.global.a.a("st.bch");
                } else {
                    this.c.addListener(this.m);
                }
                com.tencent.bugly.beta.utils.e.a(new d(16, this.e, Integer.valueOf(i), this.b, Boolean.valueOf(z), Boolean.valueOf(z2)));
            }
            if (i != 0 && z && !z2 && this.b == null) {
                if (this.f != null) {
                    com.tencent.bugly.beta.utils.e.a(new d(18, this.f, -1, Boolean.valueOf(z)));
                } else {
                    com.tencent.bugly.beta.utils.e.a(new d(5, Beta.strToastCheckUpgradeError));
                }
                return;
            }
            if (this.b != null && this.b.a != null) {
                if (this.f != null) {
                    com.tencent.bugly.beta.utils.e.a(new d(18, this.f, 0, Boolean.valueOf(z)));
                }
                if (this.e == null) {
                    if (!z && this.b.a.g != 2) {
                        if (this.b.d && e.E.e) {
                            if ((com.tencent.bugly.beta.global.a.a(e.E.s) == 1 && e.E.S) || (com.tencent.bugly.beta.global.a.a(e.E.s) == 4 && e.E.T)) {
                                c();
                                return;
                            } else {
                                if (!z2) {
                                    a(z);
                                }
                                return;
                            }
                        }
                        if (this.b.c + this.b.a.i > System.currentTimeMillis() || this.b.a.h - this.b.b <= 0 || this.b.a.g == 3) {
                            return;
                        }
                    }
                    if (!z2) {
                        if (((com.tencent.bugly.beta.global.a.a(e.E.s) == 1 && e.E.S) || (com.tencent.bugly.beta.global.a.a(e.E.s) == 4 && e.E.T)) && !z) {
                            c();
                            return;
                        }
                        a(z);
                    }
                }
            } else if (this.f != null) {
                com.tencent.bugly.beta.utils.e.a(new d(18, this.f, 1, Boolean.valueOf(z)));
            } else if (z && !z2) {
                com.tencent.bugly.beta.utils.e.a(new d(5, Beta.strToastYourAreTheLatestVersion));
            }
        }
    }

    private y a() {
        if (this.b == null) {
            return null;
        }
        return this.b.a;
    }

    private DownloadTask b() {
        y yVarA = a();
        if (yVarA == null) {
            return null;
        }
        if (this.c == null) {
            this.c = e.E.p.a(yVarA.f.b, e.E.t.getAbsolutePath(), null, this.b.a.f.a);
        }
        return this.c;
    }

    private void c() {
        y yVarA = a();
        if (yVarA != null) {
            if (this.c == null) {
                this.c = b();
            }
            if (this.c != null) {
                com.tencent.bugly.beta.global.a.a("st.bch", this.b);
                BetaReceiver.addTask(this.c);
                if (this.c.getStatus() == 1) {
                    if (this.g && com.tencent.bugly.beta.global.a.a(e.E.s, this.c.getSaveFile(), yVarA.f.a)) {
                        p.a.a(new w("install", System.currentTimeMillis(), (byte) 0, 0L, yVarA.e, yVarA.m, yVarA.p, null));
                        return;
                    } else {
                        if (e.E.d) {
                            a(this.g);
                            return;
                        }
                        return;
                    }
                }
                this.c.download();
            }
        }
    }

    private void a(boolean z) {
        y yVarA = a();
        if (yVarA == null) {
            return;
        }
        if (System.currentTimeMillis() <= yVarA.a() - 86400000) {
            an.e(System.currentTimeMillis() + "ms", new Object[0]);
            return;
        }
        f.a.a(e.E.p, yVarA.l);
        if (this.c == null) {
            this.c = b();
        }
        if (this.c != null) {
            if (!z && this.c.getStatus() == 2) {
                an.a("Task is downloading %s %s", yVarA.m, this.c.getDownloadUrl());
                return;
            }
            this.c.addListener(this.m);
            if (this.d != null) {
                this.c.addListener(this.d);
            }
            h hVar = h.v;
            hVar.a(yVarA, this.c);
            hVar.r = new d(3, this.b, this.c);
            hVar.s = new d(4, this.b, this.c, Boolean.valueOf(z));
            this.b.c = System.currentTimeMillis();
            com.tencent.bugly.beta.global.a.a("st.bch", this.b);
            if (z) {
                f.a.a(new d(2, hVar, Boolean.valueOf(z)), PathInterpolatorCompat.MAX_NUM_POINTS);
                return;
            }
            f fVar = f.a;
            Object[] objArr = new Object[2];
            objArr[0] = hVar;
            objArr[1] = Boolean.valueOf(z || yVarA.g == 2);
            fVar.a(new d(2, objArr));
        }
    }

    public void a(boolean z, boolean z2, int i) {
        synchronized (this.l) {
            BetaGrayStrategy betaGrayStrategy = (BetaGrayStrategy) com.tencent.bugly.beta.global.a.a("st.bch", BetaGrayStrategy.CREATOR);
            BetaGrayStrategy betaGrayStrategy2 = (!z || betaGrayStrategy == null || betaGrayStrategy.a == null || betaGrayStrategy.a.p != 3) ? betaGrayStrategy : null;
            if (this.n == null || this.n.d || this.p != z) {
                this.p = z;
                if (this.n != null) {
                    this.n.d = true;
                }
                this.n = new a(1, 804, Boolean.valueOf(z), Boolean.valueOf(z2), betaGrayStrategy2);
                this.o = new d(12, false, this.n);
                String str = "";
                long j = 0;
                if (betaGrayStrategy2 != null) {
                    try {
                        if (betaGrayStrategy2.a != null) {
                            str = betaGrayStrategy2.a.m;
                            j = betaGrayStrategy2.a.o;
                        }
                    } catch (Throwable th) {
                        if (!an.b(th)) {
                            th.printStackTrace();
                        }
                    }
                }
                HashMap map = new HashMap();
                map.put("G16", e.E.L);
                b.a.a(804, ah.a((m) new z(z ? 1 : 0, str, j, map)), this.n, z, e.E.F.a.e);
                if ((!z && !z2) || (betaGrayStrategy2 != null && betaGrayStrategy2.a != null && betaGrayStrategy2.a.p == 2)) {
                    com.tencent.bugly.beta.utils.e.b(this.o);
                    com.tencent.bugly.beta.utils.e.a(this.o, 6000L);
                }
            } else {
                synchronized (this.n) {
                    this.n.c[0] = Boolean.valueOf(z);
                    this.n.c[1] = Boolean.valueOf(z2);
                }
                this.o.b[0] = false;
                if (!z) {
                    com.tencent.bugly.beta.utils.e.b(this.o);
                    com.tencent.bugly.beta.utils.e.a(this.o, 6000L);
                } else {
                    com.tencent.bugly.beta.utils.e.b(this.o);
                    com.tencent.bugly.beta.utils.e.a(this.o, 6000L);
                }
            }
        }
    }

    public void a(bk bkVar) {
        if (e.E.F == null) {
            e.E.F = new BetaUploadStrategy();
        }
        if (bkVar != null && e.E.F.b != bkVar.h) {
            e.E.F.b = bkVar.h;
            e.E.F.a.b = bkVar.b;
            e.E.F.a.c = bkVar.c;
            e.E.F.a.h = bkVar.h;
            if (aq.c(bkVar.d)) {
                e.E.F.a.d = bkVar.d;
            }
            if (aq.c(bkVar.e)) {
                e.E.F.a.e = bkVar.e;
            }
            if (bkVar.f != null && !TextUtils.isEmpty(bkVar.f.a)) {
                e.E.F.a.f.a = bkVar.f.a;
            }
            if (bkVar.g != null && bkVar.g.size() > 0) {
                e.E.F.a.g = bkVar.g;
            }
            if (aq.c(bkVar.i)) {
                e.E.F.a.i = bkVar.i;
            }
            if (aq.c(bkVar.j)) {
                e.E.F.a.j = bkVar.j;
            }
            com.tencent.bugly.beta.global.a.a("us.bch", e.E.F);
        }
    }
}
