package ecarx.canbus;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.SystemProperties;
import android.util.Log;
import com.ecarx.uploadlog.UploadService;
import ecarx.app.ContextHelper;
import ecarx.canbus.ICANBusService;

/* JADX INFO: loaded from: classes.dex */
public class CANBusManager {
    public static final int A = 0;
    public static final int B = 1;
    public static final int C = 2;
    public static final int D = 3;
    public static final int E = 4;
    public static final int F = 5;
    public static final int G = 6;
    public static final int H = Integer.MIN_VALUE;
    public static final int I = 0;
    public static final int J = 1;
    public static final int K = 2;
    public static final int L = 3;
    public static final int M = Integer.MIN_VALUE;
    public static final int N = Integer.MIN_VALUE;
    public static final int O = Integer.MIN_VALUE;
    public static final int P = 1;
    public static final int Q = 2;
    public static final int R = 4;
    public static final int S = Integer.MIN_VALUE;
    public static final int T = 0;
    public static final int U = 1;
    private static final String Y = "CanBusManager";
    public static final long a = -2147483648000L;
    public static final int b = Integer.MIN_VALUE;
    public static final int c = 1;
    public static final int d = 0;
    public static final int e = -1;
    public static final int f = Integer.MIN_VALUE;
    public static final int g = 0;
    public static final int h = 2;
    public static final int i = 1;
    public static final int j = 4;
    public static final int k = Integer.MIN_VALUE;
    public static final int l = 0;
    public static final int m = 1;
    public static final int n = Integer.MIN_VALUE;
    public static final int o = 0;
    public static final int p = 1;
    public static final int q = Integer.MIN_VALUE;
    public static final int r = 0;
    public static final int s = 1;
    public static final int t = Integer.MIN_VALUE;
    public static final int u = 0;
    public static final int v = 1;
    public static final int w = 2;
    public static final int x = 3;
    public static final int y = 4;
    public static final int z = Integer.MIN_VALUE;
    private ICANBusService V;
    private Context W;
    private boolean X;

    private boolean J() {
        IBinder service = ServiceManager.getService(ContextHelper.g);
        if (service == null) {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.START_CANBUS_SERVICE");
            intent.addCategory("android.intent.category.CANBUS");
            this.W.startService(intent);
            return false;
        }
        this.V = ICANBusService.Stub.a(service);
        return true;
    }

    public CANBusManager(Context context) {
        this.X = false;
        if (SystemProperties.get("ro.kernel.qemu").equals(UploadService.a)) {
            this.X = true;
            return;
        }
        this.W = context;
        if (!J()) {
            throw new RuntimeException("CanBus service not available!");
        }
        Log.d(Y, "new CANBusManager");
    }

    public void a(CANBusListener cANBusListener) {
        if (SystemProperties.get("ro.kernel.qemu").equals(UploadService.a)) {
            this.X = true;
            return;
        }
        if (this.V == null) {
            IBinder service = ServiceManager.getService(ContextHelper.g);
            if (service == null) {
                throw new RuntimeException("Canbus service not available!");
            }
            this.V = ICANBusService.Stub.a(service);
        }
        try {
            this.V.a(cANBusListener);
        } catch (RemoteException e2) {
        }
    }

    public void b(CANBusListener cANBusListener) {
        if (SystemProperties.get("ro.kernel.qemu").equals(UploadService.a)) {
            this.X = true;
            return;
        }
        if (this.V == null) {
            IBinder service = ServiceManager.getService(ContextHelper.g);
            if (service == null) {
                throw new RuntimeException("Canbus service not available!");
            }
            this.V = ICANBusService.Stub.a(service);
        }
        try {
            this.V.b(cANBusListener);
        } catch (RemoteException e2) {
        }
    }

    public long a() {
        if (this.X) {
            return a;
        }
        try {
            return this.V.a();
        } catch (RemoteException e2) {
            Log.e(Y, "CanBusManagerService died, relaunch!");
            J();
            return a;
        }
    }

    public int b() {
        return (int) a();
    }

    public DoorStatus c() {
        if (this.X) {
            return null;
        }
        try {
            return this.V.b();
        } catch (RemoteException e2) {
            Log.e(Y, "CanBusManagerService died, relaunch!");
            J();
            return null;
        }
    }

