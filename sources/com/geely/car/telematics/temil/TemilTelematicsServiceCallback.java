package com.geely.car.telematics.temil;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import com.geely.car.telematics.BinderInterfaceContainer;
import geely.car.telematics.temil.CarTemilASN1PositionData;
import geely.car.telematics.temil.CarTemilCallStatus;
import geely.car.telematics.temil.CarTemilProvisioningStatus;
import geely.car.telematics.temil.CarTemilRescueStatus;
import geely.car.telematics.temil.CarTemilRescueStatusSubInfo;
import geely.car.telematics.temil.CarTemilServiceActivation;
import geely.car.telematics.temil.CarTemilSubscriptionActivation;
import geely.car.telematics.temil.CarTemilTelemSetting;
import geely.car.telematics.temil.CarTemilUserPrivacySettings;
import geely.car.telematics.temil.ICarTemilTelematicsServiceCallback;
import geely.car.telematics.temil.ICarTemilTelematicsServiceNotification;
import java.util.Iterator;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ASN1PositionData;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilTelematicsServiceCallback;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._ProvisioningStatus;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._RescueStatus;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._RescueStatusSubInfo;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._ServiceActivation;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._SubscriptionActivation;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._UserPrivacySettings;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._telemSetting;

/* JADX INFO: loaded from: classes.dex */
public class TemilTelematicsServiceCallback extends ITemilTelematicsServiceCallback.Stub {
    private static final String TAG = "[TEMsvc]TemilTelematicsServiceCallback";
    private final CarTemilService mCarTemil;
    private final Context mContext;
    private final BinderInterfaceContainer<ICarTemilTelematicsServiceCallback> mTelematicsServiceCallbackContainer = new BinderInterfaceContainer<>();
    private final BinderInterfaceContainer<ICarTemilTelematicsServiceNotification> mTelematicsServiceNotificationContainer = new BinderInterfaceContainer<>();

    public TemilTelematicsServiceCallback(Context context, CarTemilService carTemil) {
        this.mContext = context;
        this.mCarTemil = carTemil;
    }

    public void addBinder(ICarTemilTelematicsServiceCallback cb) {
        this.mTelematicsServiceCallbackContainer.addBinder(cb);
    }

    public void removeBinder(ICarTemilTelematicsServiceCallback cb) {
        this.mTelematicsServiceCallbackContainer.removeBinder(cb);
    }

    public void clearBinder() {
        this.mTelematicsServiceCallbackContainer.clear();
        this.mTelematicsServiceNotificationContainer.clear();
    }

    public void addBinder(ICarTemilTelematicsServiceNotification cb) {
        this.mTelematicsServiceNotificationContainer.addBinder(cb);
    }

