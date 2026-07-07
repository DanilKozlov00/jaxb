package com.geely.car.telematics.temmanager;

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
import geely.car.telematics.temmanager.CarTemmanager;
import geely.car.telematics.temmanager.ICarTemmanager;
import geely.car.telematics.temmanager.ICarTemmanagerCallback;
import geely.car.telematics.temmanager.ICarTemmanagerNotification;
import java.io.PrintWriter;
import java.util.NoSuchElementException;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemil;

/* JADX INFO: loaded from: classes.dex */
public class CarTemmanagerService extends ICarTemmanager.Stub implements LgeCarServiceBase {
    private static final String TAG = "[TEMsvc]CarTemmanagerService";
    private static final int TEMMANAGER_HAL_DEATH_COOKIE = 8888;
    private static final int TEMMGR_SERVICE_COMPLETED = 2;
    private static final int TEMMGR_SERVICE_DIED = 4;
    private static final int TEMMGR_SERVICE_FAILED = 3;
    private static final int TEMMGR_SERVICE_NONE = 0;
    private static final long TEMMGR_SERVICE_RETRY_COUNT = 10;
    private static final String TEMMGR_SERVICE_RETRY_TIMER = "temmgr_hal_retry_timer";
    private static final long TEMMGR_SERVICE_RETRY_TIMER_FIRST_DELAY_MS = 1000;
    private static final long TEMMGR_SERVICE_RETRY_TIMER_RETRY_MS = 5000;
    private static final int TEMMGR_SERVICE_STARTED = 1;
    private final Context mContext;
    private boolean mIsRegistedTemmanagerCallback;
    private boolean mIsRegistedTemmanagerNotification;
    private final Object mLock = new Object();
    private Handler mRetryHandler = new Handler();
    private Runnable mRetryRunnable = new Runnable() { // from class: com.geely.car.telematics.temmanager.CarTemmanagerService.1
        @Override // java.lang.Runnable
        public void run() {
            Log.e(CarTemmanagerService.TAG, "retry to ConnectToProxy() mTemmanager = " + CarTemmanagerService.mTemmanager + ", mRetryCount = " + CarTemmanagerService.mRetryCount);
            CarTemmanagerService.this.connectToProxy(null);
            if (CarTemmanagerService.mServiceStatus != 3 || CarTemmanagerService.mRetryCount >= CarTemmanagerService.TEMMGR_SERVICE_RETRY_COUNT) {
                CarTemmanagerService.this.stopRetryConnectToProxy();
            } else {
                CarTemmanagerService.this.repeatRetryConnectToProxy();
            }
        }
    };
    private TemmanagerCallback mTemmanagerCallback;
    private TemmanagerNotification mTemmanagerNotification;
    private static ITemil mTemmanager = null;
    private static int mRetryCount = 0;
    private static int mServiceStatus = 0;

