package com.geely.car.rawnet;

import android.hidl.manager.V1_0.IServiceManager;
import android.hidl.manager.V1_0.IServiceNotification;
import android.os.IHwBinder;
import android.os.RemoteException;
import android.util.Log;
import android.util.Slog;
import java.util.NoSuchElementException;
import vendor.lge.hardware.automotive.rawnet.geely.V1_0.IRawnet;
import vendor.lge.hardware.automotive.rawnet.geely.V1_0.IRawnetCallback;

/* JADX INFO: loaded from: classes.dex */
public class RawnetHalController {
    private static final int RAWNET_HAL_DEATH_COOKIE = 9876;
    private static final String TAG = "RawnetHalController";
    private final Object mLock = new Object();
    private IRawnet mProxy = null;
    private HALCallback mHALCallback = new HALCallback(this);
    private IServiceManager mServiceManager = null;
    private DeathRecipient mDeathRecipient = null;

    public RawnetHalController() {
        try {
            ServiceNotification serviceNotification = new ServiceNotification();
            Slog.v(TAG, "try to getService of vendor.rawnet service");
            boolean ret = IServiceManager.getService().registerForNotifications(IRawnet.kInterfaceName, "", serviceNotification);
            if (!ret) {
                Slog.e(TAG, "Failed to register service start notification");
            }
            boolean ret2 = isSupportedInternal();
            Slog.v(TAG, "ISSUPPORTEDINTERNAL value : " + ret2);
            connectToProxy();
        } catch (RemoteException e) {
            Slog.e(TAG, "Failed to register service start notification", e);
        }
    }

    private boolean isSupportedInternal() {
        Slog.v(TAG, "call isSupportedInternal");
        try {
            this.mServiceManager = IServiceManager.getService();
        } catch (RemoteException e) {
            Log.e(TAG, "Exception getting IServiceManager: " + e);
            this.mServiceManager = null;
        }
        synchronized (this.mLock) {
            if (this.mServiceManager == null) {
                Slog.e(TAG, "isSupported: called but mServiceManager is null!?");
                return false;
            }
            try {
                return this.mServiceManager.getTransport(IRawnet.kInterfaceName, "default") != 0;
            } catch (RemoteException e2) {
                Slog.e(TAG, "Exception while operating on IServiceManager: " + e2);
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void connectToProxy() {
        Slog.v(TAG, "### connectToProxy! ###");
        synchronized (this.mLock) {
            if (this.mProxy != null) {
                return;
            }
            Slog.v(TAG, " try to get Rawnet Service");
            try {
                this.mProxy = IRawnet.getService();
                Slog.v(TAG, "get Rawnet Service");
                if (this.mProxy == null) {
                    Slog.v(TAG, "mProxy Rawnet is null");
                } else {
                    this.mDeathRecipient = new DeathRecipient();
                    this.mProxy.linkToDeath(this.mDeathRecipient, 9876L);
                    Slog.v(TAG, " try to set call back");
                    this.mProxy.setCallback(this.mHALCallback);
                    Slog.v(TAG, "set call back done");
                }
            } catch (RemoteException e) {
                Slog.e(TAG, "connect to rawnet hal service not responding", e);
            } catch (NoSuchElementException e2) {
                Slog.e(TAG, "connect to rawnet hal service not found", e2);
            }
        }
    }

    private static class HALCallback extends IRawnetCallback.Stub {
        public RawnetHalController rawnetHalController;

        HALCallback(RawnetHalController rawnetHalController) {
            Slog.v(RawnetHalController.TAG, "create HalCallback instace");
            this.rawnetHalController = rawnetHalController;
        }

        @Override // vendor.lge.hardware.automotive.rawnet.geely.V1_0.IRawnetCallback
        public void cbEnableStaticRouting(int result) {
            Slog.v(RawnetHalController.TAG, "receive callback enable StaticRouting result : " + result);
        }

        @Override // vendor.lge.hardware.automotive.rawnet.geely.V1_0.IRawnetCallback
        public void cbDisableStaticRouting(int result) {
            Slog.v(RawnetHalController.TAG, "receive callback disable StaticRouting result : " + result);
        }
    }

    final class DeathRecipient implements IHwBinder.DeathRecipient {
        DeathRecipient() {
        }

        @Override // android.os.IHwBinder.DeathRecipient
        public void serviceDied(long cookie) {
            if (cookie == 9876) {
                Slog.v(RawnetHalController.TAG, "rawnet hal service died cookie: " + cookie);
                RawnetHalController.this.mProxy = null;
            }
        }
    }

    final class ServiceNotification extends IServiceNotification.Stub {
        ServiceNotification() {
        }

        @Override // android.hidl.manager.V1_0.IServiceNotification
        public void onRegistration(String fqName, String name, boolean preexisting) {
            Slog.v(RawnetHalController.TAG, "Rawnet hal service started " + fqName + " " + name + " " + preexisting);
            RawnetHalController.this.connectToProxy();
        }
    }
}
