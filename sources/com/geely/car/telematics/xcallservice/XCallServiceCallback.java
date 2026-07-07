package com.geely.car.telematics.xcallservice;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import com.geely.car.telematics.BinderInterfaceContainer;
import geely.car.telematics.xcallservice.CarXCallStatus;
import geely.car.telematics.xcallservice.CarXCallStatusSubInfo;
import geely.car.telematics.xcallservice.ICarXCallFakeCallback;
import geely.car.telematics.xcallservice.ICarXCallPremiumAudioCallback;
import geely.car.telematics.xcallservice.ICarXCallServiceCallback;
import java.util.Iterator;
import vendor.lge.hardware.automotive.telematics.geely.xcallservice.V1_0.IXCallServiceCallback;
import vendor.lge.hardware.automotive.telematics.geely.xcallservice.V1_0._XCallHandling;
import vendor.lge.hardware.automotive.telematics.geely.xcallservice.V1_0._XCallServiceActivation;
import vendor.lge.hardware.automotive.telematics.geely.xcallservice.V1_0._XCallStatus;
import vendor.lge.hardware.automotive.telematics.geely.xcallservice.V1_0._XCallStatusSubInfo;

/* JADX INFO: loaded from: classes.dex */
public class XCallServiceCallback extends IXCallServiceCallback.Stub {
    private static final String TAG = "[TEMsvc]XCallServiceCallback";
    private final CarXCallService mCarXCallService;
    private final Context mContext;
    private final BinderInterfaceContainer<ICarXCallServiceCallback> mCallbackContainer = new BinderInterfaceContainer<>();
    private final BinderInterfaceContainer<ICarXCallPremiumAudioCallback> mCallPremiumAudioContainer = new BinderInterfaceContainer<>();
    private final BinderInterfaceContainer<ICarXCallFakeCallback> mCallFakeContainer = new BinderInterfaceContainer<>();

    public XCallServiceCallback(Context context, CarXCallService carXCallService) {
        this.mContext = context;
        this.mCarXCallService = carXCallService;
    }

    public void addBinder(ICarXCallServiceCallback cb) {
        this.mCallbackContainer.addBinder(cb);
    }

    public void removeBinder(ICarXCallServiceCallback cb) {
        this.mCallbackContainer.removeBinder(cb);
    }

    public void clearBinder() {
        this.mCallbackContainer.clear();
    }

    public void addBinderPremiumAudio(ICarXCallPremiumAudioCallback cb) {
        this.mCallPremiumAudioContainer.addBinder(cb);
    }

    public void removeBinderPremiumAudio(ICarXCallPremiumAudioCallback cb) {
        this.mCallPremiumAudioContainer.removeBinder(cb);
    }

    public void clearBinderPremiumAudio() {
        this.mCallPremiumAudioContainer.clear();
    }

    public void addBinderFake(ICarXCallFakeCallback cb) {
        this.mCallFakeContainer.addBinder(cb);
    }

    public void removeBinderFake(ICarXCallFakeCallback cb) {
        this.mCallFakeContainer.removeBinder(cb);
    }

