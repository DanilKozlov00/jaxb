package com.geely.car.telematics.temmanager;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import com.geely.car.telematics.BinderInterfaceContainer;
import geely.car.telematics.temmanager.ICarTemmanagerCallback;
import java.util.Iterator;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemmanagerCallback;

/* JADX INFO: loaded from: classes.dex */
public class TemmanagerCallback extends ITemmanagerCallback.Stub {
    private static final String TAG = "[TEMsvc]TemmanagerCallback";
    private final BinderInterfaceContainer<ICarTemmanagerCallback> mCallbackContainer = new BinderInterfaceContainer<>();
    private final CarTemmanagerService mCarTemmanager;
    private final Context mContext;

    public TemmanagerCallback(Context context, CarTemmanagerService carTemmanager) {
        this.mContext = context;
        this.mCarTemmanager = carTemmanager;
    }

    public void addBinder(ICarTemmanagerCallback cb) {
        this.mCallbackContainer.addBinder(cb);
    }

    public void removeBinder(ICarTemmanagerCallback cb) {
        this.mCallbackContainer.removeBinder(cb);
    }

    public void clearBinder() {
        this.mCallbackContainer.clear();
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemmanagerCallback
    public void onSetCarLocator(int CarLocatorStatUploadEnState) {
        Iterator it = this.mCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemmanagerCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onSetCarLocator() success");
                callback.binderInterface.onCarSetCarLocator(CarLocatorStatUploadEnState);
            } catch (RemoteException e) {
                Log.e(TAG, "onSetCarLocator() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemmanagerCallback
    public void onGetCarLocator(int CarLocatorStatUploadEnState) {
        Iterator it = this.mCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemmanagerCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onGetCarLocator() success");
                callback.binderInterface.onCarGetCarLocator(CarLocatorStatUploadEnState);
            } catch (RemoteException e) {
                Log.e(TAG, "onGetCarLocator() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemmanagerCallback
    public void onSetKeylock(int KeylockEnState) {
        Iterator it = this.mCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemmanagerCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onSetKeylock() success");
                callback.binderInterface.onCarSetKeylock(KeylockEnState);
            } catch (RemoteException e) {
                Log.e(TAG, "onSetKeylock() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemmanagerCallback
    public void onGetKeylock(int KeylockEnState) {
        Iterator it = this.mCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemmanagerCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onGetKeylock() success");
                callback.binderInterface.onCarGetKeylock(KeylockEnState);
            } catch (RemoteException e) {
                Log.e(TAG, "onGetKeylock() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemmanagerCallback
    public void onSetJournalLog(int JournalLogUploadEnState) {
        Iterator it = this.mCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemmanagerCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onSetJournalLog() success");
                callback.binderInterface.onCarSetJournalLog(JournalLogUploadEnState);
            } catch (RemoteException e) {
                Log.e(TAG, "onSetJournalLog() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemmanagerCallback
    public void onGetJournalLog(int JournalLogUploadEnState) {
        Iterator it = this.mCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemmanagerCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onGetJournalLog() success");
                callback.binderInterface.onCarGetJournalLog(JournalLogUploadEnState);
            } catch (RemoteException e) {
                Log.e(TAG, "onValuesForGetJournalLog() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemmanagerCallback
    public void onGetSetting(int CarLocatorStatUploadEnState, int KeylockEnState, int JournalLogUploadEnState) {
        Iterator it = this.mCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemmanagerCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onGetSetting() success");
                callback.binderInterface.onCarGetSetting(CarLocatorStatUploadEnState, KeylockEnState, JournalLogUploadEnState);
            } catch (RemoteException e) {
                Log.e(TAG, "onGetSetting() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemmanagerCallback
    public void onGetProvisioningStatus(boolean provionsStatusJournalLogEn) {
        Iterator it = this.mCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemmanagerCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onGetProvisioningStatus() success");
                callback.binderInterface.onCarGetProvisioningStatus(provionsStatusJournalLogEn);
            } catch (RemoteException e) {
                Log.e(TAG, "onGetProvisioningStatus() failed", e);
            }
        }
    }
}
