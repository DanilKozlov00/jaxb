package com.geely.car.telematics.temil;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import com.geely.car.telematics.BinderInterfaceContainer;
import geely.car.telematics.temil.ICarTemilCallback;
import java.util.Iterator;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilCallback;

/* JADX INFO: loaded from: classes.dex */
public class TemilCallback extends ITemilCallback.Stub {
    private static final String TAG = "[TEMsvc]TemilCallback";
    private final BinderInterfaceContainer<ICarTemilCallback> mCallbackContainer = new BinderInterfaceContainer<>();
    private final CarTemilService mCarTemil;
    private final Context mContext;

    public TemilCallback(Context context, CarTemilService carTemil) {
        this.mContext = context;
        this.mCarTemil = carTemil;
    }

    public void addBinder(ICarTemilCallback cb) {
        this.mCallbackContainer.addBinder(cb);
    }

    public void removeBinder(ICarTemilCallback cb) {
        this.mCallbackContainer.removeBinder(cb);
    }

    public void clearBinder() {
        this.mCallbackContainer.clear();
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilCallback
    public void onEnabledLoopbackMode(boolean enabled) {
        Iterator it = this.mCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onEnabledLoopbackMode() success");
                callback.binderInterface.onCarEnabledLoopbackMode(enabled);
            } catch (RemoteException e) {
                Log.e(TAG, "onEnabledLoopbackMode() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilCallback
    public void onEnabledCallLoopbackMode(boolean enabled) {
        Iterator it = this.mCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onEnabledCallLoopbackMode() success");
                callback.binderInterface.onCarEnabledCallLoopbackMode(enabled);
            } catch (RemoteException e) {
                Log.e(TAG, "onEnabledCallLoopbackMode() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilCallback
    public void onNotifyLoopbackXcallStatusInfo(int callid, int calltype, String callStatus) {
        Iterator it = this.mCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onNotifyLoopbackXcallStatusInfo() success");
                callback.binderInterface.onCarNotifyLoopbackXcallStatusInfo(callid, calltype, callStatus);
            } catch (RemoteException e) {
                Log.e(TAG, "onNotifyLoopbackXcallStatusInfo() failed", e);
            }
        }
    }
}