    public LightStatus d() {
        if (this.X) {
            return null;
        }
        try {
            return this.V.c();
        } catch (RemoteException e2) {
            Log.e(Y, "CanBusManagerService died, relaunch!");
            J();
            return null;
        }
    }

    public GearStatus e() {
        if (this.X) {
            return null;
        }
        try {
            return this.V.d();
        } catch (RemoteException e2) {
            Log.e(Y, "CanBusManagerService died, relaunch!");
            J();
            return null;
        }
    }

    public int f() {
        if (this.X) {
            return Integer.MIN_VALUE;
        }
        try {
            return this.V.C();
        } catch (RemoteException e2) {
            Log.e(Y, "CanBusManagerService died, relaunch!");
            J();
            return Integer.MIN_VALUE;
        }
    }

    public int g() {
        if (this.X) {
            return Integer.MIN_VALUE;
        }
        try {
            return this.V.D();
        } catch (RemoteException e2) {
            Log.e(Y, "CanBusManagerService died, relaunch!");
            J();
            return Integer.MIN_VALUE;
        }
    }

    public long h() {
        if (this.X) {
            return a;
        }
        try {
            return this.V.y();
        } catch (RemoteException e2) {
            Log.e(Y, "CanBusManagerService died, relaunch!");
            J();
            return a;
        }
    }

    public TripInfo i() {
        if (this.X) {
            return null;
        }
        try {
            return this.V.z();
        } catch (RemoteException e2) {
            Log.e(Y, "CanBusManagerService died, relaunch!");
            J();
            return null;
        }
    }

    public TripInfo j() {
        if (this.X) {
            return null;
        }
        try {
            return this.V.A();
        } catch (RemoteException e2) {
            Log.e(Y, "CanBusManagerService died, relaunch!");
            J();
            return null;
        }
    }

    public WindowStatus k() {
        if (this.X) {
            return null;
        }
        try {
            return this.V.B();
        } catch (RemoteException e2) {
            Log.e(Y, "CanBusManagerService died, relaunch!");
            J();
            return null;
        }
    }

    public WheelSpeed l() {
        if (this.X) {
            return null;
        }
        try {
            return this.V.e();
        } catch (RemoteException e2) {
            Log.e(Y, "CanBusManagerService died, relaunch!");
            J();
            return null;
        }
    }

    public FuelLevel m() {
        if (this.X) {
            return null;
        }
        try {
            return this.V.f();
        } catch (RemoteException e2) {
            Log.e(Y, "CanBusManagerService died, relaunch!");
            J();
            return null;
        }
    }

    public WheelCount n() {
        if (this.X) {
            return null;
        }
        try {
            return this.V.g();
        } catch (RemoteException e2) {
            Log.e(Y, "CanBusManagerService died, relaunch!");
            J();
            return null;
        }
    }

    public int o() {
        if (this.X) {
            return Integer.MIN_VALUE;
        }
        try {
            return this.V.h();
        } catch (RemoteException e2) {
            Log.e(Y, "CanBusManagerService died, relaunch!");
            J();
            return Integer.MIN_VALUE;
        }
    }

    public BrakePadStatus p() {
        if (this.X) {
            return null;
        }
        try {
            return this.V.i();
        } catch (RemoteException e2) {
            Log.e(Y, "CanBusManagerService died, relaunch!");
            J();
            return null;
        }
    }

    public int q() {
        if (this.X) {
            return Integer.MIN_VALUE;
        }
        try {
            return this.V.j();
        } catch (RemoteException e2) {
            Log.e(Y, "CanBusManagerService died, relaunch!");
            J();
            return Integer.MIN_VALUE;
        }
    }

    public int r() {
        if (this.X) {
            return Integer.MIN_VALUE;
        }
        try {
            return this.V.k();
        } catch (RemoteException e2) {
            Log.e(Y, "CanBusManagerService died, relaunch!");
            J();
            return Integer.MIN_VALUE;
        }
    }

    public int s() {
        if (this.X) {
            return Integer.MIN_VALUE;
        }
        try {
            return this.V.m();
        } catch (RemoteException e2) {
            Log.e(Y, "CanBusManagerService died, relaunch!");
            J();
            return Integer.MIN_VALUE;
        }
    }

