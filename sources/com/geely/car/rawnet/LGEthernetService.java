package com.geely.car.rawnet;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.EthernetManager;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.util.Log;
import com.lge.car.base.LgeCarServiceBase;
import com.lge.car.base.LgeCarServiceHelper;
import geely.car.rawnet.ILGEthernet;
import geely.car.rawnet.ILGEthernetCallback;
import geely.car.rawnet.LGEthernetManager;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public class LGEthernetService extends ILGEthernet.Stub implements LgeCarServiceBase {
    private static final String SERVICE_NAME = "LGEthernetService";
    private static final String TAG = "LGEthernetService";
    private final Context mContext;
    private final EthernetManager mEthernetManager;
    private int registerCnt;
    private Object mLock = new Object();
    private RemoteCallbackList<ILGEthernetCallback> mCallbacks = new RemoteCallbackList<ILGEthernetCallback>() { // from class: com.geely.car.rawnet.LGEthernetService.1
        @Override // android.os.RemoteCallbackList
        public void onCallbackDied(ILGEthernetCallback callback, Object cookie) {
            Log.v("LGEthernetService", "callback died: 0x" + Integer.toHexString(callback.asBinder().hashCode()));
        }
    };
    private BroadcastReceiver mBroadcastReceiver = new BroadcastReceiver() { // from class: com.geely.car.rawnet.LGEthernetService.2
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals(LGEthernetConfig.ACTION_DATA_CONNECTION_CHANGE)) {
                Log.i("LGEthernetService", "[rawnet] receive broadcast from Ethernet Service & trigger onDataConnectionStateChanged");
                int tehcnology = intent.getIntExtra(LGEthernetConfig.INTENT_KEY_SIM_TECHNOLOGY, 0);
                int dataConn = intent.getIntExtra(LGEthernetConfig.INTENT_KEY_SIM_DATA_STATUS, 0);
                LGEthernetService.this.onDataConnectionStateChanged(dataConn, tehcnology);
                return;
            }
            if (action.equals(LGEthernetConfig.ACTION_SIGNAL_STRENGTH_CHANGE)) {
                Log.i("LGEthernetService", "[rawnet] receive broadcast from Ethernet Service & trigger onSignalStrengthsChanged");
                int signalStrength = intent.getIntExtra(LGEthernetConfig.INTENT_KEY_SIM_SSTRENGTH, 0);
                Log.i("LGEthernetService", "[rawnet] signal strength : " + signalStrength);
                LGEthernetService.this.onSignalStrengthsChanged(signalStrength);
            }
        }
    };

    public LGEthernetService(Context context) {
        Log.d("LGEthernetService", "create LGEthernetService");
        this.mContext = context;
        this.mEthernetManager = (EthernetManager) context.getSystemService("ethernet");
        this.registerCnt = 0;
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void init() {
        Log.d("LGEthernetService", "call LGEtherentService init");
        registerBroadcastReceiver();
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void release() {
        Log.d("LGEthernetService", "call LGEthernetService release");
        unregisterBroadcastReceiver();
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void setHelper(LgeCarServiceHelper helper) {
        Log.i("LGEthernetService", "Called setHelper");
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void dump(PrintWriter writer) {
        writer.println("LGEthernetService");
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getServicePermission() {
        return null;
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getServiceName() {
        return "LGEthernetService";
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getManagerName() {
        return LGEthernetManager.class.getName();
    }

    public void test() {
        Log.i("LGEthernetService", "call test method");
    }

    public int getSignalStrength() {
        return this.mEthernetManager.getSignalStrength();
    }

    public int getDataNetworkType() {
        return this.mEthernetManager.getDataNetworkType();
    }

    public boolean isDataEnabled() {
        return this.mEthernetManager.isDataEnabled();
    }

    public void setDataEnabled(boolean enable) {
        Log.d("LGEthernetService", "setDataEnabled, enable val : " + enable);
        this.mEthernetManager.setDataEnabled(enable);
    }

    public void registerCallback(ILGEthernetCallback callback) {
        synchronized (this.mLock) {
            Log.d("LGEthernetService", "registerCallback ILGEthernetCallback");
            this.mCallbacks.register(callback);
        }
    }

    public void unregisterCallback(ILGEthernetCallback callback) {
        synchronized (this.mLock) {
            this.mCallbacks.unregister(callback);
        }
    }

    public void onDataConnectionStateChanged(int state, int networkType) {
        this.registerCnt = this.mCallbacks.beginBroadcast();
        Log.i("LGEthernetService", "[rawnet] register count : " + this.registerCnt);
        for (int i = 0; i < this.registerCnt; i++) {
            ILGEthernetCallback callback = this.mCallbacks.getBroadcastItem(i);
            try {
                callback.onDataConnectionStateChanged(state, networkType);
            } catch (RemoteException e) {
                Log.e("LGEthernetService", "callback failed", e);
            }
        }
        this.mCallbacks.finishBroadcast();
    }

    public void onSignalStrengthsChanged(int signalStrength) {
        this.registerCnt = this.mCallbacks.beginBroadcast();
        Log.i("LGEthernetService", "[rawnet] register count : " + this.registerCnt);
        for (int i = 0; i < this.registerCnt; i++) {
            ILGEthernetCallback callback = this.mCallbacks.getBroadcastItem(i);
            try {
                callback.onSignalStrengthsChanged(signalStrength);
            } catch (RemoteException e) {
                Log.e("LGEthernetService", "callback failed", e);
            }
        }
        this.mCallbacks.finishBroadcast();
    }

    private void registerBroadcastReceiver() {
        IntentFilter filter = new IntentFilter();
        filter.addAction(LGEthernetConfig.ACTION_DATA_CONNECTION_CHANGE);
        filter.addAction(LGEthernetConfig.ACTION_SIGNAL_STRENGTH_CHANGE);
        this.mContext.registerReceiver(this.mBroadcastReceiver, filter);
    }

    private void unregisterBroadcastReceiver() {
        if (this.mBroadcastReceiver != null) {
            this.mContext.unregisterReceiver(this.mBroadcastReceiver);
        }
    }
}
