package com.tencent.bugly.beta.upgrade;

import android.support.v4.app.NotificationCompat;
import com.tencent.bugly.beta.Beta;
import com.tencent.bugly.beta.global.d;
import com.tencent.bugly.beta.global.e;
import com.tencent.bugly.proguard.aa;
import com.tencent.bugly.proguard.ah;
import com.tencent.bugly.proguard.aj;
import com.tencent.bugly.proguard.an;
import com.tencent.bugly.proguard.bi;
import com.tencent.bugly.proguard.bk;
import com.tencent.bugly.proguard.p;
import com.tencent.bugly.proguard.q;
import com.tencent.bugly.proguard.y;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class a implements aj {
    public final int a;
    public final int b;
    public final Object[] c;
    public boolean d = false;

    public a(int i, int i2, Object... objArr) {
        this.a = i;
        this.b = i2;
        this.c = objArr;
    }

    @Override // com.tencent.bugly.proguard.aj
    public void a(int i) {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.tencent.bugly.proguard.aj
    public synchronized void a(int i, bi biVar, long j, long j2, boolean z, String str) {
        aa aaVar;
        bk bkVar;
        y yVar;
        aa aaVar2;
        try {
            if (!this.d && i == this.b) {
                Object[] objArr = new Object[4];
                objArr[0] = z ? "succ" : NotificationCompat.CATEGORY_ERROR;
                objArr[1] = Integer.valueOf(i);
                objArr[2] = Long.valueOf(j);
                objArr[3] = Long.valueOf(j2);
                an.a("upload %s:[%d] [sended %d] [recevied %d]", objArr);
                switch (this.a) {
                    case 1:
                        boolean zBooleanValue = ((Boolean) this.c[0]).booleanValue();
                        boolean zBooleanValue2 = ((Boolean) this.c[1]).booleanValue();
                        if (this.b == 804) {
                            y yVar2 = null;
                            if (!z || biVar == null || (aaVar2 = (aa) ah.a(biVar.c, aa.class)) == null) {
                                bkVar = null;
                            } else {
                                bk bkVar2 = aaVar2.a;
                                yVar2 = aaVar2.b;
                                bkVar = bkVar2;
                            }
                            c.a.a(bkVar);
                            BetaGrayStrategy betaGrayStrategy = (BetaGrayStrategy) this.c[2];
                            if (yVar2 != null) {
                                yVar = yVar2;
                            } else {
                                yVar = betaGrayStrategy != null ? betaGrayStrategy.a : null;
                            }
                            if (yVar != null) {
                                switch (yVar.p) {
                                    case 1:
                                        c.a.a(zBooleanValue, zBooleanValue2, z ? 0 : -1, yVar2, str);
                                        e.E.ae = 1;
                                        break;
                                    case 2:
                                        break;
                                    case 3:
                                        e.E.ae = 3;
                                        q.a.a(z ? 0 : -1, yVar2, false);
                                        if (c.a.f != null) {
                                            com.tencent.bugly.beta.utils.e.a(new d(18, c.a.f, 1, Boolean.valueOf(zBooleanValue)));
                                        } else if (zBooleanValue && !zBooleanValue2) {
                                            com.tencent.bugly.beta.utils.e.a(new d(5, Beta.strToastYourAreTheLatestVersion));
                                        }
                                        break;
                                    default:
                                        an.a("unexpected updatetype", new Object[0]);
                                        break;
                                }
                            } else {
                                c.a.a(zBooleanValue, zBooleanValue2, z ? 0 : -1, null, str);
                            }
                            this.d = true;
                        }
                        break;
                    case 2:
                        if (this.b == 803) {
                            if (z) {
                                if (biVar != null && (aaVar = (aa) ah.a(biVar.c, aa.class)) != null) {
                                    c.a.a(aaVar.a);
                                }
                                p.a.b();
                            }
                            this.d = true;
                        }
                        break;
                    default:
                        this.d = true;
                        break;
                }
            }
        } catch (Exception e) {
            if (!an.b(e)) {
                e.printStackTrace();
            }
        }
    }
}
