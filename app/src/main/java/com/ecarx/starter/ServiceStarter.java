package com.ecarx.starter;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.ecarx.changeenv.ChangeEnvService;
import com.ecarx.config_plugin.ReportService;
import com.ecarx.framework.AppPlugins;
import com.ecarx.uploadlog.UploadService;

/* JADX INFO: loaded from: classes.dex */
public class ServiceStarter extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if ("android.intent.action.BOOT_COMPLETED".equals(intent.getAction())) {
            try {
                context.startService(new Intent(context, (Class<?>) ReportService.class));
            } catch (Exception e) {
                AppPlugins.a(ServiceStarter.class.getName(), e);
            }
            try {
                context.startService(new Intent(context, (Class<?>) ChangeEnvService.class));
            } catch (Exception e2) {
                AppPlugins.a(ServiceStarter.class.getName(), e2);
            }
        }
        context.startService(new Intent(context, (Class<?>) UploadService.class));
    }
}
