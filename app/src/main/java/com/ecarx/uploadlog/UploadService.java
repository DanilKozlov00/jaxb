package com.ecarx.uploadlog;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.widget.Toast;
import com.ecarx.file_cut.FileUtil;
import com.ecarx.framework.ApiClient;
import com.ecarx.framework.AppPlugins;
import com.ecarx.framework.NotifyFailModel;
import com.ecarx.framework.NotifyModel;
import com.ecarx.framework.NotifySingleFile;
import com.ecarx.report.api.ReportApi;
import com.ecarx.report.api.ReportCodeMsg;
import com.ecarx.report.api.ReportRequest;
import com.ecarx.sdk.ECarXAPIBase;
import com.ecarx.sdk.openapi.ECarXApiClient;
import com.ecarx.sdk.pki.PKIAPI;
import com.ecarx.uploadlog.api.UploadApi;
import com.ecarx.uploadlog.interfacies.UploadManager;
import com.ecarx.uploadlog.interfacies.impl.AspectUpload;
import com.ecarx.xui.adaptapi.device.Device;
import com.ecarx.xui.adaptapi.device.log.IDeviceLog;
import io.reactivex.functions.Consumer;
import java.io.Serializable;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class UploadService extends Service implements AspectUpload {
    public static final String a = "1";
    public static final String b = "2";
    public static final String c = "3";
    private static final String g = "UploadService";
    private static final int i = 1003;
    private static final int j = 1002;
    private static final int k = 1001;
    private static final String l = "log_description";
    private static final String m = "success";
    private static final String n = "failed";
    private static final String o = "start";
    private static final String p = "upload_result";
    UploadManager d;
    UploadApi e;
    ReportApi f;
    private ExecutorService h;
    private Device r;
    private BlockingQueue<UploadTask> q = new ArrayBlockingQueue(10);
    private IDeviceLog s = null;
    private Messenger t = null;
    private Messenger u = new Messenger(new ServiceHandler());

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.u.getBinder();
    }

    private class ServiceHandler extends Handler {
        private ServiceHandler() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Log.d(UploadService.g, "UploadService ServiceHandler handleMessage: " + message.what);
            if (message.what == 1001) {
                UploadService.this.t = message.replyTo;
            }
            if (message.what == 1003) {
                Log.d(UploadService.g, "release clientMessenger");
                UploadService.this.t = null;
            }
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        Log.i(g, "oncreate");
        b();
        c();
        EventBus.a().a(this);
        if (this.h == null) {
            this.h = Executors.newSingleThreadExecutor();
        }
        FileUtil.a();
        this.h.execute(new Runnable() { // from class: com.ecarx.uploadlog.UploadService.1
            @Override // java.lang.Runnable
            public void run() {
                while (UploadService.this.q != null) {
                    try {
                        UploadTask uploadTask = (UploadTask) UploadService.this.q.take();
                        if (uploadTask.a() == null) {
                            if (UploadService.this.s != null) {
                                synchronized (uploadTask) {
                                    UploadService.this.a(uploadTask);
                                    uploadTask.wait(100000L);
                                }
                            } else {
                                Log.i(UploadService.g, "deviceLog == null");
                                if (UploadService.this.d == null) {
                                    Log.i(UploadService.g, "manager == null");
                                    return;
                                }
                                UploadService.this.d.a(uploadTask.b(), "device==null");
                            }
                        } else {
                            if (UploadService.this.d == null) {
                                Log.i(UploadService.g, "manager == null");
                                return;
                            }
                            UploadService.this.d.a(uploadTask.a(), uploadTask.b(), uploadTask.c());
                        }
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        });
        if (this.r == null) {
            this.r = Device.create(AppPlugins.a());
        }
        if (this.r == null) {
            Toast.makeText(AppPlugins.a(), "device api error", 0).show();
            return;
        }
        try {
            this.s = this.r.getDeviceLog();
        } catch (Throwable th) {
        }
        if (this.s == null) {
            Toast.makeText(AppPlugins.a(), "Can not get deviceLog. Please check the DeviceApi version", 0).show();
        }
    }

    private void b() {
        startForeground(1314, a((Context) this));
    }

    private Notification a(Context context) {
        Notification.Builder builder;
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            NotificationChannel notificationChannel = new NotificationChannel(g, g, 3);
            notificationChannel.setSound(null, null);
            notificationChannel.setImportance(2);
            notificationManager.createNotificationChannel(notificationChannel);
            builder = new Notification.Builder(context, notificationChannel.getId());
        } else {
            builder = new Notification.Builder(context);
            builder.setSound(null);
            builder.setPriority(-1);
        }
        return builder.build();
    }

    private void c() {
        if (ECarXAPIBase.VERSION_INT >= 330) {
            PKIAPI.getInstance().init(getApplicationContext(), new ECarXApiClient.Callback() { // from class: com.ecarx.uploadlog.UploadService.2
                public void onAPIReady(boolean z) {
                    if (z) {
                        ApiClient.a().b();
                        UploadService.this.e = (UploadApi) ApiClient.a().a(UploadApi.class);
                        UploadService.this.f = (ReportApi) ApiClient.a().a(ReportApi.class);
                        UploadService.this.d = UploadManager.a();
                        UploadService.this.d.b();
                        if (!UploadService.this.d.b(UploadService.this)) {
                            UploadService.this.d.a(UploadService.this);
                        }
                    }
                }
            });
            return;
        }
        ApiClient.a().b();
        this.e = (UploadApi) ApiClient.a().a(UploadApi.class);
        this.f = (ReportApi) ApiClient.a().a(ReportApi.class);
        this.d = UploadManager.a();
        this.d.b();
        if (!this.d.b(this)) {
            this.d.a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(UploadTask uploadTask) {
        Log.i(g, "requestAppZip");
        String[] logRootFolders = this.s.getLogRootFolders();
        if (logRootFolders == null || logRootFolders.length == 0) {
            Log.i(g, "root folders is null");
            return;
        }
        String strA = FileUtil.a(logRootFolders);
        if (this.d == null) {
            Log.i(g, "manager == null");
            return;
        }
        if (strA == null) {
            this.d.a(uploadTask.b(), "file=null");
        } else {
            this.d.a(strA, uploadTask.b(), uploadTask.c());
        }
        synchronized (uploadTask) {
            uploadTask.notify();
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        stopForeground(true);
        EventBus.a().c(this);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i2, int i3) {
        if (intent != null) {
            Serializable serializableExtra = intent.getSerializableExtra("NotifyModel");
            if (serializableExtra != null && (serializableExtra instanceof NotifyFailModel)) {
                statusRefresh((NotifyFailModel) serializableExtra);
            }
            if (serializableExtra != null && (serializableExtra instanceof NotifyModel)) {
                statusRefresh((NotifyModel) serializableExtra);
            }
            if (serializableExtra != null && (serializableExtra instanceof NotifySingleFile)) {
                statusRefresh((NotifySingleFile) serializableExtra);
                return 2;
            }
            return 2;
        }
        return 2;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public synchronized void statusRefresh(NotifySingleFile notifySingleFile) {
        Log.e(UploadService.class.getName(), "statusRefresh notifySingleFile:" + notifySingleFile.toString());
        this.q.offer(new UploadTask(notifySingleFile.getFilePath(), notifySingleFile.getRequestId(), notifySingleFile.getFilename()));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public synchronized void statusRefresh(NotifyModel notifyModel) {
        Log.e(UploadService.class.getName(), "statusRefresh notifyModel:" + notifyModel.toString());
        this.q.offer(new UploadTask(null, notifyModel.getRequestId(), notifyModel.getFilename()));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public synchronized void statusRefresh(NotifyFailModel notifyFailModel) {
        b(n);
    }

    @Override // com.ecarx.uploadlog.interfacies.impl.AspectUpload
    public void a(String str) {
        Log.e(g, "uploadStart");
        a(str, c, null, null, Long.valueOf(System.currentTimeMillis()));
    }

    @Override // com.ecarx.uploadlog.interfacies.impl.AspectUpload
    public void a(String str, String str2) {
        Log.e(g, "partStart");
    }

    @Override // com.ecarx.uploadlog.interfacies.impl.AspectUpload
    public void b(String str, String str2) {
        a(str, c, null, str2, null);
        Log.e(g, "partEndSuc");
    }

    @Override // com.ecarx.uploadlog.interfacies.impl.AspectUpload
    public void a() {
        Log.e(g, "partEndFail");
    }

    private void b(String str) {
        if (this.t != null) {
            Log.d(g, "replyToClient");
            Message messageObtain = Message.obtain();
            messageObtain.what = 1002;
            Bundle bundle = new Bundle();
            bundle.putString(p, str);
            messageObtain.setData(bundle);
            try {
                this.t.send(messageObtain);
            } catch (RemoteException e) {
                e.printStackTrace();
                Log.e(g, "replyToClient error: " + e.getMessage());
            }
        }
    }

    @Override // com.ecarx.uploadlog.interfacies.impl.AspectUpload
    public void c(String str, String str2) {
        a(str, a, str2, null, null);
        b("success");
        Log.e(g, "uploadEndSuc requestId --> " + str);
    }

    @Override // com.ecarx.uploadlog.interfacies.impl.AspectUpload
    public void d(String str, String str2) {
        a(str, b, null, null, null);
        b(n);
        Log.e(g, "uploadEndFail requestId --> " + str + str2);
    }

    private void a(String str, String str2, String str3, String str4, Long l2) {
        this.f.report(new ReportRequest(str, str2, str3, l2, str4)).subscribe(new Consumer<ReportCodeMsg>() { // from class: com.ecarx.uploadlog.UploadService.3
            @Override // io.reactivex.functions.Consumer
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(ReportCodeMsg reportCodeMsg) throws Exception {
                Log.e(UploadService.g, "report api accept");
            }
        }, new Consumer<Throwable>() { // from class: com.ecarx.uploadlog.UploadService.4
            @Override // io.reactivex.functions.Consumer
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(Throwable th) throws Exception {
                AppPlugins.a(UploadService.class.getName(), th);
            }
        });
    }
}
