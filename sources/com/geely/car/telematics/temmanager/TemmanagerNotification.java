package com.geely.car.telematics.temmanager;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import com.geely.car.telematics.BinderInterfaceContainer;
import geely.car.telematics.temmanager.ICarTemmanagerNotification;
import java.util.Iterator;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemmanagerNotification;

/* JADX INFO: loaded from: classes.dex */
public class TemmanagerNotification extends ITemmanagerNotification.Stub {
    private static final String TAG = "[TEMsvc]TemmanagerNotification";
    private final CarTemmanagerService mCarTemmanager;
    private final Context mContext;
    private final BinderInterfaceContainer<ICarTemmanagerNotification> mNotificationContainer = new BinderInterfaceContainer<>();

    public TemmanagerNotification(Context context, CarTemmanagerService carTemmanager) {
        this.mContext = context;
        this.mCarTemmanager = carTemmanager;
    }

    public void addBinder(ICarTemmanagerNotification cb) {
        this.mNotificationContainer.addBinder(cb);
    }

    public void removeBinder(ICarTemmanagerNotification cb) {
        this.mNotificationContainer.removeBinder(cb);
    }

    public void clearBinder() {
        this.mNotificationContainer.clear();
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemmanagerNotification
    public void onCarLocatorValueChanged(int CarLocatorStatUploadEnState) {
        Iterator it = this.mNotificationContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemmanagerNotification> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onCarLocatorValueChanged() success");
                callback.binderInterface.onCarCarLocatorValueChanged(CarLocatorStatUploadEnState);
            } catch (RemoteException e) {
                Log.e(TAG, "onCarLocatorValueChanged() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemmanagerNotification
    public void onKeylockValueChanged(int KeylockEnState) {
        Iterator it = this.mNotificationContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemmanagerNotification> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onKeylockValueChanged() success");
                callback.binderInterface.onCarKeylockValueChanged(KeylockEnState);
            } catch (RemoteException e) {
                Log.e(TAG, "onKeylockValueChanged() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemmanagerNotification
    public void onJournalLogValueChanged(int JournalLogUploadEnState) {
        Iterator it = this.mNotificationContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemmanagerNotification> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onJournalLogValueChanged() success");
                callback.binderInterface.onCarJournalLogValueChanged(JournalLogUploadEnState);
            } catch (RemoteException e) {
                Log.e(TAG, "onJournalLogValueChanged() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemmanagerNotification
    public void onProvisioningStatusChanged(boolean provionsStatusJournalLogEn) {
        Iterator it = this.mNotificationContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemmanagerNotification> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onProvisioningStatusChanged() success");
                callback.binderInterface.onCarProvisioningStatusChanged(provionsStatusJournalLogEn);
            } catch (RemoteException e) {
                Log.e(TAG, "onProvisioningStatusChanged() failed", e);
            }
        }
    }
}
