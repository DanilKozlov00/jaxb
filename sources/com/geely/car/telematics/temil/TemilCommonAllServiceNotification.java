package com.geely.car.telematics.temil;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import com.geely.car.telematics.BinderInterfaceContainer;
import geely.car.telematics.temil.CarTemilFOTADownloadInformation;
import geely.car.telematics.temil.CarTemilFOTAInstallInformation;
import geely.car.telematics.temil.CarTemilFOTASWInformation;
import geely.car.telematics.temil.CarTemilVersionInformation;
import geely.car.telematics.temil.ICarTemilCommonAllServiceNotification;
import geely.car.telematics.temil.ICarTemilDiagNotification;
import geely.car.telematics.temil.ICarTemilTemFotaNotification;
import java.util.Iterator;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilCommonAllServiceNotification;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._FOTADownloadInformation;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._FOTAInstallInformation;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._FOTASWInformation;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._VersionInformation;

/* JADX INFO: loaded from: classes.dex */
public class TemilCommonAllServiceNotification extends ITemilCommonAllServiceNotification.Stub {
    private static final String TAG = "[TEMsvc]TemilCommonAllServiceNotification";
    private final CarTemilService mCarTemil;
    private final Context mContext;
    private final BinderInterfaceContainer<ICarTemilCommonAllServiceNotification> mCommonAllServiceNotificationContainer = new BinderInterfaceContainer<>();
    private final BinderInterfaceContainer<ICarTemilTemFotaNotification> mTemFotaNotificationContainer = new BinderInterfaceContainer<>();
    private final BinderInterfaceContainer<ICarTemilDiagNotification> mDiagNotificationContainer = new BinderInterfaceContainer<>();

    public TemilCommonAllServiceNotification(Context context, CarTemilService carTemil) {
        this.mContext = context;
        this.mCarTemil = carTemil;
    }

    public void addBinder(ICarTemilCommonAllServiceNotification cb) {
        this.mCommonAllServiceNotificationContainer.addBinder(cb);
    }

    public void removeBinder(ICarTemilCommonAllServiceNotification cb) {
        this.mCommonAllServiceNotificationContainer.removeBinder(cb);
    }

    public void clearBinder() {
        this.mCommonAllServiceNotificationContainer.clear();
    }

    public void addBinderTemFota(ICarTemilTemFotaNotification cb) {
        this.mTemFotaNotificationContainer.addBinder(cb);
    }

    public void removeBinderTemFota(ICarTemilTemFotaNotification cb) {
        this.mTemFotaNotificationContainer.removeBinder(cb);
    }

    public void clearBinderTemFota() {
        this.mTemFotaNotificationContainer.clear();
    }

    public void addBinderDiag(ICarTemilDiagNotification cb) {
        this.mDiagNotificationContainer.addBinder(cb);
    }

    public void removeBinderDiag(ICarTemilDiagNotification cb) {
        this.mDiagNotificationContainer.removeBinder(cb);
    }

    public void clearBinderDiag() {
        this.mDiagNotificationContainer.clear();
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilCommonAllServiceNotification
    public void onFOTADownloadStatusReceived(_FOTADownloadInformation information) {
        CarTemilFOTADownloadInformation carTemilFOTADownloadInformation = new CarTemilFOTADownloadInformation(information.downloadStatus, information.version);
        Log.d(TAG, "onFOTADownloadStatusReceived() : downloadStatus = " + information.downloadStatus + ", version =" + information.version);
        Iterator it = this.mTemFotaNotificationContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilTemFotaNotification> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onFOTADownloadStatusReceived() success");
                callback.binderInterface.onCarFOTADownloadStatusReceived(carTemilFOTADownloadInformation);
            } catch (RemoteException e) {
                Log.e(TAG, "onFOTADownloadStatusReceived() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilCommonAllServiceNotification
    public void onFOTAInstallResultReceived(_FOTAInstallInformation information) {
        CarTemilFOTAInstallInformation carTemilFOTAInstallInformation = new CarTemilFOTAInstallInformation(information.result, information.fromVersion, information.toVersion);
        Log.d(TAG, "onFOTAInstallResultReceived() : fromVersion = " + information.fromVersion + ", toVersion =" + information.toVersion);
        Iterator it = this.mTemFotaNotificationContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilTemFotaNotification> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onFOTAInstallResultReceived() success");
                callback.binderInterface.onCarFOTAInstallResultReceived(carTemilFOTAInstallInformation);
            } catch (RemoteException e) {
                Log.e(TAG, "onFOTAInstallResultReceived() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilCommonAllServiceNotification
    public void onFOTASWInfoReceived(_FOTASWInformation information) {
        CarTemilFOTASWInformation carTemilFOTASWInformation = new CarTemilFOTASWInformation(information.currentVersion, information.newVersion);
        Log.d(TAG, "onFOTASWInfoReceived() : currentVersion = " + information.currentVersion + ", newVersion =" + information.newVersion);
        Iterator it = this.mTemFotaNotificationContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilTemFotaNotification> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onFOTASWInfoReceived() success");
                callback.binderInterface.onCarFOTASWInfoReceived(carTemilFOTASWInformation);
            } catch (RemoteException e) {
                Log.e(TAG, "onFOTASWInfoReceived() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilCommonAllServiceNotification
    public void onVersionInformationReceived(_VersionInformation information) {
        CarTemilVersionInformation carTemilVersionInformation = new CarTemilVersionInformation(information.versionInfo);
        Log.d(TAG, "onVersionInformationReceived() : versionInfo = " + information.versionInfo);
        Iterator it = this.mDiagNotificationContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilDiagNotification> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onVersionInformationReceived() success");
                callback.binderInterface.onCarVersionInformationReceived(carTemilVersionInformation);
            } catch (RemoteException e) {
                Log.e(TAG, "onVersionInformationReceived() failed", e);
            }
        }
    }
}
