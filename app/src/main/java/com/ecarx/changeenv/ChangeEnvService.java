package com.ecarx.changeenv;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Toast;
import com.ecarx.framework.ApiClient;
import com.ecarx.framework.AppPlugins;
import com.ecarx.framework.ChangeEnv;
import com.ecarx.framework.ConfigCompat;
import com.ecarx.sdk.ECarXAPIBase;
import com.ecarx.sdk.openapi.ECarXApiClient;
import com.ecarx.sdk.pki.PKIAPI;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class ChangeEnvService extends Service {
    private static final String c = "ChangeEnvService";
    private static final String d = "ecarx.tspmsgdispatcher";
    private static final String e = "ecarx.tspmsgdispatcher.MessageHandlerService";
    private static final String f = "ecarx.tspmsgdispatcher.csp.CSPMessageHandlerService";
    boolean a;
    private Executor b = Executors.newSingleThreadExecutor();
    private ConfigApi g;
    private Disposable h;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            a();
        } catch (Error e2) {
            e2.printStackTrace();
        }
        EventBus.a().a(this);
    }

    private void a() {
        if (ECarXAPIBase.VERSION_INT >= 330) {
            PKIAPI.getInstance().init(getApplicationContext(), new ECarXApiClient.Callback() { // from class: com.ecarx.changeenv.ChangeEnvService.1
                public void onAPIReady(boolean z) {
                    ChangeEnvService.this.a = z;
                    if (z) {
                        ChangeEnvService.this.g = (ConfigApi) ApiClient.a().a(ConfigApi.class);
                    }
                }
            });
        } else {
            this.g = (ConfigApi) ApiClient.a().a(ConfigApi.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(final String str) {
        String strC = ConfigCompat.c();
        Log.e(c, "本地的环境为:" + strC);
        if (TextUtils.isEmpty(str)) {
            Log.e(c, "不合理的环境参数, 无法切换");
            return false;
        }
        if (str.equals(strC)) {
            Log.e(c, "环境相同, 无需切换");
            return true;
        }
        boolean zA = Utils.a("persist.sys.tsp_env", str);
        if (zA) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.ecarx.changeenv.ChangeEnvService.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Toast.makeText(ChangeEnvService.this, ChangeEnvService.this.getString(R.string.env_changed) + str, 0).show();
                    } catch (Exception e2) {
                    }
                }
            });
            try {
                Log.e(c, "开启mqtt_tsp服务");
                Intent intent = new Intent();
                intent.setPackage(d);
                intent.setAction(e);
                intent.putExtra("restart", true);
                startService(intent);
            } catch (Exception e2) {
                AppPlugins.a(ChangeEnvService.class.getName(), e2);
            }
            try {
                Log.e(c, "开启mqtt_csp服务");
                Intent intent2 = new Intent();
                intent2.setPackage(d);
                intent2.setAction(f);
                intent2.putExtra("restart", true);
                startService(intent2);
                return zA;
            } catch (Exception e3) {
                AppPlugins.a(ChangeEnvService.class.getName(), e3);
                return zA;
            }
        }
        return zA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, boolean z) {
        SyncEnvBody syncEnvBody = new SyncEnvBody();
        syncEnvBody.a(str);
        syncEnvBody.a(z);
        if ((this.h == null || this.h.isDisposed()) && this.g != null) {
            this.h = this.g.a(ConfigCompat.b(), syncEnvBody).subscribeOn(Schedulers.b()).observeOn(AndroidSchedulers.a()).subscribe(new Consumer<Object>() { // from class: com.ecarx.changeenv.ChangeEnvService.3
                @Override // io.reactivex.functions.Consumer
                public void accept(Object obj) throws Exception {
                    Log.e(ChangeEnvService.c, "Success");
                }
            }, new Consumer<Throwable>() { // from class: com.ecarx.changeenv.ChangeEnvService.4
                @Override // io.reactivex.functions.Consumer
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void accept(Throwable th) throws Exception {
                    Log.e(ChangeEnvService.c, "Failure:" + th.getMessage());
                }
            });
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public synchronized void statusRefresh(final ChangeEnv changeEnv) {
        this.b.execute(new Runnable() { // from class: com.ecarx.changeenv.ChangeEnvService.5
            @Override // java.lang.Runnable
            public void run() {
                ChangeEnvService.this.a(changeEnv.a(), ChangeEnvService.this.a(changeEnv.a()));
            }
        });
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        EventBus.a().c(this);
    }
}
