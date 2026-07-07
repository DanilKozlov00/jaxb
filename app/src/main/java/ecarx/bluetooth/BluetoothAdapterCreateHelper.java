package ecarx.bluetooth;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import ecarx.content.IntentHelper;

/* JADX INFO: loaded from: classes.dex */
public class BluetoothAdapterCreateHelper {

    public interface AdapterListener {
        void a();
    }

    public static void a(Context context, final AdapterListener adapterListener) {
        if (BluetoothAdapter.a() == null) {
            context.registerReceiver(new BroadcastReceiver() { // from class: ecarx.bluetooth.BluetoothAdapterCreateHelper.1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context2, Intent intent) {
                    Log.d(BluetoothAdapterCreateHelper.class.getSimpleName(), "Platform ecarx bluetooth is ready");
                    if (IntentHelper.T.equals(intent.getAction()) && adapterListener != null) {
                        adapterListener.a();
                    }
                }
            }, new IntentFilter(IntentHelper.T));
            return;
        }
        Log.d(BluetoothAdapterCreateHelper.class.getSimpleName(), "Platform ecarx bluetooth OK");
        if (adapterListener != null) {
            adapterListener.a();
        }
    }
}
