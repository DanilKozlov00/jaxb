package com.tencent.bugly.beta.download;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.tencent.bugly.beta.global.e;
import com.tencent.bugly.beta.ui.f;
import com.tencent.bugly.beta.ui.g;
import com.tencent.bugly.beta.ui.h;
import com.tencent.bugly.proguard.am;
import com.tencent.bugly.proguard.an;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class BetaReceiver extends BroadcastReceiver {
    public static ConcurrentHashMap<String, c> netListeners = new ConcurrentHashMap<>(3);
    public static int netStatus = 0;
    public static String CONNECTIVITY_CHANGE = "android.net.conn.CONNECTIVITY_CHANGE";

    public static synchronized void addTask(DownloadTask downloadTask) {
        netStatus = com.tencent.bugly.beta.global.a.a(e.E.s);
        f fVar = new f();
        fVar.n = downloadTask;
        netListeners.put(downloadTask.getDownloadUrl(), new c(2, downloadTask, false, fVar));
    }

    @Override // android.content.BroadcastReceiver
    public synchronized void onReceive(final Context context, final Intent intent) {
        am.a().a(new Runnable() { // from class: com.tencent.bugly.beta.download.BetaReceiver.1
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                try {
                } catch (Exception e) {
                    if (!an.b(e)) {
                        e.printStackTrace();
                    }
                    return;
                }
                if (intent.getAction().equals(BetaReceiver.CONNECTIVITY_CHANGE)) {
                    int i = BetaReceiver.netStatus;
                    BetaReceiver.netStatus = com.tencent.bugly.beta.global.a.a(context);
                    Iterator<c> it = BetaReceiver.netListeners.values().iterator();
                    while (it.hasNext()) {
                        it.next().a(i, BetaReceiver.netStatus);
                    }
                    return;
                }
                if (intent.getAction().equals(com.tencent.bugly.beta.ui.c.a.c)) {
                    switch (intent.getIntExtra("request", -1)) {
                        case 1:
                            DownloadTask downloadTask = com.tencent.bugly.beta.ui.c.a.b;
                            if (downloadTask != null) {
                                switch (downloadTask.getStatus()) {
                                    case 0:
                                    case 3:
                                    case 4:
                                    case 5:
                                        BetaReceiver.addTask(downloadTask);
                                        downloadTask.download();
                                        break;
                                    case 1:
                                        com.tencent.bugly.beta.global.a.a(e.E.s, downloadTask.getSaveFile(), downloadTask.getMD5());
                                        break;
                                    case 2:
                                        BetaReceiver.netListeners.remove(downloadTask.getDownloadUrl());
                                        downloadTask.stop();
                                        break;
                                }
                                if (com.tencent.bugly.beta.upgrade.c.a.e == null && h.v != null) {
                                    h.v.a(downloadTask);
                                    break;
                                }
                            }
                            break;
                        case 2:
                            g.a(com.tencent.bugly.beta.ui.c.a.e, true, true, 0L);
                            break;
                        default:
                            Log.v("", "do nothing");
                            break;
                    }
                }
            }
        });
    }
}
