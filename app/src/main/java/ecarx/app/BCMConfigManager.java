package ecarx.app;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.util.Log;
import ecarx.bcmconfig.BCMConfigObserver;
import ecarx.bcmconfig.BCMConfigStatus;
import ecarx.bcmconfig.IBCMConfigService;
import ecarx.canbus.ICANBusService;

/* JADX INFO: loaded from: classes.dex */
public class BCMConfigManager {
    private static final String a = "BCMMng";
    private static Object d = new Object();
    private static BCMConfigManager f = null;
    private Context b;
    private IBCMConfigService c;
    private Object e = new Object();

    public static BCMConfigManager a(Context context) {
        BCMConfigManager bCMConfigManager;
        synchronized (d) {
            if (f == null) {
                f = new BCMConfigManager(context);
            }
            bCMConfigManager = f.c == null ? null : f;
        }
        return bCMConfigManager;
    }

    public BCMConfigStatus a() {
        IBCMConfigService iBCMConfigServiceD = d();
        if (iBCMConfigServiceD != null) {
            try {
                return iBCMConfigServiceD.a();
            } catch (RemoteException e) {
                Log.e(a, "Dead object in getBCMConfigStatus(), resetService", e);
                c();
            }
        }
        return null;
    }

    public boolean b() {
        IBCMConfigService iBCMConfigServiceD = d();
        if (iBCMConfigServiceD != null) {
            try {
                return iBCMConfigServiceD.b();
            } catch (RemoteException e) {
                Log.e(a, "Dead object in restoreFactoryDefaultSetting(), resetService", e);
                c();
            }
        }
        return false;
    }

    public boolean a(boolean z) {
        IBCMConfigService iBCMConfigServiceD = d();
        if (iBCMConfigServiceD != null) {
            try {
                return iBCMConfigServiceD.a(z);
            } catch (RemoteException e) {
                Log.e(a, "Dead object in setFollowMeHomeReverseLamps(), resetService", e);
                c();
            }
        }
        return false;
    }

    public boolean b(boolean z) {
        IBCMConfigService iBCMConfigServiceD = d();
        if (iBCMConfigServiceD != null) {
            try {
                return iBCMConfigServiceD.b(z);
            } catch (RemoteException e) {
                Log.e(a, "Dead object in setFollowMeHomeDippedLamps(), resetService", e);
                c();
            }
        }
        return false;
    }

    public boolean c(boolean z) {
        IBCMConfigService iBCMConfigServiceD = d();
        if (iBCMConfigServiceD != null) {
            try {
                return iBCMConfigServiceD.c(z);
            } catch (RemoteException e) {
                Log.e(a, "Dead object in setFollowMeHomeRearFogLamps(), resetService", e);
                c();
            }
        }
        return false;
    }

    public boolean a(int i) {
        IBCMConfigService iBCMConfigServiceD = d();
        if (iBCMConfigServiceD != null) {
            try {
                return iBCMConfigServiceD.a(i);
            } catch (RemoteException e) {
                Log.e(a, "Dead object in setFollowMeHomeDuration(), resetService", e);
                c();
            }
        }
        return false;
    }

    public boolean d(boolean z) {
        IBCMConfigService iBCMConfigServiceD = d();
        if (iBCMConfigServiceD != null) {
            try {
                return iBCMConfigServiceD.d(z);
            } catch (RemoteException e) {
                Log.e(a, "Dead object in setFindMyCarReverseLamps(), resetService", e);
                c();
            }
        }
        return false;
    }

    public boolean e(boolean z) {
        IBCMConfigService iBCMConfigServiceD = d();
        if (iBCMConfigServiceD != null) {
            try {
                return iBCMConfigServiceD.e(z);
            } catch (RemoteException e) {
                Log.e(a, "Dead object in setFindMyCarDippedLamps(), resetService", e);
                c();
            }
        }
        return false;
    }

    public boolean f(boolean z) {
        IBCMConfigService iBCMConfigServiceD = d();
        if (iBCMConfigServiceD != null) {
            try {
                return iBCMConfigServiceD.f(z);
            } catch (RemoteException e) {
                Log.e(a, "Dead object in setFindMyCarRearFogLamps(), resetService", e);
                c();
            }
        }
        return false;
    }

    public boolean b(int i) {
        IBCMConfigService iBCMConfigServiceD = d();
        if (iBCMConfigServiceD != null) {
            try {
                return iBCMConfigServiceD.b(i);
            } catch (RemoteException e) {
                Log.e(a, "Dead object in setFindMyCarDuration(), resetService", e);
                c();
            }
        }
        return false;
    }

    public boolean c(int i) {
        IBCMConfigService iBCMConfigServiceD = d();
        if (iBCMConfigServiceD != null) {
            try {
                return iBCMConfigServiceD.c(i);
            } catch (RemoteException e) {
                Log.e(a, "Dead object in setVolumetricSensorStatus(), resetService", e);
                c();
            }
        }
        return false;
    }

