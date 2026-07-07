package com.geely.car.telematics.temil;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import com.geely.car.telematics.BinderInterfaceContainer;
import geely.car.telematics.temil.CarTemilFOTADownloadInformation;
import geely.car.telematics.temil.CarTemilFOTAInstallInformation;
import geely.car.telematics.temil.CarTemilFOTASWInformation;
import geely.car.telematics.temil.CarTemilTEM2Identification;
import geely.car.telematics.temil.CarTemilVersionInformation;
import geely.car.telematics.temil.ICarTemilCommonAllServiceCallback;
import geely.car.telematics.temil.ICarTemilDiagCallback;
import geely.car.telematics.temil.ICarTemilTemFotaCallback;
import java.util.Iterator;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilCommonAllServiceCallback;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._FOTADownloadInformation;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._FOTAInstallInformation;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._FOTASWInformation;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._TEM2Identification;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._VersionInformation;

/* JADX INFO: loaded from: classes.dex */
public class TemilCommonAllServiceCallback extends ITemilCommonAllServiceCallback.Stub {
    private static final String TAG = "[TEMsvc]TemilCommonAllServiceCallback";
    private final CarTemilService mCarTemil;
    private final Context mContext;
    private final BinderInterfaceContainer<ICarTemilCommonAllServiceCallback> mCommonAllServiceCallbackContainer = new BinderInterfaceContainer<>();
    private final BinderInterfaceContainer<ICarTemilTemFotaCallback> mTemFotaCallbackContainer = new BinderInterfaceContainer<>();
    private final BinderInterfaceContainer<ICarTemilDiagCallback> mDiagCallbackContainer = new BinderInterfaceContainer<>();

    public TemilCommonAllServiceCallback(Context context, CarTemilService carTemil) {
        this.mContext = context;
        this.mCarTemil = carTemil;
    }

    public void addBinder(ICarTemilCommonAllServiceCallback cb) {
        this.mCommonAllServiceCallbackContainer.addBinder(cb);
    }

    public void removeBinder(ICarTemilCommonAllServiceCallback cb) {
        this.mCommonAllServiceCallbackContainer.removeBinder(cb);
    }

    public void clearBinder() {
        this.mCommonAllServiceCallbackContainer.clear();
    }

    public void addBinderTemFota(ICarTemilTemFotaCallback cb) {
        this.mTemFotaCallbackContainer.addBinder(cb);
    }

    public void removeBinderTemFota(ICarTemilTemFotaCallback cb) {
        this.mTemFotaCallbackContainer.removeBinder(cb);
    }

    public void clearBinderTemFota() {
        this.mTemFotaCallbackContainer.clear();
    }

    public void addBinderDiag(ICarTemilDiagCallback cb) {
        this.mDiagCallbackContainer.addBinder(cb);
    }

    public void removeBinderDiag(ICarTemilDiagCallback cb) {
        this.mDiagCallbackContainer.removeBinder(cb);
    }

