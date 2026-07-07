package com.tencent.bugly.beta.ui;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.os.Build;
import android.support.v4.app.NotificationCompat;
import com.tencent.bugly.beta.Beta;
import com.tencent.bugly.beta.download.BetaReceiver;
import com.tencent.bugly.beta.download.DownloadTask;
import com.tencent.bugly.proguard.an;
import com.tencent.bugly.proguard.y;
import java.util.Locale;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class c {
    public static c a = new c();
    public DownloadTask b;
    public y d;
    public b e;
    private Notification g;
    private long j;
    private NotificationCompat.Builder k;
    private boolean i = true;
    private Context h = com.tencent.bugly.beta.global.e.E.s;
    public String c = this.h.getPackageName() + ".beta.DOWNLOAD_NOTIFY";
    private NotificationManager f = (NotificationManager) this.h.getSystemService("notification");

    private c() {
        this.h.registerReceiver(new BetaReceiver(), new IntentFilter(this.c));
        b();
    }

    private void b() {
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannel = new NotificationChannel("001", "bugly_upgrade", 2);
            notificationChannel.setDescription("bugly upgrade");
            notificationChannel.enableVibration(false);
            notificationChannel.setVibrationPattern(new long[]{0});
            this.f.createNotificationChannel(notificationChannel);
        }
    }

    public void a(DownloadTask downloadTask) {
        this.b = downloadTask;
        this.j = this.b.getSavedLength();
        this.i = downloadTask.isNeededNotify();
        if (this.i && com.tencent.bugly.beta.global.e.E.R) {
            this.f.cancel(1000);
            Intent intent = new Intent(this.c);
            intent.putExtra("request", 1);
            if (this.k == null) {
                if (Build.VERSION.SDK_INT >= 26) {
                    try {
                        this.k = new NotificationCompat.Builder(this.h, "001");
                    } catch (Throwable th) {
                        this.k = new NotificationCompat.Builder(this.h);
                    }
                } else {
                    this.k = new NotificationCompat.Builder(this.h);
                }
            }
            NotificationCompat.Builder contentTitle = this.k.setTicker(Beta.strNotificationDownloading + com.tencent.bugly.beta.global.e.E.y).setContentTitle(com.tencent.bugly.beta.global.e.E.y);
            Locale locale = Locale.getDefault();
            Object[] objArr = new Object[2];
            objArr[0] = Beta.strNotificationDownloading;
            objArr[1] = Integer.valueOf((int) (this.b.getTotalLength() != 0 ? (this.b.getSavedLength() * 100) / this.b.getTotalLength() : 0L));
            contentTitle.setContentText(String.format(locale, "%s %d%%", objArr)).setContentIntent(PendingIntent.getBroadcast(this.h, 1, intent, 268435456)).setAutoCancel(false);
            if (com.tencent.bugly.beta.global.e.E.f > 0) {
                this.k.setSmallIcon(com.tencent.bugly.beta.global.e.E.f);
            } else if (com.tencent.bugly.beta.global.e.E.z != null && com.tencent.bugly.beta.global.e.E.z.applicationInfo != null) {
                this.k.setSmallIcon(com.tencent.bugly.beta.global.e.E.z.applicationInfo.icon);
            }
            try {
                if (com.tencent.bugly.beta.global.e.E.g > 0 && this.h.getResources().getDrawable(com.tencent.bugly.beta.global.e.E.g) != null) {
                    this.k.setLargeIcon(com.tencent.bugly.beta.global.a.a(this.h.getResources().getDrawable(com.tencent.bugly.beta.global.e.E.g)));
                }
            } catch (Resources.NotFoundException e) {
                an.c(c.class, "[initNotify] " + e.getMessage(), new Object[0]);
            }
            this.g = this.k.build();
            this.f.notify(1000, this.g);
        }
    }

    public void a() {
        if (this.i && this.b != null && com.tencent.bugly.beta.global.e.E.R) {
            if (this.b.getSavedLength() - this.j > 307200 || this.b.getStatus() == 1 || this.b.getStatus() == 5 || this.b.getStatus() == 3) {
                this.j = this.b.getSavedLength();
                if (this.b.getStatus() == 1) {
                    this.k.setAutoCancel(true).setContentText(Beta.strNotificationClickToInstall).setContentTitle(String.format("%s %s", com.tencent.bugly.beta.global.e.E.y, Beta.strNotificationDownloadSucc));
                } else if (this.b.getStatus() == 5) {
                    this.k.setAutoCancel(false).setContentText(Beta.strNotificationClickToRetry).setContentTitle(String.format("%s %s", com.tencent.bugly.beta.global.e.E.y, Beta.strNotificationDownloadError));
                } else if (this.b.getStatus() == 2) {
                    NotificationCompat.Builder contentTitle = this.k.setContentTitle(com.tencent.bugly.beta.global.e.E.y);
                    Locale locale = Locale.getDefault();
                    Object[] objArr = new Object[2];
                    objArr[0] = Beta.strNotificationDownloading;
                    objArr[1] = Integer.valueOf((int) (this.b.getTotalLength() != 0 ? (this.b.getSavedLength() * 100) / this.b.getTotalLength() : 0L));
                    contentTitle.setContentText(String.format(locale, "%s %d%%", objArr)).setAutoCancel(false);
                } else if (this.b.getStatus() == 3) {
                    NotificationCompat.Builder contentTitle2 = this.k.setContentTitle(com.tencent.bugly.beta.global.e.E.y);
                    Locale locale2 = Locale.getDefault();
                    Object[] objArr2 = new Object[2];
                    objArr2[0] = Beta.strNotificationClickToContinue;
                    objArr2[1] = Integer.valueOf((int) (this.b.getTotalLength() != 0 ? (this.b.getSavedLength() * 100) / this.b.getTotalLength() : 0L));
                    contentTitle2.setContentText(String.format(locale2, "%s %d%%", objArr2)).setAutoCancel(false);
                }
                this.g = this.k.build();
                this.f.notify(1000, this.g);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x009e A[Catch: all -> 0x00f3, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x001e, B:8:0x0024, B:26:0x00f6, B:21:0x00e8, B:9:0x0030, B:11:0x009e, B:12:0x00a7, B:14:0x00ad, B:16:0x00bd, B:17:0x00d4, B:27:0x0101, B:29:0x0107, B:31:0x010f), top: B:33:0x0001, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0101 A[Catch: all -> 0x00f3, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x001e, B:8:0x0024, B:26:0x00f6, B:21:0x00e8, B:9:0x0030, B:11:0x009e, B:12:0x00a7, B:14:0x00ad, B:16:0x00bd, B:17:0x00d4, B:27:0x0101, B:29:0x0107, B:31:0x010f), top: B:33:0x0001, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void a(com.tencent.bugly.proguard.y r7, com.tencent.bugly.beta.ui.b r8) {
        /*
            Method dump skipped, instruction units count: 285
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.beta.ui.c.a(com.tencent.bugly.proguard.y, com.tencent.bugly.beta.ui.b):void");
    }
}
