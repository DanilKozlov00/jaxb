package com.tencent.bugly.proguard;

import android.content.ContentValues;
import android.text.TextUtils;
import com.tencent.bugly.beta.download.DownloadTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class s implements com.tencent.bugly.beta.download.b {
    public static s a = new s();
    public ConcurrentHashMap<String, DownloadTask> b = new ConcurrentHashMap<>(3);
    private ScheduledExecutorService c;

    public s() {
        this.c = null;
        try {
            this.c = Executors.newScheduledThreadPool(3, new ThreadFactory() { // from class: com.tencent.bugly.proguard.s.1
                @Override // java.util.concurrent.ThreadFactory
                public Thread newThread(Runnable runnable) {
                    Thread thread = new Thread(runnable);
                    thread.setName("BETA_SDK_DOWNLOAD");
                    return thread;
                }
            });
            if (this.c.isShutdown()) {
                throw new IllegalArgumentException("ScheduledExecutorService is not available!");
            }
        } catch (Exception e) {
            an.a(e);
        }
    }

    @Override // com.tencent.bugly.beta.download.b
    public DownloadTask a(String str, String str2, String str3, String str4) {
        t tVar = null;
        if (TextUtils.isEmpty(str)) {
            an.e("downloadUrl is null!", new Object[0]);
            return null;
        }
        if (TextUtils.isEmpty(str2)) {
            an.e("saveDir is null!", new Object[0]);
            return null;
        }
        if (this.b.get(str) != null) {
            return this.b.get(str);
        }
        ContentValues contentValuesA = p.a.a(str);
        if (contentValuesA != null && contentValuesA.get("_dUrl") != null && contentValuesA.getAsString("_sFile") != null && contentValuesA.getAsLong("_sLen") != null && contentValuesA.getAsLong("_tLen") != null && contentValuesA.getAsString("_MD5") != null) {
            t tVar2 = new t((String) contentValuesA.get("_dUrl"), contentValuesA.getAsString("_sFile"), contentValuesA.getAsLong("_sLen").longValue(), contentValuesA.getAsLong("_tLen").longValue(), contentValuesA.getAsString("_MD5"));
            if (contentValuesA.getAsLong("_DLTIME") != null) {
                tVar2.k = contentValuesA.getAsLong("_DLTIME").longValue();
            }
            tVar = tVar2;
        }
        if (tVar == null) {
            tVar = new t(str, str2, str3, str4);
        }
        tVar.setDownloadType(com.tencent.bugly.beta.global.e.E.ae);
        return tVar;
    }

    public synchronized boolean a(Runnable runnable) {
        boolean z = false;
        synchronized (this) {
            if (this.c == null || this.c.isShutdown()) {
                an.d("async handler was closed , should not post task!", new Object[0]);
            } else if (runnable == null) {
                an.d("async task = null", new Object[0]);
            } else {
                an.d("task start %s", runnable.getClass().getName());
                this.c.execute(runnable);
                z = true;
            }
        }
        return z;
    }
}
