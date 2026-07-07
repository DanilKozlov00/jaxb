package com.ecarx.reception;

import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.text.TextUtils;
import com.ecarx.config_plugin.utils.impl.SysApiImplUtils;
import com.ecarx.framework.ApiClient;
import com.ecarx.framework.AppPlugins;
import com.ecarx.framework.NotifyFailModel;
import com.ecarx.framework.NotifyModel;
import com.ecarx.framework.NotifySingleFile;
import com.ecarx.report.api.ActiveCodeMsg;
import com.ecarx.report.api.ActiveRequest;
import com.ecarx.report.api.ReportApi;
import com.ecarx.uploadlog.UploadService;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;

/* JADX INFO: loaded from: classes.dex */
public class ReceptionService extends Service {
    ReportApi a;
    CompositeDisposable b;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.b = new CompositeDisposable();
        this.a = (ReportApi) ApiClient.a().a(ReportApi.class);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        if (intent != null && ReceptionReceiver.a.equals(intent.getStringExtra("type"))) {
            final String stringExtra = intent.getStringExtra(ReceptionReceiver.b);
            this.b.a(this.a.active(new ActiveRequest(SysApiImplUtils.d(), intent.getStringExtra(ReceptionReceiver.c), false)).subscribeOn(Schedulers.b()).observeOn(AndroidSchedulers.a()).subscribe(new Consumer<ActiveCodeMsg>() { // from class: com.ecarx.reception.ReceptionService.1
                @Override // io.reactivex.functions.Consumer
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void accept(ActiveCodeMsg activeCodeMsg) throws Exception {
                    NotifyModel data = activeCodeMsg.getData();
                    Intent intent2 = new Intent(ReceptionService.this, (Class<?>) UploadService.class);
                    if (data == null || !activeCodeMsg.isSuccess()) {
                        intent2.putExtra("NotifyModel", new NotifyFailModel());
                        ReceptionService.this.a(intent2);
                    } else if (!TextUtils.isEmpty(stringExtra)) {
                        intent2.putExtra("NotifyModel", new NotifySingleFile(data.getRequestId(), data.getFilename(), stringExtra));
                        ReceptionService.this.a(intent2);
                    } else {
                        intent2.putExtra("NotifyModel", data);
                        ReceptionService.this.a(intent2);
                    }
                }
            }, new Consumer<Throwable>() { // from class: com.ecarx.reception.ReceptionService.2
                @Override // io.reactivex.functions.Consumer
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void accept(Throwable th) throws Exception {
                    Intent intent2 = new Intent(ReceptionService.this, (Class<?>) UploadService.class);
                    intent2.putExtra("NotifyModel", new NotifyFailModel());
                    ReceptionService.this.a(intent2);
                    AppPlugins.a(ReceptionService.class.getName(), th);
                }
            }));
        }
        return super.onStartCommand(intent, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Intent intent) {
        if (Build.VERSION.SDK_INT >= 26) {
            startForegroundService(intent);
        } else {
            startService(intent);
        }
    }
}