    public boolean d(int i) {
        IBCMConfigService iBCMConfigServiceD = d();
        if (iBCMConfigServiceD != null) {
            try {
                return iBCMConfigServiceD.d(i);
            } catch (RemoteException e) {
                Log.e(a, "Dead object in setAmbientLightOption(), resetService", e);
                c();
            }
        }
        return false;
    }

    public boolean e(int i) {
        IBCMConfigService iBCMConfigServiceD = d();
        if (iBCMConfigServiceD != null) {
            try {
                return iBCMConfigServiceD.e(i);
            } catch (RemoteException e) {
                Log.e(a, "Dead object in setParkLampOption(), resetService", e);
                c();
            }
        }
        return false;
    }

    public boolean f(int i) {
        IBCMConfigService iBCMConfigServiceD = d();
        if (iBCMConfigServiceD != null) {
            try {
                return iBCMConfigServiceD.f(i);
            } catch (RemoteException e) {
                Log.e(a, "Dead object in setAutoFollowMeHomeOption(), resetService", e);
                c();
            }
        }
        return false;
    }

    public boolean g(int i) {
        IBCMConfigService iBCMConfigServiceD = d();
        if (iBCMConfigServiceD != null) {
            try {
                return iBCMConfigServiceD.g(i);
            } catch (RemoteException e) {
                Log.e(a, "Dead object in setLazyOpenPosition(), resetService", e);
                c();
            }
        }
        return false;
    }

    public boolean g(boolean z) {
        IBCMConfigService iBCMConfigServiceD = d();
        if (iBCMConfigServiceD != null) {
            try {
                return iBCMConfigServiceD.g(z);
            } catch (RemoteException e) {
                Log.e(a, "Dead object in setLeftMirrorAutoDippingOptions(), resetService", e);
                c();
            }
        }
        return false;
    }

    public boolean h(boolean z) {
        IBCMConfigService iBCMConfigServiceD = d();
        if (iBCMConfigServiceD != null) {
            try {
                return iBCMConfigServiceD.h(z);
            } catch (RemoteException e) {
                Log.e(a, "Dead object in setRightMirrorAutoDippingOptions(), resetService", e);
                c();
            }
        }
        return false;
    }

    public boolean h(int i) {
        IBCMConfigService iBCMConfigServiceD = d();
        if (iBCMConfigServiceD != null) {
            try {
                return iBCMConfigServiceD.h(i);
            } catch (RemoteException e) {
                Log.e(a, "Dead object in setAutoKeyIdentificationRecallOptions(), resetService", e);
                c();
            }
        }
        return false;
    }

    public boolean i(int i) {
        IBCMConfigService iBCMConfigServiceD = d();
        if (iBCMConfigServiceD != null) {
            try {
                return iBCMConfigServiceD.j(i);
            } catch (RemoteException e) {
                Log.e(a, "Dead object in setPassiveSinglePointEntryOption(), resetService", e);
                c();
            }
        }
        return false;
    }

    public boolean j(int i) {
        IBCMConfigService iBCMConfigServiceD = d();
        if (iBCMConfigServiceD != null) {
            try {
                return iBCMConfigServiceD.i(i);
            } catch (RemoteException e) {
                Log.e(a, "Dead object in setRemoteLockingFeedbackOptions(), resetService", e);
                c();
            }
        }
        return false;
    }

    public boolean k(int i) {
        IBCMConfigService iBCMConfigServiceD = d();
        if (iBCMConfigServiceD != null) {
            try {
                return iBCMConfigServiceD.k(i);
            } catch (RemoteException e) {
                Log.e(a, "Dead object in setWelcomeLightOptions(), resetService", e);
                c();
            }
        }
        return false;
    }

    public boolean l(int i) {
        IBCMConfigService iBCMConfigServiceD = d();
        if (iBCMConfigServiceD != null) {
            try {
                return iBCMConfigServiceD.l(i);
            } catch (RemoteException e) {
                Log.e(a, "Dead object in setRemoteStart(), resetService", e);
                c();
            }
        }
        return false;
    }

    public boolean m(int i) {
        IBCMConfigService iBCMConfigServiceD = d();
        if (iBCMConfigServiceD != null) {
            try {
                return iBCMConfigServiceD.m(i);
            } catch (RemoteException e) {
                Log.e(a, "Dead object in setAutoUnlockingOption(), resetService", e);
                c();
            }
        }
        return false;
    }

    public boolean n(int i) {
        IBCMConfigService iBCMConfigServiceD = d();
        if (iBCMConfigServiceD != null) {
            try {
                return iBCMConfigServiceD.n(i);
            } catch (RemoteException e) {
                Log.e(a, "Dead object in setSinglePointEntryOption(), resetService", e);
                c();
            }
        }
        return false;
    }

