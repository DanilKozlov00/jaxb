package com.ecarx;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.v4.app.ActivityCompat;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.ecarx.changeenv.ChangeEnvService;
import com.ecarx.config.BuildConfig;
import com.ecarx.config.R;
import com.ecarx.config_plugin.ConfigActivity;
import com.ecarx.config_plugin.ReportService;
import com.ecarx.framework.AppPlugins;
import com.ecarx.framework.ConfigCompat;
import com.ecarx.framework.ConnectUtils;
import com.ecarx.reception.ReceptionReceiver;
import com.ecarx.sdk.openapi.ECarXApiClient;
import com.ecarx.sdk.push.PushAPI;
import com.ecarx.uploadlog.UploadService;

/* JADX INFO: loaded from: classes.dex */
public class MainActivity extends AppCompatActivity {
    private static final int b = 1;
    private static String[] c = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.ACCESS_NETWORK_STATE"};
    TextView a;

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_main);
        a();
        this.a = (TextView) findViewById(R.id.tv_result);
        try {
            Intent intent = new Intent(this, (Class<?>) ReportService.class);
            if (Build.VERSION.SDK_INT >= 26) {
                startForegroundService(intent);
            } else {
                startService(intent);
            }
        } catch (Exception e) {
            AppPlugins.a(MainActivity.class.getName(), e);
        }
        try {
            startService(new Intent(this, (Class<?>) ChangeEnvService.class));
        } catch (Exception e2) {
            AppPlugins.a(MainActivity.class.getName(), e2);
        }
        Intent intent2 = new Intent(this, (Class<?>) UploadService.class);
        if (Build.VERSION.SDK_INT >= 26) {
            startForegroundService(intent2);
        } else {
            startService(intent2);
        }
        final EditText editText = (EditText) findViewById(R.id.et_content);
        findViewById(R.id.btn_upload).setOnClickListener(new View.OnClickListener() { // from class: com.ecarx.MainActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Intent intent3 = new Intent();
                intent3.setAction(ReceptionReceiver.a);
                intent3.putExtra(ReceptionReceiver.b, editText.getText().toString());
                intent3.setComponent(new ComponentName(BuildConfig.b, "com.ecarx.reception.ReceptionReceiver"));
                MainActivity.this.sendBroadcast(intent3);
            }
        });
        findViewById(R.id.btn_report).setOnClickListener(new View.OnClickListener() { // from class: com.ecarx.MainActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MainActivity.this.startActivity(new Intent(MainActivity.this, (Class<?>) ConfigActivity.class));
            }
        });
        findViewById(R.id.btn_env).setOnClickListener(new View.OnClickListener() { // from class: com.ecarx.MainActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MainActivity.this.a(MainActivity.this.a, "tsp_env:" + ConfigCompat.c());
            }
        });
        findViewById(R.id.btn_push).setOnClickListener(new View.OnClickListener() { // from class: com.ecarx.MainActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        });
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity, android.support.v4.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (ActivityCompat.checkSelfPermission(this, "android.permission.ACCESS_NETWORK_STATE") == 0 && ConnectUtils.a(this)) {
            PushAPI.getInstance().init(this, new ECarXApiClient.Callback() { // from class: com.ecarx.MainActivity.5
                public void onAPIReady(boolean z) {
                }
            });
        }
    }

    public void a() {
        ActivityCompat.requestPermissions(this, c, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(TextView textView, String str) {
        textView.setText(textView.getText().toString() + "\n" + str);
    }
}
