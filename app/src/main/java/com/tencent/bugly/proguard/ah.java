package com.tencent.bugly.proguard;

import android.content.Context;
import com.tencent.bugly.crashreport.biz.UserInfoBean;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class ah {
    public static bl a(UserInfoBean userInfoBean, com.tencent.bugly.crashreport.common.info.a aVar) {
        if (userInfoBean == null) {
            return null;
        }
        bl blVar = new bl();
        blVar.a = userInfoBean.e;
        blVar.e = userInfoBean.j;
        blVar.d = userInfoBean.c;
        blVar.c = userInfoBean.d;
        blVar.g = com.tencent.bugly.crashreport.common.info.a.b().i();
        blVar.h = userInfoBean.o == 1;
        switch (userInfoBean.b) {
            case 1:
                blVar.b = (byte) 1;
                break;
            case 2:
                blVar.b = (byte) 4;
                break;
            case 3:
                blVar.b = (byte) 2;
                break;
            case 4:
                blVar.b = (byte) 3;
                break;
            default:
                if (userInfoBean.b >= 10 && userInfoBean.b < 20) {
                    blVar.b = (byte) userInfoBean.b;
                } else {
                    an.e("unknown uinfo type %d ", Integer.valueOf(userInfoBean.b));
                    return null;
                }
                break;
        }
        blVar.f = new HashMap();
        if (userInfoBean.p >= 0) {
            blVar.f.put("C01", "" + userInfoBean.p);
        }
        if (userInfoBean.q >= 0) {
            blVar.f.put("C02", "" + userInfoBean.q);
        }
        if (userInfoBean.r != null && userInfoBean.r.size() > 0) {
            for (Map.Entry<String, String> entry : userInfoBean.r.entrySet()) {
                blVar.f.put("C03_" + entry.getKey(), entry.getValue());
            }
        }
        if (userInfoBean.s != null && userInfoBean.s.size() > 0) {
            for (Map.Entry<String, String> entry2 : userInfoBean.s.entrySet()) {
                blVar.f.put("C04_" + entry2.getKey(), entry2.getValue());
            }
        }
        blVar.f.put("A36", "" + (!userInfoBean.l));
        blVar.f.put("F02", "" + userInfoBean.g);
        blVar.f.put("F03", "" + userInfoBean.h);
        blVar.f.put("F04", "" + userInfoBean.j);
        blVar.f.put("F05", "" + userInfoBean.i);
        blVar.f.put("F06", "" + userInfoBean.m);
        blVar.f.put("F10", "" + userInfoBean.k);
        an.c("summary type %d vm:%d", Byte.valueOf(blVar.b), Integer.valueOf(blVar.f.size()));
        return blVar;
    }

    public static bm a(List<UserInfoBean> list, int i) {
        if (list == null || list.size() == 0) {
            return null;
        }
        com.tencent.bugly.crashreport.common.info.a aVarB = com.tencent.bugly.crashreport.common.info.a.b();
        if (aVarB == null) {
            return null;
        }
        aVarB.t();
        bm bmVar = new bm();
        bmVar.b = aVarB.e;
        bmVar.c = aVarB.h();
        ArrayList<bl> arrayList = new ArrayList<>();
        Iterator<UserInfoBean> it = list.iterator();
        while (it.hasNext()) {
            bl blVarA = a(it.next(), aVarB);
            if (blVarA != null) {
                arrayList.add(blVarA);
            }
        }
        bmVar.d = arrayList;
        bmVar.e = new HashMap();
        bmVar.e.put("A7", "" + aVarB.l);
        bmVar.e.put("A6", "" + aVarB.s());
        bmVar.e.put("A5", "" + aVarB.r());
        bmVar.e.put("A2", "" + aVarB.p());
        bmVar.e.put("A1", "" + aVarB.p());
        bmVar.e.put("A24", "" + aVarB.n);
        bmVar.e.put("A17", "" + aVarB.q());
        bmVar.e.put("A15", "" + aVarB.w());
        bmVar.e.put("A13", "" + aVarB.x());
        bmVar.e.put("F08", "" + aVarB.B);
        bmVar.e.put("F09", "" + aVarB.C);
        Map<String, String> mapG = aVarB.G();
        if (mapG != null && mapG.size() > 0) {
            for (Map.Entry<String, String> entry : mapG.entrySet()) {
                bmVar.e.put("C04_" + entry.getKey(), entry.getValue());
            }
        }
        switch (i) {
            case 1:
                bmVar.a = (byte) 1;
                break;
            case 2:
                bmVar.a = (byte) 2;
                break;
            default:
                an.e("unknown up type %d ", Integer.valueOf(i));
                return null;
        }
        return bmVar;
    }

    public static <T extends m> T a(byte[] bArr, Class<T> cls) {
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        try {
            T tNewInstance = cls.newInstance();
            k kVar = new k(bArr);
            kVar.a("utf-8");
            tNewInstance.a(kVar);
            return tNewInstance;
        } catch (Throwable th) {
            if (!an.b(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    public static bh a(Context context, int i, byte[] bArr) {
        com.tencent.bugly.crashreport.common.info.a aVarB = com.tencent.bugly.crashreport.common.info.a.b();
        StrategyBean strategyBeanC = com.tencent.bugly.crashreport.common.strategy.a.a().c();
        if (aVarB == null || strategyBeanC == null) {
            an.e("Can not create request pkg for parameters is invalid.", new Object[0]);
            return null;
        }
        try {
            bh bhVar = new bh();
            synchronized (aVarB) {
                bhVar.a = aVarB.c;
                bhVar.b = aVarB.f();
                bhVar.c = aVarB.d;
                bhVar.d = aVarB.p;
                bhVar.e = aVarB.r;
                aVarB.getClass();
                bhVar.f = "2.6.5";
                bhVar.g = i;
                bhVar.h = bArr == null ? "".getBytes() : bArr;
                bhVar.i = aVarB.m;
                bhVar.j = aVarB.n;
                bhVar.k = new HashMap();
                bhVar.l = aVarB.e();
                bhVar.m = strategyBeanC.p;
                bhVar.o = aVarB.h();
                bhVar.p = com.tencent.bugly.crashreport.common.info.b.f(context);
                bhVar.q = System.currentTimeMillis();
                bhVar.r = "" + aVarB.k();
                bhVar.s = aVarB.j();
                bhVar.t = "" + aVarB.m();
                bhVar.u = aVarB.l();
                bhVar.v = "" + aVarB.n();
                bhVar.w = bhVar.p;
                aVarB.getClass();
                bhVar.n = "com.tencent.bugly";
                bhVar.k.put("A26", "" + aVarB.y());
                bhVar.k.put("A60", "" + aVarB.z());
                bhVar.k.put("A61", "" + aVarB.A());
                bhVar.k.put("A62", "" + aVarB.R());
                bhVar.k.put("A63", "" + aVarB.S());
                bhVar.k.put("F11", "" + aVarB.F);
                bhVar.k.put("F12", "" + aVarB.E);
                bhVar.k.put("G1", "" + aVarB.u());
                bhVar.k.put("A64", "" + aVarB.T());
                if (aVarB.J) {
                    bhVar.k.put("G2", "" + aVarB.L());
                    bhVar.k.put("G3", "" + aVarB.M());
                    bhVar.k.put("G4", "" + aVarB.N());
                    bhVar.k.put("G5", "" + aVarB.O());
                    bhVar.k.put("G6", "" + aVarB.P());
                    bhVar.k.put("G7", "" + Long.toString(aVarB.Q()));
                }
                bhVar.k.put("D3", "" + aVarB.q);
                if (com.tencent.bugly.b.b != null) {
                    for (com.tencent.bugly.a aVar : com.tencent.bugly.b.b) {
                        if (aVar.versionKey != null && aVar.version != null) {
                            bhVar.k.put(aVar.versionKey, aVar.version);
                        }
                    }
                }
                bhVar.k.put("G15", aq.c("G15", ""));
                bhVar.k.put("D4", aq.c("D4", "0"));
            }
            ak akVarA = ak.a();
            if (akVarA != null && !akVarA.b && bArr != null) {
                bhVar.h = aq.a(bhVar.h, 2, 1, strategyBeanC.u);
                if (bhVar.h == null) {
                    an.e("reqPkg sbuffer error!", new Object[0]);
                    return null;
                }
            }
            Map<String, String> mapF = aVarB.F();
            if (mapF != null) {
                for (Map.Entry<String, String> entry : mapF.entrySet()) {
                    bhVar.k.put(entry.getKey(), entry.getValue());
                }
            }
            return bhVar;
        } catch (Throwable th) {
            if (!an.b(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    public static byte[] a(Object obj) {
        try {
            e eVar = new e();
            eVar.b();
            eVar.a("utf-8");
            eVar.a(1);
            eVar.b("RqdServer");
            eVar.c("sync");
            eVar.a("detail", obj);
            return eVar.a();
        } catch (Throwable th) {
            if (!an.b(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    public static bi a(byte[] bArr, StrategyBean strategyBean, boolean z) {
        if (bArr != null) {
            try {
                e eVar = new e();
                eVar.b();
                eVar.a("utf-8");
                eVar.a(bArr);
                Object objB = eVar.b("detail", new bi());
                bi biVar = bi.class.isInstance(objB) ? (bi) bi.class.cast(objB) : null;
                if (!z && biVar != null && biVar.c != null && biVar.c.length > 0) {
                    an.c("resp buf %d", Integer.valueOf(biVar.c.length));
                    biVar.c = aq.b(biVar.c, 2, 1, StrategyBean.d);
                    if (biVar.c == null) {
                        an.e("resp sbuffer error!", new Object[0]);
                        return null;
                    }
                    return biVar;
                }
                return biVar;
            } catch (Throwable th) {
                if (!an.b(th)) {
                    th.printStackTrace();
                }
            }
        }
        return null;
    }

    public static byte[] a(m mVar) {
        try {
            l lVar = new l();
            lVar.a("utf-8");
            mVar.a(lVar);
            return lVar.b();
        } catch (Throwable th) {
            if (!an.b(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }
}
