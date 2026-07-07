package com.tencent.bugly.beta.global;

import android.app.Activity;
import android.os.Process;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.bugly.beta.download.BetaReceiver;
import com.tencent.bugly.beta.download.DownloadTask;
import com.tencent.bugly.beta.ui.h;
import com.tencent.bugly.proguard.an;
import com.tencent.bugly.proguard.p;
import com.tencent.bugly.proguard.w;
import com.tencent.bugly.proguard.y;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class b implements View.OnClickListener {
    final int a;
    final Object[] b;

    public b(int i, Object... objArr) {
        this.a = i;
        this.b = objArr;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            switch (this.a) {
                case 1:
                    if (((ViewGroup) this.b[1]).getChildCount() <= 0) {
                        ((Activity) this.b[0]).finish();
                        an.a("BetaAct closed by empty view", new Object[0]);
                    }
                    break;
                case 2:
                    ((com.tencent.bugly.beta.ui.a) this.b[0]).a();
                    break;
                case 3:
                    if (this.b[1] != null) {
                        ((DownloadTask) this.b[1]).download();
                    }
                    ((com.tencent.bugly.beta.ui.a) this.b[0]).a();
                    break;
                case 4:
                    h hVar = (h) this.b[0];
                    DownloadTask downloadTask = hVar.q;
                    y yVar = hVar.p;
                    BetaReceiver.addTask(downloadTask);
                    if (hVar.r != null) {
                        hVar.r.run();
                    }
                    if (downloadTask.getStatus() == 1 && a.a(e.E.s, downloadTask.getSaveFile(), yVar.f.a)) {
                        p.a.a(new w("install", System.currentTimeMillis(), (byte) 0, 0L, yVar.e, yVar.m, yVar.p, null));
                    } else {
                        downloadTask.download();
                    }
                    if (yVar.g != 2) {
                        hVar.a();
                    }
                    break;
                case 5:
                    h hVar2 = (h) this.b[0];
                    DownloadTask downloadTask2 = hVar2.q;
                    BetaReceiver.netListeners.remove(downloadTask2.getDownloadUrl());
                    downloadTask2.stop();
                    hVar2.a(downloadTask2);
                    break;
                case 6:
                    h hVar3 = (h) this.b[0];
                    if (hVar3.s != null) {
                        hVar3.s.run();
                    }
                    hVar3.a();
                    break;
                case 7:
                    Process.killProcess(Process.myPid());
                    System.exit(0);
                    break;
                case 8:
                    ((com.tencent.bugly.beta.ui.e) this.b[0]).a();
                    break;
            }
        } catch (Exception e) {
            if (!an.b(e)) {
                e.printStackTrace();
            }
        }
    }
}