    public int t() {
        if (this.X) {
            return Integer.MIN_VALUE;
        }
        try {
            return this.V.l();
        } catch (RemoteException e2) {
            Log.e(Y, "CanBusManagerService died, relaunch!");
            J();
            return Integer.MIN_VALUE;
        }
    }

    public int u() {
        return s();
    }

    public int v() {
        if (this.X) {
            return Integer.MIN_VALUE;
        }
        try {
            return this.V.n();
        } catch (RemoteException e2) {
            Log.e(Y, "CanBusManagerService died, relaunch!");
            J();
            return Integer.MIN_VALUE;
        }
    }

    public BatteryState w() {
        if (this.X) {
            return null;
        }
        try {
            return this.V.o();
        } catch (RemoteException e2) {
            Log.e(Y, "CanBusManagerService died, relaunch!");
            J();
            return null;
        }
    }

    public Seatbelt x() {
        if (this.X) {
            return null;
        }
        try {
            return this.V.p();
        } catch (RemoteException e2) {
            Log.e(Y, "CanBusManagerService died, relaunch!");
            J();
            return null;
        }
    }

    public int y() {
        if (this.X) {
            return Integer.MIN_VALUE;
        }
        try {
            return this.V.q();
        } catch (RemoteException e2) {
            Log.e(Y, "CanBusManagerService died, relaunch!");
            J();
            return Integer.MIN_VALUE;
        }
    }

    public VehicleIO z() {
        if (this.X) {
            return null;
        }
        try {
            return this.V.r();
        } catch (RemoteException e2) {
            Log.e(Y, "CanBusManagerService died, relaunch!");
            J();
            return null;
        }
    }

    public long A() {
        if (this.X) {
            return a;
        }
        try {
            return this.V.s();
        } catch (RemoteException e2) {
            Log.e(Y, "CanBusManagerService died, relaunch!");
            J();
            return a;
        }
    }

    public int B() {
        return (int) A();
    }

    public int C() {
        if (this.X) {
            return Integer.MIN_VALUE;
        }
        try {
            return this.V.t();
        } catch (RemoteException e2) {
            Log.e(Y, "CanBusManagerService died, relaunch!");
            J();
            return Integer.MIN_VALUE;
        }
    }

    public int D() {
        if (this.X) {
            return Integer.MIN_VALUE;
        }
        try {
            return this.V.u();
        } catch (RemoteException e2) {
            Log.e(Y, "CanBusManagerService died, relaunch!");
            J();
            return Integer.MIN_VALUE;
        }
    }

    public int E() {
        if (this.X) {
            return Integer.MIN_VALUE;
        }
        try {
            return this.V.v();
        } catch (RemoteException e2) {
            Log.e(Y, "CanBusManagerService died, relaunch!");
            J();
            return Integer.MIN_VALUE;
        }
    }

    public void a(int i2, String str) {
        if (!this.X) {
            try {
                this.V.a(i2, str);
            } catch (RemoteException e2) {
                Log.e(Y, "CanBusManagerService died, relaunch!");
                J();
            }
        }
    }

    public boolean F() {
        if (this.X) {
            return true;
        }
        try {
            return this.V.G();
        } catch (RemoteException e2) {
            Log.e(Y, "CanBusManagerService died, relaunch!");
            J();
            return false;
        }
    }

    public boolean G() {
        if (this.X) {
            return false;
        }
        try {
            return this.V.H();
        } catch (RemoteException e2) {
            Log.e(Y, "CanBusManagerService died, relaunch!");
            J();
            return false;
        }
    }

    public boolean H() {
        if (this.X) {
            return false;
        }
        try {
            return this.V.I();
        } catch (RemoteException e2) {
            Log.e(Y, "CanBusManagerService died, relaunch!");
            J();
            return false;
        }
    }

    public boolean I() {
        try {
            return this.V.J();
        } catch (RemoteException e2) {
            Log.e(Y, "CanBusManagerService died, relaunch!");
            J();
            return false;
        }
    }

    public boolean a(int i2, int i3) {
        try {
            return this.V.a(i2, i3);
        } catch (RemoteException e2) {
            Log.e(Y, "CanBusManagerService died, relaunch!");
            J();
            return false;
        }
    }
}
