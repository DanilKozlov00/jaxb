package com.geely.car.telematics.temil;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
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
import geely.car.telematics.temil.CarTemilCallHandling;
import geely.car.telematics.temil.CarTemilCallStatus;
import geely.car.telematics.temil.CarTemilConnectivityInhibition;
import geely.car.telematics.temil.CarTemilFOTAUserConfirmation;
import geely.car.telematics.temil.CarTemilFactoryReset;
import geely.car.telematics.temil.CarTemilInternetGateway;
import geely.car.telematics.temil.CarTemilManager;
import geely.car.telematics.temil.CarTemilRVDCAuthStatus;
import geely.car.telematics.temil.CarTemilServiceActivation;
import geely.car.telematics.temil.CarTemilTelemSetting;
import geely.car.telematics.temil.CarTemilUserOTASettings;
import geely.car.telematics.temil.CarTemilUserPrivacySettings;
import geely.car.telematics.temil.ICarTemil;
import geely.car.telematics.temil.ICarTemilCallback;
import geely.car.telematics.temil.ICarTemilCommonAllServiceCallback;
import geely.car.telematics.temil.ICarTemilCommonAllServiceNotification;
import geely.car.telematics.temil.ICarTemilCommonPhoneServiceCallback;
import geely.car.telematics.temil.ICarTemilConnectivityServiceCallback;
import geely.car.telematics.temil.ICarTemilConnectivityServiceNotification;
import geely.car.telematics.temil.ICarTemilDiagCallback;
import geely.car.telematics.temil.ICarTemilDiagNotification;
import geely.car.telematics.temil.ICarTemilFactoryResetCallback;
import geely.car.telematics.temil.ICarTemilFactoryResetNotification;
import geely.car.telematics.temil.ICarTemilNetworkConnectionCallback;
import geely.car.telematics.temil.ICarTemilNetworkConnectionNotification;
import geely.car.telematics.temil.ICarTemilOTASoftwareDownloadServiceCallback;
import geely.car.telematics.temil.ICarTemilOTASoftwareDownloadServiceNotification;
import geely.car.telematics.temil.ICarTemilRVDCServiceCallback;
import geely.car.telematics.temil.ICarTemilRVDCServiceNotification;
import geely.car.telematics.temil.ICarTemilTelematicsServiceCallback;
import geely.car.telematics.temil.ICarTemilTelematicsServiceNotification;
import geely.car.telematics.temil.ICarTemilTemFotaCallback;
import geely.car.telematics.temil.ICarTemilTemFotaNotification;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Locale;
import java.util.NoSuchElementException;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._CallHandling;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._CallStatus;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._ConnectivityInhibition;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._FOTAUserConfirmation;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._FactoryDefaultRestore;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._InternetGateway;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._RVDCAuthorizationStatus;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._ServiceActivation;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._UserOTASettings;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._UserPrivacySettings;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._telemSetting;

