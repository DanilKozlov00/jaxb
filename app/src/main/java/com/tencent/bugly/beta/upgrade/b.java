package com.tencent.bugly.beta.upgrade;

import android.support.v4.view.PointerIconCompat;
import android.text.TextUtils;
import com.tencent.bugly.beta.global.e;
import com.tencent.bugly.proguard.ah;
import com.tencent.bugly.proguard.aj;
import com.tencent.bugly.proguard.ak;
import com.tencent.bugly.proguard.an;
import com.tencent.bugly.proguard.bh;
import com.tencent.bugly.proguard.m;
import com.tencent.bugly.proguard.x;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class b {
    public static b a = new b();

    protected synchronized void a(int i, byte[] bArr, a aVar, boolean z, String str) {
        com.tencent.bugly.crashreport.common.info.a aVarB = com.tencent.bugly.crashreport.common.info.a.b();
        try {
            bh bhVarA = ah.a(e.E.s, i, bArr);
            if (bhVarA != null) {
                e eVar = e.E;
                bhVarA.b = eVar.u;
                if (!TextUtils.isEmpty(eVar.P)) {
                    bhVarA.e = eVar.P;
                }
                if (bhVarA.k != null) {
                    bhVarA.k.put("G6", eVar.v);
                    bhVarA.k.put("G10", "1.4.0");
                    bhVarA.k.put("G3", "" + eVar.x);
                    bhVarA.k.put("G11", String.valueOf(eVar.w));
                    bhVarA.k.put("G7", "" + aVarB.m());
                    bhVarA.k.put("G8", "" + aVarB.k());
                    bhVarA.k.put("G9", "" + aVarB.l());
                    bhVarA.k.put("G2", String.valueOf(com.tencent.bugly.beta.global.a.a(e.E.s)));
                    bhVarA.k.put("G12", String.valueOf(eVar.o));
                    bhVarA.k.put("A21", "" + aVarB.g());
                    bhVarA.k.put("A22", "" + aVarB.h());
                    bhVarA.k.put("G13", "" + eVar.J);
                    bhVarA.k.put("G14", "" + eVar.K);
                    bhVarA.k.put("G15", "" + eVar.M);
                    bhVarA.k.put("G17", "" + aVarB.x());
                    bhVarA.k.put("C01", "" + aVarB.H());
                    bhVarA.k.put("G18", "" + aVarB.g());
                    Map<String, String> mapB = aVarB.B();
                    if (mapB != null && mapB.size() > 0) {
                        for (Map.Entry<String, String> entry : mapB.entrySet()) {
                            bhVarA.k.put("C03_" + entry.getKey(), entry.getValue());
                        }
                    }
                    an.c("app version is: [%s.%s], [deviceId:%s], channel: [%s], base tinkerId:[%s], patch tinkerId:[%s], patch version:[%s]", eVar.x, Integer.valueOf(eVar.w), aVarB.h(), bhVarA.e, eVar.J, eVar.K, eVar.M);
                    HashMap map = new HashMap();
                    map.put("grayStrategyUpdateTime", e.E.F.b + "");
                    if (z) {
                        ak.a().a(PointerIconCompat.TYPE_HAND, bhVarA.g, ah.a((Object) bhVarA), str, str, aVar, 0, 1, true, map);
                    } else {
                        ak.a().a(PointerIconCompat.TYPE_HAND, bhVarA.g, ah.a((Object) bhVarA), str, str, (aj) aVar, false, (Map<String, String>) map);
                    }
                }
            }
        } catch (Throwable th) {
            if (!an.a(th)) {
                th.printStackTrace();
            }
            aVar.a(i, null, 0L, 0L, false, "sendRequest failed");
        }
    }

    public synchronized void a(x xVar, boolean z) {
        if (xVar != null) {
            try {
                a(803, ah.a((m) xVar), new a(2, 803, xVar, Boolean.valueOf(z)), false, e.E.F.a.d);
            } catch (Throwable th) {
                if (!an.b(th)) {
                    th.printStackTrace();
                }
            }
        }
    }
}
