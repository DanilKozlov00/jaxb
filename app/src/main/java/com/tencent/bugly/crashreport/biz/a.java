package com.tencent.bugly.crashreport.biz;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.support.v4.view.PointerIconCompat;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.proguard.ad;
import com.tencent.bugly.proguard.ae;
import com.tencent.bugly.proguard.ah;
import com.tencent.bugly.proguard.aj;
import com.tencent.bugly.proguard.ak;
import com.tencent.bugly.proguard.am;
import com.tencent.bugly.proguard.an;
import com.tencent.bugly.proguard.aq;
import com.tencent.bugly.proguard.bh;
import com.tencent.bugly.proguard.bi;
import com.tencent.bugly.proguard.bm;
import com.tencent.bugly.proguard.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class a {
    private Context a;
    private long b;
    private int c;
    private boolean d;

    public a(Context context, boolean z) {
        this.d = true;
        this.a = context;
        this.d = z;
    }

    private static UserInfoBean a(Context context, int i) {
        com.tencent.bugly.crashreport.common.info.a aVarA = com.tencent.bugly.crashreport.common.info.a.a(context);
        UserInfoBean userInfoBean = new UserInfoBean();
        userInfoBean.b = i;
        userInfoBean.c = aVarA.e;
        userInfoBean.d = aVarA.g();
        userInfoBean.e = System.currentTimeMillis();
        userInfoBean.f = -1L;
        userInfoBean.n = aVarA.p;
        userInfoBean.o = i != 1 ? 0 : 1;
        userInfoBean.l = aVarA.a();
        userInfoBean.m = aVarA.v;
        userInfoBean.g = aVarA.w;
        userInfoBean.h = aVarA.x;
        userInfoBean.i = aVarA.y;
        userInfoBean.k = aVarA.z;
        userInfoBean.r = aVarA.B();
        userInfoBean.s = aVarA.G();
        userInfoBean.p = aVarA.H();
        userInfoBean.q = aVarA.I();
        return userInfoBean;
    }

    public void a(int i, boolean z, long j) {
        com.tencent.bugly.crashreport.common.strategy.a aVarA = com.tencent.bugly.crashreport.common.strategy.a.a();
        if (aVarA != null && !aVarA.c().h && i != 1 && i != 3) {
            an.e("UserInfo is disable", new Object[0]);
            return;
        }
        if (i == 1 || i == 3) {
            this.c++;
        }
        am.a().a(new RunnableC0004a(a(this.a, i), z), j);
    }

    public void a(long j) {
        am.a().a(new RunnableC0004a(null, true), j);
    }

    public void b(long j) {
        am.a().a(new c(j), j);
    }

    public void a() {
        this.b = aq.b() + 86400000;
        am.a().a(new b(), (this.b - System.currentTimeMillis()) + 5000);
    }

    /* JADX INFO: renamed from: com.tencent.bugly.crashreport.biz.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BUGLY */
    class RunnableC0004a implements Runnable {
        private boolean b;
        private UserInfoBean c;

        public RunnableC0004a(UserInfoBean userInfoBean, boolean z) {
            this.c = userInfoBean;
            this.b = z;
        }

        private void a(UserInfoBean userInfoBean) {
            com.tencent.bugly.crashreport.common.info.a aVarB;
            if (userInfoBean != null && (aVarB = com.tencent.bugly.crashreport.common.info.a.b()) != null) {
                userInfoBean.j = aVarB.e();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (this.c != null) {
                    a(this.c);
                    an.c("[UserInfo] Record user info.", new Object[0]);
                    a.this.a(this.c, false);
                }
                if (this.b) {
                    a.this.b();
                }
            } catch (Throwable th) {
                if (!an.a(th)) {
                    th.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void c() {
        ak akVarA;
        com.tencent.bugly.crashreport.common.strategy.a aVarA;
        final List<UserInfoBean> arrayList;
        boolean z;
        boolean z2;
        synchronized (this) {
            if (this.d && (akVarA = ak.a()) != null && (aVarA = com.tencent.bugly.crashreport.common.strategy.a.a()) != null && (!aVarA.b() || akVarA.b(PointerIconCompat.TYPE_CONTEXT_MENU))) {
                String str = com.tencent.bugly.crashreport.common.info.a.a(this.a).e;
                ArrayList arrayList2 = new ArrayList();
                List<UserInfoBean> listA = a(str);
                if (listA != null) {
                    int size = listA.size() - 20;
                    if (size > 0) {
                        for (int i = 0; i < listA.size() - 1; i++) {
                            for (int i2 = i + 1; i2 < listA.size(); i2++) {
                                if (listA.get(i).e > listA.get(i2).e) {
                                    UserInfoBean userInfoBean = listA.get(i);
                                    listA.set(i, listA.get(i2));
                                    listA.set(i2, userInfoBean);
                                }
                            }
                        }
                        for (int i3 = 0; i3 < size; i3++) {
                            arrayList2.add(listA.get(i3));
                        }
                    }
                    Iterator<UserInfoBean> it = listA.iterator();
                    int i4 = 0;
                    while (it.hasNext()) {
                        UserInfoBean next = it.next();
                        if (next.f != -1) {
                            it.remove();
                            if (next.e < aq.b()) {
                                arrayList2.add(next);
                            }
                        }
                        i4 = (next.e <= System.currentTimeMillis() - 600000 || !(next.b == 1 || next.b == 4 || next.b == 3)) ? i4 : i4 + 1;
                    }
                    if (i4 > 15) {
                        an.d("[UserInfo] Upload user info too many times in 10 min: %d", Integer.valueOf(i4));
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    arrayList = listA;
                    z = z2;
                } else {
                    arrayList = new ArrayList();
                    z = true;
                }
                if (arrayList2.size() > 0) {
                    a(arrayList2);
                }
                if (!z || arrayList.size() == 0) {
                    an.c("[UserInfo] There is no user info in local database.", new Object[0]);
                } else {
                    an.c("[UserInfo] Upload user info(size: %d)", Integer.valueOf(arrayList.size()));
                    bm bmVarA = ah.a(arrayList, this.c == 1 ? 1 : 2);
                    if (bmVarA == null) {
                        an.d("[UserInfo] Failed to create UserInfoPackage.", new Object[0]);
                    } else {
                        byte[] bArrA = ah.a((m) bmVarA);
                        if (bArrA == null) {
                            an.d("[UserInfo] Failed to encode data.", new Object[0]);
                        } else {
                            bh bhVarA = ah.a(this.a, akVarA.b ? 840 : 640, bArrA);
                            if (bhVarA == null) {
                                an.d("[UserInfo] Request package is null.", new Object[0]);
                            } else {
                                aj ajVar = new aj() { // from class: com.tencent.bugly.crashreport.biz.a.1
                                    @Override // com.tencent.bugly.proguard.aj
                                    public void a(int i5) {
                                    }

                                    @Override // com.tencent.bugly.proguard.aj
                                    public void a(int i5, bi biVar, long j, long j2, boolean z3, String str2) {
                                        if (z3) {
                                            an.c("[UserInfo] Successfully uploaded user info.", new Object[0]);
                                            long jCurrentTimeMillis = System.currentTimeMillis();
                                            for (UserInfoBean userInfoBean2 : arrayList) {
                                                userInfoBean2.f = jCurrentTimeMillis;
                                                a.this.a(userInfoBean2, true);
                                            }
                                        }
                                    }
                                };
                                StrategyBean strategyBeanC = com.tencent.bugly.crashreport.common.strategy.a.a().c();
                                ak.a().a(PointerIconCompat.TYPE_CONTEXT_MENU, bhVarA, akVarA.b ? strategyBeanC.r : strategyBeanC.t, akVarA.b ? StrategyBean.b : StrategyBean.a, ajVar, this.c == 1);
                            }
                        }
                    }
                }
            }
        }
    }

    public void b() {
        am amVarA = am.a();
        if (amVarA != null) {
            amVarA.a(new Runnable() { // from class: com.tencent.bugly.crashreport.biz.a.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        a.this.c();
                    } catch (Throwable th) {
                        an.a(th);
                    }
                }
            });
        }
    }

    /* JADX INFO: compiled from: BUGLY */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis < a.this.b) {
                am.a().a(a.this.new b(), (a.this.b - jCurrentTimeMillis) + 5000);
            } else {
                a.this.a(3, false, 0L);
                a.this.a();
            }
        }
    }

    /* JADX INFO: compiled from: BUGLY */
    class c implements Runnable {
        private long b;

        public c(long j) {
            this.b = 21600000L;
            this.b = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.b();
            a.this.b(this.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(UserInfoBean userInfoBean, boolean z) {
        List<UserInfoBean> listA;
        if (userInfoBean != null) {
            if (!z && userInfoBean.b != 1 && (listA = a(com.tencent.bugly.crashreport.common.info.a.a(this.a).e)) != null && listA.size() >= 20) {
                an.a("[UserInfo] There are too many user info in local: %d", Integer.valueOf(listA.size()));
                return;
            }
            long jA = ae.a().a("t_ui", a(userInfoBean), (ad) null, true);
            if (jA >= 0) {
                an.c("[Database] insert %s success with ID: %d", "t_ui", Long.valueOf(jA));
                userInfoBean.a = jA;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List<com.tencent.bugly.crashreport.biz.UserInfoBean> a(java.lang.String r10) {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.crashreport.biz.a.a(java.lang.String):java.util.List");
    }

    public void a(List<UserInfoBean> list) {
        if (list != null && list.size() != 0) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < list.size() && i < 50; i++) {
                sb.append(" or ").append("_id").append(" = ").append(list.get(i).a);
            }
            String string = sb.toString();
            if (string.length() > 0) {
                string = string.substring(" or ".length());
            }
            sb.setLength(0);
            try {
                an.c("[Database] deleted %s data %d", "t_ui", Integer.valueOf(ae.a().a("t_ui", string, (String[]) null, (ad) null, true)));
            } catch (Throwable th) {
                if (!an.a(th)) {
                    th.printStackTrace();
                }
            }
        }
    }

    protected ContentValues a(UserInfoBean userInfoBean) {
        if (userInfoBean == null) {
            return null;
        }
        try {
            ContentValues contentValues = new ContentValues();
            if (userInfoBean.a > 0) {
                contentValues.put("_id", Long.valueOf(userInfoBean.a));
            }
            contentValues.put("_tm", Long.valueOf(userInfoBean.e));
            contentValues.put("_ut", Long.valueOf(userInfoBean.f));
            contentValues.put("_tp", Integer.valueOf(userInfoBean.b));
            contentValues.put("_pc", userInfoBean.c);
            contentValues.put("_dt", aq.a(userInfoBean));
            return contentValues;
        } catch (Throwable th) {
            if (an.a(th)) {
                return null;
            }
            th.printStackTrace();
            return null;
        }
    }

    protected UserInfoBean a(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        try {
            byte[] blob = cursor.getBlob(cursor.getColumnIndex("_dt"));
            if (blob == null) {
                return null;
            }
            long j = cursor.getLong(cursor.getColumnIndex("_id"));
            UserInfoBean userInfoBean = (UserInfoBean) aq.a(blob, UserInfoBean.CREATOR);
            if (userInfoBean != null) {
                userInfoBean.a = j;
                return userInfoBean;
            }
            return userInfoBean;
        } catch (Throwable th) {
            if (!an.a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }
}
