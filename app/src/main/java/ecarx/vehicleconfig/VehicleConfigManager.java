package ecarx.vehicleconfig;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.util.Log;
import ecarx.app.ContextHelper;
import ecarx.canbus.ICANBusService;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class VehicleConfigManager {
    private static final String D = "VehicleMng";
    private static Object G = new Object();
    private static VehicleConfigManager I = null;
    public static final int a = 0;
    public static final int b = -1;
    public static final int c = 1;
    public static final int d = 0;
    public static final int e = 0;
    public static final int f = 1;
    public static final int g = 2;
    public static final int h = 3;
    public static final int i = 4;
    public static final int j = 5;
    public static final int k = 6;
    public static final int l = 7;
    public static final int m = 1;
    public static final int n = 2;
    public static final int o = 100;
    public static final int p = 150;
    public static final int q = 200;
    public static final int r = 250;
    public static final int s = 300;
    public static final int t = 350;
    public static final int u = 400;
    public static final int v = 450;
    public static final int w = Integer.MIN_VALUE;
    public static final long x = Long.MIN_VALUE;
    public static final float y = Float.MIN_VALUE;
    private Context E;
    private IVehicleConfigService F;
    private int z = 522;
    private int A = 1719;
    private int B = 87500;
    private int C = 108000;
    private Object H = new Object();

    public static VehicleConfigManager a(Context context) {
        VehicleConfigManager vehicleConfigManager = null;
        synchronized (G) {
            if (I == null) {
                I = new VehicleConfigManager(context);
            }
            if (I.F == null) {
                I = null;
            } else {
                vehicleConfigManager = I;
            }
        }
        return vehicleConfigManager;
    }

    public HealthStatus a() {
        if (p() != null) {
            try {
                return this.F.a();
            } catch (RemoteException e2) {
                Log.e(D, "CanBusManagerService died, relaunch!");
                o();
            }
        }
        return null;
    }

    public List<WarnItem> b() {
        if (p() != null) {
            try {
                return this.F.b();
            } catch (RemoteException e2) {
                Log.e(D, "CanBusManagerService died, relaunch!");
                o();
            }
        }
        return null;
    }

    public List<WarnItem> c() {
        if (p() != null) {
            try {
                return this.F.c();
            } catch (RemoteException e2) {
                Log.e(D, "CanBusManagerService died, relaunch!");
                o();
            }
        }
        return null;
    }

    public TPMSStatus d() {
        if (p() != null) {
            try {
                return this.F.d();
            } catch (RemoteException e2) {
                Log.e(D, "CanBusManagerService died, relaunch!");
                o();
            }
        }
        return null;
    }

    public LampStatus e() {
        if (p() != null) {
            try {
                return this.F.e();
            } catch (RemoteException e2) {
                Log.e(D, "CanBusManagerService died, relaunch!");
                o();
            }
        }
        return null;
    }

    public int a(int i2, int i3) {
        if (p() != null) {
            try {
                return this.F.a(i2, i3);
            } catch (RemoteException e2) {
                Log.e(D, "CanBusManagerService died, relaunch!");
                o();
            }
        }
        return -1;
    }

    public ComfortSettingStatus f() {
        if (p() != null) {
            try {
                return this.F.f();
            } catch (RemoteException e2) {
                Log.e(D, "CanBusManagerService died, relaunch!");
                o();
            }
        }
        return null;
    }

    public int b(int i2, int i3) {
        if (p() != null) {
            try {
                return this.F.b(i2, i3);
            } catch (RemoteException e2) {
                Log.e(D, "CanBusManagerService died, relaunch!");
                o();
            }
        }
        return -1;
    }

    public DriverAssistStatus g() {
        if (p() != null) {
            try {
                return this.F.g();
            } catch (RemoteException e2) {
                Log.e(D, "CanBusManagerService died, relaunch!");
                o();
            }
        }
        return null;
    }

    public int c(int i2, int i3) {
        if (p() != null) {
            try {
                return this.F.c(i2, i3);
            } catch (RemoteException e2) {
                Log.e(D, "CanBusManagerService died, relaunch!");
                p();
            }
        }
        return -1;
    }

    public UnitSettingStatus h() {
        if (p() != null) {
            try {
                return this.F.h();
            } catch (RemoteException e2) {
                Log.e(D, "CanBusManagerService died, relaunch!");
                p();
            }
        }
        return null;
    }

    public int d(int i2, int i3) {
        if (p() != null) {
            try {
                return this.F.d(i2, i3);
            } catch (RemoteException e2) {
                Log.e(D, "CanBusManagerService died, relaunch!");
                p();
            }
        }
        return -1;
    }

    public ActiveSafetyConfig i() {
        if (p() != null) {
            try {
                return this.F.i();
            } catch (RemoteException e2) {
                Log.e(D, "CanBusManagerService died, relaunch!");
                p();
            }
        }
        return null;
    }

    public int e(int i2, int i3) {
        if (p() != null) {
            try {
                return this.F.e(i2, i3);
            } catch (RemoteException e2) {
                Log.e(D, "CanBusManagerService died, relaunch!");
                p();
            }
        }
        return -1;
    }

    public DoorAndLockStatus j() {
        if (p() != null) {
            try {
                return this.F.j();
            } catch (RemoteException e2) {
                Log.e(D, "CanBusManagerService died, relaunch!");
                p();
            }
        }
        return null;
    }

    public ActiveAvmDowAndBsdStatus k() {
        if (p() != null) {
            try {
                return this.F.k();
            } catch (RemoteException e2) {
                Log.e(D, "CanBusManagerService died, relaunch!");
                p();
            }
        }
        return null;
    }

    public VehicleFunctionConfig l() {
        if (p() != null) {
            try {
                return this.F.m();
            } catch (RemoteException e2) {
                Log.e(D, "CanBusManagerService died, relaunch!");
                p();
            }
        }
        return null;
    }

    public int f(int i2, int i3) {
        if (p() != null) {
            try {
                return this.F.f(i2, i3);
            } catch (RemoteException e2) {
                Log.e(D, "CanBusManagerService died, relaunch!");
                p();
            }
        }
        return -1;
    }

    public int g(int i2, int i3) {
        if (p() != null) {
            try {
                return this.F.g(i2, i3);
            } catch (RemoteException e2) {
                Log.e(D, "CanBusManagerService died, relaunch!");
                p();
            }
        }
        return -1;
    }

    public DispinfoSettingStatus m() {
        Log.d(D, "Enter getDispinfoSettingStatus()");
        IVehicleConfigService iVehicleConfigServiceP = p();
        if (iVehicleConfigServiceP != null) {
            try {
                return iVehicleConfigServiceP.l();
            } catch (RemoteException e2) {
                Log.e(D, "CanBusManagerService died, relaunch!");
                p();
            }
        }
        return null;
    }

    public int h(int i2, int i3) {
        Log.d(D, "Enter setDispinfoSettingStatus()");
        if (p() != null) {
            try {
                return this.F.h(i2, i3);
            } catch (RemoteException e2) {
                Log.e(D, "CanBusManagerService died, relaunch!");
                p();
            }
        }
        return -1;
    }

    public int n() {
        IVehicleConfigService iVehicleConfigServiceP = p();
        if (iVehicleConfigServiceP != null) {
            try {
                return iVehicleConfigServiceP.n();
            } catch (RemoteException e2) {
                Log.e(D, "Dead object in restoreFactoryDefaultSetting(), resetService", e2);
                o();
            }
        }
        return -1;
    }

    public boolean a(VehicleConfigObserver vehicleConfigObserver) {
        IVehicleConfigService iVehicleConfigServiceP = p();
        if (iVehicleConfigServiceP != null) {
            try {
                return iVehicleConfigServiceP.a(vehicleConfigObserver);
            } catch (RemoteException e2) {
                Log.e(D, "Dead object in attachVehicleConfigObserver(), resetService", e2);
                o();
            }
        }
        return false;
    }

    public boolean b(VehicleConfigObserver vehicleConfigObserver) {
        IVehicleConfigService iVehicleConfigServiceP = p();
        if (iVehicleConfigServiceP != null) {
            try {
                return iVehicleConfigServiceP.b(vehicleConfigObserver);
            } catch (RemoteException e2) {
                Log.e(D, "Dead object in detachVehicleConfigObserver(), resetService", e2);
                o();
            }
        }
        return false;
    }

    private VehicleConfigManager(Context context) {
        this.E = context;
        o();
    }

    private static void a(String str) {
        Log.d(D, str);
    }

    private static void b(String str) {
        Log.i(D, str);
    }

    private static void c(String str) {
        Log.w(D, str);
    }

    private static void d(String str) {
        Log.e(D, str);
    }

    private IVehicleConfigService o() {
        IVehicleConfigService iVehicleConfigServiceP;
        synchronized (this.H) {
            this.F = null;
            iVehicleConfigServiceP = p();
        }
        return iVehicleConfigServiceP;
    }

    private IVehicleConfigService p() {
        IVehicleConfigService iVehicleConfigService;
        synchronized (this.H) {
            if (this.F != null) {
                iVehicleConfigService = this.F;
            } else {
                IBinder service = ServiceManager.getService(ContextHelper.g);
                if (service == null) {
                    Intent intent = new Intent();
                    intent.setAction("android.intent.action.START_CANBUS_SERVICE");
                    intent.addCategory("android.intent.category.CANBUS");
                    this.E.startService(intent);
                } else {
                    try {
                        this.F = ICANBusService.Stub.a(service).x();
                    } catch (RemoteException e2) {
                        this.F = null;
                        e2.printStackTrace();
                    }
                }
                iVehicleConfigService = this.F;
            }
        }
        return iVehicleConfigService;
    }

    private VehicleConfigManager() {
    }

    public int a(int i2) {
        if (i2 >= this.z && i2 <= this.A) {
            return (i2 - this.z) / 9;
        }
        Log.e(D, "AM frequency is invalid, now is " + i2 + ", valid band is " + this.z + " ~ " + this.A);
        return this.z;
    }

    public int b(int i2) {
        if (i2 < this.B || i2 > this.C) {
            Log.e(D, "FM frequency is invalid, now is " + i2 + ", valid band is " + this.B + " ~ " + this.C);
            return this.B;
        }
        return (int) ((((double) (i2 - this.B)) / 1000.0d) * 10.0d);
    }
}
