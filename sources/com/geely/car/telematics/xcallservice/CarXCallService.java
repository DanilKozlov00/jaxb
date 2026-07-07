package com.geely.car.telematics.xcallservice;

import android.content.Context;
import android.hidl.manager.V1_0.IServiceManager;
import android.hidl.manager.V1_0.IServiceNotification;
import android.os.Handler;
import android.os.IHwBinder;
import android.os.RemoteException;
import android.util.Log;
import com.android.internal.util.IndentingPrintWriter;
import com.lge.car.Manifest;
import com.lge.car.base.LgeCarServiceBase;
import com.lge.car.base.LgeCarServiceHelper;
import geely.car.telematics.xcallservice.CarXCallHandling;
import geely.car.telematics.xcallservice.CarXCallServiceActivation;
import geely.car.telematics.xcallservice.CarXCallServiceManager;
import geely.car.telematics.xcallservice.ICarXCallFakeCallback;
import geely.car.telematics.xcallservice.ICarXCallPremiumAudioCallback;
import geely.car.telematics.xcallservice.ICarXCallPremiumAudioNotification;
import geely.car.telematics.xcallservice.ICarXCallService;
import geely.car.telematics.xcallservice.ICarXCallServiceCallback;
import geely.car.telematics.xcallservice.ICarXCallServiceNotification;
import java.io.PrintWriter;
import java.util.NoSuchElementException;
import vendor.lge.hardware.automotive.telematics.geely.xcallservice.V1_0.IXcallservice;
import vendor.lge.hardware.automotive.telematics.geely.xcallservice.V1_0._XCallHandling;
import vendor.lge.hardware.automotive.telematics.geely.xcallservice.V1_0._XCallServiceActivation;

/* JADX INFO: loaded from: classes.dex */
public class CarXCallService extends ICarXCallService.Stub implements LgeCarServiceBase {
    private static final String TAG = "[TEMsvc]CarXCallService";
    private static final int XCALL_HAL_DEATH_COOKIE = 9999;
    private static final int XCALL_SERVICE_COMPLETED = 2;
    private static final int XCALL_SERVICE_DIED = 4;
    private static final int XCALL_SERVICE_FAILED = 3;
    private static final int XCALL_SERVICE_NONE = 0;
    private static final long XCALL_SERVICE_RETRY_COUNT = 10;
    private static final String XCALL_SERVICE_RETRY_TIMER = "xcall_hal_retry_timer";
    private static final long XCALL_SERVICE_RETRY_TIMER_FIRST_DELAY_MS = 1000;
    private static final long XCALL_SERVICE_RETRY_TIMER_RETRY_MS = 5000;
    private static final int XCALL_SERVICE_STARTED = 1;
    private final Context mContext;
    private boolean mIsActivatePremiumAudio;
    private boolean mIsRegistedXCallServiceCallback;
    private boolean mIsRegistedXCallServiceNotification;
    private final Object mLock = new Object();
    private Handler mRetryHandler = new Handler();
    private Runnable mRetryRunnable = new Runnable() { // from class: com.geely.car.telematics.xcallservice.CarXCallService.1
        @Override // java.lang.Runnable
        public void run() {
            Log.e(CarXCallService.TAG, "retry to ConnectToProxy() mXcallservice = " + CarXCallService.mXcallservice + ", mRetryCount = " + CarXCallService.mRetryCount);
            CarXCallService.this.connectToProxy(null);
            if (CarXCallService.mServiceStatus != 3 || CarXCallService.mRetryCount >= CarXCallService.XCALL_SERVICE_RETRY_COUNT) {
                CarXCallService.this.stopRetryConnectToProxy();
            } else {
                CarXCallService.this.repeatRetryConnectToProxy();
            }
        }
    };
    private XCallServiceCallback mXCallServiceCallback;
    private XCallServiceNotification mXCallServiceNotification;
    private static IXcallservice mXcallservice = null;
    private static int mRetryCount = 0;
    private static int mServiceStatus = 0;

