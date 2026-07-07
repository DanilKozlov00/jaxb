package com.geely.car.telematics.iplm;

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
import geely.car.telematics.iplm.CarIplmManager;
import geely.car.telematics.iplm.ICarIplm;
import geely.car.telematics.iplm.ICarIplmCallback;
import geely.car.telematics.iplm.ICarIplmIpActCallback;
import geely.car.telematics.iplm.ICarIplmNotification;
import java.io.PrintWriter;
import java.util.NoSuchElementException;
import vendor.lge.hardware.automotive.telematics.geely.iplm.V1_0.IIplm;

/* JADX INFO: loaded from: classes.dex */
public class CarIplmService extends ICarIplm.Stub implements LgeCarServiceBase {
    private static final int IPLM_HAL_DEATH_COOKIE = 5555;
    private static final int IPLM_SERVICE_COMPLETED = 2;
    private static final int IPLM_SERVICE_DIED = 4;
    private static final int IPLM_SERVICE_FAILED = 3;
    private static final int IPLM_SERVICE_NONE = 0;
    private static final long IPLM_SERVICE_RETRY_COUNT = 10;
    private static final String IPLM_SERVICE_RETRY_TIMER = "iplm_hal_retry_timer";
    private static final long IPLM_SERVICE_RETRY_TIMER_FIRST_DELAY_MS = 1000;
    private static final long IPLM_SERVICE_RETRY_TIMER_RETRY_MS = 5000;
    private static final int IPLM_SERVICE_STARTED = 1;
    private static final String TAG = "[TEMsvc]CarIplmService";
    private static IIplm mIplm = null;
    private static int mRetryCount = 0;
    private static int mServiceStatus = 0;
    private final Context mContext;
    private IplmNotification mIplmNotification;
    private boolean mIsRegistedIplmNotification;
    private final Object mLock = new Object();
    private Handler mRetryHandler = new Handler();
    private Runnable mRetryRunnable = new Runnable() { // from class: com.geely.car.telematics.iplm.CarIplmService.1
        @Override // java.lang.Runnable
        public void run() {
            Log.e(CarIplmService.TAG, "retry to ConnectToProxy() mIplm = " + CarIplmService.mIplm + ", mRetryCount = " + CarIplmService.mRetryCount);
            CarIplmService.this.connectToProxy(null);
            if (CarIplmService.mServiceStatus != 3 || CarIplmService.mRetryCount >= CarIplmService.IPLM_SERVICE_RETRY_COUNT) {
                CarIplmService.this.stopRetryConnectToProxy();
            } else {
                CarIplmService.this.repeatRetryConnectToProxy();
            }
        }
    };

