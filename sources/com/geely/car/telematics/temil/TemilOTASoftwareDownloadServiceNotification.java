package com.geely.car.telematics.temil;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import com.geely.car.telematics.BinderInterfaceContainer;
import geely.car.telematics.temil.CarTemilDownloadInstallationConsent;
import geely.car.telematics.temil.CarTemilOTADownloadProgress;
import geely.car.telematics.temil.CarTemilOTADownloadStatus;
import geely.car.telematics.temil.CarTemilUserOTASettings;
import geely.car.telematics.temil.ICarTemilOTASoftwareDownloadServiceNotification;
import java.util.Iterator;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilOTASoftwareDownloadServiceNotification;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._DownloadInstallationConsent;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._OTADownloadProgress;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._OTADownloadStatus;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._UserOTASettings;

/* JADX INFO: loaded from: classes.dex */
public class TemilOTASoftwareDownloadServiceNotification extends ITemilOTASoftwareDownloadServiceNotification.Stub {
    private static final String TAG = "[TEMsvc]TemilOTASoftwareDownloadServiceNotification";
    private final CarTemilService mCarTemil;
    private final Context mContext;
    private final BinderInterfaceContainer<ICarTemilOTASoftwareDownloadServiceNotification> mOTASoftwareDownloadServiceNotificationContainer = new BinderInterfaceContainer<>();

    public TemilOTASoftwareDownloadServiceNotification(Context context, CarTemilService carTemil) {
        this.mContext = context;
        this.mCarTemil = carTemil;
    }

    public void addBinder(ICarTemilOTASoftwareDownloadServiceNotification cb) {
        this.mOTASoftwareDownloadServiceNotificationContainer.addBinder(cb);
    }

    public void removeBinder(ICarTemilOTASoftwareDownloadServiceNotification cb) {
        this.mOTASoftwareDownloadServiceNotificationContainer.removeBinder(cb);
    }

    public void clearBinder() {
        this.mOTASoftwareDownloadServiceNotificationContainer.clear();
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilOTASoftwareDownloadServiceNotification
    public void onDownloadConsentReceived(_DownloadInstallationConsent consent) {
        CarTemilDownloadInstallationConsent carTemilDownloadInstallationConsent = new CarTemilDownloadInstallationConsent(consent.installationOrder, consent.consent);
        Log.d(TAG, "onDownloadConsentReceived() :  installationOrder = " + consent.installationOrder + ", consent = " + consent.consent);
        Iterator it = this.mOTASoftwareDownloadServiceNotificationContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilOTASoftwareDownloadServiceNotification> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onDownloadConsentReceived() success");
                callback.binderInterface.onCarDownloadConsentReceived(carTemilDownloadInstallationConsent);
            } catch (RemoteException e) {
                Log.e(TAG, "onDownloadConsentReceived() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilOTASoftwareDownloadServiceNotification
    public void onOTADownloadProgressReceived(_OTADownloadProgress progress) {
        CarTemilOTADownloadProgress carTemilOTADownloadProgress = new CarTemilOTADownloadProgress(progress.progressBar, progress.installationOrder);
        Log.d(TAG, "onOTADownloadProgressReceived() :  progressBar = " + progress.progressBar + ", installationOrder = " + progress.installationOrder);
        Iterator it = this.mOTASoftwareDownloadServiceNotificationContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilOTASoftwareDownloadServiceNotification> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onOTADownloadProgressReceived() success");
                callback.binderInterface.onCarOTADownloadProgressReceived(carTemilOTADownloadProgress);
            } catch (RemoteException e) {
                Log.e(TAG, "onOTADownloadProgressReceived() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilOTASoftwareDownloadServiceNotification
    public void onOTADownloadStatusReceived(_OTADownloadStatus status) {
        CarTemilOTADownloadStatus carTemilOTADownloadStatus = new CarTemilOTADownloadStatus(status.statusId, status.statusType, status.installationOrder);
        Log.d(TAG, "onOTADownloadStatusReceived() :  statusId = " + status.statusId + ", statusType = " + status.statusType + ", installationOrder = " + status.installationOrder);
        Iterator it = this.mOTASoftwareDownloadServiceNotificationContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilOTASoftwareDownloadServiceNotification> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onOTADownloadStatusReceived() success");
                callback.binderInterface.onCarOTADownloadStatusReceived(carTemilOTADownloadStatus);
            } catch (RemoteException e) {
                Log.e(TAG, "onOTADownloadStatusReceived() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilOTASoftwareDownloadServiceNotification
    public void onUserOTASettingsSetRequestReceived(_UserOTASettings settings) {
        CarTemilUserOTASettings carTemilUserOTASettings = new CarTemilUserOTASettings(settings.otaSetting, settings.autoSync, settings.autoDownload, settings.autoInstallation);
        Log.d(TAG, "onUserOTASettingsSetRequestReceived() :  otaSetting = " + settings.otaSetting + ", autoSync = " + settings.autoSync + ", autoDownload = " + settings.autoDownload + ", autoInstallation = " + settings.autoInstallation);
        Iterator it = this.mOTASoftwareDownloadServiceNotificationContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilOTASoftwareDownloadServiceNotification> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onUserOTASettingsSetRequestReceived() success");
                callback.binderInterface.onCarUserOTASettingsSetRequestReceived(carTemilUserOTASettings);
            } catch (RemoteException e) {
                Log.e(TAG, "onUserOTASettingsSetRequestReceived() failed", e);
            }
        }
    }
}