    public void clearBinderFake() {
        this.mCallFakeContainer.clear();
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.xcallservice.V1_0.IXCallServiceCallback
    public void onCallHandlingSetRequest(boolean result, String errMsg, _XCallHandling handling) {
        Iterator it = this.mCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarXCallServiceCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onCallHandlingSetRequest() success : action = " + handling.action);
                if (handling.action == 0) {
                    callback.binderInterface.onCarAcceptCall(result, errMsg);
                } else if (handling.action == 1) {
                    callback.binderInterface.onCarHangupCall(result, errMsg);
                }
            } catch (RemoteException e) {
                Log.e(TAG, "onCallHandlingSetRequest() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.xcallservice.V1_0.IXCallServiceCallback
    public void onServiceActivationSetRequest(boolean result, String errMsg, _XCallServiceActivation activation) {
        Iterator it = this.mCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarXCallServiceCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onServiceActivationSetRequest() success : service = " + activation.service + ", action = " + activation.action);
                callback.binderInterface.onCarActivateICall(result, errMsg);
            } catch (RemoteException e) {
                Log.e(TAG, "onServiceActivationSetRequest() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.xcallservice.V1_0.IXCallServiceCallback
    public void onAskXcallStatusInfo(_XCallStatus status) {
        CarXCallStatus carXCallStatus = new CarXCallStatus(status.callId, status.callType, status.callStatus);
        Log.d(TAG, "onAskXcallStatusInfo() : callId = " + status.callId + ", callType =" + status.callType + ", callStatus = " + status.callStatus);
        this.mCarXCallService.setXCallStatusInfo(status.callType, status.callStatus);
        Iterator it = this.mCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarXCallServiceCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onAskXcallStatusInfo() success");
                callback.binderInterface.onCarAskXcallStatusInfo(carXCallStatus);
            } catch (RemoteException e) {
                Log.e(TAG, "onAskXcallStatusInfo() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.xcallservice.V1_0.IXCallServiceCallback
    public void onAskXcallStatusSubInfo(_XCallStatusSubInfo info) {
        CarXCallStatusSubInfo carInfo = new CarXCallStatusSubInfo(info.callTime, info.audioActiveStatus);
        Log.d(TAG, "onAskXcallStatusSubInfo() : callTime = " + info.callTime + ", audioActiveStatus =" + info.audioActiveStatus);
        Iterator it = this.mCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarXCallServiceCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onAskXcallStatusSubInfo() success");
                callback.binderInterface.onCarAskXcallStatusSubInfo(carInfo);
            } catch (RemoteException e) {
                Log.e(TAG, "onAskXcallStatusSubInfo() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.xcallservice.V1_0.IXCallServiceCallback
    public void onPremiumAudioRequest(int micStatus, int spkStatus) {
        if (micStatus == 1 && spkStatus == 1) {
            this.mCarXCallService.setPremiumAudioStatus(true);
        } else {
            this.mCarXCallService.setPremiumAudioStatus(false);
        }
        Iterator it = this.mCallPremiumAudioContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarXCallPremiumAudioCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onPremiumAudioRequest() success - micStatus : " + micStatus + " spkStatus : " + spkStatus);
                callback.binderInterface.onCarPremiumAudioRequest(micStatus, spkStatus);
            } catch (RemoteException e) {
                Log.e(TAG, "onPremiumAudioRequest() failed", e);
            }
        }
        Log.d(TAG, "onPremiumAudioRequest() - startRTP");
        this.mCarXCallService.startRTP();
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.xcallservice.V1_0.IXCallServiceCallback
    public void onPremiumAudioSetRequest(int micStatus, int spkStatus) {
        if (micStatus == 1 && spkStatus == 1) {
            this.mCarXCallService.setPremiumAudioStatus(true);
        } else {
            this.mCarXCallService.setPremiumAudioStatus(false);
        }
        Iterator it = this.mCallPremiumAudioContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarXCallPremiumAudioCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onPremiumAudioSetRequest() success - micStatus : " + micStatus + " spkStatus : " + spkStatus);
                callback.binderInterface.onCarPremiumAudioSetRequest(micStatus, spkStatus);
            } catch (RemoteException e) {
                Log.e(TAG, "onPremiumAudioSetRequest() failed", e);
            }
        }
        Log.d(TAG, "onPremiumAudioSetRequest() - startRTP");
        this.mCarXCallService.startRTP();
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.xcallservice.V1_0.IXCallServiceCallback
    public void onGetPremiumAudioStatus(boolean status) {
        this.mCarXCallService.setPremiumAudioStatus(status);
        Iterator it = this.mCallPremiumAudioContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarXCallPremiumAudioCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onGetPremiumAudioStatus() success - status : " + status);
                callback.binderInterface.onCarGetPremiumAudioStatus(status);
            } catch (RemoteException e) {
                Log.e(TAG, "onGetPremiumAudioStatus() failed", e);
            }
        }
        Log.d(TAG, "onGetPremiumAudioStatus() - startRTP");
        this.mCarXCallService.startRTP();
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.xcallservice.V1_0.IXCallServiceCallback
    public void onEnabledFakePremium(boolean enabled) {
        Iterator it = this.mCallFakeContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarXCallFakeCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onEnabledFakePremium() success");
                callback.binderInterface.onCarEnabledFakePremium(enabled);
            } catch (RemoteException e) {
                Log.e(TAG, "onEnabledFakePremium() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.xcallservice.V1_0.IXCallServiceCallback
    public void onEnabledAospRtp(boolean enabled) {
        Iterator it = this.mCallFakeContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarXCallFakeCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onEnabledAospRtp() success");
                callback.binderInterface.onCarEnabledAospRtp(enabled);
            } catch (RemoteException e) {
                Log.e(TAG, "onEnabledAospRtp() failed", e);
            }
        }
    }
}
