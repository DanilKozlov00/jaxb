package com.geely.car.telematics.temil;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import com.geely.car.telematics.BinderInterfaceContainer;
import geely.car.telematics.temil.CarTemilRVDCAuthStatus;
import geely.car.telematics.temil.ICarTemilRVDCServiceNotification;
import java.util.Iterator;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilRVDCServiceNotification;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._RVDCAuthorizationStatus;

/* JADX INFO: loaded from: classes.dex */
public class TemilRVDCServiceNotification extends ITemilRVDCServiceNotification.Stub {
    private static final String TAG = "[TEMsvc]TemilRVDCServiceNotification";
    private final CarTemilService mCarTemil;
    private final Context mContext;
    private final BinderInterfaceContainer<ICarTemilRVDCServiceNotification> mRVDCServiceNotificationContainer = new BinderInterfaceContainer<>();

    public TemilRVDCServiceNotification(Context context, CarTemilService carTemil) {
        this.mContext = context;
        this.mCarTemil = carTemil;
    }

    public void addBinder(ICarTemilRVDCServiceNotification cb) {
        this.mRVDCServiceNotificationContainer.addBinder(cb);
    }

    public void removeBinder(ICarTemilRVDCServiceNotification cb) {
        this.mRVDCServiceNotificationContainer.removeBinder(cb);
    }

    public void clearBinder() {
        this.mRVDCServiceNotificationContainer.clear();
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilRVDCServiceNotification
    public void onRVDCAuthStatusNotiReceived(_RVDCAuthorizationStatus status) {
        CarTemilRVDCAuthStatus carTemilRVDCAuthStatus = new CarTemilRVDCAuthStatus(status.collectFunction, status.dataCollection, status.remoteDiagnostics);
        Log.d(TAG, "onRVDCAuthStatusNotiReceived() :  collectFunction = " + status.collectFunction + ", dataCollection = " + status.dataCollection + ", remoteDiagnostics = " + status.remoteDiagnostics);
        Iterator it = this.mRVDCServiceNotificationContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilRVDCServiceNotification> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onRVDCAuthStatusNotiReceived() success");
                callback.binderInterface.onCarRVDCAuthStatusNotiReceived(carTemilRVDCAuthStatus);
            } catch (RemoteException e) {
                Log.e(TAG, "onRVDCAuthStatusNotiReceived() failed", e);
            }
        }
    }
}