    public void clearBinderDiag() {
        this.mDiagCallbackContainer.clear();
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilCommonAllServiceCallback
    public void onRequestFOTADownloadStatus(boolean result, String errMsg, _FOTADownloadInformation information) {
        CarTemilFOTADownloadInformation carTemilFOTADownloadInformation;
        if (result) {
            Log.d(TAG, "onRequestFOTADownloadStatus() : downloadStatus = " + information.downloadStatus + ", version =" + information.version);
            carTemilFOTADownloadInformation = new CarTemilFOTADownloadInformation(information.downloadStatus, information.version);
        } else {
            Log.e(TAG, "onRequestFOTADownloadStatus() : errMsg = " + errMsg);
            carTemilFOTADownloadInformation = new CarTemilFOTADownloadInformation();
        }
        Iterator it = this.mTemFotaCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilTemFotaCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onRequestFOTADownloadStatus() success");
                callback.binderInterface.onCarRequestFOTADownloadStatus(result, errMsg, carTemilFOTADownloadInformation);
            } catch (RemoteException e) {
                Log.e(TAG, "onRequestFOTADownloadStatus() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilCommonAllServiceCallback
    public void onRequestFOTAInstallResult(boolean result, String errMsg, _FOTAInstallInformation information) {
        CarTemilFOTAInstallInformation carTemilFOTAInstallInformation;
        if (result) {
            Log.d(TAG, "onRequestFOTAInstallResult() : result = " + information.result + ", fromVersion = " + information.fromVersion + ", toVersion =" + information.toVersion);
            carTemilFOTAInstallInformation = new CarTemilFOTAInstallInformation(information.result, information.fromVersion, information.toVersion);
        } else {
            Log.e(TAG, "onRequestFOTAInstallResult() : errMsg = " + errMsg);
            carTemilFOTAInstallInformation = new CarTemilFOTAInstallInformation();
        }
        Iterator it = this.mTemFotaCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilTemFotaCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onRequestFOTAInstallResult() success");
                callback.binderInterface.onCarRequestFOTAInstallResult(result, errMsg, carTemilFOTAInstallInformation);
            } catch (RemoteException e) {
                Log.e(TAG, "onRequestFOTAInstallResult() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilCommonAllServiceCallback
    public void onRequestFOTASWInfo(boolean result, String errMsg, _FOTASWInformation information) {
        CarTemilFOTASWInformation carTemilFOTASWInformation;
        if (result) {
            Log.d(TAG, "onRequestFOTASWInfo() : currentVersion = " + information.currentVersion + ", newVersion =" + information.newVersion);
            carTemilFOTASWInformation = new CarTemilFOTASWInformation(information.currentVersion, information.newVersion);
        } else {
            Log.e(TAG, "onRequestFOTASWInfo() : errMsg = " + errMsg);
            carTemilFOTASWInformation = new CarTemilFOTASWInformation();
        }
        Iterator it = this.mTemFotaCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilTemFotaCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onRequestFOTASWInfo() success");
                callback.binderInterface.onCarRequestFOTASWInfo(result, errMsg, carTemilFOTASWInformation);
            } catch (RemoteException e) {
                Log.e(TAG, "onRequestFOTASWInfo() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilCommonAllServiceCallback
    public void onSetRequestFOTAUserConfirmation(boolean result, String errMsg) {
        Iterator it = this.mTemFotaCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilTemFotaCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onSetRequestFOTAUserConfirmation() success");
                callback.binderInterface.onCarSetRequestFOTAUserConfirmation(result, errMsg);
            } catch (RemoteException e) {
                Log.e(TAG, "onSetRequestFOTAUserConfirmation() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilCommonAllServiceCallback
    public void onRequestTEM2Identification(boolean result, String errMsg, _TEM2Identification identification) {
        CarTemilTEM2Identification carTemilTEM2Identification;
        if (result) {
            Log.d(TAG, "onRequestTEM2Identification() : imei = " + identification.imei + ", wifiMac =" + identification.wifiMac + ", serialNr = " + identification.serialNr + ", tem2IccId = " + identification.tem2IccId);
            carTemilTEM2Identification = new CarTemilTEM2Identification();
            carTemilTEM2Identification.setImei(identification.imei);
            carTemilTEM2Identification.setWifiMac(identification.wifiMac);
            carTemilTEM2Identification.setSerialNumber(identification.serialNr);
            carTemilTEM2Identification.setTem2IccId(identification.tem2IccId);
        } else {
            Log.e(TAG, "onRequestTEM2Identification() : errMsg = " + errMsg);
            carTemilTEM2Identification = new CarTemilTEM2Identification();
        }
        Iterator it = this.mDiagCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilDiagCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onRequestTEM2Identification() success");
                callback.binderInterface.onCarRequestTEM2Identification(result, errMsg, carTemilTEM2Identification);
            } catch (RemoteException e) {
                Log.e(TAG, "onRequestTEM2Identification() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilCommonAllServiceCallback
    public void onRequestVersionInformation(boolean result, String errMsg, _VersionInformation information) {
        CarTemilVersionInformation carTemilVersionInformation;
        if (result) {
            Log.d(TAG, "onRequestVersionInformation() : versionInfo = " + information.versionInfo);
            carTemilVersionInformation = new CarTemilVersionInformation(information.versionInfo);
        } else {
            Log.e(TAG, "onRequestVersionInformation() : errMsg = " + errMsg);
            carTemilVersionInformation = new CarTemilVersionInformation();
        }
        Iterator it = this.mDiagCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilDiagCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onRequestVersionInformation() success");
                callback.binderInterface.onCarRequestVersionInformation(result, errMsg, carTemilVersionInformation);
            } catch (RemoteException e) {
                Log.e(TAG, "onRequestVersionInformation() failed", e);
            }
        }
    }
}
