package com.ecarx.config_plugin;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.Window;
import android.view.WindowManager;
import com.tbruyelle.rxpermissions2.Permission;
import com.tbruyelle.rxpermissions2.RxPermissions;
import com.trello.rxlifecycle2.android.ActivityEvent;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import io.reactivex.observers.DefaultObserver;

/* JADX INFO: loaded from: classes.dex */
public class ConfigActivity extends RxAppCompatActivity {
    private static final String a = "MainActivity";

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        overridePendingTransition(0, 0);
        Log.d(a, "onCreate");
        Window window = getWindow();
        window.setGravity(8388659);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.x = 0;
        attributes.y = 0;
        attributes.height = 1;
        attributes.width = 1;
        window.setAttributes(attributes);
        new RxPermissions(this).e("android.permission.READ_PHONE_STATE").compose(a(ActivityEvent.DESTROY)).subscribe(new DefaultObserver<Permission>() { // from class: com.ecarx.config_plugin.ConfigActivity.1
            @Override // io.reactivex.Observer
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onNext(Permission permission) {
                if (permission.b) {
                    Log.e(ConfigActivity.a, permission.a + ": allow");
                } else if (permission.c) {
                    Log.e(ConfigActivity.a, permission.a + ": deny");
                } else {
                    Log.e(ConfigActivity.a, permission.a + ": don't ask again");
                }
            }

            @Override // io.reactivex.Observer
            public void onError(Throwable th) {
                Log.e(ConfigActivity.a, "onError: ", th);
                ConfigActivity.this.a();
            }

            @Override // io.reactivex.Observer
            public void onComplete() {
                Log.e(ConfigActivity.a, "onComplete: ");
                ConfigActivity.this.a();
            }
        });
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        Log.d(a, "onDestroy");
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        Intent intent = new Intent(this, (Class<?>) ReportService.class);
        if (Build.VERSION.SDK_INT >= 26) {
            startForegroundService(intent);
        } else {
            startService(intent);
        }
        finish();
    }
}