    public CarIplmService(Context context) {
        this.mContext = context;
        this.mIplmNotification = new IplmNotification(context, this);
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void init() {
        Log.i(TAG, "Called init");
        try {
            ServiceNotification serviceNotification = new ServiceNotification();
            boolean ret = IServiceManager.getService().registerForNotifications(IIplm.kInterfaceName, "", serviceNotification);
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
        unregisterIplmNotification();
        this.mIplmNotification.clearBinder();
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void setHelper(LgeCarServiceHelper helper) {
        Log.d(TAG, "Called setHelper");
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getServiceName() {
        return "iplm";
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getManagerName() {
        return CarIplmManager.class.getName();
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getServicePermission() {
        return Manifest.permission.CAR_IPLM;
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void dump(PrintWriter writer) {
        writer.println("*CarIplmService*");
    }

    private void unregisterIplmNotification() {
        if (!this.mIsRegistedIplmNotification) {
            Log.e(TAG, "Not Regist IplmNotification");
            return;
        }
        this.mIsRegistedIplmNotification = false;
        if (getIplmService() != null) {
            try {
                mIplm.unregisterIplmNotification(this.mIplmNotification);
                Log.i(TAG, "unregisterIplmNotification() success");
            } catch (RemoteException e) {
                Log.e(TAG, "unregisterIplmNotification() failed", e);
            }
        }
    }

    public void onCarRegisterIplmNotification(ICarIplmNotification cb) {
        Log.i(TAG, "onCarRegisterIplmNotification() success");
        this.mIplmNotification.addBinder(cb);
    }

    public void onCarUnregisterIplmNotification(ICarIplmNotification cb) {
        Log.i(TAG, "onCarUnregisterIplmNotification() success");
        this.mIplmNotification.removeBinder(cb);
    }

    public boolean onCarGetIplmProperties(ICarIplmCallback cb) {
        boolean result = false;
        if (getIplmService() == null) {
            return false;
        }
        try {
            result = mIplm.getIplmProperties(new IplmCallback(this.mContext, this, cb));
            Log.i(TAG, "onCarGetIplmProperties() success");
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "onCarGetIplmProperties() failed", e);
            return result;
        }
    }

    public boolean onCarGetIplmLocalConfig(ICarIplmCallback cb) {
        boolean result = false;
        if (getIplmService() == null) {
            return false;
        }
        try {
            result = mIplm.getIplmLocalConfig(new IplmCallback(this.mContext, this, cb));
            Log.i(TAG, "onCarGetIplmLocalConfig() success");
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "onCarGetIplmLocalConfig() failed", e);
            return result;
        }
    }

    public boolean onCarGetIplmEcus(String path, ICarIplmCallback cb) {
        boolean result = false;
        if (getIplmService() == null) {
            return false;
        }
        try {
            result = mIplm.getIplmEcus(path, new IplmCallback(this.mContext, this, cb));
            Log.i(TAG, "onCarGetIplmEcus(), success");
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "onCarGetIplmEcus() failed", e);
            return result;
        }
    }

    public boolean onCarGetIplmEcusAllLists(ICarIplmCallback cb) {
        boolean result = false;
        if (getIplmService() == null) {
            return false;
        }
        try {
            result = mIplm.getIplmEcusAllLists(new IplmCallback(this.mContext, this, cb));
            Log.i(TAG, "onCarGetIplmEcusAllLists(), success");
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "onCarGetIplmEcusAllLists() failed", e);
            return result;
        }
    }

    public boolean onCarGetIplmResourceGroups(String path, ICarIplmCallback cb) {
        boolean result = false;
        if (getIplmService() == null) {
            return false;
        }
        try {
            result = mIplm.getIplmResourceGroups(path, new IplmCallback(this.mContext, this, cb));
            Log.i(TAG, "onCarGetIplmResourceGroups(), success");
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "onCarGetIplmResourceGroups() failed", e);
            return result;
        }
    }

    public boolean onCarGetIplmResourceGroupsAllLists(ICarIplmCallback cb) {
        boolean result = false;
        if (getIplmService() == null) {
            return false;
        }
        try {
            result = mIplm.getIplmResourceGroupsAllLists(new IplmCallback(this.mContext, this, cb));
            Log.i(TAG, "onCarGetIplmResourceGroupsAllLists(), success");
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "onCarGetIplmResourceGroupsAllLists() failed", e);
            return result;
        }
    }

    public boolean onCarGetIplmIpActivityLists(ICarIplmCallback cb) {
        boolean result = false;
        if (getIplmService() == null) {
            return false;
        }
        try {
            result = mIplm.getIplmIpActivityLists(new IplmCallback(this.mContext, this, cb));
            Log.i(TAG, "onCarGetIplmIpActivityLists(), success");
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "onCarGetIplmIpActivityLists() failed", e);
            return result;
        }
    }

