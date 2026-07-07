package com.ecarx;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.ecarx.framework.ConnectUtils;

/* JADX INFO: loaded from: classes.dex */
public class NetStatusReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    @SuppressLint({"UnsafeProtectedBroadcastReceiver"})
    public void onReceive(Context context, Intent intent) {
        if (ConnectUtils.a(context)) {
            Log.e("NetStatusReceiver", "connect to network");
        }
    }
}
