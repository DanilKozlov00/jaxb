package com.tencent.bugly.proguard;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class ae {
    private static ae b = null;
    private static af c = null;
    public static boolean a = false;

    private ae(Context context, List<com.tencent.bugly.a> list) {
        c = new af(context, list);
    }

    public static synchronized ae a(Context context, List<com.tencent.bugly.a> list) {
        if (b == null) {
            b = new ae(context, list);
        }
        return b;
    }

    public static synchronized ae a() {
        return b;
    }

    public long a(String str, ContentValues contentValues, ad adVar, boolean z) {
        if (z) {
            return a(str, contentValues, adVar);
        }
        a aVar = new a(1, adVar);
        aVar.a(str, contentValues);
        am.a().a(aVar);
        return 0L;
    }

    public Cursor a(String str, String[] strArr, String str2, String[] strArr2, ad adVar, boolean z) {
        return a(false, str, strArr, str2, strArr2, (String) null, (String) null, (String) null, (String) null, adVar, z);
    }

    public Cursor a(boolean z, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6, ad adVar, boolean z2) {
        if (z2) {
            return a(z, str, strArr, str2, strArr2, str3, str4, str5, str6, adVar);
        }
        a aVar = new a(3, adVar);
        aVar.a(z, str, strArr, str2, strArr2, str3, str4, str5, str6);
        am.a().a(aVar);
        return null;
    }

    public int a(String str, String str2, String[] strArr, ad adVar, boolean z) {
        if (z) {
            return a(str, str2, strArr, adVar);
        }
        a aVar = new a(2, adVar);
        aVar.a(str, str2, strArr);
        am.a().a(aVar);
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized long a(String str, ContentValues contentValues, ad adVar) {
        long j = 0;
        synchronized (this) {
            SQLiteDatabase sQLiteDatabase = null;
            try {
                try {
                    SQLiteDatabase writableDatabase = c.getWritableDatabase();
                    if (writableDatabase != null && contentValues != null) {
                        long jReplace = writableDatabase.replace(str, "_id", contentValues);
                        if (jReplace >= 0) {
                            an.c("[Database] insert %s success.", str);
                        } else {
                            an.d("[Database] replace %s error.", str);
                        }
                        j = jReplace;
                    }
                    if (adVar != null) {
                        adVar.a(Long.valueOf(j));
                    }
                    if (a && writableDatabase != null) {
                        writableDatabase.close();
                    }
                } catch (Throwable th) {
                    if (!an.a(th)) {
                        th.printStackTrace();
                    }
                    if (adVar != null) {
                        adVar.a(0L);
                    }
                    if (a && 0 != 0) {
                        sQLiteDatabase.close();
                    }
                }
            } catch (Throwable th2) {
                if (adVar != null) {
                    adVar.a(0L);
                }
                if (a && 0 != 0) {
                    sQLiteDatabase.close();
                }
                throw th2;
            }
        }
        return j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Finally extract failed */
    public synchronized Cursor a(boolean z, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6, ad adVar) {
        Cursor cursorQuery;
        try {
            try {
                SQLiteDatabase writableDatabase = c.getWritableDatabase();
                cursorQuery = writableDatabase != null ? writableDatabase.query(z, str, strArr, str2, strArr2, str3, str4, str5, str6) : null;
                if (adVar != null) {
                    adVar.a(cursorQuery);
                }
            } catch (Throwable th) {
                if (!an.a(th)) {
                    th.printStackTrace();
                }
                if (adVar != null) {
                    adVar.a(null);
                    cursorQuery = null;
                } else {
                    cursorQuery = null;
                }
            }
        } catch (Throwable th2) {
            if (adVar != null) {
                adVar.a(null);
            }
            throw th2;
        }
        return cursorQuery;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized int a(String str, String str2, String[] strArr, ad adVar) {
        int iDelete;
        SQLiteDatabase writableDatabase = null;
        try {
            try {
                writableDatabase = c.getWritableDatabase();
                iDelete = writableDatabase != null ? writableDatabase.delete(str, str2, strArr) : 0;
            } catch (Throwable th) {
                if (!an.a(th)) {
                    th.printStackTrace();
                }
                if (adVar != null) {
                    adVar.a(0);
                }
                if (a && writableDatabase != null) {
                    writableDatabase.close();
                }
            }
        } finally {
            if (adVar != null) {
                adVar.a(0);
            }
            if (a && 0 != 0) {
                writableDatabase.close();
            }
        }
        return iDelete;
    }

    public boolean a(int i, String str, byte[] bArr, ad adVar, boolean z) {
        if (z) {
            return a(i, str, bArr, adVar);
        }
        a aVar = new a(4, adVar);
        aVar.a(i, str, bArr);
        am.a().a(aVar);
        return true;
    }

    public Map<String, byte[]> a(int i, ad adVar, boolean z) {
        if (z) {
            return a(i, adVar);
        }
        a aVar = new a(5, adVar);
        aVar.a(i);
        am.a().a(aVar);
        return null;
    }

    public boolean a(int i, String str, ad adVar, boolean z) {
        if (z) {
            return a(i, str, adVar);
        }
        a aVar = new a(6, adVar);
        aVar.a(i, str);
        am.a().a(aVar);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(int i, String str, byte[] bArr, ad adVar) {
        boolean zD = false;
        try {
            try {
                ag agVar = new ag();
                agVar.a = i;
                agVar.f = str;
                agVar.e = System.currentTimeMillis();
                agVar.g = bArr;
                zD = d(agVar);
            } catch (Throwable th) {
                if (!an.a(th)) {
                    th.printStackTrace();
                }
                if (adVar != null) {
                    adVar.a(false);
                }
            }
            return zD;
        } finally {
            if (adVar != null) {
                adVar.a(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.Map<java.lang.String, byte[]> a(int r5, com.tencent.bugly.proguard.ad r6) throws java.lang.Throwable {
        /*
            r4 = this;
            r0 = 0
            java.util.List r1 = r4.c(r5)     // Catch: java.lang.Throwable -> L3e java.lang.Throwable -> L4c
            if (r1 == 0) goto L38
            java.util.HashMap r2 = new java.util.HashMap     // Catch: java.lang.Throwable -> L3e java.lang.Throwable -> L4c
            r2.<init>()     // Catch: java.lang.Throwable -> L3e java.lang.Throwable -> L4c
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L26 java.lang.Throwable -> L46
        L10:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> L26 java.lang.Throwable -> L46
            if (r0 == 0) goto L37
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Throwable -> L26 java.lang.Throwable -> L46
            com.tencent.bugly.proguard.ag r0 = (com.tencent.bugly.proguard.ag) r0     // Catch: java.lang.Throwable -> L26 java.lang.Throwable -> L46
            byte[] r3 = r0.g     // Catch: java.lang.Throwable -> L26 java.lang.Throwable -> L46
            if (r3 == 0) goto L10
            java.lang.String r0 = r0.f     // Catch: java.lang.Throwable -> L26 java.lang.Throwable -> L46
            r2.put(r0, r3)     // Catch: java.lang.Throwable -> L26 java.lang.Throwable -> L46
            goto L10
        L26:
            r1 = move-exception
            r0 = r2
        L28:
            boolean r2 = com.tencent.bugly.proguard.an.a(r1)     // Catch: java.lang.Throwable -> L49
            if (r2 != 0) goto L31
            r1.printStackTrace()     // Catch: java.lang.Throwable -> L49
        L31:
            if (r6 == 0) goto L36
            r6.a(r0)
        L36:
            return r0
        L37:
            r0 = r2
        L38:
            if (r6 == 0) goto L36
            r6.a(r0)
            goto L36
        L3e:
            r1 = move-exception
            r2 = r0
        L40:
            if (r6 == 0) goto L45
            r6.a(r2)
        L45:
            throw r1
        L46:
            r0 = move-exception
            r1 = r0
            goto L40
        L49:
            r1 = move-exception
            r2 = r0
            goto L40
        L4c:
            r1 = move-exception
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.proguard.ae.a(int, com.tencent.bugly.proguard.ad):java.util.Map");
    }

    public synchronized boolean a(ag agVar) {
        ContentValues contentValuesB;
        boolean z = false;
        synchronized (this) {
            if (agVar != null) {
                SQLiteDatabase writableDatabase = null;
                try {
                    try {
                        writableDatabase = c.getWritableDatabase();
                        if (writableDatabase != null && (contentValuesB = b(agVar)) != null) {
                            long jReplace = writableDatabase.replace("t_lr", "_id", contentValuesB);
                            if (jReplace >= 0) {
                                an.c("[Database] insert %s success.", "t_lr");
                                agVar.a = jReplace;
                                z = true;
                            } else if (a && writableDatabase != null) {
                                writableDatabase.close();
                            }
                        } else if (a && writableDatabase != null) {
                            writableDatabase.close();
                        }
                    } catch (Throwable th) {
                        if (!an.a(th)) {
                            th.printStackTrace();
                        }
                        if (a && writableDatabase != null) {
                            writableDatabase.close();
                        }
                    }
                } finally {
                    if (a && 0 != 0) {
                        writableDatabase.close();
                    }
                }
            }
        }
        return z;
    }

    private synchronized boolean d(ag agVar) {
        ContentValues contentValuesC;
        boolean z = false;
        synchronized (this) {
            if (agVar != null) {
                SQLiteDatabase writableDatabase = null;
                try {
                    try {
                        writableDatabase = c.getWritableDatabase();
                        if (writableDatabase != null && (contentValuesC = c(agVar)) != null) {
                            long jReplace = writableDatabase.replace("t_pf", "_id", contentValuesC);
                            if (jReplace >= 0) {
                                an.c("[Database] insert %s success.", "t_pf");
                                agVar.a = jReplace;
                                z = true;
                            } else if (a && writableDatabase != null) {
                                writableDatabase.close();
                            }
                        } else if (a && writableDatabase != null) {
                            writableDatabase.close();
                        }
                    } catch (Throwable th) {
                        if (!an.a(th)) {
                            th.printStackTrace();
                        }
                        if (a && writableDatabase != null) {
                            writableDatabase.close();
                        }
                    }
                } finally {
                    if (a && 0 != 0) {
                        writableDatabase.close();
                    }
                }
            }
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0062 A[Catch: all -> 0x00a4, TRY_LEAVE, TryCatch #1 {all -> 0x00a4, blocks: (B:20:0x0041, B:21:0x004b, B:23:0x0051, B:25:0x0057, B:38:0x0075, B:41:0x009a, B:54:0x00b7, B:56:0x00c1, B:28:0x005c, B:30:0x0062), top: B:68:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0067 A[Catch: all -> 0x00b4, TRY_ENTER, TryCatch #2 {, blocks: (B:4:0x0002, B:11:0x0030, B:12:0x0033, B:15:0x0039, B:58:0x00ec, B:59:0x00ef, B:62:0x00f5, B:32:0x0067, B:33:0x006a, B:36:0x0070, B:45:0x00a7, B:46:0x00aa, B:49:0x00b0, B:50:0x00b3), top: B:71:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a7 A[Catch: all -> 0x00b4, TRY_ENTER, TryCatch #2 {, blocks: (B:4:0x0002, B:11:0x0030, B:12:0x0033, B:15:0x0039, B:58:0x00ec, B:59:0x00ef, B:62:0x00f5, B:32:0x0067, B:33:0x006a, B:36:0x0070, B:45:0x00a7, B:46:0x00aa, B:49:0x00b0, B:50:0x00b3), top: B:71:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized java.util.List<com.tencent.bugly.proguard.ag> a(int r10) {
        /*
            Method dump skipped, instruction units count: 258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.proguard.ae.a(int):java.util.List");
    }

    public synchronized void a(List<ag> list) {
        SQLiteDatabase writableDatabase;
        if (list != null) {
            if (list.size() != 0 && (writableDatabase = c.getWritableDatabase()) != null) {
                StringBuilder sb = new StringBuilder();
                Iterator<ag> it = list.iterator();
                while (it.hasNext()) {
                    sb.append(" or ").append("_id").append(" = ").append(it.next().a);
                }
                String string = sb.toString();
                if (string.length() > 0) {
                    string = string.substring(" or ".length());
                }
                sb.setLength(0);
                try {
                    try {
                        an.c("[Database] deleted %s data %d", "t_lr", Integer.valueOf(writableDatabase.delete("t_lr", string, null)));
                        if (a) {
                            writableDatabase.close();
                        }
                    } catch (Throwable th) {
                        if (!an.a(th)) {
                            th.printStackTrace();
                        }
                        if (a) {
                            writableDatabase.close();
                        }
                    }
                } catch (Throwable th2) {
                    if (a) {
                        writableDatabase.close();
                    }
                    throw th2;
                }
            }
        }
    }

    public synchronized void b(int i) {
        String str = null;
        synchronized (this) {
            SQLiteDatabase writableDatabase = c.getWritableDatabase();
            if (writableDatabase != null) {
                try {
                    if (i >= 0) {
                        try {
                            str = "_tp = " + i;
                        } catch (Throwable th) {
                            if (!an.a(th)) {
                                th.printStackTrace();
                            }
                            if (a && writableDatabase != null) {
                                writableDatabase.close();
                            }
                        }
                    }
                    an.c("[Database] deleted %s data %d", "t_lr", Integer.valueOf(writableDatabase.delete("t_lr", str, null)));
                } finally {
                    if (a && writableDatabase != null) {
                        writableDatabase.close();
                    }
                }
            }
        }
    }

    protected ContentValues b(ag agVar) {
        if (agVar == null) {
            return null;
        }
        try {
            ContentValues contentValues = new ContentValues();
            if (agVar.a > 0) {
                contentValues.put("_id", Long.valueOf(agVar.a));
            }
            contentValues.put("_tp", Integer.valueOf(agVar.b));
            contentValues.put("_pc", agVar.c);
            contentValues.put("_th", agVar.d);
            contentValues.put("_tm", Long.valueOf(agVar.e));
            if (agVar.g != null) {
                contentValues.put("_dt", agVar.g);
            }
            return contentValues;
        } catch (Throwable th) {
            if (an.a(th)) {
                return null;
            }
            th.printStackTrace();
            return null;
        }
    }

    protected ag a(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        try {
            ag agVar = new ag();
            agVar.a = cursor.getLong(cursor.getColumnIndex("_id"));
            agVar.b = cursor.getInt(cursor.getColumnIndex("_tp"));
            agVar.c = cursor.getString(cursor.getColumnIndex("_pc"));
            agVar.d = cursor.getString(cursor.getColumnIndex("_th"));
            agVar.e = cursor.getLong(cursor.getColumnIndex("_tm"));
            agVar.g = cursor.getBlob(cursor.getColumnIndex("_dt"));
            return agVar;
        } catch (Throwable th) {
            if (an.a(th)) {
                return null;
            }
            th.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00a7 A[Catch: all -> 0x00b4, TRY_ENTER, TryCatch #1 {, blocks: (B:10:0x002f, B:11:0x0032, B:14:0x0038, B:58:0x0100, B:59:0x0103, B:62:0x0109, B:31:0x0066, B:32:0x0069, B:35:0x006f, B:45:0x00a7, B:46:0x00aa, B:49:0x00b0, B:50:0x00b3, B:65:0x0111, B:66:0x0114, B:69:0x011a), top: B:83:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized java.util.List<com.tencent.bugly.proguard.ag> c(int r10) {
        /*
            Method dump skipped, instruction units count: 313
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.proguard.ae.c(int):java.util.List");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean a(int i, String str, ad adVar) {
        String str2;
        SQLiteDatabase writableDatabase = null;
        boolean z = false;
        synchronized (this) {
            try {
                try {
                    writableDatabase = c.getWritableDatabase();
                    if (writableDatabase != null) {
                        if (aq.a(str)) {
                            str2 = "_id = " + i;
                        } else {
                            str2 = "_id = " + i + " and _tp = \"" + str + "\"";
                        }
                        int iDelete = writableDatabase.delete("t_pf", str2, null);
                        an.c("[Database] deleted %s data %d", "t_pf", Integer.valueOf(iDelete));
                        z = iDelete > 0;
                    }
                    if (adVar != null) {
                        adVar.a(Boolean.valueOf(z));
                    }
                    if (a && writableDatabase != null) {
                        writableDatabase.close();
                    }
                } catch (Throwable th) {
                    if (!an.a(th)) {
                        th.printStackTrace();
                    }
                    if (adVar != null) {
                        adVar.a(false);
                    }
                    if (a && writableDatabase != null) {
                        writableDatabase.close();
                    }
                }
            } catch (Throwable th2) {
                if (adVar != null) {
                    adVar.a(false);
                }
                if (a && 0 != 0) {
                    writableDatabase.close();
                }
                throw th2;
            }
        }
        return z;
    }

    protected ContentValues c(ag agVar) {
        if (agVar == null || aq.a(agVar.f)) {
            return null;
        }
        try {
            ContentValues contentValues = new ContentValues();
            if (agVar.a > 0) {
                contentValues.put("_id", Long.valueOf(agVar.a));
            }
            contentValues.put("_tp", agVar.f);
            contentValues.put("_tm", Long.valueOf(agVar.e));
            if (agVar.g != null) {
                contentValues.put("_dt", agVar.g);
                return contentValues;
            }
            return contentValues;
        } catch (Throwable th) {
            if (!an.a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    protected ag b(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        try {
            ag agVar = new ag();
            agVar.a = cursor.getLong(cursor.getColumnIndex("_id"));
            agVar.e = cursor.getLong(cursor.getColumnIndex("_tm"));
            agVar.f = cursor.getString(cursor.getColumnIndex("_tp"));
            agVar.g = cursor.getBlob(cursor.getColumnIndex("_dt"));
            return agVar;
        } catch (Throwable th) {
            if (an.a(th)) {
                return null;
            }
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: compiled from: BUGLY */
    class a extends Thread {
        private int b;
        private ad c;
        private String d;
        private ContentValues e;
        private boolean f;
        private String[] g;
        private String h;
        private String[] i;
        private String j;
        private String k;
        private String l;
        private String m;
        private String n;
        private String[] o;
        private int p;
        private String q;
        private byte[] r;

        public a(int i, ad adVar) {
            this.b = i;
            this.c = adVar;
        }

        public void a(String str, ContentValues contentValues) {
            this.d = str;
            this.e = contentValues;
        }

        public void a(boolean z, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6) {
            this.f = z;
            this.d = str;
            this.g = strArr;
            this.h = str2;
            this.i = strArr2;
            this.j = str3;
            this.k = str4;
            this.l = str5;
            this.m = str6;
        }

        public void a(String str, String str2, String[] strArr) {
            this.d = str;
            this.n = str2;
            this.o = strArr;
        }

        public void a(int i, String str, byte[] bArr) {
            this.p = i;
            this.q = str;
            this.r = bArr;
        }

        public void a(int i) {
            this.p = i;
        }

        public void a(int i, String str) {
            this.p = i;
            this.q = str;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws Throwable {
            switch (this.b) {
                case 1:
                    ae.this.a(this.d, this.e, this.c);
                    break;
                case 2:
                    ae.this.a(this.d, this.n, this.o, this.c);
                    break;
                case 3:
                    Cursor cursorA = ae.this.a(this.f, this.d, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.c);
                    if (cursorA != null) {
                        cursorA.close();
                    }
                    break;
                case 4:
                    ae.this.a(this.p, this.q, this.r, this.c);
                    break;
                case 5:
                    ae.this.a(this.p, this.c);
                    break;
                case 6:
                    ae.this.a(this.p, this.q, this.c);
                    break;
            }
        }
    }
}
