package ecarx.bluetooth;

import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.util.Log;
import android.util.Pair;
import ecarx.app.ContextHelper;
import ecarx.bluetooth.BluetoothProfile;
import ecarx.bluetooth.IBluetoothManager;
import ecarx.bluetooth.IBluetoothManagerCallback;
import ecarx.bluetooth.IBluetoothStateChangeCallback;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class BluetoothAdapter {
    public static final int A = 2;
    public static final int B = 3;
    public static final int C = 0;
    public static final int D = 1;
    public static final int E = 2;
    public static final int F = 3;
    public static final int G = 4;
    private static final String H = "ECarXBluetoothAdapter";
    private static final boolean I = true;
    private static final boolean J = true;
    private static final String K = "ecarx.bluetooth.adapter.extra.PREVIOUS_SCAN_MODE";
    private static final int L = 17;
    private static BluetoothAdapter M = null;
    public static final int a = Integer.MIN_VALUE;
    public static final String b = "ecarx.bluetooth.adapter.action.STATE_CHANGED";
    public static final String c = "ecarx.bluetooth.adapter.extra.STATE";
    public static final String d = "ecarx.bluetooth.adapter.extra.PREVIOUS_STATE";
    public static final String e = "00:00:00:00:00:00";
    public static final int f = 10;
    public static final int g = 11;
    public static final int h = 12;
    public static final int i = 13;
    public static final String j = "ecarx.bluetooth.adapter.action.REQUEST_ENABLE";
    public static final String k = "ecarx.bluetooth.adapter.action.SCAN_MODE_CHANGED";
    public static final String l = "ecarx.bluetooth.adapter.extra.SCAN_MODE";
    public static final int m = 20;
    public static final int n = 21;
    public static final int o = 23;
    public static final String p = "ecarx.bluetooth.adapter.action.DISCOVERY_STARTED";
    public static final String q = "ecarx.bluetooth.adapter.action.DISCOVERY_FINISHED";
    public static final String r = "ecarx.bluetooth.adapter.action.OUT_RANGE_AUTO_CONNECT_ENABLE";
    public static final String s = "ecarx.bluetooth.adapter.action.OUT_RANGE_AUTO_CONNECT_DISABLE";
    public static final String t = "ecarx.bluetooth.adapter.action.LOCAL_NAME_CHANGED";
    public static final String u = "ecarx.bluetooth.adapter.extra.LOCAL_NAME";
    public static final String v = "ecarx.bluetooth.adapter.action.CONNECTION_STATE_CHANGED";
    public static final String w = "ecarx.bluetooth.adapter.extra.CONNECTION_STATE";
    public static final String x = "ecarx.bluetooth.adapter.extra.PREVIOUS_CONNECTION_STATE";
    public static final int y = 0;
    public static final int z = 1;
    private final IBluetoothManager N;
    private IBluetooth O;
    private final IBluetoothManagerCallback P = new IBluetoothManagerCallback.Stub() { // from class: ecarx.bluetooth.BluetoothAdapter.1
        @Override // ecarx.bluetooth.IBluetoothManagerCallback
        public void a(IBluetooth iBluetooth) {
            Log.d(BluetoothAdapter.H, "onBluetoothServiceUp: " + iBluetooth);
            synchronized (BluetoothAdapter.this.P) {
                BluetoothAdapter.this.O = iBluetooth;
                for (IBluetoothManagerCallback iBluetoothManagerCallback : BluetoothAdapter.this.Q) {
                    if (iBluetoothManagerCallback != null) {
                        try {
                            iBluetoothManagerCallback.a(iBluetooth);
                        } catch (Exception e2) {
                            Log.e(BluetoothAdapter.H, "", e2);
                        }
                    } else {
                        Log.d(BluetoothAdapter.H, "onBluetoothServiceUp: cb is null!!!");
                    }
                }
            }
        }

        @Override // ecarx.bluetooth.IBluetoothManagerCallback
        public void a() {
            Log.d(BluetoothAdapter.H, "onBluetoothServiceDown: " + BluetoothAdapter.this.O);
            synchronized (BluetoothAdapter.this.P) {
                BluetoothAdapter.this.O = null;
                for (IBluetoothManagerCallback iBluetoothManagerCallback : BluetoothAdapter.this.Q) {
                    if (iBluetoothManagerCallback != null) {
                        try {
                            iBluetoothManagerCallback.a();
                        } catch (Exception e2) {
                            Log.e(BluetoothAdapter.H, "", e2);
                        }
                    } else {
                        Log.d(BluetoothAdapter.H, "onBluetoothServiceDown: cb is null!!!");
                    }
                }
            }
        }
    };
    private ArrayList<IBluetoothManagerCallback> Q = new ArrayList<>();

    public interface BluetoothStateChangeCallback {
        void a(boolean z);
    }

    public static synchronized BluetoothAdapter a() {
        if (M == null) {
            IBinder service = ServiceManager.getService(ContextHelper.a);
            if (service != null) {
                M = new BluetoothAdapter(IBluetoothManager.Stub.a(service));
            } else {
                Log.e(H, "Bluetooth binder is null");
            }
        }
        return M;
    }

    BluetoothAdapter(IBluetoothManager iBluetoothManager) {
        if (iBluetoothManager == null) {
            throw new IllegalArgumentException("bluetooth manager service is null");
        }
        try {
            this.O = iBluetoothManager.a(this.P);
        } catch (RemoteException e2) {
            Log.e(H, "", e2);
        }
        this.N = iBluetoothManager;
    }

    public boolean b() {
        try {
        } catch (RemoteException e2) {
            Log.e(H, "", e2);
        }
        synchronized (this.P) {
            if (this.O != null) {
                return this.O.f();
            }
            return false;
        }
    }

    public BluetoothDevice a(String str) {
        return new BluetoothDevice(str);
    }

    public BluetoothDevice a(byte[] bArr) {
        if (bArr == null || bArr.length != 6) {
            throw new IllegalArgumentException("Bluetooth address must have 6 bytes");
        }
        return new BluetoothDevice(String.format("%02X:%02X:%02X:%02X:%02X:%02X", Byte.valueOf(bArr[0]), Byte.valueOf(bArr[1]), Byte.valueOf(bArr[2]), Byte.valueOf(bArr[3]), Byte.valueOf(bArr[4]), Byte.valueOf(bArr[5])));
    }

    public boolean c() {
        try {
        } catch (RemoteException e2) {
            Log.e(H, "", e2);
        }
        synchronized (this.P) {
            if (this.O != null) {
                return this.O.a();
            }
            return false;
        }
    }

    public int d() {
        try {
        } catch (RemoteException e2) {
            Log.e(H, "", e2);
        }
        synchronized (this.P) {
            if (this.O != null) {
                int iB = this.O.b();
                Log.d(H, "" + hashCode() + ": getState(). Returning " + iB);
                return iB;
            }
            Log.d(H, "" + hashCode() + ": getState() :  mService = null. Returning STATE_OFF");
            return 10;
        }
    }

    public boolean e() {
        if (c()) {
            Log.d(H, "enable(): BT is already enabled..!");
            return true;
        }
        try {
            return this.N.b();
        } catch (RemoteException e2) {
            Log.e(H, "", e2);
            return false;
        }
    }

    public boolean f() {
        try {
            return this.N.a(true);
        } catch (RemoteException e2) {
            Log.e(H, "", e2);
            return false;
        }
    }

    public boolean a(boolean z2) {
        try {
            return this.N.a(z2);
        } catch (RemoteException e2) {
            Log.e(H, "", e2);
            return false;
        }
    }

    public String g() {
        try {
            return this.N.d();
        } catch (RemoteException e2) {
            Log.e(H, "", e2);
            return null;
        }
    }

    public String h() {
        try {
            return this.N.e();
        } catch (RemoteException e2) {
            Log.e(H, "", e2);
            return null;
        }
    }

    public boolean b(String str) {
        boolean zA = false;
        if (d() == 12) {
            try {
                synchronized (this.P) {
                    if (this.O != null) {
                        zA = this.O.a(str);
                    }
                }
            } catch (RemoteException e2) {
                Log.e(H, "", e2);
            }
        }
        return zA;
    }

    public int i() {
        int i2 = 20;
        if (d() == 12) {
            try {
                synchronized (this.P) {
                    if (this.O != null) {
                        i2 = this.O.i();
                    }
                }
            } catch (RemoteException e2) {
                Log.e(H, "", e2);
            }
        }
        return i2;
    }

    public boolean a(int i2, int i3) {
        boolean zA = false;
        if (d() == 12) {
            try {
                synchronized (this.P) {
                    if (this.O != null) {
                        zA = this.O.a(i2, i3);
                    }
                }
            } catch (RemoteException e2) {
                Log.e(H, "", e2);
            }
        }
        return zA;
    }

    public boolean a(int i2) {
        if (d() != 12) {
            return false;
        }
        return a(i2, j());
    }

    public int j() {
        int iJ = -1;
        if (d() == 12) {
            try {
                synchronized (this.P) {
                    if (this.O != null) {
                        iJ = this.O.j();
                    }
                }
            } catch (RemoteException e2) {
                Log.e(H, "", e2);
            }
        }
        return iJ;
    }

    public void b(int i2) {
        if (d() == 12) {
            try {
                synchronized (this.P) {
                    if (this.O != null) {
                        this.O.a(i2);
                    }
                }
            } catch (RemoteException e2) {
                Log.e(H, "", e2);
            }
        }
    }

    private void e(String str) {
        if (d() == 12) {
            try {
                synchronized (this.P) {
                    if (this.O != null) {
                        this.O.b(str);
                    }
                }
            } catch (RemoteException e2) {
                Log.e(H, "", e2);
            }
        }
    }

    public boolean k() {
        boolean zK = false;
        if (d() == 12) {
            try {
                synchronized (this.P) {
                    if (this.O != null) {
                        zK = this.O.k();
                    }
                }
            } catch (RemoteException e2) {
                Log.e(H, "", e2);
            }
        }
        return zK;
    }

    public boolean l() {
        boolean zL = false;
        if (d() == 12) {
            try {
                synchronized (this.P) {
                    if (this.O != null) {
                        zL = this.O.l();
                    }
                }
            } catch (RemoteException e2) {
                Log.e(H, "", e2);
            }
        }
        return zL;
    }

    public boolean m() {
        boolean zM = false;
        if (d() == 12) {
            try {
                synchronized (this.P) {
                    if (this.O != null) {
                        zM = this.O.m();
                    }
                }
            } catch (RemoteException e2) {
                Log.e(H, "", e2);
            }
        }
        return zM;
    }

    public Set<BluetoothDevice> n() {
        Set<BluetoothDevice> setA;
        if (d() != 12) {
            return a(new BluetoothDevice[0]);
        }
        try {
            synchronized (this.P) {
                setA = this.O != null ? a(this.O.o()) : a(new BluetoothDevice[0]);
            }
            return setA;
        } catch (RemoteException e2) {
            Log.e(H, "", e2);
            return null;
        }
    }

    public boolean o() {
        boolean zP = false;
        if (d() == 12) {
            try {
                synchronized (this.P) {
                    if (this.O != null) {
                        zP = this.O.p();
                    }
                }
            } catch (RemoteException e2) {
                Log.e(H, "fetchBondedDevices :", e2);
            }
        }
        return zP;
    }

    public String c(String str) {
        String strC = null;
        if (d() == 12) {
            try {
                synchronized (this.P) {
                    if (this.O != null) {
                        strC = this.O.c(str);
                    }
                }
            } catch (RemoteException e2) {
                Log.e(H, "getBtRemoteDeviceName :", e2);
            }
        }
        return strC;
    }

    public boolean a(BluetoothDevice bluetoothDevice) {
        boolean zC = false;
        if (d() == 12) {
            try {
                synchronized (this.P) {
                    if (this.O != null) {
                        zC = this.O.c(bluetoothDevice);
                    }
                }
            } catch (RemoteException e2) {
                Log.e(H, "removeBond :", e2);
            }
        }
        return zC;
    }

    public int p() {
        int iN = 0;
        if (d() == 12) {
            try {
                synchronized (this.P) {
                    if (this.O != null) {
                        iN = this.O.n();
                    }
                }
            } catch (RemoteException e2) {
                Log.e(H, "getConnectionState:", e2);
            }
        }
        return iN;
    }

    public int c(int i2) {
        int iB = 0;
        if (d() == 12) {
            try {
                synchronized (this.P) {
                    if (this.O != null) {
                        iB = this.O.b(i2);
                    }
                }
            } catch (RemoteException e2) {
                Log.e(H, "getProfileConnectionState:", e2);
            }
        }
        return iB;
    }

    public String d(int i2) {
        if (d() != 12) {
            return e;
        }
        try {
        } catch (RemoteException e2) {
            Log.e(H, "getProfileConnectionAddress:", e2);
        }
        synchronized (this.P) {
            if (this.O != null) {
                return this.O.c(i2);
            }
            return e;
        }
    }

    public Pair<byte[], byte[]> q() {
        if (d() != 12) {
        }
        return null;
    }

    public boolean a(Context context, BluetoothProfile.ServiceListener serviceListener, int i2) {
        if (context == null || serviceListener == null) {
            return false;
        }
        if (i2 == 1) {
            new BluetoothHeadset(context, serviceListener);
            return true;
        }
        if (i2 == 2) {
            new BluetoothA2dp(context, serviceListener);
            return true;
        }
        if (i2 != 6) {
            return false;
        }
        new BluetoothPbapClient(context, serviceListener);
        return true;
    }

    public void a(int i2, BluetoothProfile bluetoothProfile) {
        if (bluetoothProfile != null) {
            switch (i2) {
                case 1:
                    ((BluetoothHeadset) bluetoothProfile).a();
                    break;
                case 2:
                    ((BluetoothA2dp) bluetoothProfile).a();
                    break;
                case 6:
                    ((BluetoothPbapClient) bluetoothProfile).a();
                    break;
            }
        }
    }

    public boolean r() {
        if (c()) {
            Log.d(H, "enableNoAutoConnect(): BT is already enabled..!");
            return true;
        }
        try {
            return this.N.c();
        } catch (RemoteException e2) {
            Log.e(H, "", e2);
            return false;
        }
    }

    public boolean a(boolean z2, BluetoothStateChangeCallback bluetoothStateChangeCallback) {
        if (bluetoothStateChangeCallback == null) {
        }
        return false;
    }

    public class StateChangeCallbackWrapper extends IBluetoothStateChangeCallback.Stub {
        private BluetoothStateChangeCallback c;

        StateChangeCallbackWrapper(BluetoothStateChangeCallback bluetoothStateChangeCallback) {
            this.c = bluetoothStateChangeCallback;
        }

        @Override // ecarx.bluetooth.IBluetoothStateChangeCallback
        public void a(boolean z) {
            this.c.a(z);
        }
    }

    private Set<BluetoothDevice> a(BluetoothDevice[] bluetoothDeviceArr) {
        return Collections.unmodifiableSet(new HashSet(Arrays.asList(bluetoothDeviceArr)));
    }

    protected void finalize() throws Throwable {
        try {
            this.N.b(this.P);
        } catch (RemoteException e2) {
            Log.e(H, "", e2);
        } finally {
            super.finalize();
        }
    }

    public static boolean d(String str) {
        if (str == null || str.length() != 17) {
            return false;
        }
        for (int i2 = 0; i2 < 17; i2++) {
            char cCharAt = str.charAt(i2);
            switch (i2 % 3) {
                case 0:
                case 1:
                    if ((cCharAt < '0' || cCharAt > '9') && (cCharAt < 'A' || cCharAt > 'F')) {
                        return false;
                    }
                    break;
                    break;
                case 2:
                    if (cCharAt != ':') {
                        return false;
                    }
                    break;
                    break;
            }
        }
        return true;
    }

    IBluetoothManager s() {
        return this.N;
    }

    IBluetooth a(IBluetoothManagerCallback iBluetoothManagerCallback) {
        synchronized (this.P) {
            if (iBluetoothManagerCallback == null) {
                Log.w(H, "getBluetoothService() called with no BluetoothManagerCallback");
            } else if (!this.Q.contains(iBluetoothManagerCallback)) {
                this.Q.add(iBluetoothManagerCallback);
            }
        }
        return this.O;
    }

    void b(IBluetoothManagerCallback iBluetoothManagerCallback) {
        synchronized (this.P) {
            this.Q.remove(iBluetoothManagerCallback);
        }
    }
}
