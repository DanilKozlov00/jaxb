package com.geely.car.factory;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.util.Log;
import com.lge.car.Manifest;
import com.lge.car.base.LgeCarServiceBase;
import com.lge.car.base.LgeCarServiceHelper;
import geely.car.factory.GeelyFactoryManager;
import geely.car.factory.IGeelyFactoryCallback;
import geely.car.factory.IGeelyFactoryService;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public class GeelyFactoryService extends IGeelyFactoryService.Stub implements LgeCarServiceBase {
    private static final String TAG = "MPAT.GeelyFactoryService";
    private static Context mContext;
    private Object mLock = new Object();
    private GeelyFactoryAtCmdService mGeelyFactoryAtCmdService = null;
    private RemoteCallbackList<IGeelyFactoryCallback> mCallbacks = new RemoteCallbackList<IGeelyFactoryCallback>() { // from class: com.geely.car.factory.GeelyFactoryService.1
        @Override // android.os.RemoteCallbackList
        public void onCallbackDied(IGeelyFactoryCallback callback, Object cookie) {
            Log.e(GeelyFactoryService.TAG, "callback died: 0x" + Integer.toHexString(callback.asBinder().hashCode()));
        }
    };
    private Handler handler = new Handler() { // from class: com.geely.car.factory.GeelyFactoryService.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            int i = 0;
            switch (msg.what) {
                case 0:
                    int registeredCBcnt = GeelyFactoryService.this.mCallbacks.beginBroadcast();
                    while (true) {
                        int i2 = i;
                        if (i2 < registeredCBcnt) {
                            IGeelyFactoryCallback callback = GeelyFactoryService.this.mCallbacks.getBroadcastItem(i2);
                            try {
                                callback.onReceiveFactoryRadioChangeMode(((Integer) msg.obj).intValue());
                            } catch (RemoteException e) {
                                Log.e(GeelyFactoryService.TAG, "callback failed", e);
                            }
                            i = i2 + 1;
                        } else {
                            GeelyFactoryService.this.mCallbacks.finishBroadcast();
                        }
                        break;
                    }
                    break;
                case 1:
                    int registeredCBcnt2 = GeelyFactoryService.this.mCallbacks.beginBroadcast();
                    while (true) {
                        int i3 = i;
                        if (i3 < registeredCBcnt2) {
                            IGeelyFactoryCallback callback2 = GeelyFactoryService.this.mCallbacks.getBroadcastItem(i3);
                            try {
                                callback2.onReceiveFactoryRadioSeek(((Integer) msg.obj).intValue());
                            } catch (RemoteException e2) {
                                Log.e(GeelyFactoryService.TAG, "callback failed", e2);
                            }
                            i = i3 + 1;
                        } else {
                            GeelyFactoryService.this.mCallbacks.finishBroadcast();
                        }
                        break;
                    }
                    break;
                case 2:
                    int registeredCBcnt3 = GeelyFactoryService.this.mCallbacks.beginBroadcast();
                    while (true) {
                        int i4 = i;
                        if (i4 < registeredCBcnt3) {
                            IGeelyFactoryCallback callback3 = GeelyFactoryService.this.mCallbacks.getBroadcastItem(i4);
                            try {
                                callback3.onReceiveFactoryRadioFmFreqFix(((Integer) msg.obj).intValue());
                            } catch (RemoteException e3) {
                                Log.e(GeelyFactoryService.TAG, "callback failed", e3);
                            }
                            i = i4 + 1;
                        } else {
                            GeelyFactoryService.this.mCallbacks.finishBroadcast();
                        }
                        break;
                    }
                    break;
                case 3:
                    int registeredCBcnt4 = GeelyFactoryService.this.mCallbacks.beginBroadcast();
                    while (true) {
                        int i5 = i;
                        if (i5 < registeredCBcnt4) {
                            IGeelyFactoryCallback callback4 = GeelyFactoryService.this.mCallbacks.getBroadcastItem(i5);
                            try {
                                callback4.onReceiveFactoryRadioAmFreqFix(((Integer) msg.obj).intValue());
                            } catch (RemoteException e4) {
                                Log.e(GeelyFactoryService.TAG, "callback failed", e4);
                            }
                            i = i5 + 1;
                        } else {
                            GeelyFactoryService.this.mCallbacks.finishBroadcast();
                        }
                        break;
                    }
                    break;
                case 4:
                    int registeredCBcnt5 = GeelyFactoryService.this.mCallbacks.beginBroadcast();
                    while (true) {
                        int i6 = i;
                        if (i6 < registeredCBcnt5) {
                            IGeelyFactoryCallback callback5 = GeelyFactoryService.this.mCallbacks.getBroadcastItem(i6);
                            try {
                                callback5.onReceiveFactoryCameraPacMode(((Integer) msg.obj).intValue());
                            } catch (RemoteException e5) {
                                Log.e(GeelyFactoryService.TAG, "callback failed", e5);
                            }
                            i = i6 + 1;
                        } else {
                            GeelyFactoryService.this.mCallbacks.finishBroadcast();
                        }
                        break;
                    }
                    break;
                case 5:
                    int registeredCBcnt6 = GeelyFactoryService.this.mCallbacks.beginBroadcast();
                    while (true) {
                        int i7 = i;
                        if (i7 < registeredCBcnt6) {
                            IGeelyFactoryCallback callback6 = GeelyFactoryService.this.mCallbacks.getBroadcastItem(i7);
                            try {
                                callback6.onReceiveFactoryCameraDvrMode(((Integer) msg.obj).intValue());
                            } catch (RemoteException e6) {
                                Log.e(GeelyFactoryService.TAG, "callback failed", e6);
                            }
                            i = i7 + 1;
                        } else {
                            GeelyFactoryService.this.mCallbacks.finishBroadcast();
                        }
                        break;
                    }
                    break;
                default:
                    Log.e(GeelyFactoryService.TAG, "handleMessage - not defined message");
                    break;
            }
        }
    };
    private BroadcastReceiver mBroadcastReceiver = new BroadcastReceiver() { // from class: com.geely.car.factory.GeelyFactoryService.3
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0054  */
        @Override // android.content.BroadcastReceiver
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onReceive(android.content.Context r12, android.content.Intent r13) {
            /*
                Method dump skipped, instruction units count: 280
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.geely.car.factory.GeelyFactoryService.AnonymousClass3.onReceive(android.content.Context, android.content.Intent):void");
        }
    };

    public GeelyFactoryService(Context context) {
        mContext = context;
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void init() {
        this.mGeelyFactoryAtCmdService = new GeelyFactoryAtCmdService(mContext);
        this.mGeelyFactoryAtCmdService.init();
        registerBroadcastReceiver();
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void release() {
        unregisterBroadcastReceiver();
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void setHelper(LgeCarServiceHelper helper) {
        this.mGeelyFactoryAtCmdService.setHelper(helper);
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getServiceName() {
        return "GeelyFactoryService";
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getManagerName() {
        return GeelyFactoryManager.class.getName();
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getServicePermission() {
        return Manifest.permission.FACTORY;
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void dump(PrintWriter writer) {
    }

    public void registerCallback(IGeelyFactoryCallback callback) {
        synchronized (this.mLock) {
            this.mCallbacks.register(callback);
        }
    }

    public void unregisterCallback(IGeelyFactoryCallback callback) {
        synchronized (this.mLock) {
            this.mCallbacks.unregister(callback);
        }
    }

    public void sendRadioMode(int mode) {
        this.mGeelyFactoryAtCmdService.getModeProcessorInstance().setRadioMode(mode);
    }

    public void sendFactoryResetFinishStatus(int finished) {
        Log.i(TAG, "sendFactoryResetFinishStatus: " + Integer.toString(finished));
        this.mGeelyFactoryAtCmdService.getUtilProcessorInstance().setFactoryResetFinishStatus(finished);
    }

    private void registerBroadcastReceiver() {
        IntentFilter filter = new IntentFilter();
        filter.addAction(DefLib.ACTION_RADIO_MODE_CHANGE);
        filter.addAction(DefLib.ACTION_RADIO_SEEK);
        filter.addAction(DefLib.ACTION_RADIO_FM_FREQ_FIX);
        filter.addAction(DefLib.ACTION_RADIO_AM_FREQ_FIX);
        filter.addAction(DefLib.ACTION_CAMERA_PAC_MODE);
        filter.addAction(DefLib.ACTION_CAMERA_DVR_MODE);
        mContext.registerReceiver(this.mBroadcastReceiver, filter);
    }

    private void unregisterBroadcastReceiver() {
        if (this.mBroadcastReceiver != null) {
            mContext.unregisterReceiver(this.mBroadcastReceiver);
        }
    }
}