    public boolean o(int i) {
        IBCMConfigService iBCMConfigServiceD = d();
        if (iBCMConfigServiceD != null) {
            try {
                return iBCMConfigServiceD.o(i);
            } catch (RemoteException e) {
                Log.e(a, "Dead object in setAutomaticLockEnabledOption(), resetService", e);
                c();
            }
        }
        return false;
    }

    public boolean p(int i) {
        IBCMConfigService iBCMConfigServiceD = d();
        if (iBCMConfigServiceD != null) {
            try {
                return iBCMConfigServiceD.p(i);
            } catch (RemoteException e) {
                Log.e(a, "Dead object in setSunroofLazyOpen(), resetService", e);
                c();
            }
        }
        return false;
    }

    public boolean q(int i) {
        IBCMConfigService iBCMConfigServiceD = d();
        if (iBCMConfigServiceD != null) {
            try {
                return iBCMConfigServiceD.q(i);
            } catch (RemoteException e) {
                Log.e(a, "Dead object in setShiftIntoParkAutoUnlock(), resetService", e);
                c();
            }
        }
        return false;
    }

    public boolean r(int i) {
        IBCMConfigService iBCMConfigServiceD = d();
        if (iBCMConfigServiceD != null) {
            try {
                return iBCMConfigServiceD.r(i);
            } catch (RemoteException e) {
                Log.e(a, "Dead object in setShiftOutOfParkAutoLock(), resetService", e);
                c();
            }
        }
        return false;
    }

    public boolean s(int i) {
        IBCMConfigService iBCMConfigServiceD = d();
        if (iBCMConfigServiceD != null) {
            try {
                return iBCMConfigServiceD.s(i);
            } catch (RemoteException e) {
                Log.e(a, "Dead object in setMirrorAutoUnfoldByVehicleMovingOptions(), resetService", e);
                c();
            }
        }
        return false;
    }

    public boolean t(int i) {
        IBCMConfigService iBCMConfigServiceD = d();
        if (iBCMConfigServiceD != null) {
            try {
                return iBCMConfigServiceD.t(i);
            } catch (RemoteException e) {
                Log.e(a, "Dead object in setMirrorAutoFoldUnfoldOptions(), resetService", e);
                c();
            }
        }
        return false;
    }

    public boolean u(int i) {
        return false;
    }

    public boolean v(int i) {
        IBCMConfigService iBCMConfigServiceD = d();
        if (iBCMConfigServiceD != null) {
            try {
                return iBCMConfigServiceD.u(i);
            } catch (RemoteException e) {
                Log.e(a, "Dead object in setMirrorAutoUnfoldByReverseOptions(), resetService", e);
                c();
            }
        }
        return false;
    }

    public boolean a(BCMConfigObserver bCMConfigObserver) {
        IBCMConfigService iBCMConfigServiceD = d();
        if (iBCMConfigServiceD != null) {
            try {
                return iBCMConfigServiceD.a(bCMConfigObserver);
            } catch (RemoteException e) {
                Log.e(a, "Dead object in attachBCMConfigObserver(), resetService", e);
                c();
            }
        }
        return false;
    }

    public boolean b(BCMConfigObserver bCMConfigObserver) {
        IBCMConfigService iBCMConfigServiceD = d();
        if (iBCMConfigServiceD != null) {
            try {
                return iBCMConfigServiceD.b(bCMConfigObserver);
            } catch (RemoteException e) {
                Log.e(a, "Dead object in detachBCMConfigObserver(), resetService", e);
                c();
            }
        }
        return false;
    }

    private BCMConfigManager(Context context) {
        this.b = context;
        c();
    }

    private static void a(String str) {
        Log.d(a, str);
    }

    private static void b(String str) {
        Log.i(a, str);
    }

    private static void c(String str) {
        Log.w(a, str);
    }

    private static void d(String str) {
        Log.e(a, str);
    }

    private IBCMConfigService c() {
        IBCMConfigService iBCMConfigServiceD;
        synchronized (this.e) {
            this.c = null;
            iBCMConfigServiceD = d();
        }
        return iBCMConfigServiceD;
    }

    private IBCMConfigService d() {
        IBCMConfigService iBCMConfigService;
        synchronized (this.e) {
            if (this.c != null) {
                iBCMConfigService = this.c;
            } else {
                IBinder service = ServiceManager.getService(ContextHelper.g);
                if (service == null) {
                    Intent intent = new Intent();
                    intent.setAction("android.intent.action.START_CANBUS_SERVICE");
                    intent.addCategory("android.intent.category.CANBUS");
                    this.b.startService(intent);
                } else {
                    try {
                        this.c = ICANBusService.Stub.a(service).w();
                    } catch (RemoteException e) {
                        this.c = null;
                        e.printStackTrace();
                    }
                }
                iBCMConfigService = this.c;
            }
        }
        return iBCMConfigService;
    }

    private BCMConfigManager() {
    }
}
