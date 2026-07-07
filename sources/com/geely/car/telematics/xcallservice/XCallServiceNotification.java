package com.geely.car.telematics.xcallservice;

import android.content.Context;
import android.content.Intent;
import android.os.Process;
import android.os.RemoteException;
import android.util.Log;
import com.geely.car.telematics.BinderInterfaceContainer;
import geely.car.telematics.xcallservice.CarXCallError;
import geely.car.telematics.xcallservice.CarXCallStatus;
import geely.car.telematics.xcallservice.CarXCallStatusSubInfo;
import geely.car.telematics.xcallservice.ICarXCallPremiumAudioNotification;
import geely.car.telematics.xcallservice.ICarXCallServiceNotification;
import java.util.Iterator;
import vendor.lge.hardware.automotive.telematics.geely.xcallservice.V1_0.IXCallServiceNotification;
import vendor.lge.hardware.automotive.telematics.geely.xcallservice.V1_0._XCallError;
import vendor.lge.hardware.automotive.telematics.geely.xcallservice.V1_0._XCallStatus;
import vendor.lge.hardware.automotive.telematics.geely.xcallservice.V1_0._XCallStatusSubInfo;

/* JADX INFO: loaded from: classes.dex */
public class XCallServiceNotification extends IXCallServiceNotification.Stub {
    private static final String TAG = "[TEMsvc]XCallServiceNotification";
    private final CarXCallService mCarXCallService;
    private final Context mContext;
    private XCallServiceAudioSession mXCallServiceAudioSession;
    private final BinderInterfaceContainer<ICarXCallServiceNotification> mCallbackContainer = new BinderInterfaceContainer<>();
    private final BinderInterfaceContainer<ICarXCallPremiumAudioNotification> mCallPremiumAudioContainer = new BinderInterfaceContainer<>();

    public XCallServiceNotification(Context context, CarXCallService carXCallService) {
        this.mContext = context;
        this.mCarXCallService = carXCallService;
        this.mXCallServiceAudioSession = new XCallServiceAudioSession(this.mContext, this.mCarXCallService);
    }

    public void addBinder(ICarXCallServiceNotification cb) {
        this.mCallbackContainer.addBinder(cb);
    }

    public void removeBinder(ICarXCallServiceNotification cb) {
        this.mCallbackContainer.removeBinder(cb);
    }

    public void clearBinder() {
        this.mCallbackContainer.clear();
    }

    public void addBinderPremiumAudio(ICarXCallPremiumAudioNotification cb) {
        this.mCallPremiumAudioContainer.addBinder(cb);
    }

    public void removeBinderPremiumAudio(ICarXCallPremiumAudioNotification cb) {
        this.mCallPremiumAudioContainer.removeBinder(cb);
    }

    public void clearBinderPremiumAudio() {
        this.mCallPremiumAudioContainer.clear();
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.xcallservice.V1_0.IXCallServiceNotification
    public void onXcallStatusInfoReceived(_XCallStatus status) {
        CarXCallStatus carXCallStatus = new CarXCallStatus(status.callId, status.callType, status.callStatus);
        Iterator it = this.mCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarXCallServiceNotification> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onXcallStatusInfoReceived() success - callId = " + status.callId + ", callType =" + status.callType + ", callStatus = " + status.callStatus);
                callback.binderInterface.onCarXcallStatusInfoReceived(carXCallStatus);
            } catch (RemoteException e) {
                Log.e(TAG, "onXcallStatusInfoReceived() failed", e);
            }
        }
        this.mXCallServiceAudioSession.controlXcallAudio(status.callType, status.callStatus);
        Intent intent = new Intent("geely.car.telematics.xcallservice.XCALL_STATUS_CHANGED");
        intent.putExtra("call_id", status.callId);
        intent.putExtra("call_type", status.callType);
        intent.putExtra("call_status", status.callStatus);
        this.mContext.sendBroadcastAsUser(intent, Process.myUserHandle());
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.xcallservice.V1_0.IXCallServiceNotification
    public void onXcallStatusSubInfoReceived(_XCallStatusSubInfo info) {
        CarXCallStatusSubInfo carInfo = new CarXCallStatusSubInfo(info.callTime, info.audioActiveStatus);
        Iterator it = this.mCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarXCallServiceNotification> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onXcallStatusSubInfoReceived() success - callTime = " + info.callTime + ", audioActiveStatus =" + info.audioActiveStatus);
                callback.binderInterface.onCarXcallStatusSubInfoReceived(carInfo);
            } catch (RemoteException e) {
                Log.e(TAG, "onXcallStatusSubInfoReceived() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.xcallservice.V1_0.IXCallServiceNotification
    public void onCallFeatureErrInfoReceived(_XCallError error) {
        CarXCallError carXCallError = new CarXCallError(error.errId, error.errMsg);
        Iterator it = this.mCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarXCallServiceNotification> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onCallFeatureErrInfoReceived() success - errId = " + error.errId + ", errMsg =" + error.errMsg);
                callback.binderInterface.onCarCallFeatureErrInfoReceived(carXCallError);
            } catch (RemoteException e) {
                Log.e(TAG, "onCallFeatureErrInfoReceived() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.xcallservice.V1_0.IXCallServiceNotification
    public void onPremiumAudioChanged(int micStatus, int spkStatus) {
        if (micStatus == 1 && spkStatus == 1) {
            this.mCarXCallService.setPremiumAudioStatus(true);
        } else {
            this.mCarXCallService.setPremiumAudioStatus(false);
        }
        Iterator it = this.mCallPremiumAudioContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarXCallPremiumAudioNotification> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onPremiumAudioChanged() success - micStatus : " + micStatus + " spkStatus : " + spkStatus);
                callback.binderInterface.onCarPremiumAudioChanged(micStatus, spkStatus);
            } catch (RemoteException e) {
                Log.e(TAG, "onPremiumAudioChanged() failed", e);
            }
        }
        startRTP();
    }

    public void controlXcallAudioByExternalService(int calltype, String callStatus) {
        this.mXCallServiceAudioSession.controlXcallAudio(calltype, callStatus);
    }

    public void startRTP() {
        if (this.mXCallServiceAudioSession != null) {
            Log.d(TAG, "startRTP()");
            this.mXCallServiceAudioSession.startRTP();
        }
    }
}
