package com.geely.car.telematics.iplm;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import geely.car.telematics.iplm.ICarIplmIpActCallback;
import vendor.lge.hardware.automotive.telematics.geely.iplm.V1_0.IIplmIpActCallback;

/* JADX INFO: loaded from: classes.dex */
public class IplmIpActCallback extends IIplmIpActCallback.Stub {
    private static final String TAG = "[TEMsvc]IplmIpActCallback";
    private final ICarIplmIpActCallback mCallback;
    private final CarIplmService mCarIplm;
    private final Context mContext;

    public IplmIpActCallback(Context context, CarIplmService carIplm, ICarIplmIpActCallback cb) {
        this.mContext = context;
        this.mCarIplm = carIplm;
        this.mCallback = cb;
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.iplm.V1_0.IIplmIpActCallback
    public void onRequestIplmIpActivity(boolean success, int errId, String errMsg) {
        try {
            this.mCallback.onCarRequestIplmIpActivity(success, errId, errMsg);
            Log.i(TAG, "onRequestIplmIpActivity() success, err_id = " + errId + ", err_msg = " + errMsg);
        } catch (RemoteException e) {
            Log.e(TAG, "onRequestIplmIpActivity() failed", e);
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.iplm.V1_0.IIplmIpActCallback
    public void onReleaseIplmIpActivity(boolean success, int errId, String errMsg) {
        try {
            this.mCallback.onCarReleaseIplmIpActivity(success, errId, errMsg);
            Log.i(TAG, "onReleaseIplmIpActivity() success, err_id = " + errId + ", err_msg = " + errMsg);
        } catch (RemoteException e) {
            Log.e(TAG, "onReleaseIplmIpActivity() failed", e);
        }
    }
}
