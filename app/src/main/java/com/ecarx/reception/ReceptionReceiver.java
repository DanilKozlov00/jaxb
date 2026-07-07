package com.ecarx.reception;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class ReceptionReceiver extends BroadcastReceiver {
    public static final String a = "ecarx.intent.action.LOG_UPLOAD";
    public static final String b = "ecarx.intent.extra.LOG_UPLOAD_FILENAME";
    public static final String c = "ecarx.intent.extra.LOG_UPLOAD_DESCRIPTION";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent != null && a.equals(intent.getAction())) {
            Intent intent2 = new Intent(context, (Class<?>) ReceptionService.class);
            intent2.putExtra("type", a);
            String stringExtra = intent.getStringExtra(b);
            String stringExtra2 = intent.getStringExtra(c);
            if (!TextUtils.isEmpty(stringExtra)) {
                intent2.putExtra(b, stringExtra);
            }
            if (!TextUtils.isEmpty(stringExtra2)) {
                intent2.putExtra(c, stringExtra2);
            }
            context.startService(intent2);
        }
    }
}