/* JADX INFO: loaded from: classes.dex */
public class CarTemilService extends ICarTemil.Stub implements LgeCarServiceBase {
    private static final int LANGUAGE_SETTING_AMERICANENGLISH = 11;
    private static final int LANGUAGE_SETTING_CHINESESIMPMAN = 4;
    private static final int LANGUAGE_SETTING_NONE = 0;
    private static final String TAG = "[TEMsvc]CarTemilService";
    private static final int TEMIL_HAL_DEATH_COOKIE = 7777;
    private static final int TEMIL_SERVICE_COMPLETED = 2;
    private static final int TEMIL_SERVICE_DIED = 4;
    private static final int TEMIL_SERVICE_FAILED = 3;
    private static final int TEMIL_SERVICE_NONE = 0;
    private static final long TEMIL_SERVICE_RETRY_COUNT = 10;
    private static final String TEMIL_SERVICE_RETRY_TIMER = "temil_hal_retry_timer";
    private static final long TEMIL_SERVICE_RETRY_TIMER_FIRST_DELAY_MS = 1000;
    private static final long TEMIL_SERVICE_RETRY_TIMER_RETRY_MS = 5000;
    private static final int TEMIL_SERVICE_STARTED = 1;
    private final Context mContext;
    private boolean mIsRegistedLoopbackXCallSvcCallback;
    private boolean mIsRegistedTemilCallback;
    private boolean mIsRegistedTemilCommonAllServiceCallback;
    private boolean mIsRegistedTemilCommonAllServiceNotification;
    private boolean mIsRegistedTemilCommonPhoneServiceCallback;
    private boolean mIsRegistedTemilConnectivityServiceCallback;
    private boolean mIsRegistedTemilConnectivityServiceNotification;
    private boolean mIsRegistedTemilOTAServiceCallback;
    private boolean mIsRegistedTemilOTAServiceNotification;
    private boolean mIsRegistedTemilRVDCServiceCallback;
    private boolean mIsRegistedTemilRVDCServiceNotification;
    private boolean mIsRegistedTemilTelematicsServiceCallback;
    private boolean mIsRegistedTemilTelematicsServiceNotification;
    private TemilCallback mTemilCallback;
    private TemilCommonAllServiceCallback mTemilCommonAllServiceCallback;
    private TemilCommonAllServiceNotification mTemilCommonAllServiceNotification;
    private TemilCommonPhoneServiceCallback mTemilCommonPhoneServiceCallback;
    private TemilConnectivityServiceCallback mTemilConnectivityServiceCallback;
    private TemilConnectivityServiceNotification mTemilConnectivityServiceNotification;
    private TemilOTASoftwareDownloadServiceCallback mTemilOTAServiceCallback;
    private TemilOTASoftwareDownloadServiceNotification mTemilOTAServiceNotification;
    private TemilRVDCServiceCallback mTemilRVDCServiceCallback;
    private TemilRVDCServiceNotification mTemilRVDCServiceNotification;
    private TemilTelematicsServiceCallback mTemilTelematicsServiceCallback;
    private TemilTelematicsServiceNotification mTemilTelematicsServiceNotification;
    private static ITemil mTemil = null;
    private static int mRetryCount = 0;
    private static int mServiceStatus = 0;
    private HashMap<String, Integer> mLanguageSetting = new HashMap<>();
    private final Object mLock = new Object();
    private Handler mRetryHandler = new Handler();
    private BroadcastReceiver mReceiver = new BroadcastReceiver() { // from class: com.geely.car.telematics.temil.CarTemilService.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equalsIgnoreCase("android.intent.action.LOCALE_CHANGED")) {
                String locale = Locale.getDefault().toString();
                int languageSetting = CarTemilService.this.mLanguageSetting.get(locale) == null ? 0 : ((Integer) CarTemilService.this.mLanguageSetting.get(locale)).intValue();
                Log.d(CarTemilService.TAG, "onReceive() - ACTION_LOCALE_CHANGED : " + languageSetting);
                if (languageSetting >= 1 && languageSetting <= 37) {
                    if (CarTemilService.getTemilService() != null) {
                        try {
                            Log.i(CarTemilService.TAG, "sendNotificationLanguageSetting() success - language" + languageSetting);
                            CarTemilService.mTemil.SendNotificationLanguageSetting(languageSetting);
                            return;
                        } catch (RemoteException e) {
                            Log.e(CarTemilService.TAG, "sendNotificationLanguageSetting() failed", e);
                            return;
                        }
                    }
                    return;
                }
                Log.e(CarTemilService.TAG, "Error : Invalid languageSetting");
            }
        }
    };
    private Runnable mRetryRunnable = new Runnable() { // from class: com.geely.car.telematics.temil.CarTemilService.2
        @Override // java.lang.Runnable
        public void run() {
            Log.e(CarTemilService.TAG, "retry to ConnectToProxy() mTemil = " + CarTemilService.mTemil + ", mRetryCount = " + CarTemilService.mRetryCount);
            CarTemilService.this.connectToProxy(null);
            if (CarTemilService.mServiceStatus != 3 || CarTemilService.mRetryCount >= CarTemilService.TEMIL_SERVICE_RETRY_COUNT) {
                CarTemilService.this.stopRetryConnectToProxy();
            } else {
                CarTemilService.this.repeatRetryConnectToProxy();
            }
        }
    };

    public CarTemilService(Context context) {
        this.mContext = context;
        this.mTemilCallback = new TemilCallback(context, this);
        this.mTemilCommonAllServiceCallback = new TemilCommonAllServiceCallback(context, this);
        this.mTemilCommonAllServiceNotification = new TemilCommonAllServiceNotification(context, this);
        this.mTemilCommonPhoneServiceCallback = new TemilCommonPhoneServiceCallback(context, this);
        this.mTemilConnectivityServiceCallback = new TemilConnectivityServiceCallback(context, this);
        this.mTemilConnectivityServiceNotification = new TemilConnectivityServiceNotification(context, this);
        this.mTemilTelematicsServiceCallback = new TemilTelematicsServiceCallback(context, this);
        this.mTemilTelematicsServiceNotification = new TemilTelematicsServiceNotification(context, this);
        this.mTemilRVDCServiceCallback = new TemilRVDCServiceCallback(context, this);
        this.mTemilRVDCServiceNotification = new TemilRVDCServiceNotification(context, this);
        this.mTemilOTAServiceCallback = new TemilOTASoftwareDownloadServiceCallback(context, this);
        this.mTemilOTAServiceNotification = new TemilOTASoftwareDownloadServiceNotification(context, this);
        loadLanguageSetting();
    }

    private void loadLanguageSetting() {
        Log.d(TAG, "loadLanguageSetting()");
        this.mLanguageSetting.put("zh_CN", 4);
        this.mLanguageSetting.put("en_US", 11);
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void init() {
        Log.i(TAG, "init()");
        IntentFilter filter = new IntentFilter("android.intent.action.LOCALE_CHANGED");
        this.mContext.registerReceiver(this.mReceiver, filter);
        try {
            ServiceNotification serviceNotification = new ServiceNotification();
            boolean ret = IServiceManager.getService().registerForNotifications(ITemil.kInterfaceName, "", serviceNotification);
            if (!ret) {
                Log.e(TAG, "Failed to register service start notification");
            }
        } catch (RemoteException e) {
            Log.e(TAG, "Failed to register service start notification", e);
        }
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void release() {
        Log.i(TAG, "release()");
        stopRetryConnectToProxy();
        unregisterTemilCallback();
        this.mTemilCallback.clearBinder();
        unregisterTemilCommonAllServiceCallback();
        this.mTemilCommonAllServiceCallback.clearBinder();
        this.mTemilCommonAllServiceCallback.clearBinderTemFota();
        this.mTemilCommonAllServiceCallback.clearBinderDiag();
        unregisterTemilCommonAllServiceNotification();
        this.mTemilCommonAllServiceNotification.clearBinder();
        this.mTemilCommonAllServiceNotification.clearBinderTemFota();
        this.mTemilCommonAllServiceNotification.clearBinderDiag();
        unregisterTemilCommonPhoneServiceCallback();
        this.mTemilCommonPhoneServiceCallback.clearBinder();
        unregisterTemilConnectivityServiceCallback();
        this.mTemilConnectivityServiceCallback.clearBinder();
        this.mTemilConnectivityServiceCallback.clearBinderFactoryReset();
        this.mTemilConnectivityServiceCallback.clearBinderNetworkConnection();
        unregisterTemilConnectivityServiceNotification();
        this.mTemilConnectivityServiceNotification.clearBinder();
        this.mTemilConnectivityServiceNotification.clearBinderFactoryReset();
        this.mTemilConnectivityServiceNotification.clearBinderNetworkConnection();
        unregisterTemilTelematicsServiceCallback();
        this.mTemilTelematicsServiceCallback.clearBinder();
        unregisterTemilTelematicsServiceNotification();
        this.mTemilTelematicsServiceNotification.clearBinder();
        unregisterTemilRVDCServiceCallback();
        this.mTemilRVDCServiceCallback.clearBinder();
        unregisterTemilRVDCServiceNotification();
        this.mTemilRVDCServiceNotification.clearBinder();
        unregisterTemilOTAServiceCallback();
        this.mTemilOTAServiceCallback.clearBinder();
        unregisterTemilOTAServiceNotification();
        this.mTemilOTAServiceNotification.clearBinder();
        unregisterXCallServiceCallbackForCallLoopback();
        this.mContext.unregisterReceiver(this.mReceiver);
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void setHelper(LgeCarServiceHelper helper) {
        Log.d(TAG, "Called setHelper");
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getServiceName() {
        return "temil";
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getManagerName() {
        return CarTemilManager.class.getName();
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getServicePermission() {
        return Manifest.permission.CAR_TEMIL;
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void dump(PrintWriter writer) {
        writer.println("*CarTelematicsService*");
    }

    public void registerCarTemilCallback(ICarTemilCallback binder) {
        Log.i(TAG, "registerCarTelematicsCallback() success");
        this.mTemilCallback.addBinder(binder);
    }

    public void unregisterCarTemilCallback(ICarTemilCallback binder) {
        Log.i(TAG, "unregisterCarTemilCallback() success");
        this.mTemilCallback.removeBinder(binder);
    }

    public void registerCarTemilCommonAllServiceCallback(ICarTemilCommonAllServiceCallback binder) {
        Log.i(TAG, "registerCarTemilCommonAllServiceCallback() success");
        this.mTemilCommonAllServiceCallback.addBinder(binder);
    }

    public void unregisterCarTemilCommonAllServiceCallback(ICarTemilCommonAllServiceCallback binder) {
        Log.i(TAG, "unregisterCarTemilCommonAllServiceCallback() success");
        this.mTemilCommonAllServiceCallback.removeBinder(binder);
    }

    public void registerCarTemilCommonAllServiceNotification(ICarTemilCommonAllServiceNotification binder) {
        Log.i(TAG, "registerCarTemilCommonAllServiceNotification() success");
        this.mTemilCommonAllServiceNotification.addBinder(binder);
    }

    public void unregisterCarTemilCommonAllServiceNotification(ICarTemilCommonAllServiceNotification binder) {
        Log.i(TAG, "unregisterCarTemilCommonAllServiceNotification() success");
        this.mTemilCommonAllServiceNotification.removeBinder(binder);
    }

    public void registerCarTemilCommonPhoneServiceCallback(ICarTemilCommonPhoneServiceCallback binder) {
        Log.i(TAG, "registerCarTemilCommonPhoneServiceCallback() success");
        this.mTemilCommonPhoneServiceCallback.addBinder(binder);
    }

    public void unregisterCarTemilCommonPhoneServiceCallback(ICarTemilCommonPhoneServiceCallback binder) {
        Log.i(TAG, "unregisterCarTemilCommonPhoneServiceCallback() success");
        this.mTemilCommonPhoneServiceCallback.removeBinder(binder);
    }

    public void registerCarTemilConnectivityServiceCallback(ICarTemilConnectivityServiceCallback binder) {
        Log.i(TAG, "registerCarTemilConnectivityServiceCallback() success");
        this.mTemilConnectivityServiceCallback.addBinder(binder);
    }

    public void unregisterCarTemilConnectivityServiceCallback(ICarTemilConnectivityServiceCallback binder) {
        Log.i(TAG, "unregisterCarTemilConnectivityServiceCallback() success");
        this.mTemilConnectivityServiceCallback.removeBinder(binder);
    }

    public void registerCarTemilConnectivityServiceNotification(ICarTemilConnectivityServiceNotification binder) {
        Log.i(TAG, "registerCarTemilConnectivityServiceNotification() success");
        this.mTemilConnectivityServiceNotification.addBinder(binder);
    }

    public void unregisterCarTemilConnectivityServiceNotification(ICarTemilConnectivityServiceNotification binder) {
        Log.i(TAG, "unregisterCarTemilConnectivityServiceNotification() success");
        this.mTemilConnectivityServiceNotification.removeBinder(binder);
    }

    public void registerCarTemilTelematicsServiceCallback(ICarTemilTelematicsServiceCallback binder) {
        Log.i(TAG, "registerCarTemilTelematicsServiceCallback() success");
        this.mTemilTelematicsServiceCallback.addBinder(binder);
    }

    public void unregisterCarTemilTelematicsServiceCallback(ICarTemilTelematicsServiceCallback binder) {
        Log.i(TAG, "unregisterCarTemilTelematicsServiceCallback() success");
        this.mTemilTelematicsServiceCallback.removeBinder(binder);
    }

    public void registerCarTemilTelematicsServiceNotification(ICarTemilTelematicsServiceNotification binder) {
        Log.i(TAG, "registerCarTemilTelematicsServiceNotification() success");
        this.mTemilTelematicsServiceNotification.addBinder(binder);
    }

    public void unregisterCarTemilTelematicsServiceNotification(ICarTemilTelematicsServiceNotification binder) {
        Log.i(TAG, "unregisterCarTemilTelematicsServiceNotification() success");
        this.mTemilTelematicsServiceNotification.removeBinder(binder);
    }

    public void registerCarTemilTemFotaCallback(ICarTemilTemFotaCallback binder) {
        Log.i(TAG, "registerCarTemilTemFotaCallback() success");
        this.mTemilCommonAllServiceCallback.addBinderTemFota(binder);
    }

    public void unregisterCarTemilTemFotaCallback(ICarTemilTemFotaCallback binder) {
        Log.i(TAG, "unregisterCarTemilTemFotaCallback() success");
        this.mTemilCommonAllServiceCallback.removeBinderTemFota(binder);
    }

    public void registerCarTemilTemFotaNotification(ICarTemilTemFotaNotification binder) {
        Log.i(TAG, "registerCarTemilTemFotaNotification() success");
        this.mTemilCommonAllServiceNotification.addBinderTemFota(binder);
    }

    public void unregisterCarTemilTemFotaNotification(ICarTemilTemFotaNotification binder) {
        Log.i(TAG, "unregisterCarTemilTemFotaNotification() success");
        this.mTemilCommonAllServiceNotification.removeBinderTemFota(binder);
    }

    public void requestFOTADownloadStatus() {
        if (getTemilService() != null) {
            try {
                Log.i(TAG, "requestFOTADownloadStatus() success");
                mTemil.RequestFOTADownloadStatus();
            } catch (RemoteException e) {
                Log.e(TAG, "requestFOTADownloadStatus() failed", e);
            }
        }
    }

    public void requestFOTAInstallResult() {
        if (getTemilService() != null) {
            try {
                Log.i(TAG, "requestFOTAInstallResult() success");
                mTemil.RequestFOTAInstallResult();
            } catch (RemoteException e) {
                Log.e(TAG, "requestFOTAInstallResult() failed", e);
            }
        }
    }

    public void requestFOTASWInfo() {
        if (getTemilService() != null) {
            try {
                Log.i(TAG, "requestFOTASWInfo() success");
                mTemil.RequestFOTASWInfo();
            } catch (RemoteException e) {
                Log.e(TAG, "requestFOTASWInfo() failed", e);
            }
        }
    }

    public void setRequestFOTAUserConfirmation(CarTemilFOTAUserConfirmation confirm) {
        if (getTemilService() != null) {
            try {
                _FOTAUserConfirmation halconfirm = new _FOTAUserConfirmation();
                halconfirm.confirmStatusDownload = confirm.getConfirmStatusDownload();
                halconfirm.confirmStatusInstall = confirm.getConfirmStatusInstall();
                Log.i(TAG, "setRequestFOTAUserConfirmation() success - confirmStatusDownload : " + halconfirm.confirmStatusDownload + ", confirmStatusInstall : " + halconfirm.confirmStatusInstall);
                mTemil.SetRequestFOTAUserConfirmation(halconfirm);
            } catch (RemoteException e) {
                Log.e(TAG, "setRequestFOTAUserConfirmation() failed", e);
            }
        }
    }

    public void registerCarTemilDiagCallback(ICarTemilDiagCallback binder) {
        Log.i(TAG, "registerCarTemilDiagCallback() success");
        this.mTemilCommonAllServiceCallback.addBinderDiag(binder);
    }

    public void unregisterCarTemilDiagCallback(ICarTemilDiagCallback binder) {
        Log.i(TAG, "unregisterCarTemilDiagCallback() success");
        this.mTemilCommonAllServiceCallback.removeBinderDiag(binder);
    }

    public void registerCarTemilDiagNotification(ICarTemilDiagNotification binder) {
        Log.i(TAG, "registerCarTemilDiagNotification() success");
        this.mTemilCommonAllServiceNotification.addBinderDiag(binder);
    }

    public void unregisterCarTemilDiagNotification(ICarTemilDiagNotification binder) {
        Log.i(TAG, "unregisterCarTemilDiagNotification() success");
        this.mTemilCommonAllServiceNotification.removeBinderDiag(binder);
    }

    public void requestTEM2Identification() {
        if (getTemilService() != null) {
            try {
                Log.i(TAG, "requestTEM2Identification() success");
                mTemil.RequestTEM2Identification();
            } catch (RemoteException e) {
                Log.e(TAG, "requestTEM2Identification() failed", e);
            }
        }
    }

    public void requestVersionInformation() {
        if (getTemilService() != null) {
            try {
                Log.i(TAG, "requestVersionInformation() success");
                mTemil.RequestVersionInformation();
            } catch (RemoteException e) {
                Log.e(TAG, "requestVersionInformation() failed", e);
            }
        }
    }

    public void sendVersionInformation() {
        if (getTemilService() != null) {
            try {
                Log.i(TAG, "sendVersionInformation() success");
                mTemil.SendNotificationVersionInformation();
            } catch (RemoteException e) {
                Log.e(TAG, "sendVersionInformation() failed", e);
            }
        }
    }

    public void setRequestCallHandling(CarTemilCallHandling handling) {
        if (getTemilService() != null) {
            try {
                _CallHandling halhandling = new _CallHandling();
                halhandling.action = handling.getAction();
                halhandling.callId = handling.getCallId();
                Log.i(TAG, "setRequestCallHandling() success - action : " + halhandling.action + " callId : " + halhandling.callId);
                mTemil.SetRequestCallHandling(halhandling);
            } catch (RemoteException e) {
                Log.e(TAG, "setRequestCallHandling() failed", e);
            }
        }
    }

    public void registerCarTemilFactoryResetCallback(ICarTemilFactoryResetCallback binder) {
        Log.i(TAG, "registerCarTemilFactoryResetCallback() success");
        this.mTemilConnectivityServiceCallback.addBinderFactoryReset(binder);
    }

    public void unregisterCarTemilFactoryResetCallback(ICarTemilFactoryResetCallback binder) {
        Log.i(TAG, "unregisterCarTemilFactoryResetCallback() success");
        this.mTemilConnectivityServiceCallback.removeBinderFactoryReset(binder);
    }

    public void registerCarTemilFactoryResetNotification(ICarTemilFactoryResetNotification binder) {
        Log.i(TAG, "registerCarTemilFactoryResetNotification() success");
        this.mTemilConnectivityServiceNotification.addBinderFactoryReset(binder);
    }

    public void unregisterCarTemilFactoryResetNotification(ICarTemilFactoryResetNotification binder) {
        Log.i(TAG, "unregisterCarTemilFactoryResetNotification() success");
        this.mTemilConnectivityServiceNotification.removeBinderFactoryReset(binder);
    }

    public void setRequestFactoryDefaultRestore(CarTemilFactoryReset factory) {
        if (getTemilService() != null) {
            try {
                _FactoryDefaultRestore halfactory = new _FactoryDefaultRestore();
                halfactory.setRestoration = factory.getSetRestoration();
                Log.i(TAG, "setRequestFactoryDefaultRestore() success - setRestoration : " + halfactory.setRestoration);
                mTemil.SetRequestFactoryDefaultRestore(halfactory);
            } catch (RemoteException e) {
                Log.e(TAG, "setRequestFactoryDefaultRestore() failed", e);
            }
        }
    }

    public void registerCarTemilNetworkConnectionCallback(ICarTemilNetworkConnectionCallback binder) {
        Log.i(TAG, "registerCarTemilNetworkConnectionCallback() success");
        this.mTemilConnectivityServiceCallback.addBinderNetworkConnection(binder);
    }

    public void unregisterCarTemilNetworkConnectionCallback(ICarTemilNetworkConnectionCallback binder) {
        Log.i(TAG, "unregisterCarTemilNetworkConnectionCallback() success");
        this.mTemilConnectivityServiceCallback.removeBinderNetworkConnection(binder);
    }

    public void registerCarTemilNetworkConnectionNotification(ICarTemilNetworkConnectionNotification binder) {
        Log.i(TAG, "registerCarTemilFacregisterCarTemilNetworkConnectionNotificationtoryResetNotification() success");
        this.mTemilConnectivityServiceNotification.addBinderNetworkConnection(binder);
    }

    public void unregisterCarTemilNetworkConnectionNotification(ICarTemilNetworkConnectionNotification binder) {
        Log.i(TAG, "unregisterCarTemilNetworkConnectionNotification() success");
        this.mTemilConnectivityServiceNotification.removeBinderNetworkConnection(binder);
    }

    public void requestConnectivityInhibition() {
        if (getTemilService() != null) {
            try {
                Log.i(TAG, "requestConnectivityInhibition() success");
                mTemil.RequestConnectivityInhibition();
            } catch (RemoteException e) {
                Log.e(TAG, "requestConnectivityInhibition() failed", e);
            }
        }
    }

    public void setRequestConnectivityInhibition(CarTemilConnectivityInhibition inhibition) {
        if (getTemilService() != null) {
            try {
                _ConnectivityInhibition halinhibition = new _ConnectivityInhibition();
                halinhibition.connectivityInhibitionResult = inhibition.getInhibition();
                halinhibition.inhibitionDeactivated = false;
                Log.i(TAG, "setRequestConnectivityInhibition() success - ConnectivityInhibition : " + halinhibition.connectivityInhibitionResult);
                mTemil.SetRequestConnectivityInhibition(halinhibition);
            } catch (RemoteException e) {
                Log.e(TAG, "setRequestConnectivityInhibition() failed", e);
            }
        }
    }

    public void requestInternetGateway() {
        if (getTemilService() != null) {
            try {
                Log.i(TAG, "requestInternetGateway() success");
                mTemil.RequestInternetGateway();
            } catch (RemoteException e) {
                Log.e(TAG, "requestInternetGateway() failed", e);
            }
        }
    }

    public void setRequestInternetGateway(CarTemilInternetGateway gateway) {
        if (getTemilService() != null) {
            try {
                _InternetGateway halgateway = new _InternetGateway();
                halgateway.gatewayEcu = gateway.getGatewayEcu();
                Log.i(TAG, "setRequestInternetGateway() success - internetGateway : " + halgateway.gatewayEcu);
                mTemil.SetRequestInternetGateway(halgateway);
            } catch (RemoteException e) {
                Log.e(TAG, "setRequestInternetGateway() failed", e);
            }
        }
    }

    public void requestMQTTConnectionStatus() {
        if (getTemilService() != null) {
            try {
                Log.i(TAG, "requestMQTTConnectionStatus() success");
                mTemil.RequestMQTTConnectionStatus();
            } catch (RemoteException e) {
                Log.e(TAG, "requestMQTTConnectionStatus() failed", e);
            }
        }
    }

    public void requestSIMConnectionStatus() {
        if (getTemilService() != null) {
            try {
                Log.i(TAG, "requestSIMConnectionStatus() success");
                mTemil.RequestSIMConnectionStatus();
            } catch (RemoteException e) {
                Log.e(TAG, "requestSIMConnectionStatus() failed", e);
            }
        }
    }

    public void requestSOSStatus() {
        if (getTemilService() != null) {
            try {
                Log.i(TAG, "requestSOSStatus() success");
                mTemil.RequestSOSStatus();
            } catch (RemoteException e) {
                Log.e(TAG, "requestSOSStatus() failed", e);
            }
        }
    }

    public void requestPositionData() {
        if (getTemilService() != null) {
            try {
                Log.i(TAG, "requestPositionData() success");
                mTemil.RequestPositionData();
            } catch (RemoteException e) {
                Log.e(TAG, "requestPositionData() failed", e);
            }
        }
    }

    public void requestProvisioningStatus() {
        if (getTemilService() != null) {
            try {
                Log.i(TAG, "requestProvisioningStatus() success");
                mTemil.RequestProvisioningStatus();
            } catch (RemoteException e) {
                Log.e(TAG, "requestProvisioningStatus() failed", e);
            }
        }
    }

    public void requestRescueStatus() {
        if (getTemilService() != null) {
            try {
                Log.i(TAG, "requestRescueStatus() success");
                mTemil.RequestRescueStatus();
            } catch (RemoteException e) {
                Log.e(TAG, "requestRescueStatus() failed", e);
            }
        }
    }

    public void requestRescueStatusSubInfo() {
        if (getTemilService() != null) {
            try {
                Log.i(TAG, "requestRescueStatusSubInfo() success");
                mTemil.RequestRescueStatusSubInfo();
            } catch (RemoteException e) {
                Log.e(TAG, "requestRescueStatusSubInfo() failed", e);
            }
        }
    }

    public void setRequestServiceActivation(CarTemilServiceActivation activation) {
        if (getTemilService() != null) {
            try {
                _ServiceActivation halactivation = new _ServiceActivation();
                halactivation.service = activation.getService();
                halactivation.action = activation.getAction();
                Log.i(TAG, "SetRequestServiceActivation() success - service : " + halactivation.service + " action : " + halactivation.action);
                mTemil.SetRequestServiceActivation(halactivation);
            } catch (RemoteException e) {
                Log.e(TAG, "SetRequestServiceActivation() failed", e);
            }
        }
    }

    public void requestSubscriptionActivation() {
        if (getTemilService() != null) {
            try {
                Log.i(TAG, "requestSubscriptionActivation() success");
                mTemil.RequestSubscriptionActivation();
            } catch (RemoteException e) {
                Log.e(TAG, "requestSubscriptionActivation() failed", e);
            }
        }
    }

    public void requestTelematicSettings() {
        if (getTemilService() != null) {
            try {
                Log.i(TAG, "requestTelematicSettings() success");
                mTemil.RequestTelematicSettings();
            } catch (RemoteException e) {
                Log.e(TAG, "requestTelematicSettings() failed", e);
            }
        }
    }

    public void setRequestTelematicSettings(CarTemilTelemSetting carTemilTelemSetting) {
        if (getTemilService() != null) {
            try {
                Log.i(TAG, "setRequestTelematicSettings() success");
                _telemSetting telemSetting = new _telemSetting();
                telemSetting.keylockEnabled = carTemilTelemSetting.getKeylockEnabled();
                mTemil.SetRequestTelematicSettings(telemSetting);
            } catch (RemoteException e) {
                Log.e(TAG, "setRequestTelematicSettings() failed", e);
            }
        }
    }

    public void requestUserPrivacySettings() {
        if (getTemilService() != null) {
            try {
                Log.i(TAG, "requestUserPrivacySettings() success");
                _UserPrivacySettings userPrivacySettings = new _UserPrivacySettings();
                userPrivacySettings.settingIndex = 8;
                userPrivacySettings.carStatUploadEn = false;
                userPrivacySettings.locationServicesEn = false;
                userPrivacySettings.carLocatorStatUploadEn = false;
                userPrivacySettings.journalLogUploadEn = false;
                userPrivacySettings.simConnectEn = false;
                userPrivacySettings.remoteStatusUploadEn = false;
                mTemil.RequestUserPrivacySettings(userPrivacySettings);
            } catch (RemoteException e) {
                Log.e(TAG, "requestUserPrivacySettings() failed", e);
            }
        }
    }

    public void setRequestUserPrivacySettings(CarTemilUserPrivacySettings carTemilUserPrivacySettings) {
        if (getTemilService() != null) {
            try {
                Log.i(TAG, "setRequestUserPrivacySettings() success");
                _UserPrivacySettings userPrivacySettings = new _UserPrivacySettings();
                userPrivacySettings.settingIndex = 8;
                userPrivacySettings.carStatUploadEn = carTemilUserPrivacySettings.getCarStatUploadEn();
                userPrivacySettings.locationServicesEn = carTemilUserPrivacySettings.getLocationServicesEn();
                userPrivacySettings.carLocatorStatUploadEn = carTemilUserPrivacySettings.getCarLocatorStatUploadEn();
                userPrivacySettings.journalLogUploadEn = carTemilUserPrivacySettings.getJournalLogUploadEn();
                userPrivacySettings.simConnectEn = carTemilUserPrivacySettings.getSimConnectEn();
                userPrivacySettings.remoteStatusUploadEn = carTemilUserPrivacySettings.getRemoteStatusUploadEn();
                mTemil.SetRequestUserPrivacySettings(userPrivacySettings);
            } catch (RemoteException e) {
                Log.e(TAG, "setRequestUserPrivacySettings() failed", e);
            }
        }
    }

    public void registerCarTemilRVDCServiceCallback(ICarTemilRVDCServiceCallback binder) {
        Log.i(TAG, "registerCarTemilRVDCServiceCallback() success");
        this.mTemilRVDCServiceCallback.addBinder(binder);
    }

    public void unregisterCarTemilRVDCServiceCallback(ICarTemilRVDCServiceCallback binder) {
        Log.i(TAG, "unregisterCarTemilRVDCServiceCallback() success");
        this.mTemilRVDCServiceCallback.removeBinder(binder);
    }

    public void registerCarTemilRVDCServiceNotification(ICarTemilRVDCServiceNotification binder) {
        Log.i(TAG, "registerCarTemilRVDCServiceNotification() success");
        this.mTemilRVDCServiceNotification.addBinder(binder);
    }

    public void unregisterCarTemilRVDCServiceNotification(ICarTemilRVDCServiceNotification binder) {
        Log.i(TAG, "unregisterCarTemilRVDCServiceNotification() success");
        this.mTemilRVDCServiceNotification.removeBinder(binder);
    }

    public void requestRVDCAuthStatus() {
        if (getTemilService() != null) {
            try {
                Log.i(TAG, "requestRVDCAuthStatus() success");
                mTemil.RequestRVDCAuthStatus();
            } catch (RemoteException e) {
                Log.e(TAG, "requestRVDCAuthStatus() failed", e);
            }
        }
    }

    public void requestRVDCAuthStatusUserUpdate() {
        if (getTemilService() != null) {
            try {
                Log.i(TAG, "requestRVDCAuthStatusUserUpdate() success");
                mTemil.RequestRVDCAuthStatusUserUpdate();
            } catch (RemoteException e) {
                Log.e(TAG, "requestRVDCAuthStatusUserUpdate() failed", e);
            }
        }
    }

    public void setRequestRVDCAuthStatusUserUpdate(CarTemilRVDCAuthStatus carTemilRvdcAuthStatus) {
        if (getTemilService() != null) {
            try {
                Log.i(TAG, "setRequestRVDCAuthStatusUserUpdate() success");
                _RVDCAuthorizationStatus rvdcAuthStatus = new _RVDCAuthorizationStatus();
                rvdcAuthStatus.collectFunction = carTemilRvdcAuthStatus.getCollectFunctionEnabled();
                rvdcAuthStatus.dataCollection = carTemilRvdcAuthStatus.getDataCollection();
                rvdcAuthStatus.remoteDiagnostics = carTemilRvdcAuthStatus.getRemoteDiagnostics();
                mTemil.SetRequestRVDCAuthStatusUserUpdate(rvdcAuthStatus);
            } catch (RemoteException e) {
                Log.e(TAG, "setRequestRVDCAuthStatusUserUpdate() failed", e);
            }
        }
    }

    public void registerCarTemilOTAServiceCallback(ICarTemilOTASoftwareDownloadServiceCallback binder) {
        Log.i(TAG, "registerCarTemilOTAServiceCallback() success");
        this.mTemilOTAServiceCallback.addBinder(binder);
    }

    public void unregisterCarTemilOTAServiceCallback(ICarTemilOTASoftwareDownloadServiceCallback binder) {
        Log.i(TAG, "unregisterCarTemilOTAServiceCallback() success");
        this.mTemilOTAServiceCallback.removeBinder(binder);
    }

    public void registerCarTemilOTAServiceNotification(ICarTemilOTASoftwareDownloadServiceNotification binder) {
        Log.i(TAG, "registerCarTemilOTAServiceNotification() success");
        this.mTemilOTAServiceNotification.addBinder(binder);
    }

    public void unregisterCarTemilOTAServiceNotification(ICarTemilOTASoftwareDownloadServiceNotification binder) {
        Log.i(TAG, "unregisterCarTemilOTAServiceNotification() success");
        this.mTemilOTAServiceNotification.removeBinder(binder);
    }

    public void sendUserOTASetting(CarTemilUserOTASettings otaSettings) {
        if (getTemilService() != null) {
            try {
                Log.i(TAG, "sendUserOTASetting() success");
                _UserOTASettings UserOTASettings = new _UserOTASettings();
                UserOTASettings.otaSetting = otaSettings.getOTASetting();
                UserOTASettings.autoSync = otaSettings.getAutoSync();
                UserOTASettings.autoDownload = otaSettings.getAutoDownload();
                UserOTASettings.autoInstallation = otaSettings.getAutoInstallation();
                mTemil.SendNotificationUserOTASettings(UserOTASettings);
            } catch (RemoteException e) {
                Log.e(TAG, "sendUserOTASetting() failed", e);
            }
        }
    }

    public void setEnabledLoopbackMode(boolean enabled) {
        if (getTemilService() != null) {
            try {
                Log.i(TAG, "setEnabledLoopbackMode() success");
                mTemil.setEnabledLoopbackMode(enabled);
            } catch (RemoteException e) {
                Log.e(TAG, "setEnabledLoopbackMode() failed", e);
            }
        }
    }

    public boolean enabledLoopbackMode() {
        if (getTemilService() == null) {
            return false;
        }
        try {
            Log.i(TAG, "enabledLoopbackMode() success");
            return mTemil.enabledLoopbackMode();
        } catch (RemoteException e) {
            Log.e(TAG, "setEnabledLoopbackMode() failed", e);
            return false;
        }
    }

    public void setEnabledCallLoopbackMode(boolean enabled) {
        if (getTemilService() != null) {
            try {
                Log.i(TAG, "setEnabledCallLoopbackMode() success");
                mTemil.setEnabledCallLoopbackMode(enabled);
            } catch (RemoteException e) {
                Log.e(TAG, "setEnabledCallLoopbackMode() failed", e);
            }
        }
    }

    public boolean enabledCallLoopbackMode() {
        if (getTemilService() == null) {
            return false;
        }
        try {
            Log.i(TAG, "enabledCallLoopbackMode() success");
            return mTemil.enabledCallLoopbackMode();
        } catch (RemoteException e) {
            Log.e(TAG, "enabledCallLoopbackMode() failed", e);
            return false;
        }
    }

    public void setXCallStatusForCallLoopbackMode(CarTemilCallStatus eCallStatus, CarTemilCallStatus bCallStatus, CarTemilCallStatus iCallStatus, CarTemilCallStatus sdnCallStatus) {
        if (getTemilService() != null) {
            try {
                _CallStatus eCall = new _CallStatus();
                eCall.status = eCallStatus.getStatus();
                eCall.callType = eCallStatus.getCallType();
                eCall.callId = eCallStatus.getCallId();
                eCall.voiceStatus = eCallStatus.getVoiceStatus();
                eCall.voiceSource = eCallStatus.getVoiceSource();
                eCall.messageStatus = eCallStatus.getMessageStatus();
                eCall.buttonStatus = eCallStatus.getButtonStatus();
                eCall.psapConfirmStatus = eCallStatus.getPsapConfirmStatus();
                eCall.sbStatus = eCallStatus.getSbStatus();
                _CallStatus bCall = new _CallStatus();
                bCall.status = bCallStatus.getStatus();
                bCall.callType = bCallStatus.getCallType();
                bCall.callId = bCallStatus.getCallId();
                bCall.voiceStatus = bCallStatus.getVoiceStatus();
                bCall.voiceSource = bCallStatus.getVoiceSource();
                bCall.messageStatus = bCallStatus.getMessageStatus();
                bCall.buttonStatus = bCallStatus.getButtonStatus();
                bCall.psapConfirmStatus = bCallStatus.getPsapConfirmStatus();
                bCall.sbStatus = bCallStatus.getSbStatus();
                _CallStatus iCall = new _CallStatus();
                iCall.status = iCallStatus.getStatus();
                iCall.callType = iCallStatus.getCallType();
                iCall.callId = iCallStatus.getCallId();
                iCall.voiceStatus = iCallStatus.getVoiceStatus();
                iCall.voiceSource = iCallStatus.getVoiceSource();
                iCall.messageStatus = iCallStatus.getMessageStatus();
                iCall.buttonStatus = iCallStatus.getButtonStatus();
                iCall.psapConfirmStatus = iCallStatus.getPsapConfirmStatus();
                iCall.sbStatus = iCallStatus.getSbStatus();
                _CallStatus sdnCall = new _CallStatus();
                sdnCall.status = sdnCallStatus.getStatus();
                sdnCall.callType = sdnCallStatus.getCallType();
                sdnCall.callId = sdnCallStatus.getCallId();
                sdnCall.voiceStatus = sdnCallStatus.getVoiceStatus();
                sdnCall.voiceSource = sdnCallStatus.getVoiceSource();
                sdnCall.messageStatus = sdnCallStatus.getMessageStatus();
                sdnCall.buttonStatus = sdnCallStatus.getButtonStatus();
                sdnCall.psapConfirmStatus = sdnCallStatus.getPsapConfirmStatus();
                sdnCall.sbStatus = sdnCallStatus.getSbStatus();
                Log.i(TAG, "setXCallStatusForCallLoopbackMode() success");
                mTemil.setXCallStatusForCallLoopbackMode(eCall, bCall, iCall, sdnCall);
            } catch (RemoteException e) {
                Log.e(TAG, "setXCallStatusForCallLoopbackMode() failed", e);
            }
        }
    }

    private void unregisterXCallServiceCallbackForCallLoopback() {
        if (!this.mIsRegistedLoopbackXCallSvcCallback) {
            Log.e(TAG, "Not regist loopback xcall svc callback");
            return;
        }
        this.mIsRegistedLoopbackXCallSvcCallback = false;
        if (getTemilService() != null) {
            try {
                Log.i(TAG, "unregisterXCallServiceCallbackForCallLoopback() success");
                mTemil.unregisterXCallServiceCallbackForCallLoopback();
            } catch (RemoteException e) {
                Log.e(TAG, "unregisterXCallServiceCallbackForCallLoopback() failed", e);
            }
        }
    }

    private void unregisterTemilCallback() {
        if (!this.mIsRegistedTemilCallback) {
            Log.e(TAG, "Not Regist TemilCallback");
            return;
        }
        this.mIsRegistedTemilCallback = false;
        if (getTemilService() != null) {
            try {
                Log.i(TAG, "unregisterTemilCallback() success");
                mTemil.unregisterTemilCallback(this.mTemilCallback);
            } catch (RemoteException e) {
                Log.e(TAG, "unregisterTemilCallback() failed", e);
            }
        }
    }

    private void unregisterTemilCommonAllServiceCallback() {
        if (!this.mIsRegistedTemilCommonAllServiceCallback) {
            Log.e(TAG, "Not Regist TemilCommonAllServiceCallback");
            return;
        }
        this.mIsRegistedTemilCommonAllServiceCallback = false;
        if (getTemilService() != null) {
            try {
                Log.i(TAG, "unregisterTemilCommonAllServiceCallback() success");
                mTemil.unregisterTemilCommonAllServiceCallback(this.mTemilCommonAllServiceCallback);
            } catch (RemoteException e) {
                Log.e(TAG, "unregisterTemilCommonAllServiceCallback() failed", e);
            }
        }
    }

    private void unregisterTemilCommonAllServiceNotification() {
        if (!this.mIsRegistedTemilCommonAllServiceNotification) {
            Log.e(TAG, "Not Regist TemilCommonAllServiceNotification");
            return;
        }
        this.mIsRegistedTemilCommonAllServiceNotification = false;
        if (getTemilService() != null) {
            try {
                Log.i(TAG, "unregisterTemilCommonAllServiceNotification() success");
                mTemil.unregisterTemilCommonAllServiceNotification(this.mTemilCommonAllServiceNotification);
            } catch (RemoteException e) {
                Log.e(TAG, "unregisterTemilCommonAllServiceNotification() failed", e);
            }
        }
    }

    private void unregisterTemilCommonPhoneServiceCallback() {
        if (!this.mIsRegistedTemilCommonPhoneServiceCallback) {
            Log.e(TAG, "Not Regist TemilCommonPhoneServiceCallback");
            return;
        }
        this.mIsRegistedTemilCommonPhoneServiceCallback = false;
        if (getTemilService() != null) {
            try {
                Log.i(TAG, "unregisterTemilCommonPhoneServiceCallback() success");
                mTemil.unregisterTemilCommonPhoneServiceCallback(this.mTemilCommonPhoneServiceCallback);
            } catch (RemoteException e) {
                Log.e(TAG, "unregisterTemilCommonPhoneServiceCallback() failed", e);
            }
        }
    }

    private void unregisterTemilConnectivityServiceCallback() {
        if (!this.mIsRegistedTemilConnectivityServiceCallback) {
            Log.e(TAG, "Not Regist TemilConnectivityServiceCallback");
            return;
        }
        this.mIsRegistedTemilConnectivityServiceCallback = false;
        if (getTemilService() != null) {
            try {
                Log.i(TAG, "unregisterTemilConnectivityServiceCallback() success");
                mTemil.unregisterTemilConnectivityServiceCallback(this.mTemilConnectivityServiceCallback);
            } catch (RemoteException e) {
                Log.e(TAG, "unregisterTemilConnectivityServiceCallback() failed", e);
            }
        }
    }

    private void unregisterTemilConnectivityServiceNotification() {
        if (!this.mIsRegistedTemilConnectivityServiceNotification) {
            Log.e(TAG, "Not Regist TemilConnectivityServiceNotification");
            return;
        }
        this.mIsRegistedTemilConnectivityServiceNotification = false;
        if (getTemilService() != null) {
            try {
                Log.i(TAG, "unregisterTemilConnectivityServiceNotification() success");
                mTemil.unregisterTemilConnectivityServiceNotification(this.mTemilConnectivityServiceNotification);
            } catch (RemoteException e) {
                Log.e(TAG, "unregisterTemilConnectivityServiceNotification() failed", e);
            }
        }
    }

    private void unregisterTemilTelematicsServiceCallback() {
        if (!this.mIsRegistedTemilTelematicsServiceCallback) {
            Log.e(TAG, "Not Regist TemilTelematicsServiceCallback");
            return;
        }
        this.mIsRegistedTemilTelematicsServiceCallback = false;
        if (getTemilService() != null) {
            try {
                Log.i(TAG, "unregisterTemilTelematicsServiceCallback() success");
                mTemil.unregisterTemilTelematicsServiceCallback(this.mTemilTelematicsServiceCallback);
            } catch (RemoteException e) {
                Log.e(TAG, "unregisterTemilTelematicsServiceCallback() failed", e);
            }
        }
    }

    private void unregisterTemilTelematicsServiceNotification() {
        if (!this.mIsRegistedTemilTelematicsServiceNotification) {
            Log.e(TAG, "Not Regist TemilTelematicsServiceNotification");
            return;
        }
        this.mIsRegistedTemilTelematicsServiceNotification = false;
        if (getTemilService() != null) {
            try {
                Log.i(TAG, "unregisterTemilTelematicsServiceNotification() success");
                mTemil.unregisterTemilTelematicsServiceNotification(this.mTemilTelematicsServiceNotification);
            } catch (RemoteException e) {
                Log.e(TAG, "unregisterTemilTelematicsServiceNotification() failed", e);
            }
        }
    }

    private void unregisterTemilRVDCServiceCallback() {
        if (!this.mIsRegistedTemilRVDCServiceCallback) {
            Log.e(TAG, "Not Regist TemilRVDCServiceCallback");
            return;
        }
        this.mIsRegistedTemilRVDCServiceCallback = false;
        if (getTemilService() != null) {
            try {
                Log.i(TAG, "unregisterTemilRVDCServiceCallback() success");
                mTemil.unregisterTemilRVDCServiceCallback(this.mTemilRVDCServiceCallback);
            } catch (RemoteException e) {
                Log.e(TAG, "unregisterTemilRVDCServiceCallback() failed", e);
            }
        }
    }

    private void unregisterTemilRVDCServiceNotification() {
        if (!this.mIsRegistedTemilRVDCServiceNotification) {
            Log.e(TAG, "Not Regist TemilRVDCServiceNotification");
            return;
        }
        this.mIsRegistedTemilRVDCServiceNotification = false;
        if (getTemilService() != null) {
            try {
                Log.i(TAG, "unregisterTemilRVDCServiceNotification() success");
                mTemil.unregisterTemilRVDCServiceNotification(this.mTemilRVDCServiceNotification);
            } catch (RemoteException e) {
                Log.e(TAG, "unregisterTemilRVDCServiceNotification() failed", e);
            }
        }
    }

    private void unregisterTemilOTAServiceCallback() {
        if (!this.mIsRegistedTemilOTAServiceCallback) {
            Log.e(TAG, "Not Regist TemilOTAServiceCallback");
            return;
        }
        this.mIsRegistedTemilOTAServiceCallback = false;
        if (getTemilService() != null) {
            try {
                Log.i(TAG, "unregisterTemilOTAServiceCallback() success");
                mTemil.unregisterTemilOTASoftwareDownloadServiceCallback(this.mTemilOTAServiceCallback);
            } catch (RemoteException e) {
                Log.e(TAG, "unregisterTemilOTAServiceCallback() failed", e);
            }
        }
    }

    private void unregisterTemilOTAServiceNotification() {
        if (!this.mIsRegistedTemilOTAServiceNotification) {
            Log.e(TAG, "Not Regist TemilOTAServiceNotification");
            return;
        }
        this.mIsRegistedTemilOTAServiceNotification = false;
        if (getTemilService() != null) {
            try {
                Log.i(TAG, "unregisterTemilOTAServiceNotification() success");
                mTemil.unregisterTemilOTASoftwareDownloadServiceNotification(this.mTemilOTAServiceNotification);
            } catch (RemoteException e) {
                Log.e(TAG, "unregisterTemilOTAServiceNotification() failed", e);
            }
        }
    }

    final class TemilDeathRecipient implements IHwBinder.DeathRecipient {
        public IndentingPrintWriter pw;

        TemilDeathRecipient(IndentingPrintWriter pw) {
            this.pw = pw;
        }

        @Override // android.os.IHwBinder.DeathRecipient
        public void serviceDied(long cookie) {
            if (cookie == 7777) {
                Log.e(CarTemilService.TAG, "serviceDied() Temil hal service died cookie: " + cookie);
                synchronized (CarTemilService.this.mLock) {
                    CarTemilService.this.stopRetryConnectToProxy();
                    int unused = CarTemilService.mServiceStatus = 4;
                    ITemil unused2 = CarTemilService.mTemil = null;
                    CarTemilService.this.mIsRegistedTemilCallback = false;
                    CarTemilService.this.mIsRegistedTemilCommonAllServiceCallback = false;
                    CarTemilService.this.mIsRegistedTemilCommonAllServiceNotification = false;
                    CarTemilService.this.mIsRegistedTemilCommonPhoneServiceCallback = false;
                    CarTemilService.this.mIsRegistedTemilConnectivityServiceCallback = false;
                    CarTemilService.this.mIsRegistedTemilConnectivityServiceNotification = false;
                    CarTemilService.this.mIsRegistedTemilTelematicsServiceCallback = false;
                    CarTemilService.this.mIsRegistedTemilTelematicsServiceNotification = false;
                    CarTemilService.this.mIsRegistedTemilRVDCServiceCallback = false;
                    CarTemilService.this.mIsRegistedTemilRVDCServiceNotification = false;
                    CarTemilService.this.mIsRegistedTemilOTAServiceCallback = false;
                    CarTemilService.this.mIsRegistedTemilOTAServiceNotification = false;
                    CarTemilService.this.mIsRegistedLoopbackXCallSvcCallback = false;
                }
            }
        }
    }

    final class ServiceNotification extends IServiceNotification.Stub {
        ServiceNotification() {
        }

        @Override // android.hidl.manager.V1_0.IServiceNotification
        public void onRegistration(String fqName, String name, boolean pre_existing) {
            Log.i(CarTemilService.TAG, "onRegistration() - Temil HAL Service started " + fqName + " " + name + " " + pre_existing);
            if (pre_existing) {
                CarTemilService.this.connectToProxy(null);
                if (CarTemilService.mServiceStatus == 3) {
                    CarTemilService.this.startRetryConnectToProxy();
                    return;
                } else {
                    CarTemilService.this.stopRetryConnectToProxy();
                    return;
                }
            }
            CarTemilService.this.startRetryConnectToProxy();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startRetryConnectToProxy() {
        if (mRetryCount == 0) {
            Log.e(TAG, "startRetryConnectToProxy() after 1 sec");
            this.mRetryHandler.postDelayed(this.mRetryRunnable, TEMIL_SERVICE_RETRY_TIMER_FIRST_DELAY_MS);
            mRetryCount++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void repeatRetryConnectToProxy() {
        Log.e(TAG, "repeatRetryConnectToProxy() after 5 sec");
        this.mRetryHandler.postDelayed(this.mRetryRunnable, TEMIL_SERVICE_RETRY_TIMER_RETRY_MS);
        mRetryCount++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopRetryConnectToProxy() {
        if (mRetryCount > 0) {
            Log.e(TAG, "stopRetryConnectToProxy() mTemil = " + mTemil + ", mRetryCount = " + mRetryCount);
            this.mRetryHandler.removeCallbacks(this.mRetryRunnable);
            mRetryCount = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void connectToProxy(IndentingPrintWriter pw) {
        synchronized (this.mLock) {
            if (mTemil != null) {
                Log.e(TAG, "connectToProxy() - Existed Temil HAL service : status = " + mServiceStatus);
                return;
            }
            try {
                try {
                    Log.i(TAG, "connectToProxy()");
                    mServiceStatus = 1;
                    mTemil = getTemilService();
                } catch (NoSuchElementException e) {
                    Log.e(TAG, "connectToProxy() - ITemil service not registered yet", e);
                    mServiceStatus = 3;
                }
            } catch (RemoteException e2) {
                Log.e(TAG, "connectToProxy() - Failed to get ITemil service", e2);
                mServiceStatus = 3;
            }
            if (mTemil == null) {
                Log.e(TAG, "connectToProxy() - ITemil is null. Retry...");
                mServiceStatus = 3;
                return;
            }
            if (!mTemil.linkToDeath(new TemilDeathRecipient(pw), 7777L)) {
                Log.e(TAG, "connectToProxy() - error on linkToDeath on ITemil");
                mTemil = null;
                mServiceStatus = 3;
                return;
            }
            this.mIsRegistedTemilCallback = true;
            mTemil.registerTemilCallback(this.mTemilCallback);
            this.mIsRegistedTemilCommonAllServiceCallback = true;
            mTemil.registerTemilCommonAllServiceCallback(this.mTemilCommonAllServiceCallback);
            this.mIsRegistedTemilCommonAllServiceNotification = true;
            mTemil.registerTemilCommonAllServiceNotification(this.mTemilCommonAllServiceNotification);
            this.mIsRegistedTemilCommonPhoneServiceCallback = true;
            mTemil.registerTemilCommonPhoneServiceCallback(this.mTemilCommonPhoneServiceCallback);
            this.mIsRegistedTemilConnectivityServiceCallback = true;
            mTemil.registerTemilConnectivityServiceCallback(this.mTemilConnectivityServiceCallback);
            this.mIsRegistedTemilConnectivityServiceNotification = true;
            mTemil.registerTemilConnectivityServiceNotification(this.mTemilConnectivityServiceNotification);
            this.mIsRegistedTemilTelematicsServiceCallback = true;
            mTemil.registerTemilTelematicsServiceCallback(this.mTemilTelematicsServiceCallback);
            this.mIsRegistedTemilTelematicsServiceNotification = true;
            mTemil.registerTemilTelematicsServiceNotification(this.mTemilTelematicsServiceNotification);
            this.mIsRegistedTemilRVDCServiceCallback = true;
            mTemil.registerTemilRVDCServiceCallback(this.mTemilRVDCServiceCallback);
            this.mIsRegistedTemilRVDCServiceNotification = true;
            mTemil.registerTemilRVDCServiceNotification(this.mTemilRVDCServiceNotification);
            this.mIsRegistedTemilOTAServiceCallback = true;
            mTemil.registerTemilOTASoftwareDownloadServiceCallback(this.mTemilOTAServiceCallback);
            this.mIsRegistedTemilOTAServiceNotification = true;
            mTemil.registerTemilOTASoftwareDownloadServiceNotification(this.mTemilOTAServiceNotification);
            this.mIsRegistedLoopbackXCallSvcCallback = true;
            mTemil.registerXCallServiceCallbackForCallLoopback();
            mServiceStatus = 2;
            Log.i(TAG, "connectToProxy() completed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ITemil getTemilService() {
        if (mTemil != null) {
            return mTemil;
        }
        if (mServiceStatus == 0 || mServiceStatus == 4 || mServiceStatus == 3) {
            Log.e(TAG, "getTemilService() : ITemil service is not ready, return null : status = " + mServiceStatus);
            return null;
        }
        try {
            mTemil = ITemil.getService();
            Log.e(TAG, "getTemilService() : status = " + mServiceStatus);
        } catch (RemoteException e) {
            Log.e(TAG, "getTemilService() : Exception getting ITemil service: ", e);
        } catch (NoSuchElementException e2) {
            Log.e(TAG, "getTemilService() : ITemil service not registered yet", e2);
        }
        return mTemil;
    }
}
