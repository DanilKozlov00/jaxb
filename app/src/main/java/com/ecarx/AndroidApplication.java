package com.ecarx;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.support.multidex.MultiDex;
import android.util.Log;
import com.ecarx.config_plugin.SPHelper;
import com.ecarx.framework.ApiClient;
import com.ecarx.framework.AppPlugins;
import com.ecarx.sdk.ECarXAPIBase;
import com.ecarx.sdk.openapi.ECarXApiClient;
import com.ecarx.sdk.pki.PKIAPI;
import com.ecarx.sdk.push.PushAPI;

/* JADX INFO: loaded from: classes.dex */
public class AndroidApplication extends Application {
    public static final int SUPPORT_AUTH_VERSION = 330;
    private boolean isReady = false;
    private ECarXApiClient.Callback callback = new ECarXApiClient.Callback() { // from class: com.ecarx.AndroidApplication.1
        public void onAPIReady(boolean z) {
            if (z) {
                ApiClient.a().b();
            } else {
                Log.i("XCFConfigService", "ready " + z);
            }
        }
    };

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        AppPlugins.a(this);
        SPHelper.a(this);
        try {
            if (ECarXAPIBase.VERSION_INT >= 330) {
                PKIAPI.getInstance().init(getApplicationContext(), this.callback);
            }
        } catch (Error e) {
            Log.e("XCFConfigService", "Application onCreate error:" + e.getMessage());
        }
        Log.i("XCFConfigService", "hotfix");
        PushAPI.getInstance().init(this, new ECarXApiClient.Callback() { // from class: com.ecarx.AndroidApplication.2
            public void onAPIReady(boolean z) {
                Log.i("XCFConfigService", "PushAPI init" + z);
                PushAPI.getInstance().setLogEnable(true);
            }
        });
        HotfixManager.a(getApplicationContext());
        new Handler().postDelayed(new Runnable() { // from class: com.ecarx.AndroidApplication.3
            @Override // java.lang.Runnable
            public void run() {
                Log.e("XCFConfigService", "Application checkHotfix()");
                HotfixManager.a(AndroidApplication.this.getApplicationContext()).a();
            }
        }, 120000L);
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        MultiDex.install(context);
        HotfixManager.b();
    }

    @Override // android.app.Application
    public void onTerminate() {
        super.onTerminate();
        HotfixManager.a(getApplicationContext()).c();
    }
}
