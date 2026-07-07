package com.tencent.bugly.proguard;

import android.content.Context;
import android.os.Process;
import com.tencent.bugly.BuglyStrategy;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import ecarx.usbhost.UsbHostInfo;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class al implements Runnable {
    public int a;
    public int b;
    protected int c;
    protected long d;
    protected long e;
    protected boolean f;
    private final Context g;
    private final int h;
    private final byte[] i;
    private final com.tencent.bugly.crashreport.common.info.a j;
    private final com.tencent.bugly.crashreport.common.strategy.a k;
    private final ai l;
    private final ak m;
    private final int n;
    private final aj o;
    private final aj p;
    private String q;
    private final String r;
    private final Map<String, String> s;
    private boolean t;

    public al(Context context, int i, int i2, byte[] bArr, String str, String str2, aj ajVar, boolean z, boolean z2) {
        this(context, i, i2, bArr, str, str2, ajVar, z, 2, BuglyStrategy.a.MAX_USERDATA_VALUE_LENGTH, z2, null);
    }

    public al(Context context, int i, int i2, byte[] bArr, String str, String str2, aj ajVar, boolean z, int i3, int i4, boolean z2, Map<String, String> map) {
        this.a = 2;
        this.b = BuglyStrategy.a.MAX_USERDATA_VALUE_LENGTH;
        this.q = null;
        this.c = 0;
        this.d = 0L;
        this.e = 0L;
        this.f = true;
        this.t = false;
        this.g = context;
        this.j = com.tencent.bugly.crashreport.common.info.a.a(context);
        this.i = bArr;
        this.k = com.tencent.bugly.crashreport.common.strategy.a.a();
        this.l = ai.a(context);
        this.m = ak.a();
        this.n = i;
        this.q = str;
        this.r = str2;
        this.o = ajVar;
        this.p = this.m.a;
        this.f = z;
        this.h = i2;
        if (i3 > 0) {
            this.a = i3;
        }
        if (i4 > 0) {
            this.b = i4;
        }
        this.t = z2;
        this.s = map;
    }

    protected void a() {
        this.m.a(this.n, System.currentTimeMillis());
        if (this.o != null) {
            this.o.a(this.h);
        }
        if (this.p != null) {
            this.p.a(this.h);
        }
    }

    protected void a(int i, String str) {
        an.e("[Upload] Failed to upload(%d): %s", Integer.valueOf(i), str);
    }

    protected void a(bi biVar, boolean z, int i, String str, int i2) {
        String strValueOf;
        switch (this.h) {
            case 630:
            case 830:
                strValueOf = "crash";
                break;
            case 640:
            case 840:
                strValueOf = "userinfo";
                break;
            default:
                strValueOf = String.valueOf(this.h);
                break;
        }
        if (z) {
            an.a("[Upload] Success: %s", strValueOf);
        } else {
            an.e("[Upload] Failed to upload(%d) %s: %s", Integer.valueOf(i), strValueOf, str);
            if (this.f) {
                this.m.a(i2, (bi) null);
            }
        }
        if (this.d + this.e > 0) {
            this.m.a(this.m.a(this.t) + this.d + this.e, this.t);
        }
        if (this.o != null) {
            this.o.a(this.h, biVar, this.d, this.e, z, str);
        }
        if (this.p != null) {
            this.p.a(this.h, biVar, this.d, this.e, z, str);
        }
    }

    protected boolean a(bi biVar, com.tencent.bugly.crashreport.common.info.a aVar, com.tencent.bugly.crashreport.common.strategy.a aVar2) {
        if (biVar == null) {
            an.d("resp == null!", new Object[0]);
            return false;
        }
        if (biVar.a != 0) {
            an.e("resp result error %d", Byte.valueOf(biVar.a));
            return false;
        }
        try {
            if (!aq.a(biVar.d) && !com.tencent.bugly.crashreport.common.info.a.b().i().equals(biVar.d)) {
                ae.a().a(com.tencent.bugly.crashreport.common.strategy.a.a, "gateway", biVar.d.getBytes("UTF-8"), (ad) null, true);
                aVar.d(biVar.d);
            }
            if (!aq.a(biVar.g) && !com.tencent.bugly.crashreport.common.info.a.b().j().equals(biVar.g)) {
                ae.a().a(com.tencent.bugly.crashreport.common.strategy.a.a, UsbHostInfo.c, biVar.g.getBytes("UTF-8"), (ad) null, true);
                aVar.e(biVar.g);
            }
        } catch (Throwable th) {
            an.a(th);
        }
        aVar.o = biVar.e;
        if (biVar.b == 510) {
            if (biVar.c == null) {
                an.e("[Upload] Strategy data is null. Response cmd: %d", Integer.valueOf(biVar.b));
                return false;
            }
            bk bkVar = (bk) ah.a(biVar.c, bk.class);
            if (bkVar == null) {
                an.e("[Upload] Failed to decode strategy from server. Response cmd: %d", Integer.valueOf(biVar.b));
                return false;
            }
            aVar2.a(bkVar);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public void run() {
        byte[] bArrA;
        Map<String, String> map;
        byte[] bArrB;
        try {
            this.c = 0;
            this.d = 0L;
            this.e = 0L;
            byte[] bArrA2 = this.i;
            if (com.tencent.bugly.crashreport.common.info.b.f(this.g) == null) {
                a(null, false, 0, "network is not available", 0);
                return;
            }
            if (bArrA2 == null || bArrA2.length == 0) {
                a(null, false, 0, "request package is empty!", 0);
                return;
            }
            long jA = this.m.a(this.t);
            if (((long) bArrA2.length) + jA >= 2097152) {
                an.e("[Upload] Upload too much data, try next time: %d/%d", Long.valueOf(jA), 2097152L);
                a(null, false, 0, "over net consume: " + (2097152 / 1024) + "K", 0);
                return;
            }
            an.c("[Upload] Run upload task with cmd: %d", Integer.valueOf(this.h));
            if (this.g == null || this.j == null || this.k == null || this.l == null) {
                a(null, false, 0, "illegal access error", 0);
                return;
            }
            StrategyBean strategyBeanC = this.k.c();
            if (strategyBeanC == null) {
                a(null, false, 0, "illegal local strategy", 0);
                return;
            }
            int i = 0;
            HashMap map2 = new HashMap();
            map2.put("prodId", this.j.f());
            map2.put("bundleId", this.j.d);
            map2.put("appVer", this.j.p);
            if (this.s != null) {
                map2.putAll(this.s);
            }
            if (this.f) {
                map2.put("cmd", Integer.toString(this.h));
                map2.put("platformId", Byte.toString((byte) 1));
                this.j.getClass();
                map2.put("sdkVer", "2.6.5");
                map2.put("strategylastUpdateTime", Long.toString(strategyBeanC.p));
                if (!this.m.a(map2)) {
                    a(null, false, 0, "failed to add security info to HTTP headers", 0);
                    return;
                }
                byte[] bArrA3 = aq.a(bArrA2, 2);
                if (bArrA3 == null) {
                    a(null, false, 0, "failed to zip request body", 0);
                    return;
                }
                bArrA2 = this.m.a(bArrA3);
                if (bArrA2 == null) {
                    a(null, false, 0, "failed to encrypt request body", 0);
                    return;
                }
            }
            byte[] bArr = bArrA2;
            a();
            int i2 = -1;
            int i3 = 0;
            String str = this.q;
            while (true) {
                int i4 = i3 + 1;
                if (i3 < this.a) {
                    if (i4 > 1) {
                        an.d("[Upload] Failed to upload last time, wait and try(%d) again.", Integer.valueOf(i4));
                        aq.b(this.b);
                        if (i4 == this.a) {
                            an.d("[Upload] Use the back-up url at the last time: %s", this.r);
                            str = this.r;
                        }
                    }
                    an.c("[Upload] Send %d bytes", Integer.valueOf(bArr.length));
                    String strA = this.f ? a(str) : str;
                    an.c("[Upload] Upload to %s with cmd %d (pid=%d | tid=%d).", strA, Integer.valueOf(this.h), Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
                    bArrA = this.l.a(strA, bArr, this, map2);
                    if (bArrA == null) {
                        a(1, "Failed to upload for no response!");
                        i = 1;
                        i3 = i4;
                        str = strA;
                    } else {
                        map = this.l.b;
                        if (!this.f) {
                            break;
                        }
                        if (!a(map)) {
                            an.c("[Upload] Headers from server is not valid, just try again (pid=%d | tid=%d).", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
                            a(1, "[Upload] Failed to upload for no status header.");
                            if (map != null) {
                                for (Map.Entry<String, String> entry : map.entrySet()) {
                                    an.c(String.format("[key]: %s, [value]: %s", entry.getKey(), entry.getValue()), new Object[0]);
                                }
                            }
                            an.c("[Upload] Failed to upload for no status header.", new Object[0]);
                            i = 1;
                            i3 = i4;
                            str = strA;
                        } else {
                            try {
                                i2 = Integer.parseInt(map.get("status"));
                                an.c("[Upload] Status from server is %d (pid=%d | tid=%d).", Integer.valueOf(i2), Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
                                if (i2 != 0) {
                                    if (i2 == 2) {
                                        if (this.d + this.e > 0) {
                                            this.m.a(this.m.a(this.t) + this.d + this.e, this.t);
                                        }
                                        this.m.a(i2, (bi) null);
                                        an.a("[Upload] Session ID is invalid, will try again immediately (pid=%d | tid=%d).", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
                                        this.m.a(this.n, this.h, this.i, this.q, this.r, this.o, this.a, this.b, true, this.s);
                                        return;
                                    }
                                    a(null, false, 1, "status of server is " + i2, i2);
                                    return;
                                }
                            } catch (Throwable th) {
                                a(1, "[Upload] Failed to upload for format of status header is invalid: " + Integer.toString(i2));
                                i = 1;
                                i3 = i4;
                                str = strA;
                            }
                        }
                    }
                } else {
                    a(null, false, i, "failed after many attempts", 0);
                    return;
                }
            }
            an.c("[Upload] Received %d bytes", Integer.valueOf(bArrA.length));
            if (!this.f) {
                bArrB = bArrA;
            } else {
                if (bArrA.length == 0) {
                    for (Map.Entry<String, String> entry2 : map.entrySet()) {
                        an.c("[Upload] HTTP headers from server: key = %s, value = %s", entry2.getKey(), entry2.getValue());
                    }
                    a(null, false, 1, "response data from server is empty", 0);
                    return;
                }
                byte[] bArrB2 = this.m.b(bArrA);
                if (bArrB2 == null) {
                    a(null, false, 1, "failed to decrypt response from server", 0);
                    return;
                }
                bArrB = aq.b(bArrB2, 2);
                if (bArrB == null) {
                    a(null, false, 1, "failed unzip(Gzip) response from server", 0);
                    return;
                }
            }
            bi biVarA = ah.a(bArrB, strategyBeanC, this.f);
            if (biVarA == null) {
                a(null, false, 1, "failed to decode response package", 0);
                return;
            }
            if (this.f) {
                this.m.a(i2, biVarA);
            }
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(biVarA.b);
            objArr[1] = Integer.valueOf(biVarA.c == null ? 0 : biVarA.c.length);
            an.c("[Upload] Response cmd is: %d, length of sBuffer is: %d", objArr);
            if (!a(biVarA, this.j, this.k)) {
                a(biVarA, false, 2, "failed to process response package", 0);
            } else {
                a(biVarA, true, 2, "successfully uploaded", 0);
            }
        } catch (Throwable th2) {
            if (!an.a(th2)) {
                th2.printStackTrace();
            }
        }
    }

    public void a(String str, long j, String str2) {
        this.c++;
        this.d += j;
    }

    public void a(long j) {
        this.e += j;
    }

    private static String a(String str) {
        if (!aq.a(str)) {
            try {
                return String.format("%s?aid=%s", str, UUID.randomUUID().toString());
            } catch (Throwable th) {
                an.a(th);
                return str;
            }
        }
        return str;
    }

    private static boolean a(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            an.d("[Upload] Headers is empty.", new Object[0]);
            return false;
        }
        if (!map.containsKey("status")) {
            an.d("[Upload] Headers does not contain %s", "status");
            return false;
        }
        if (!map.containsKey("Bugly-Version")) {
            an.d("[Upload] Headers does not contain %s", "Bugly-Version");
            return false;
        }
        String str = map.get("Bugly-Version");
        if (!str.contains("bugly")) {
            an.d("[Upload] Bugly version is not valid: %s", str);
            return false;
        }
        an.c("[Upload] Bugly version from headers is: %s", str);
        return true;
    }
}
