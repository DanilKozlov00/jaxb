package com.geely.car.telematics.temil;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import com.geely.car.telematics.BinderInterfaceContainer;
import geely.car.telematics.temil.CarTemilCallStatus;
import geely.car.telematics.temil.CarTemilProvisioningStatus;
import geely.car.telematics.temil.CarTemilRescueStatus;
import geely.car.telematics.temil.CarTemilRescueStatusSubInfo;
import geely.car.telematics.temil.CarTemilSubscriptionActivation;
import geely.car.telematics.temil.CarTemilTelemSetting;
import geely.car.telematics.temil.CarTemilUserPrivacySettings;
import geely.car.telematics.temil.ICarTemilTelematicsServiceNotification;
import java.util.Iterator;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilTelematicsServiceNotification;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._ProvisioningStatus;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._RescueStatus;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._RescueStatusSubInfo;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._SubscriptionActivation;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._UserPrivacySettings;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._telemSetting;

/* JADX INFO: loaded from: classes.dex */
public class TemilTelematicsServiceNotification extends ITemilTelematicsServiceNotification.Stub {
    private static final String TAG = "[TEMsvc]TemilTelematicsServiceNotification";
    private final CarTemilService mCarTemil;
    private final Context mContext;
    private final BinderInterfaceContainer<ICarTemilTelematicsServiceNotification> mTelematicsServiceNotificationContainer = new BinderInterfaceContainer<>();

    public TemilTelematicsServiceNotification(Context context, CarTemilService carTemil) {
        this.mContext = context;
        this.mCarTemil = carTemil;
    }

    public void addBinder(ICarTemilTelematicsServiceNotification cb) {
        this.mTelematicsServiceNotificationContainer.addBinder(cb);
    }

    public void removeBinder(ICarTemilTelematicsServiceNotification cb) {
        this.mTelematicsServiceNotificationContainer.removeBinder(cb);
    }