    public CarTemmanagerService(Context context) {
        this.mContext = context;
        this.mTemmanagerCallback = new TemmanagerCallback(context, this);
        this.mTemmanagerNotification = new TemmanagerNotification(context, this);
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void init() {
        Log.i(TAG, "init()");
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
        unregisterTemmanagerCallback();
        this.mTemmanagerCallback.clearBinder();
        unregisterTemmanagerNotification();
        this.mTemmanagerNotification.clearBinder();
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void setHelper(LgeCarServiceHelper helper) {
        Log.d(TAG, "Called setHelper");
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getServiceName() {
        return "temmanager";
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getManagerName() {
        return CarTemmanager.class.getName();
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getServicePermission() {
        return Manifest.permission.CAR_TEMMANAGER;
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void dump(PrintWriter writer) {
        writer.println("*CarTemmanagerService*");
    }

    public void registerCarTemmanagerCallback(ICarTemmanagerCallback binder) {
        Log.i(TAG, "registerTemmanagerCallback() success");
        this.mTemmanagerCallback.addBinder(binder);
    }

    public void unregisterCarTemmanagerCallback(ICarTemmanagerCallback binder) {
        Log.i(TAG, "unregisterTemmanagerCallback() success");
        this.mTemmanagerCallback.removeBinder(binder);
    }

    public void registerCarTemmanagerNotification(ICarTemmanagerNotification binder) {
        Log.i(TAG, "registerCarTemmanagerNotification() success");
        this.mTemmanagerNotification.addBinder(binder);
    }

    public void unregisterCarTemmanagerNotification(ICarTemmanagerNotification binder) {
        Log.i(TAG, "unregisterCarTemmanagerNotification() success");
        this.mTemmanagerNotification.removeBinder(binder);
    }

    public void setCarLocatorValue(int arg_CarLocatorStatUploadEn) {
        if (getTemmanagerService() != null) {
            try {
                Log.i(TAG, "setCarLocatorValue() success");
                mTemmanager.setCarLocatorValue(arg_CarLocatorStatUploadEn);
            } catch (RemoteException e) {
                Log.e(TAG, "setCarLocatorValue() failed", e);
            }
        }
    }

    public void getCarLocatorValue() {
        if (getTemmanagerService() != null) {
            try {
                Log.i(TAG, "getCarLocatorValue() success");
                mTemmanager.getCarLocatorValue();
            } catch (RemoteException e) {
                Log.e(TAG, "getCarLocatorValue() failed", e);
            }
        }
    }

    public void setKeylockValue(int arg_KeylockEn) {
        if (getTemmanagerService() != null) {
            try {
                Log.i(TAG, "setKeylockValue() success");
                mTemmanager.setKeylockValue(arg_KeylockEn);
            } catch (RemoteException e) {
                Log.e(TAG, "setKeylockValue() failed", e);
            }
        }
    }

    public void getKeylockValue() {
        if (getTemmanagerService() != null) {
            try {
                Log.i(TAG, "getKeylockValue() success");
                mTemmanager.getKeylockValue();
            } catch (RemoteException e) {
                Log.e(TAG, "getKeylockValue() failed", e);
            }
        }
    }

    public void setJournalLogValue(int arg_JournalLogUploadEn) {
        if (getTemmanagerService() != null) {
            try {
                Log.i(TAG, "setJournalLogValue() success");
                mTemmanager.setJournalLogValue(arg_JournalLogUploadEn);
            } catch (RemoteException e) {
                Log.e(TAG, "setJournalLogValue() failed", e);
            }
        }
    }

    public void getJournalLogValue() {
        if (getTemmanagerService() != null) {
            try {
                Log.i(TAG, "getJournalLogValue() success");
                mTemmanager.getJournalLogValue();
            } catch (RemoteException e) {
                Log.e(TAG, "getJournalLogValue() failed", e);
            }
        }
    }

    public void setIsShowLynkAndCoServiceMenu(boolean MenuEn) {
        if (getTemmanagerService() != null) {
            try {
                Log.i(TAG, "setIsShowLynkAndCoServiceMenu() success");
                mTemmanager.setIsShowLynkAndCoServiceMenu(MenuEn);
            } catch (RemoteException e) {
                Log.e(TAG, "setIsShowLynkAndCoServiceMenu() failed", e);
            }
        }
    }

    public void getSettingValues() {
        if (getTemmanagerService() != null) {
            try {
                Log.i(TAG, "getSettingValues() success");
                mTemmanager.getSettingValues();
            } catch (RemoteException e) {
                Log.e(TAG, "getSettingValues() failed", e);
            }
        }
    }

    public void getProvisioningStatus() {
        if (getTemmanagerService() != null) {
            try {
                Log.i(TAG, "getProvisioningStatus() success");
                mTemmanager.getProvisioningStatus();
            } catch (RemoteException e) {
                Log.e(TAG, "getProvisioningStatus() failed", e);
            }
        }
    }

    private void unregisterTemmanagerCallback() {
        if (!this.mIsRegistedTemmanagerCallback) {
            Log.e(TAG, "Not Regist TemmanagerCallback");
            return;
        }
        this.mIsRegistedTemmanagerCallback = false;
        if (getTemmanagerService() != null) {
            try {
                Log.i(TAG, "unregisterTemmanagerCallback() success");
                mTemmanager.unregisterTemmanagerCallback(this.mTemmanagerCallback);
            } catch (RemoteException e) {
                Log.e(TAG, "unregisterTemmanagerCallback() failed", e);
            }
        }
    }

    private void unregisterTemmanagerNotification() {
        if (!this.mIsRegistedTemmanagerNotification) {
            Log.e(TAG, "Not Regist TemmanagerNotification");
            return;
        }
        this.mIsRegistedTemmanagerNotification = false;
        if (getTemmanagerService() != null) {
            try {
                Log.i(TAG, "unregisterTemmanagerNotification() success");
                mTemmanager.unregisterTemmanagerNotification(this.mTemmanagerNotification);
            } catch (RemoteException e) {
                Log.e(TAG, "unregisterTemmanagerNotification() failed", e);
            }
        }
    }

    final class TemmgrDeathRecipient implements IHwBinder.DeathRecipient {
        public IndentingPrintWriter pw;

        TemmgrDeathRecipient(IndentingPrintWriter pw) {
            this.pw = pw;
        }

        @Override // android.os.IHwBinder.DeathRecipient
        public void serviceDied(long cookie) {
            if (cookie == 8888) {
                Log.e(CarTemmanagerService.TAG, "serviceDied() Temil hal service died cookie: " + cookie);
                synchronized (CarTemmanagerService.this.mLock) {
                    CarTemmanagerService.this.stopRetryConnectToProxy();
                    int unused = CarTemmanagerService.mServiceStatus = 4;
                    ITemil unused2 = CarTemmanagerService.mTemmanager = null;
                    CarTemmanagerService.this.mIsRegistedTemmanagerCallback = false;
                    CarTemmanagerService.this.mIsRegistedTemmanagerNotification = false;
                }
            }
        }
    }

    final class ServiceNotification extends IServiceNotification.Stub {
        ServiceNotification() {
        }

        @Override // android.hidl.manager.V1_0.IServiceNotification
        public void onRegistration(String fqName, String name, boolean pre_existing) {
            Log.i(CarTemmanagerService.TAG, "onRegistration() - Temil HAL Service started " + fqName + " " + name + " " + pre_existing);
            if (pre_existing) {
                CarTemmanagerService.this.connectToProxy(null);
                if (CarTemmanagerService.mServiceStatus == 3) {
                    CarTemmanagerService.this.startRetryConnectToProxy();
                    return;
                } else {
                    CarTemmanagerService.this.stopRetryConnectToProxy();
                    return;
                }
            }
            CarTemmanagerService.this.startRetryConnectToProxy();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startRetryConnectToProxy() {
        if (mRetryCount == 0) {
            Log.e(TAG, "startRetryConnectToProxy() after 1 sec");
            this.mRetryHandler.postDelayed(this.mRetryRunnable, TEMMGR_SERVICE_RETRY_TIMER_FIRST_DELAY_MS);
            mRetryCount++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void repeatRetryConnectToProxy() {
        Log.e(TAG, "repeatRetryConnectToProxy() after 5 sec");
        this.mRetryHandler.postDelayed(this.mRetryRunnable, TEMMGR_SERVICE_RETRY_TIMER_RETRY_MS);
        mRetryCount++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopRetryConnectToProxy() {
        if (mRetryCount > 0) {
            Log.e(TAG, "stopRetryConnectToProxy() mTemmanager = " + mTemmanager + ", mRetryCount = " + mRetryCount);
            this.mRetryHandler.removeCallbacks(this.mRetryRunnable);
            mRetryCount = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void connectToProxy(IndentingPrintWriter pw) {
        synchronized (this.mLock) {
            if (mTemmanager != null) {
                Log.e(TAG, "connectToProxy() - Existed Temil HAL service : status = " + mServiceStatus);
                return;
            }
            try {
                try {
                    Log.i(TAG, "connectToProxy()");
                    mServiceStatus = 1;
                    mTemmanager = getTemmanagerService();
                } catch (RemoteException e) {
                    Log.e(TAG, "connectToProxy() - Failed to get ITemil service", e);
                    mServiceStatus = 3;
                }
            } catch (NoSuchElementException e2) {
                Log.e(TAG, "connectToProxy() - ITemil service not registered yet", e2);
                mServiceStatus = 3;
            }
            if (mTemmanager == null) {
                Log.e(TAG, "connectToProxy() - ITemil is null. Retry...");
                mServiceStatus = 3;
                return;
            }
            if (!mTemmanager.linkToDeath(new TemmgrDeathRecipient(pw), 8888L)) {
                Log.e(TAG, "connectToProxy() - error on linkToDeath on ITemil");
                mTemmanager = null;
                mServiceStatus = 3;
            } else {
                this.mIsRegistedTemmanagerCallback = true;
                mTemmanager.registerTemmanagerCallback(this.mTemmanagerCallback);
                this.mIsRegistedTemmanagerNotification = true;
                mTemmanager.registerTemmanagerNotification(this.mTemmanagerNotification);
                mServiceStatus = 2;
                Log.i(TAG, "connectToProxy() completed");
            }
        }
    }

    private static ITemil getTemmanagerService() {
        if (mTemmanager != null) {
            return mTemmanager;
        }
        if (mServiceStatus == 0 || mServiceStatus == 4 || mServiceStatus == 3) {
            Log.e(TAG, "getTemmanagerService() : ITemil service is not ready, return null : status = " + mServiceStatus);
            return null;
        }
        try {
            mTemmanager = ITemil.getService();
            Log.e(TAG, "getTemmanagerService()  : status = " + mServiceStatus);
        } catch (RemoteException e) {
            Log.e(TAG, "getTemmanagerService() : Exception getting ITemil service: ", e);
        } catch (NoSuchElementException e2) {
            Log.e(TAG, "getTemmanagerService() : ITemil service not registered yet", e2);
        }
        return mTemmanager;
    }
}
