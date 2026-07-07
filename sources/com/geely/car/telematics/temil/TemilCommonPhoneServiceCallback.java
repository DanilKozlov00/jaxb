package com.geely.car.telematics.temil;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import com.geely.car.telematics.BinderInterfaceContainer;
import geely.car.telematics.temil.CarTemilCallHandling;
import geely.car.telematics.temil.ICarTemilCommonPhoneServiceCallback;
import java.util.Iterator;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilCommonPhoneServiceCallback;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._CallHandling;

/* JADX INFO: loaded from: classes.dex */
public class TemilCommonPhoneServiceCallback extends ITemilCommonPhoneServiceCallback.Stub {
    private static final String TAG = "[TEMsvc]TemilCommonPhoneServiceCallback";
    private final CarTemilService mCarTemil;
    private final BinderInterfaceContainer<ICarTemilCommonPhoneServiceCallback> mCommonPhoneServiceCallbackContainer = new BinderInterfaceContainer<>();
    private final Context mContext;

    public TemilCommonPhoneServiceCallback(Context context, CarTemilService carTemil) {
        this.mContext = context;
        this.mCarTemil = carTemil;
    }

    public void addBinder(ICarTemilCommonPhoneServiceCallback cb) {
        this.mCommonPhoneServiceCallbackContainer.addBinder(cb);
    }

    public void removeBinder(ICarTemilCommonPhoneServiceCallback cb) {
        this.mCommonPhoneServiceCallbackContainer.removeBinder(cb);
    }

    public void clearBinder() {
        this.mCommonPhoneServiceCallbackContainer.clear();
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilCommonPhoneServiceCallback
    public void onSetRequestCallHandling(boolean result, String errMsg, _CallHandling handling) {
        CarTemilCallHandling carTemilCallHandling;
        if (result) {
            Log.d(TAG, "onSetRequestCallHandling() : action = " + handling.action + ", callid =" + handling.callId);
            carTemilCallHandling = new CarTemilCallHandling(handling.action, handling.callId);
        } else {
            Log.e(TAG, "onSetRequestCallHandling() : errMsg = " + errMsg);
            carTemilCallHandling = new CarTemilCallHandling();
        }
        Iterator it = this.mCommonPhoneServiceCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilCommonPhoneServiceCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onSetRequestCallHandling() success");
                callback.binderInterface.onCarSetRequestCallHandling(result, errMsg, carTemilCallHandling);
            } catch (RemoteException e) {
                Log.e(TAG, "onSetRequestCallHandling() failed", e);
            }
        }
    }
}