    public CarXCallService(Context context) {
        this.mContext = context;
        this.mXCallServiceCallback = new XCallServiceCallback(context, this);
        this.mXCallServiceNotification = new XCallServiceNotification(context, this);
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void init() {
        Log.i(TAG, "init()");
        try {
            ServiceNotification serviceNotification = new ServiceNotification();
            boolean ret = IServiceManager.getService().registerForNotifications(IXcallservice.kInterfaceName, "", serviceNotification);
            if (!ret) {
                Log.e(TAG, "Failed to register service start notification");
            }
        } catch (RemoteException e) {
            Log.e(TAG, "Failed to register service start notification", e);
        }
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void release() {
        Log.i(TAG, "Called release");
        stopRetryConnectToProxy();
        unregisterXCallServiceCallback();
        this.mXCallServiceCallback.clearBinder();
        this.mXCallServiceCallback.clearBinderPremiumAudio();
        this.mXCallServiceCallback.clearBinderFake();
        unregisterXCallServiceNotification();
        this.mXCallServiceNotification.clearBinder();
        this.mXCallServiceNotification.clearBinderPremiumAudio();
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void setHelper(LgeCarServiceHelper helper) {
        Log.d(TAG, "Called setHelper");
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getServiceName() {
        return "[TEMsvc]CarXCallServiceManager";
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getManagerName() {
        return CarXCallServiceManager.class.getName();
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getServicePermission() {
        return Manifest.permission.CAR_XCALLSERVICE;
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void dump(PrintWriter writer) {
        writer.println("*CarXCallService*");
    }

    public void registerCarXCallServiceCallback(ICarXCallServiceCallback binder) {
        Log.i(TAG, "registerCarXCallServiceCallback() success");
        this.mXCallServiceCallback.addBinder(binder);
    }

    public void unregisterCarXCallServiceCallback(ICarXCallServiceCallback binder) {
        Log.i(TAG, "unregisterCarXCallServiceCallback() success");
        this.mXCallServiceCallback.removeBinder(binder);
    }

    public void registerCarXCallServiceNotification(ICarXCallServiceNotification binder) {
        Log.i(TAG, "registerCarXCallServiceNotification() success");
        this.mXCallServiceNotification.addBinder(binder);
    }

    public void unregisterCarXCallServiceNotification(ICarXCallServiceNotification binder) {
        Log.i(TAG, "unregisterCarXCallServiceNotification() success");
        this.mXCallServiceNotification.removeBinder(binder);
    }

    public void CallHandlingSetRequest(CarXCallHandling handling) {
        if (getXCallService() != null) {
            try {
                _XCallHandling halhandling = new _XCallHandling();
                halhandling.action = handling.getAction();
                halhandling.callId = handling.getCallId();
                Log.i(TAG, "CallHandlingSetRequest() success - action : " + halhandling.action + " callId : " + halhandling.callId);
                mXcallservice.CallHandlingSetRequest(halhandling);
            } catch (RemoteException e) {
                Log.e(TAG, "CallHandlingSetRequest() failed", e);
            }
        }
    }

    public void ServiceActivationSetRequest(CarXCallServiceActivation activation) {
        if (getXCallService() != null) {
            try {
                _XCallServiceActivation halactivation = new _XCallServiceActivation();
                halactivation.service = activation.getService();
                halactivation.action = activation.getAction();
                Log.i(TAG, "ServiceActivationSetRequest() success - service : " + halactivation.service + " action : " + halactivation.action);
                mXcallservice.ServiceActivationSetRequest(halactivation);
            } catch (RemoteException e) {
                Log.e(TAG, "ServiceActivationSetRequest() failed", e);
            }
        }
    }

    public void askXcallStatusInfo() {
        if (getXCallService() != null) {
            try {
                Log.i(TAG, "askXcallStatusInfo() success");
                mXcallservice.askXcallStatusInfo();
            } catch (RemoteException e) {
                Log.e(TAG, "askXcallStatusInfo() failed", e);
            }
        }
    }

    public void askXcallStatusSubInfo() {
        if (getXCallService() != null) {
            try {
                Log.i(TAG, "askXcallStatusSubInfo() success");
                mXcallservice.askXcallStatusSubInfo();
            } catch (RemoteException e) {
                Log.e(TAG, "askXcallStatusSubInfo() failed", e);
            }
        }
    }

    public void registerCarXCallPremiumAudioCallback(ICarXCallPremiumAudioCallback binder) {
        Log.i(TAG, "registerCarXCallPremiumAudioCallback() success");
        this.mXCallServiceCallback.addBinderPremiumAudio(binder);
    }

    public void unregisterCarXCallPremiumAudioCallback(ICarXCallPremiumAudioCallback binder) {
        Log.i(TAG, "unregisterCarXCallPremiumAudioCallback() success");
        this.mXCallServiceCallback.removeBinderPremiumAudio(binder);
    }

    public void registerCarXCallPremiumAudioNotification(ICarXCallPremiumAudioNotification binder) {
        Log.i(TAG, "registerCarXCallPremiumAudioNotification() success");
        this.mXCallServiceNotification.addBinderPremiumAudio(binder);
    }

    public void unregisterCarXCallPremiumAudioNotification(ICarXCallPremiumAudioNotification binder) {
        Log.i(TAG, "unregisterCarXCallPremiumAudioNotification() success");
        this.mXCallServiceNotification.removeBinderPremiumAudio(binder);
    }

    public void PremiumAudioRequest() {
        if (getXCallService() != null) {
            try {
                Log.i(TAG, "PremiumAudioRequest() success");
                mXcallservice.PremiumAudioRequest();
            } catch (RemoteException e) {
                Log.e(TAG, "PremiumAudioRequest() failed", e);
            }
        }
    }

    public void PremiumAudioSetRequest(boolean isRequested) {
        if (getXCallService() != null) {
            try {
                Log.i(TAG, "PremiumAudioSetRequest() success");
                mXcallservice.PremiumAudioSetRequest(isRequested);
            } catch (RemoteException e) {
                Log.e(TAG, "PremiumAudioSetRequest() failed", e);
            }
        }
    }

    public void getPremiumAudioStatus() {
        if (getXCallService() != null) {
            try {
                Log.i(TAG, "getPremiumAudioStatus() success");
                mXcallservice.getPremiumAudioStatus();
            } catch (RemoteException e) {
                Log.e(TAG, "getPremiumAudioStatus() failed", e);
            }
        }
    }

    public void setPremiumAudioStatus(boolean isActivatePremiumAudio) {
        Log.i(TAG, "setPremiumAudioStatus() - isActivatePremiumAudio : " + isActivatePremiumAudio);
        this.mIsActivatePremiumAudio = isActivatePremiumAudio;
    }

    public boolean isActivatePremiumAudio() {
        return this.mIsActivatePremiumAudio;
    }

    public void setXCallStatusInfo(int calltype, String callStatus) {
        Log.d(TAG, "setXCallStatusInfo() - calltype : " + calltype + " callStatus : " + callStatus);
        this.mXCallServiceNotification.controlXcallAudioByExternalService(calltype, callStatus);
    }

    public void registerCarXCallFakeCallback(ICarXCallFakeCallback binder) {
        Log.i(TAG, "registerCarXCallFakeCallback() success");
        this.mXCallServiceCallback.addBinderFake(binder);
    }

    public void unregisterCarXCallFakeCallback(ICarXCallFakeCallback binder) {
        Log.i(TAG, "unregisterCarXCallFakeCallback() success");
        this.mXCallServiceCallback.removeBinderFake(binder);
    }

    public void setEnableFakePremium(boolean enabled) {
        if (getXCallService() != null) {
            try {
                Log.i(TAG, "setEnableFakePremium() success");
                mXcallservice.setEnableFakePremium(enabled);
            } catch (RemoteException e) {
                Log.e(TAG, "setEnableFakePremium() failed", e);
            }
        }
    }

    public boolean getEnableFakePremium() {
        if (getXCallService() == null) {
            return false;
        }
        try {
            Log.i(TAG, "getEnableFakePremium() success");
            return mXcallservice.getEnableFakePremium();
        } catch (RemoteException e) {
            Log.e(TAG, "getEnableFakePremium() failed", e);
            return false;
        }
    }

    public void setEnableAospRtp(boolean enabled) {
        if (getXCallService() != null) {
            try {
                Log.i(TAG, "setEnableAospRtp() success");
                mXcallservice.setEnableAospRtp(enabled);
            } catch (RemoteException e) {
                Log.e(TAG, "setEnableAospRtp() failed", e);
            }
        }
    }

    public boolean getEnableAospRtp() {
        if (getXCallService() == null) {
            return false;
        }
        try {
            Log.i(TAG, "getEnableAospRtp() success");
            return mXcallservice.getEnableAospRtp();
        } catch (RemoteException e) {
            Log.e(TAG, "getEnableAospRtp() failed", e);
            return false;
        }
    }

    private void unregisterXCallServiceNotification() {
        if (!this.mIsRegistedXCallServiceNotification) {
            Log.e(TAG, "Not Regist XCallServiceNotification");
            return;
        }
        this.mIsRegistedXCallServiceNotification = false;
        if (getXCallService() != null) {
            try {
                Log.i(TAG, "unregisterXCallServiceNotification() success");
                mXcallservice.unregisterXCallServiceNotification(this.mXCallServiceNotification);
            } catch (RemoteException e) {
                Log.e(TAG, "unregisterXCallServiceNotification() failed", e);
            }
        }
    }

    private void unregisterXCallServiceCallback() {
        if (!this.mIsRegistedXCallServiceCallback) {
            Log.e(TAG, "Not Regist XCallServiceCallback");
            return;
        }
        this.mIsRegistedXCallServiceCallback = false;
        if (getXCallService() != null) {
            try {
                Log.i(TAG, "unregisterXCallServiceCallback) success");
                mXcallservice.unregisterXCallServiceCallback(this.mXCallServiceCallback);
            } catch (RemoteException e) {
                Log.e(TAG, "unregisterXCallServiceCallback() failed", e);
            }
        }
    }

    public void startRTP() {
        if (this.mXCallServiceNotification != null) {
            Log.d(TAG, "startRTP()");
            this.mXCallServiceNotification.startRTP();
        }
    }

    final class XcallDeathRecipient implements IHwBinder.DeathRecipient {
        public IndentingPrintWriter pw;

        XcallDeathRecipient(IndentingPrintWriter pw) {
            this.pw = pw;
        }

        @Override // android.os.IHwBinder.DeathRecipient
        public void serviceDied(long cookie) {
            if (cookie == 9999) {
                Log.e(CarXCallService.TAG, "XCallSvc hal service died cookie: " + cookie);
                synchronized (CarXCallService.this.mLock) {
                    CarXCallService.this.stopRetryConnectToProxy();
                    int unused = CarXCallService.mServiceStatus = 4;
                    IXcallservice unused2 = CarXCallService.mXcallservice = null;
                    CarXCallService.this.mIsRegistedXCallServiceCallback = false;
                    CarXCallService.this.mIsRegistedXCallServiceNotification = false;
                }
            }
        }
    }

    final class ServiceNotification extends IServiceNotification.Stub {
        ServiceNotification() {
        }

        @Override // android.hidl.manager.V1_0.IServiceNotification
        public void onRegistration(String fqName, String name, boolean pre_existing) {
            Log.i(CarXCallService.TAG, "onRegistration() - XCallSvc HAL Service started " + fqName + " " + name + " " + pre_existing);
            if (pre_existing) {
                CarXCallService.this.connectToProxy(null);
                if (CarXCallService.mServiceStatus == 3) {
                    CarXCallService.this.startRetryConnectToProxy();
                    return;
                } else {
                    CarXCallService.this.stopRetryConnectToProxy();
                    return;
                }
            }
            CarXCallService.this.startRetryConnectToProxy();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startRetryConnectToProxy() {
        if (mRetryCount == 0) {
            Log.e(TAG, "startRetryConnectToProxy() after 1 sec");
            this.mRetryHandler.postDelayed(this.mRetryRunnable, XCALL_SERVICE_RETRY_TIMER_FIRST_DELAY_MS);
            mRetryCount++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void repeatRetryConnectToProxy() {
        Log.e(TAG, "repeatRetryConnectToProxy() after 5 sec");
        this.mRetryHandler.postDelayed(this.mRetryRunnable, XCALL_SERVICE_RETRY_TIMER_RETRY_MS);
        mRetryCount++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopRetryConnectToProxy() {
        if (mRetryCount > 0) {
            Log.e(TAG, "stopRetryConnectToProxy() mXcallservice = " + mXcallservice + ", mRetryCount = " + mRetryCount);
            this.mRetryHandler.removeCallbacks(this.mRetryRunnable);
            mRetryCount = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void connectToProxy(IndentingPrintWriter pw) {
        synchronized (this.mLock) {
            if (mXcallservice != null) {
                Log.e(TAG, "connectToProxy() - Existed XCallSvc HAL service : status = " + mServiceStatus);
                return;
            }
            try {
                try {
                    Log.i(TAG, "connectToProxy()");
                    mServiceStatus = 1;
                    mXcallservice = getXCallService();
                } catch (RemoteException e) {
                    Log.e(TAG, "connectToProxy() - Failed to get IXCallSvc service", e);
                    mServiceStatus = 3;
                }
            } catch (NoSuchElementException e2) {
                Log.e(TAG, "connectToProxy() - IXCallSvc service not registered yet", e2);
                mServiceStatus = 3;
            }
            if (mXcallservice == null) {
                Log.e(TAG, "connectToProxy() - mXcallservice is null. Retry...");
                mServiceStatus = 3;
                return;
            }
            if (!mXcallservice.linkToDeath(new XcallDeathRecipient(pw), 9999L)) {
                Log.e(TAG, "connectToProxy() - error on linkToDeath on IXcallservice");
                mXcallservice = null;
                mServiceStatus = 3;
            } else {
                this.mIsRegistedXCallServiceCallback = true;
                mXcallservice.registerXCallServiceCallback(this.mXCallServiceCallback);
                this.mIsRegistedXCallServiceNotification = true;
                mXcallservice.registerXCallServiceNotification(this.mXCallServiceNotification);
                mServiceStatus = 2;
                Log.i(TAG, "connectToProxy() completed");
            }
        }
    }

    private static IXcallservice getXCallService() {
        if (mXcallservice != null) {
            return mXcallservice;
        }
        if (mServiceStatus == 0 || mServiceStatus == 4 || mServiceStatus == 3) {
            Log.e(TAG, "getXCallService() : IXcallservice service is not ready, return null : status = " + mServiceStatus);
            return null;
        }
        try {
            mXcallservice = IXcallservice.getService();
            Log.e(TAG, "getXCallService()  : status = " + mServiceStatus);
        } catch (RemoteException e) {
            Log.e(TAG, "getXCallService() : Exception getting IXcallservice service: ", e);
        } catch (NoSuchElementException e2) {
            Log.e(TAG, "getXCallService() : IXcallservice service not registered yet", e2);
        }
        return mXcallservice;
    }
}
