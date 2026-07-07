package com.geely.car.telematics.temil;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import com.geely.car.telematics.BinderInterfaceContainer;
import geely.car.telematics.temil.CarTemilRVDCAuthStatus;
import geely.car.telematics.temil.ICarTemilRVDCServiceCallback;
import java.util.Iterator;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilRVDCServiceCallback;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._RVDCAuthorizationStatus;

/* JADX INFO: loaded from: classes.dex */
public class TemilRVDCServiceCallback extends ITemilRVDCServiceCallback.Stub {
    private static final String TAG = "[TEMsvc]TemilRVDCServiceCallback";
    private final CarTemilService mCarTemil;
    private final Context mContext;
    private final BinderInterfaceContainer<ICarTemilRVDCServiceCallback> mRVDCServiceCallbackContainer = new BinderInterfaceContainer<>();

    public TemilRVDCServiceCallback(Context context, CarTemilService carTemil) {
        this.mContext = context;
        this.mCarTemil = carTemil;
    }

    public void addBinder(ICarTemilRVDCServiceCallback cb) {
        this.mRVDCServiceCallbackContainer.addBinder(cb);
    }

    public void removeBinder(ICarTemilRVDCServiceCallback cb) {
        this.mRVDCServiceCallbackContainer.removeBinder(cb);
    }

    public void clearBinder() {
        this.mRVDCServiceCallbackContainer.clear();
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilRVDCServiceCallback
    public void onRequestRVDCAuthStatusRequest(boolean result, String errMsg, _RVDCAuthorizationStatus status) {
        CarTemilRVDCAuthStatus carTemilRVDCAuthStatus;
        if (result) {
            Log.d(TAG, "onRequestRVDCAuthStatusRequest() :  collectFunction = " + status.collectFunction + ", dataCollection = " + status.dataCollection + ", remoteDiagnostics = " + status.remoteDiagnostics);
            carTemilRVDCAuthStatus = new CarTemilRVDCAuthStatus(status.collectFunction, status.dataCollection, status.remoteDiagnostics);
        } else {
            Log.e(TAG, "onRequestRVDCAuthStatusRequest() : errMsg = " + errMsg);
            carTemilRVDCAuthStatus = new CarTemilRVDCAuthStatus();
        }
        Iterator it = this.mRVDCServiceCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilRVDCServiceCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onRequestRVDCAuthStatusRequest() success");
                callback.binderInterface.onCarRequestRVDCAuthStatusRequest(result, errMsg, carTemilRVDCAuthStatus);
            } catch (RemoteException e) {
                Log.e(TAG, "onRequestRVDCAuthStatusRequest() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilRVDCServiceCallback
    public void onRequestRVDCAuthStatusUserUpdate(boolean result, String errMsg, _RVDCAuthorizationStatus status) {
        CarTemilRVDCAuthStatus carTemilRVDCAuthStatus;
        if (result) {
            Log.d(TAG, "onRequestRVDCAuthStatusUserUpdate() :  collectFunction = " + status.collectFunction + ", dataCollection = " + status.dataCollection + ", remoteDiagnostics = " + status.remoteDiagnostics);
            carTemilRVDCAuthStatus = new CarTemilRVDCAuthStatus(status.collectFunction, status.dataCollection, status.remoteDiagnostics);
        } else {
            Log.e(TAG, "onRequestRVDCAuthStatusUserUpdate() : errMsg = " + errMsg);
            carTemilRVDCAuthStatus = new CarTemilRVDCAuthStatus();
        }
        Iterator it = this.mRVDCServiceCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilRVDCServiceCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onRequestRVDCAuthStatusUserUpdate() success");
                callback.binderInterface.onCarRequestRVDCAuthStatusUserUpdate(result, errMsg, carTemilRVDCAuthStatus);
            } catch (RemoteException e) {
                Log.e(TAG, "onRequestRVDCAuthStatusUserUpdate() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilRVDCServiceCallback
    public void onSetRequestRVDCAuthStatusUserUpdate(boolean result, String errMsg, _RVDCAuthorizationStatus status) {
        CarTemilRVDCAuthStatus carTemilRVDCAuthStatus;
        if (result) {
            Log.d(TAG, "onSetRequestRVDCAuthStatusUserUpdate() :  collectFunction = " + status.collectFunction + ", dataCollection = " + status.dataCollection + ", remoteDiagnostics = " + status.remoteDiagnostics);
            carTemilRVDCAuthStatus = new CarTemilRVDCAuthStatus(status.collectFunction, status.dataCollection, status.remoteDiagnostics);
        } else {
            Log.e(TAG, "onSetRequestRVDCAuthStatusUserUpdate() : errMsg = " + errMsg);
            carTemilRVDCAuthStatus = new CarTemilRVDCAuthStatus();
        }
        Iterator it = this.mRVDCServiceCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilRVDCServiceCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onSetRequestRVDCAuthStatusUserUpdate() success");
                callback.binderInterface.onCarSetRequestRVDCAuthStatusUserUpdate(result, errMsg, carTemilRVDCAuthStatus);
            } catch (RemoteException e) {
                Log.e(TAG, "onSetRequestRVDCAuthStatusUserUpdate() failed", e);
            }
        }
    }
}