    public void clearBinder() {
        this.mTelematicsServiceNotificationContainer.clear();
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilTelematicsServiceNotification
    public void onProvisioningStatusReceived(_ProvisioningStatus status) {
        CarTemilProvisioningStatus carTemilProvisioningStatus = new CarTemilProvisioningStatus(status.provisionStatusEcall, status.provisionStatusBcall, status.provisionStatusIcall, status.provisionStatusJournalLog, status.unprovisionedBcall, status.unprovisionedEcall);
        Log.d(TAG, "onRequestProvisioningStatus() : provisionStatusEcall = " + status.provisionStatusEcall + ", provisionStatusBcall = " + status.provisionStatusBcall + ", provisionStatusIcall = " + status.provisionStatusIcall + ", provisionStatusJournalLog = " + status.provisionStatusJournalLog + ", unprovisionedBcall = " + status.unprovisionedBcall + ", unprovisionedEcall = " + status.unprovisionedEcall);
        Iterator it = this.mTelematicsServiceNotificationContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilTelematicsServiceNotification> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onProvisioningStatusReceived() success");
                callback.binderInterface.onCarProvisioningStatusReceived(carTemilProvisioningStatus);
            } catch (RemoteException e) {
                Log.e(TAG, "onProvisioningStatusReceived() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilTelematicsServiceNotification
    public void onRescueStatusReceived(_RescueStatus rescueStatus) {
        CarTemilCallStatus carTemilECallStatus = new CarTemilCallStatus(rescueStatus.eCallStatus.status, rescueStatus.eCallStatus.callType, rescueStatus.eCallStatus.callId, rescueStatus.eCallStatus.voiceStatus, rescueStatus.eCallStatus.voiceSource, rescueStatus.eCallStatus.messageStatus, rescueStatus.eCallStatus.buttonStatus, rescueStatus.eCallStatus.psapConfirmStatus, rescueStatus.eCallStatus.sbStatus);
        CarTemilCallStatus carTemilBCallStatus = new CarTemilCallStatus(rescueStatus.bCallStatus.status, rescueStatus.bCallStatus.callType, rescueStatus.bCallStatus.callId, rescueStatus.bCallStatus.voiceStatus, rescueStatus.bCallStatus.voiceSource, rescueStatus.bCallStatus.messageStatus, rescueStatus.bCallStatus.buttonStatus, rescueStatus.bCallStatus.psapConfirmStatus, rescueStatus.bCallStatus.sbStatus);
        CarTemilCallStatus carTemilICallStatus = new CarTemilCallStatus(rescueStatus.iCallStatus.status, rescueStatus.iCallStatus.callType, rescueStatus.iCallStatus.callId, rescueStatus.iCallStatus.voiceStatus, rescueStatus.iCallStatus.voiceSource, rescueStatus.iCallStatus.messageStatus, rescueStatus.iCallStatus.buttonStatus, rescueStatus.iCallStatus.psapConfirmStatus, rescueStatus.iCallStatus.sbStatus);
        CarTemilCallStatus carTemilSDNCallStatus = new CarTemilCallStatus(rescueStatus.sdnCallStatus.status, rescueStatus.sdnCallStatus.callType, rescueStatus.sdnCallStatus.callId, rescueStatus.sdnCallStatus.voiceStatus, rescueStatus.sdnCallStatus.voiceSource, rescueStatus.sdnCallStatus.messageStatus, rescueStatus.sdnCallStatus.buttonStatus, rescueStatus.sdnCallStatus.psapConfirmStatus, rescueStatus.sdnCallStatus.sbStatus);
        CarTemilRescueStatus carTemilRescueStatus = new CarTemilRescueStatus(carTemilECallStatus, carTemilBCallStatus, carTemilICallStatus, carTemilSDNCallStatus, rescueStatus.backupAudioStatus);
        Log.i(TAG, "onRescueStatusReceived() : eCallRescueStatus = " + rescueStatus.eCallStatus.status + ", bCallRescueStatus = " + rescueStatus.bCallStatus.status + ", iCallRescueStatus = " + rescueStatus.iCallStatus.status + ", sdnCallRescueStatus = " + rescueStatus.sdnCallStatus.status + ", backupAudioStatus = " + rescueStatus.backupAudioStatus);
        Iterator it = this.mTelematicsServiceNotificationContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilTelematicsServiceNotification> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onRescueStatusReceived() success");
                callback.binderInterface.onCarRescueStatusReceived(carTemilRescueStatus);
            } catch (RemoteException e) {
                Log.e(TAG, "onRescueStatusReceived() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilTelematicsServiceNotification
    public void onRescueStatusSubInfoReceived(_RescueStatusSubInfo subRescueStatus) {
        CarTemilRescueStatusSubInfo carTemilRescueStatusSubInfo = new CarTemilRescueStatusSubInfo(subRescueStatus.callTime, subRescueStatus.backupAudioStatus);
        Log.d(TAG, "onRescueStatusSubInfoReceived() : callTime = " + subRescueStatus.callTime + ", backupAudioStatus = " + subRescueStatus.backupAudioStatus);
        Iterator it = this.mTelematicsServiceNotificationContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilTelematicsServiceNotification> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onRescueStatusSubInfoReceived() success");
                callback.binderInterface.onCarRescueStatusSubInfoReceived(carTemilRescueStatusSubInfo);
            } catch (RemoteException e) {
                Log.e(TAG, "onRescueStatusSubInfoReceived() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilTelematicsServiceNotification
    public void onSubscriptionActivationReceived(_SubscriptionActivation subscription) {
        CarTemilSubscriptionActivation carTemilSubscriptionActivation = new CarTemilSubscriptionActivation(subscription.status);
        Log.d(TAG, "onSubscriptionActivationReceived() : status = " + subscription.status);
        Iterator it = this.mTelematicsServiceNotificationContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilTelematicsServiceNotification> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onSubscriptionActivationReceived() success");
                callback.binderInterface.onCarSubscriptionActivationReceived(carTemilSubscriptionActivation);
            } catch (RemoteException e) {
                Log.e(TAG, "onSubscriptionActivationReceived() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilTelematicsServiceNotification
    public void onTelematicSettingsReceived(_telemSetting telemSetting) {
        CarTemilTelemSetting carTemilTelemSetting = new CarTemilTelemSetting(telemSetting.keylockEnabled);
        Iterator it = this.mTelematicsServiceNotificationContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilTelematicsServiceNotification> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onTelematicSettingsReceived() success");
                callback.binderInterface.onCarTelematicSettingsReceived(carTemilTelemSetting);
            } catch (RemoteException e) {
                Log.e(TAG, "onTelematicSettingsReceived() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilTelematicsServiceNotification
    public void onUserPrivacySettingsReceived(_UserPrivacySettings UserPrivacySettings) {
        CarTemilUserPrivacySettings carTemilUserPrivacySettings = new CarTemilUserPrivacySettings(UserPrivacySettings.carStatUploadEn, UserPrivacySettings.locationServicesEn, UserPrivacySettings.carLocatorStatUploadEn, UserPrivacySettings.journalLogUploadEn, UserPrivacySettings.simConnectEn, UserPrivacySettings.remoteStatusUploadEn);
        Iterator it = this.mTelematicsServiceNotificationContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilTelematicsServiceNotification> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onUserPrivacySettingsReceived() success");
                callback.binderInterface.onCarUserPrivacySettingsReceived(carTemilUserPrivacySettings);
            } catch (RemoteException e) {
                Log.e(TAG, "onUserPrivacySettingsReceived() failed", e);
            }
        }
    }
}