    public boolean onCarRequestIplmIpActivity(String resgroup, String priority, ICarIplmIpActCallback cb) {
        boolean result = false;
        if (getIplmService() == null) {
            return false;
        }
        try {
            result = mIplm.requestIplmIpActivity(resgroup, priority, new IplmIpActCallback(this.mContext, this, cb));
            Log.i(TAG, "onCarRequestIplmIpActivity(), success");
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "onCarRequestIplmIpActivity() failed", e);
            return result;
        }
    }

    public boolean onCarReleaseIplmIpActivity(int token, ICarIplmIpActCallback cb) {
        boolean result = false;
        if (getIplmService() == null) {
            return false;
        }
        try {
            result = mIplm.releaseIplmIpActivity(token, new IplmIpActCallback(this.mContext, this, cb));
            Log.i(TAG, "onCarReleaseIpActivity(), success");
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "onCarReleaseIpActivity() failed", e);
            return result;
        }
    }

    final class IplmDeathRecipient implements IHwBinder.DeathRecipient {
        public IndentingPrintWriter pw;

        IplmDeathRecipient(IndentingPrintWriter pw) {
            this.pw = pw;
        }

        @Override // android.os.IHwBinder.DeathRecipient
        public void serviceDied(long cookie) {
            if (cookie == 5555) {
                Log.e(CarIplmService.TAG, "serviceDied() Iplm hal service died cookie: " + cookie);
                synchronized (CarIplmService.this.mLock) {
                    CarIplmService.this.stopRetryConnectToProxy();
                    int unused = CarIplmService.mServiceStatus = 4;
                    IIplm unused2 = CarIplmService.mIplm = null;
                    CarIplmService.this.mIsRegistedIplmNotification = false;
                }
            }
        }
    }

    final class ServiceNotification extends IServiceNotification.Stub {
        ServiceNotification() {
        }

        @Override // android.hidl.manager.V1_0.IServiceNotification
        public void onRegistration(String fqName, String name, boolean pre_existing) {
            Log.i(CarIplmService.TAG, "onRegistration() - Iplm HAL Service started " + fqName + " " + name + " " + pre_existing);
            if (pre_existing) {
                CarIplmService.this.connectToProxy(null);
                if (CarIplmService.mServiceStatus == 3) {
                    CarIplmService.this.startRetryConnectToProxy();
                    return;
                } else {
                    CarIplmService.this.stopRetryConnectToProxy();
                    return;
                }
            }
            CarIplmService.this.startRetryConnectToProxy();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startRetryConnectToProxy() {
        if (mRetryCount == 0) {
            Log.e(TAG, "startRetryConnectToProxy() after 1 sec");
            this.mRetryHandler.postDelayed(this.mRetryRunnable, IPLM_SERVICE_RETRY_TIMER_FIRST_DELAY_MS);
            mRetryCount++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void repeatRetryConnectToProxy() {
        Log.e(TAG, "repeatRetryConnectToProxy() after 5 sec");
        this.mRetryHandler.postDelayed(this.mRetryRunnable, IPLM_SERVICE_RETRY_TIMER_RETRY_MS);
        mRetryCount++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopRetryConnectToProxy() {
        if (mRetryCount > 0) {
            Log.e(TAG, "stopRetryConnectToProxy() mIplm = " + mIplm + ", mRetryCount = " + mRetryCount);
            this.mRetryHandler.removeCallbacks(this.mRetryRunnable);
            mRetryCount = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void connectToProxy(IndentingPrintWriter pw) {
        synchronized (this.mLock) {
            if (mIplm != null) {
                Log.e(TAG, "connectToProxy() - Existed Iplm HAL service : status = " + mServiceStatus);
                return;
            }
            try {
                Log.i(TAG, "connectToProxy()");
                mServiceStatus = 1;
                mIplm = getIplmService();
            } catch (RemoteException e) {
                Log.e(TAG, "connectToProxy() - Failed to get IIplm service", e);
                mServiceStatus = 3;
            } catch (NoSuchElementException e2) {
                Log.e(TAG, "connectToProxy() - IIplm service not registered yet", e2);
                mServiceStatus = 3;
            }
            if (mIplm == null) {
                Log.e(TAG, "connectToProxy() - IIplm is null. Retry...");
                mServiceStatus = 3;
            } else if (!mIplm.linkToDeath(new IplmDeathRecipient(pw), 5555L)) {
                Log.e(TAG, "connectToProxy() - error on linkToDeath on IIplm");
                mIplm = null;
                mServiceStatus = 3;
            } else {
                this.mIsRegistedIplmNotification = true;
                mIplm.registerIplmNotification(this.mIplmNotification);
                mServiceStatus = 2;
                Log.i(TAG, "connectToProxy() completed");
            }
        }
    }

    private static IIplm getIplmService() {
        if (mIplm != null) {
            return mIplm;
        }
        if (mServiceStatus == 0 || mServiceStatus == 4 || mServiceStatus == 3) {
            Log.e(TAG, "getIplmService() : IIplm service is not ready, return null : status = " + mServiceStatus);
            return null;
        }
        try {
            mIplm = IIplm.getService();
            Log.e(TAG, "getIplmService() : status = " + mServiceStatus);
        } catch (RemoteException e) {
            Log.e(TAG, "getIplmService() : Exception getting IIplm service: ", e);
        } catch (NoSuchElementException e2) {
            Log.e(TAG, "getIplmService() : IIplm service not registered yet", e2);
        }
        return mIplm;
    }
}
