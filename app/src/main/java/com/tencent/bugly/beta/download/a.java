package com.tencent.bugly.beta.download;

import com.tencent.bugly.beta.ui.h;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class a implements DownloadListener {
    final int a;
    final Object[] b;

    public a(int i, Object... objArr) {
        this.a = i;
        this.b = objArr;
    }

    @Override // com.tencent.bugly.beta.download.DownloadListener
    public void onReceive(DownloadTask downloadTask) {
        switch (this.a) {
            case 2:
                ((h) this.b[0]).a(downloadTask);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    @Override // com.tencent.bugly.beta.download.DownloadListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCompleted(com.tencent.bugly.beta.download.DownloadTask r16) {
        /*
            Method dump skipped, instruction units count: 868
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.beta.download.a.onCompleted(com.tencent.bugly.beta.download.DownloadTask):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    @Override // com.tencent.bugly.beta.download.DownloadListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onFailed(com.tencent.bugly.beta.download.DownloadTask r14, int r15, java.lang.String r16) {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.beta.download.a.onFailed(com.tencent.bugly.beta.download.DownloadTask, int, java.lang.String):void");
    }
}
