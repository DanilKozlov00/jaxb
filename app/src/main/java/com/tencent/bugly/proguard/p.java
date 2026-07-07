package com.tencent.bugly.proguard;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.tencent.bugly.beta.download.DownloadTask;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class p {
    public static p a = new p();

    public synchronized ContentValues a(String str) {
        ContentValues contentValues;
        if (TextUtils.isEmpty(str)) {
            contentValues = null;
        } else {
            Cursor cursorA = ae.a().a("dl_1002", null, "_dUrl=?", new String[]{str}, null, true);
            if (cursorA == null || !cursorA.moveToFirst()) {
                contentValues = null;
            } else {
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("_dUrl", cursorA.getString(cursorA.getColumnIndex("_dUrl")));
                contentValues2.put("_sFile", cursorA.getString(cursorA.getColumnIndex("_sFile")));
                contentValues2.put("_sLen", Long.valueOf(cursorA.getLong(cursorA.getColumnIndex("_sLen"))));
                contentValues2.put("_tLen", Long.valueOf(cursorA.getLong(cursorA.getColumnIndex("_tLen"))));
                contentValues2.put("_MD5", cursorA.getString(cursorA.getColumnIndex("_MD5")));
                contentValues2.put("_DLTIME", Long.valueOf(cursorA.getLong(cursorA.getColumnIndex("_DLTIME"))));
                contentValues = contentValues2;
            }
            if (cursorA != null) {
                cursorA.close();
            }
        }
        return contentValues;
    }

    public synchronized boolean a(DownloadTask downloadTask) {
        boolean z;
        synchronized (this) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("_dUrl", downloadTask.getDownloadUrl());
            contentValues.put("_sFile", downloadTask.getSaveFile().getAbsolutePath());
            contentValues.put("_sLen", Long.valueOf(downloadTask.getSavedLength()));
            contentValues.put("_tLen", Long.valueOf(downloadTask.getTotalLength()));
            contentValues.put("_MD5", downloadTask.getMD5());
            contentValues.put("_DLTIME", Long.valueOf(downloadTask.getCostTime()));
            z = ae.a().a("dl_1002", contentValues, (ad) null, true) >= 0;
        }
        return z;
    }

    public synchronized int b(DownloadTask downloadTask) {
        return ae.a().a("dl_1002", "_dUrl = ?", new String[]{downloadTask.getDownloadUrl()}, (ad) null, true);
    }

    public synchronized int b(String str) {
        return ae.a().a("dl_1002", "_sFile = ?", new String[]{str}, (ad) null, true);
    }

    public synchronized List<w> a() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Cursor cursorA = ae.a().a("ge_1002", null, null, null, null, true);
        while (cursorA != null && cursorA.moveToNext()) {
            w wVar = (w) ah.a(cursorA.getBlob(cursorA.getColumnIndex("_datas")), w.class);
            if (wVar != null) {
                arrayList.add(wVar);
            }
        }
        if (cursorA != null) {
            cursorA.close();
        }
        return arrayList.isEmpty() ? null : arrayList;
    }

    public synchronized boolean a(w wVar) {
        boolean z = false;
        synchronized (this) {
            if (wVar != null) {
                byte[] bArrA = ah.a((m) wVar);
                if (bArrA != null && bArrA.length > 0) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("_time", Long.valueOf(wVar.b));
                    contentValues.put("_datas", bArrA);
                    z = ae.a().a("ge_1002", contentValues, (ad) null, true) >= 0;
                }
            }
        }
        return z;
    }

    public synchronized int b() {
        return ae.a().a("ge_1002", (String) null, (String[]) null, (ad) null, true);
    }

    public synchronized boolean a(int i, String str, byte[] bArr) {
        boolean z;
        synchronized (this) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("_id", Integer.valueOf(i));
            contentValues.put("_tm", Long.valueOf(System.currentTimeMillis()));
            contentValues.put("_tp", str);
            contentValues.put("_dt", bArr);
            z = ae.a().a("st_1002", contentValues, (ad) null, true) >= 0;
        }
        return z;
    }

    public synchronized boolean c(String str) {
        return ae.a().a("st_1002", "_id = ? and _tp = ? ", new String[]{"1002", str}, (ad) null, true) > 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0061 A[Catch: all -> 0x005a, TRY_ENTER, TryCatch #2 {, blocks: (B:7:0x0018, B:24:0x0056, B:21:0x004f, B:32:0x0061, B:33:0x0064), top: B:41:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized java.util.Map<java.lang.String, byte[]> c() {
        /*
            r8 = this;
            r7 = 0
            monitor-enter(r8)
            java.lang.String r3 = "_id = 1002"
            com.tencent.bugly.proguard.ae r0 = com.tencent.bugly.proguard.ae.a()     // Catch: java.lang.Throwable -> L5d java.lang.Throwable -> L67
            java.lang.String r1 = "st_1002"
            r2 = 0
            r4 = 0
            r5 = 0
            r6 = 1
            android.database.Cursor r1 = r0.a(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L5d java.lang.Throwable -> L67
            if (r1 != 0) goto L1e
            if (r1 == 0) goto L1b
            r1.close()     // Catch: java.lang.Throwable -> L5a
        L1b:
            r0 = r7
        L1c:
            monitor-exit(r8)
            return r0
        L1e:
            java.util.HashMap r0 = new java.util.HashMap     // Catch: java.lang.Throwable -> L43 java.lang.Throwable -> L65
            r0.<init>()     // Catch: java.lang.Throwable -> L43 java.lang.Throwable -> L65
        L23:
            boolean r2 = r1.moveToNext()     // Catch: java.lang.Throwable -> L43 java.lang.Throwable -> L65
            if (r2 == 0) goto L54
            java.lang.String r2 = "_tp"
            int r2 = r1.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L43 java.lang.Throwable -> L65
            java.lang.String r2 = r1.getString(r2)     // Catch: java.lang.Throwable -> L43 java.lang.Throwable -> L65
            java.lang.String r3 = "_dt"
            int r3 = r1.getColumnIndex(r3)     // Catch: java.lang.Throwable -> L43 java.lang.Throwable -> L65
            byte[] r3 = r1.getBlob(r3)     // Catch: java.lang.Throwable -> L43 java.lang.Throwable -> L65
            r0.put(r2, r3)     // Catch: java.lang.Throwable -> L43 java.lang.Throwable -> L65
            goto L23
        L43:
            r0 = move-exception
        L44:
            boolean r2 = com.tencent.bugly.proguard.an.a(r0)     // Catch: java.lang.Throwable -> L65
            if (r2 != 0) goto L4d
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L65
        L4d:
            if (r1 == 0) goto L52
            r1.close()     // Catch: java.lang.Throwable -> L5a
        L52:
            r0 = r7
            goto L1c
        L54:
            if (r1 == 0) goto L1c
            r1.close()     // Catch: java.lang.Throwable -> L5a
            goto L1c
        L5a:
            r0 = move-exception
            monitor-exit(r8)
            throw r0
        L5d:
            r0 = move-exception
            r1 = r7
        L5f:
            if (r1 == 0) goto L64
            r1.close()     // Catch: java.lang.Throwable -> L5a
        L64:
            throw r0     // Catch: java.lang.Throwable -> L5a
        L65:
            r0 = move-exception
            goto L5f
        L67:
            r0 = move-exception
            r1 = r7
            goto L44
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.proguard.p.c():java.util.Map");
    }
}