    public void removeBinder(ICarTemilTelematicsServiceNotification cb) {
        this.mTelematicsServiceNotificationContainer.removeBinder(cb);
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilTelematicsServiceCallback
    public void onRequestProvisioningStatus(boolean result, String errMsg, _ProvisioningStatus status) {
        CarTemilProvisioningStatus carTemilProvisioningStatus;
        if (result) {
            Log.d(TAG, "onRequestProvisioningStatus() : provisionStatusEcall = " + status.provisionStatusEcall + ", provisionStatusBcall = " + status.provisionStatusBcall + ", provisionStatusIcall = " + status.provisionStatusIcall + ", provisionStatusJournalLog = " + status.provisionStatusJournalLog);
            carTemilProvisioningStatus = new CarTemilProvisioningStatus(status.provisionStatusEcall, status.provisionStatusBcall, status.provisionStatusIcall, status.provisionStatusJournalLog, status.unprovisionedBcall, status.unprovisionedEcall);
        } else {
            Log.e(TAG, "onRequestProvisioningStatus() : errMsg = " + errMsg);
            carTemilProvisioningStatus = new CarTemilProvisioningStatus();
        }
        Iterator it = this.mTelematicsServiceCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilTelematicsServiceCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onRequestProvisioningStatus() success");
                callback.binderInterface.onCarRequestProvisioningStatus(result, errMsg, carTemilProvisioningStatus);
            } catch (RemoteException e) {
                Log.e(TAG, "onRequestProvisioningStatus() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilTelematicsServiceCallback
    public void onRequestRescueStatus(boolean result, String errMsg, _RescueStatus rescueStatus) {
        Log.d(TAG, "onRequestRescueStatus() : eCallRescueStatus = " + rescueStatus.eCallStatus.status + ", bCallRescueStatus = " + rescueStatus.bCallStatus.status + ", iCallRescueStatus = " + rescueStatus.iCallStatus.status + ", sdnCallRescueStatus = " + rescueStatus.sdnCallStatus.status + ", backupAudioStatus = " + rescueStatus.backupAudioStatus);
        CarTemilCallStatus carTemilECallStatus = new CarTemilCallStatus(rescueStatus.eCallStatus.status, rescueStatus.eCallStatus.callType, rescueStatus.eCallStatus.callId, rescueStatus.eCallStatus.voiceStatus, rescueStatus.eCallStatus.voiceSource, rescueStatus.eCallStatus.messageStatus, rescueStatus.eCallStatus.buttonStatus, rescueStatus.eCallStatus.psapConfirmStatus, rescueStatus.eCallStatus.sbStatus);
        CarTemilCallStatus carTemilBCallStatus = new CarTemilCallStatus(rescueStatus.bCallStatus.status, rescueStatus.bCallStatus.callType, rescueStatus.bCallStatus.callId, rescueStatus.bCallStatus.voiceStatus, rescueStatus.bCallStatus.voiceSource, rescueStatus.bCallStatus.messageStatus, rescueStatus.bCallStatus.buttonStatus, rescueStatus.bCallStatus.psapConfirmStatus, rescueStatus.bCallStatus.sbStatus);
        CarTemilCallStatus carTemilICallStatus = new CarTemilCallStatus(rescueStatus.iCallStatus.status, rescueStatus.iCallStatus.callType, rescueStatus.iCallStatus.callId, rescueStatus.iCallStatus.voiceStatus, rescueStatus.iCallStatus.voiceSource, rescueStatus.iCallStatus.messageStatus, rescueStatus.iCallStatus.buttonStatus, rescueStatus.iCallStatus.psapConfirmStatus, rescueStatus.iCallStatus.sbStatus);
        CarTemilCallStatus carTemilSDNCallStatus = new CarTemilCallStatus(rescueStatus.sdnCallStatus.status, rescueStatus.sdnCallStatus.callType, rescueStatus.sdnCallStatus.callId, rescueStatus.sdnCallStatus.voiceStatus, rescueStatus.sdnCallStatus.voiceSource, rescueStatus.sdnCallStatus.messageStatus, rescueStatus.sdnCallStatus.buttonStatus, rescueStatus.sdnCallStatus.psapConfirmStatus, rescueStatus.sdnCallStatus.sbStatus);
        CarTemilRescueStatus carTemilRescueStatus = new CarTemilRescueStatus(carTemilECallStatus, carTemilBCallStatus, carTemilICallStatus, carTemilSDNCallStatus, rescueStatus.backupAudioStatus);
        Iterator it = this.mTelematicsServiceCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilTelematicsServiceCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onRequestRescueStatus() success");
                try {
                    callback.binderInterface.onCarRequestRescueStatus(true, errMsg, carTemilRescueStatus);
                } catch (RemoteException e) {
                    e = e;
                    Log.e(TAG, "onRequestRescueStatus() failed", e);
                }
            } catch (RemoteException e2) {
                e = e2;
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilTelematicsServiceCallback
    public void onRequestRescueStatusSubInfo(boolean result, String errMsg, _RescueStatusSubInfo subRescueStatus) {
        CarTemilRescueStatusSubInfo carTemilRescueStatusSubInfo;
        if (result) {
            Log.d(TAG, "onRequestRescueStatusSubInfo() : callTime = " + subRescueStatus.callTime + ", backupAudioStatus = " + subRescueStatus.backupAudioStatus);
            carTemilRescueStatusSubInfo = new CarTemilRescueStatusSubInfo(subRescueStatus.callTime, subRescueStatus.backupAudioStatus);
        } else {
            Log.e(TAG, "onRequestRescueStatusSubInfo() : errMsg = " + errMsg);
            carTemilRescueStatusSubInfo = new CarTemilRescueStatusSubInfo();
        }
        Iterator it = this.mTelematicsServiceCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilTelematicsServiceCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onRequestRescueStatusSubInfo() success");
                callback.binderInterface.onCarRequestRescueStatusSubInfo(result, errMsg, carTemilRescueStatusSubInfo);
            } catch (RemoteException e) {
                Log.e(TAG, "onRequestRescueStatusSubInfo() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilTelematicsServiceCallback
    public void onSetRequestServiceActivation(boolean result, String errMsg, _ServiceActivation activation) {
        CarTemilServiceActivation carTemilServiceActivation;
        if (result) {
            Log.d(TAG, "onSetRequestServiceActivation() : service = " + activation.service + ", action =" + activation.action);
            carTemilServiceActivation = new CarTemilServiceActivation(activation.service, activation.action);
        } else {
            Log.e(TAG, "onSetRequestServiceActivation() : errMsg = " + errMsg);
            carTemilServiceActivation = new CarTemilServiceActivation();
        }
        Iterator it = this.mTelematicsServiceCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilTelematicsServiceCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onSetRequestServiceActivation() success");
                callback.binderInterface.onCarSetRequestServiceActivation(result, errMsg, carTemilServiceActivation);
            } catch (RemoteException e) {
                Log.e(TAG, "onSetRequestServiceActivation() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilTelematicsServiceCallback
    public void onRequestSubscriptionActivation(boolean result, String errMsg, _SubscriptionActivation subscription) {
        CarTemilSubscriptionActivation carTemilSubscriptionActivation;
        if (result) {
            Log.d(TAG, "onRequestSubscriptionActivation() : status = " + subscription.status);
            carTemilSubscriptionActivation = new CarTemilSubscriptionActivation(subscription.status);
        } else {
            Log.e(TAG, "onRequestSubscriptionActivation() : errMsg = " + errMsg);
            carTemilSubscriptionActivation = new CarTemilSubscriptionActivation();
        }
        Iterator it = this.mTelematicsServiceCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilTelematicsServiceCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onRequestSubscriptionActivation() success");
                callback.binderInterface.onCarRequestSubscriptionActivation(result, errMsg, carTemilSubscriptionActivation);
            } catch (RemoteException e) {
                Log.e(TAG, "onRequestSubscriptionActivation() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilTelematicsServiceCallback
    public void onRequestTelematicSettings(boolean result, String errMsg, _telemSetting telemSetting) {
        CarTemilTelemSetting carTemilTelemSetting;
        Iterator it = this.mTelematicsServiceCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilTelematicsServiceCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onRequestTelematicSettings() success");
                if (result) {
                    carTemilTelemSetting = new CarTemilTelemSetting(telemSetting.keylockEnabled);
                } else {
                    carTemilTelemSetting = new CarTemilTelemSetting(false);
                }
                callback.binderInterface.onCarRequestTelematicSettings(result, errMsg, carTemilTelemSetting);
            } catch (RemoteException e) {
                Log.e(TAG, "onRequestTelematicSettings() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilTelematicsServiceCallback
    public void onSetRequestTelematicSettings(boolean result, String errMsg, _telemSetting telemSetting) {
        CarTemilTelemSetting carTemilTelemSetting;
        Iterator it = this.mTelematicsServiceCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilTelematicsServiceCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onSetRequestTelematicSettings() success");
                if (result) {
                    carTemilTelemSetting = new CarTemilTelemSetting(telemSetting.keylockEnabled);
                } else {
                    carTemilTelemSetting = new CarTemilTelemSetting();
                }
                callback.binderInterface.onCarSetRequestTelematicSettings(result, errMsg, carTemilTelemSetting);
            } catch (RemoteException e) {
                Log.e(TAG, "onSetRequestTelematicSettings() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilTelematicsServiceCallback
    public void onRequestUserPrivacySettings(boolean result, String errMsg, _UserPrivacySettings UserPrivacySettings) {
        CarTemilUserPrivacySettings carTemilUserPrivacySettings;
        Iterator it = this.mTelematicsServiceCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilTelematicsServiceCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onRequestUserPrivacySettings() success");
                if (result) {
                    carTemilUserPrivacySettings = new CarTemilUserPrivacySettings(UserPrivacySettings.carStatUploadEn, UserPrivacySettings.locationServicesEn, UserPrivacySettings.carLocatorStatUploadEn, UserPrivacySettings.journalLogUploadEn, UserPrivacySettings.simConnectEn, UserPrivacySettings.remoteStatusUploadEn);
                } else {
                    carTemilUserPrivacySettings = new CarTemilUserPrivacySettings();
                }
                callback.binderInterface.onCarRequestUserPrivacySettings(result, errMsg, carTemilUserPrivacySettings);
            } catch (RemoteException e) {
                Log.e(TAG, "onRequestUserPrivacySettings() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilTelematicsServiceCallback
    public void onSetRequestUserPrivacySettings(boolean result, String errMsg, _UserPrivacySettings UserPrivacySettings) {
        CarTemilUserPrivacySettings carTemilUserPrivacySettings;
        Iterator it = this.mTelematicsServiceCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilTelematicsServiceCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onSetRequestUserPrivacySettings() success");
                if (result) {
                    carTemilUserPrivacySettings = new CarTemilUserPrivacySettings(UserPrivacySettings.carStatUploadEn, UserPrivacySettings.locationServicesEn, UserPrivacySettings.carLocatorStatUploadEn, UserPrivacySettings.journalLogUploadEn, UserPrivacySettings.simConnectEn, UserPrivacySettings.remoteStatusUploadEn);
                } else {
                    carTemilUserPrivacySettings = new CarTemilUserPrivacySettings();
                }
                callback.binderInterface.onCarSetRequestUserPrivacySettings(result, errMsg, carTemilUserPrivacySettings);
            } catch (RemoteException e) {
                Log.e(TAG, "onSetRequestUserPrivacySettings() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilTelematicsServiceCallback
    public void onRequestPositionData(boolean result, String errMsg, ASN1PositionData positionData) {
        CarTemilASN1PositionData carTemilASN1PositionData;
        Iterator it = this.mTelematicsServiceCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilTelematicsServiceCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onRequestRequestPositionData() success");
                if (result) {
                    carTemilASN1PositionData = new CarTemilASN1PositionData(positionData.t, positionData.longitude, positionData.latitude, positionData.year, positionData.month, positionData.day, positionData.hour, positionData.minute, positionData.second, positionData.fixType, positionData.drType);
                } else {
                    carTemilASN1PositionData = new CarTemilASN1PositionData();
                }
                try {
                    callback.binderInterface.onCarRequestPositionData(result, errMsg, carTemilASN1PositionData);
                } catch (RemoteException e) {
                    e = e;
                    Log.e(TAG, "onRequestRequestPositionData() failed", e);
                }
            } catch (RemoteException e2) {
                e = e2;
            }
        }
    }
}
