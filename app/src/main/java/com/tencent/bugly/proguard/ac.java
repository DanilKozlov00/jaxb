package com.tencent.bugly.proguard;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class ac {
    private Context c;
    private SharedPreferences f;
    private static ac b = null;
    public static final long a = System.currentTimeMillis();
    private Map<Integer, Map<String, ab>> e = new HashMap();
    private String d = com.tencent.bugly.crashreport.common.info.a.b().e;

    public ac(Context context) {
        this.c = context;
        this.f = context.getSharedPreferences("crashrecord", 0);
    }

    public static synchronized ac a(Context context) {
        if (b == null) {
            b = new ac(context);
        }
        return b;
    }

    public static synchronized ac a() {
        return b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean b(int i) {
        boolean z;
        try {
            List<ab> listC = c(i);
            if (listC == null) {
                z = false;
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (ab abVar : listC) {
                    if (abVar.b != null && abVar.b.equalsIgnoreCase(this.d) && abVar.d > 0) {
                        arrayList.add(abVar);
                    }
                    if (abVar.c + 86400000 < jCurrentTimeMillis) {
                        arrayList2.add(abVar);
                    }
                }
                Collections.sort(arrayList);
                if (arrayList.size() >= 2) {
                    if (arrayList.size() > 0 && ((ab) arrayList.get(arrayList.size() - 1)).c + 86400000 < jCurrentTimeMillis) {
                        listC.clear();
                        a(i, listC);
                        z = false;
                    } else {
                        z = true;
                    }
                } else {
                    listC.removeAll(arrayList2);
                    a(i, listC);
                    z = false;
                }
            }
        } catch (Exception e) {
            an.e("isFrequentCrash failed", new Object[0]);
            z = false;
        }
        return z;
    }

    public void a(final int i, final int i2) {
        am.a().a(new Runnable() { // from class: com.tencent.bugly.proguard.ac.1
            @Override // java.lang.Runnable
            public void run() {
                ab abVar;
                try {
                    if (!TextUtils.isEmpty(ac.this.d)) {
                        List listC = ac.this.c(i);
                        List<ab> arrayList = listC == null ? new ArrayList() : listC;
                        if (ac.this.e.get(Integer.valueOf(i)) == null) {
                            ac.this.e.put(Integer.valueOf(i), new HashMap());
                        }
                        if (((Map) ac.this.e.get(Integer.valueOf(i))).get(ac.this.d) != null) {
                            ab abVar2 = (ab) ((Map) ac.this.e.get(Integer.valueOf(i))).get(ac.this.d);
                            abVar2.d = i2;
                            abVar = abVar2;
                        } else {
                            ab abVar3 = new ab();
                            abVar3.a = i;
                            abVar3.g = ac.a;
                            abVar3.b = ac.this.d;
                            abVar3.f = com.tencent.bugly.crashreport.common.info.a.b().p;
                            com.tencent.bugly.crashreport.common.info.a.b().getClass();
                            abVar3.e = "2.6.5";
                            abVar3.c = System.currentTimeMillis();
                            abVar3.d = i2;
                            ((Map) ac.this.e.get(Integer.valueOf(i))).put(ac.this.d, abVar3);
                            abVar = abVar3;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        boolean z = false;
                        for (ab abVar4 : arrayList) {
                            if (abVar4.g == abVar.g && abVar4.b != null && abVar4.b.equalsIgnoreCase(abVar.b)) {
                                z = true;
                                abVar4.d = abVar.d;
                            }
                            if ((abVar4.e != null && !abVar4.e.equalsIgnoreCase(abVar.e)) || ((abVar4.f != null && !abVar4.f.equalsIgnoreCase(abVar.f)) || abVar4.d <= 0)) {
                                arrayList2.add(abVar4);
                            }
                        }
                        arrayList.removeAll(arrayList2);
                        if (!z) {
                            arrayList.add(abVar);
                        }
                        ac.this.a(i, arrayList);
                    }
                } catch (Exception e) {
                    an.e("saveCrashRecord failed", new Object[0]);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007c A[Catch: Exception -> 0x0046, all -> 0x0063, TryCatch #8 {Exception -> 0x0046, blocks: (B:4:0x0002, B:6:0x0027, B:14:0x0042, B:36:0x007c, B:37:0x007f, B:32:0x0073, B:23:0x005f), top: B:47:0x0002, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[Catch: Exception -> 0x0046, all -> 0x0063, SYNTHETIC, TRY_LEAVE, TryCatch #8 {Exception -> 0x0046, blocks: (B:4:0x0002, B:6:0x0027, B:14:0x0042, B:36:0x007c, B:37:0x007f, B:32:0x0073, B:23:0x005f), top: B:47:0x0002, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.io.ObjectInputStream] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized <T extends java.util.List<?>> T c(int r6) {
        /*
            r5 = this;
            r1 = 0
            monitor-enter(r5)
            java.io.File r0 = new java.io.File     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L63
            android.content.Context r2 = r5.c     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L63
            java.lang.String r3 = "crashrecord"
            r4 = 0
            java.io.File r2 = r2.getDir(r3, r4)     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L63
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L63
            r3.<init>()     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L63
            java.lang.StringBuilder r3 = r3.append(r6)     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L63
            java.lang.String r4 = ""
            java.lang.StringBuilder r3 = r3.append(r4)     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L63
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L63
            r0.<init>(r2, r3)     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L63
            if (r0 == 0) goto L2d
            boolean r2 = r0.exists()     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L63
            if (r2 != 0) goto L30
        L2d:
            r0 = r1
        L2e:
            monitor-exit(r5)
            return r0
        L30:
            java.io.ObjectInputStream r2 = new java.io.ObjectInputStream     // Catch: java.io.IOException -> L52 java.lang.ClassNotFoundException -> L66 java.lang.Throwable -> L77
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.io.IOException -> L52 java.lang.ClassNotFoundException -> L66 java.lang.Throwable -> L77
            r3.<init>(r0)     // Catch: java.io.IOException -> L52 java.lang.ClassNotFoundException -> L66 java.lang.Throwable -> L77
            r2.<init>(r3)     // Catch: java.io.IOException -> L52 java.lang.ClassNotFoundException -> L66 java.lang.Throwable -> L77
            java.lang.Object r0 = r2.readObject()     // Catch: java.lang.Throwable -> L80 java.lang.ClassNotFoundException -> L88 java.io.IOException -> L8a
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> L80 java.lang.ClassNotFoundException -> L88 java.io.IOException -> L8a
            if (r2 == 0) goto L2e
            r2.close()     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L63
            goto L2e
        L46:
            r0 = move-exception
            java.lang.String r0 = "readCrashRecord error"
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L63
            com.tencent.bugly.proguard.an.e(r0, r2)     // Catch: java.lang.Throwable -> L63
        L50:
            r0 = r1
            goto L2e
        L52:
            r0 = move-exception
            r0 = r1
        L54:
            java.lang.String r2 = "open record file error"
            r3 = 0
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L84
            com.tencent.bugly.proguard.an.a(r2, r3)     // Catch: java.lang.Throwable -> L84
            if (r0 == 0) goto L50
            r0.close()     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L63
            goto L50
        L63:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        L66:
            r0 = move-exception
            r2 = r1
        L68:
            java.lang.String r0 = "get object error"
            r3 = 0
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L80
            com.tencent.bugly.proguard.an.a(r0, r3)     // Catch: java.lang.Throwable -> L80
            if (r2 == 0) goto L50
            r2.close()     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L63
            goto L50
        L77:
            r0 = move-exception
            r3 = r0
            r4 = r1
        L7a:
            if (r4 == 0) goto L7f
            r4.close()     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L63
        L7f:
            throw r3     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L63
        L80:
            r0 = move-exception
            r3 = r0
            r4 = r2
            goto L7a
        L84:
            r2 = move-exception
            r3 = r2
            r4 = r0
            goto L7a
        L88:
            r0 = move-exception
            goto L68
        L8a:
            r0 = move-exception
            r0 = r2
            goto L54
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.proguard.ac.c(int):java.util.List");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0062 A[Catch: Exception -> 0x003c, all -> 0x0047, TryCatch #2 {Exception -> 0x003c, blocks: (B:6:0x0005, B:11:0x0038, B:27:0x0062, B:28:0x0065, B:23:0x005a), top: B:35:0x0005, outer: #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized <T extends java.util.List<?>> void a(int r5, T r6) {
        /*
            r4 = this;
            monitor-enter(r4)
            if (r6 != 0) goto L5
        L3:
            monitor-exit(r4)
            return
        L5:
            java.io.File r0 = new java.io.File     // Catch: java.lang.Exception -> L3c java.lang.Throwable -> L47
            android.content.Context r1 = r4.c     // Catch: java.lang.Exception -> L3c java.lang.Throwable -> L47
            java.lang.String r2 = "crashrecord"
            r3 = 0
            java.io.File r1 = r1.getDir(r2, r3)     // Catch: java.lang.Exception -> L3c java.lang.Throwable -> L47
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L3c java.lang.Throwable -> L47
            r2.<init>()     // Catch: java.lang.Exception -> L3c java.lang.Throwable -> L47
            java.lang.StringBuilder r2 = r2.append(r5)     // Catch: java.lang.Exception -> L3c java.lang.Throwable -> L47
            java.lang.String r3 = ""
            java.lang.StringBuilder r2 = r2.append(r3)     // Catch: java.lang.Exception -> L3c java.lang.Throwable -> L47
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> L3c java.lang.Throwable -> L47
            r0.<init>(r1, r2)     // Catch: java.lang.Exception -> L3c java.lang.Throwable -> L47
            r2 = 0
            java.io.ObjectOutputStream r1 = new java.io.ObjectOutputStream     // Catch: java.io.IOException -> L4a java.lang.Throwable -> L5e
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch: java.io.IOException -> L4a java.lang.Throwable -> L5e
            r3.<init>(r0)     // Catch: java.io.IOException -> L4a java.lang.Throwable -> L5e
            r1.<init>(r3)     // Catch: java.io.IOException -> L4a java.lang.Throwable -> L5e
            r1.writeObject(r6)     // Catch: java.lang.Throwable -> L66 java.io.IOException -> L68
            if (r1 == 0) goto L3
            r1.close()     // Catch: java.lang.Exception -> L3c java.lang.Throwable -> L47
            goto L3
        L3c:
            r0 = move-exception
            java.lang.String r0 = "writeCrashRecord error"
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L47
            com.tencent.bugly.proguard.an.e(r0, r1)     // Catch: java.lang.Throwable -> L47
            goto L3
        L47:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        L4a:
            r0 = move-exception
            r1 = r2
        L4c:
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L66
            java.lang.String r0 = "open record file error"
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L66
            com.tencent.bugly.proguard.an.a(r0, r2)     // Catch: java.lang.Throwable -> L66
            if (r1 == 0) goto L3
            r1.close()     // Catch: java.lang.Exception -> L3c java.lang.Throwable -> L47
            goto L3
        L5e:
            r0 = move-exception
            r1 = r2
        L60:
            if (r1 == 0) goto L65
            r1.close()     // Catch: java.lang.Exception -> L3c java.lang.Throwable -> L47
        L65:
            throw r0     // Catch: java.lang.Exception -> L3c java.lang.Throwable -> L47
        L66:
            r0 = move-exception
            goto L60
        L68:
            r0 = move-exception
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.proguard.ac.a(int, java.util.List):void");
    }

    public synchronized boolean a(final int i) {
        boolean z = true;
        synchronized (this) {
            try {
                z = this.f.getBoolean(i + "_" + this.d, true);
                am.a().a(new Runnable() { // from class: com.tencent.bugly.proguard.ac.2
                    @Override // java.lang.Runnable
                    public void run() {
                        ac.this.f.edit().putBoolean(i + "_" + ac.this.d, !ac.this.b(i)).commit();
                    }
                });
            } catch (Exception e) {
                an.e("canInit error", new Object[0]);
            }
        }
        return z;
    }
}
