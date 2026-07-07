package ecarx.bluetooth;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import ecarx.bluetooth.IBluetoothManagerCallback;

/* JADX INFO: loaded from: classes.dex */
public final class BluetoothDevice implements Parcelable {
    public static final int A = 0;
    public static final int B = 1;
    public static final int C = 2;
    public static final int D = 4;
    public static final int E = 8;
    public static final int F = 16;
    public static final int G = 32;
    public static final int H = 64;
    public static final int I = 128;
    public static final int J = 256;
    public static final int K = 512;
    public static final int L = 0;
    public static final int M = 1;
    public static final int N = 2;
    public static final int O = 4;
    public static final int P = 8;
    private static final String R = "ECarXBluetoothDevice";
    private static final boolean S = false;
    private static IBluetooth T = null;
    public static final int a = Integer.MIN_VALUE;
    public static final String b = "ecarx.bluetooth.device.action.FOUND";
    public static final String c = "ecarx.bluetooth.device.action.PAIRED";
    public static final String d = "ecarx.bluetooth.device.extra.PAIRED_STATUS";
    public static final int e = -1;
    public static final int f = 0;
    public static final int g = 1;
    public static final int h = 2;
    public static final int i = 3;
    public static final String j = "ecarx.bluetooth.device.action.DISAPPEARED";
    public static final String k = "ecarx.bluetooth.device.action.PROFILE_CHANGED";
    public static final String l = "ecarx.bluetooth.device.action.NAME_CHANGED";
    public static final String m = "ecarx.bluetooth.device.action.BOND_STATE_CHANGED";
    public static final String n = "ecarx.bluetooth.device.extra.DEVICE";
    public static final String o = "ecarx.bluetooth.device.extra.NAME";
    public static final String p = "ecarx.bluetooth.device.extra.CATEGORY";
    public static final String q = "ecarx.bluetooth.device.extra.profile";
    public static final String r = "ecarx.bluetooth.device.extra.BOND_STATE";
    public static final String s = "ecarx.bluetooth.device.extra.PREVIOUS_BOND_STATE";
    public static final int t = 10;
    public static final int u = 11;
    public static final int v = 12;
    public static final int w = 0;
    public static final int x = 1;
    public static final int y = 2;
    public static final int z = 3;
    private final String U;
    static IBluetoothManagerCallback Q = new IBluetoothManagerCallback.Stub() { // from class: ecarx.bluetooth.BluetoothDevice.1
        @Override // ecarx.bluetooth.IBluetoothManagerCallback
        public void a(IBluetooth iBluetooth) throws RemoteException {
            synchronized (BluetoothDevice.class) {
                IBluetooth unused = BluetoothDevice.T = iBluetooth;
            }
        }

        @Override // ecarx.bluetooth.IBluetoothManagerCallback
        public void a() throws RemoteException {
            synchronized (BluetoothDevice.class) {
                IBluetooth unused = BluetoothDevice.T = null;
            }
        }
    };
    public static final Parcelable.Creator<BluetoothDevice> CREATOR = new Parcelable.Creator<BluetoothDevice>() { // from class: ecarx.bluetooth.BluetoothDevice.2
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BluetoothDevice createFromParcel(Parcel parcel) {
            return new BluetoothDevice(parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BluetoothDevice[] newArray(int i2) {
            return new BluetoothDevice[i2];
        }
    };

    public static final String a(int i2) {
        switch (i2) {
            case 10:
                return i2 + " - BOND_NONE";
            case 11:
                return i2 + " - BOND_BONDING";
            case 12:
                return i2 + " - BOND_BONDED";
            default:
                return "unknown bond state : " + i2;
        }
    }

    public String b(int i2) {
        StringBuffer stringBuffer = new StringBuffer("");
        stringBuffer.append(" getProfileString === ");
        if ((i2 & 2) > 0) {
            stringBuffer.append(" HFP");
        }
        if ((i2 & 4) > 0) {
            stringBuffer.append(" A2DP");
        }
        if ((i2 & 32) > 0) {
            stringBuffer.append(" AVRCP");
        }
        if ((i2 & 128) > 0) {
            stringBuffer.append(" MAP");
        }
        if ((i2 & 256) > 0) {
            stringBuffer.append(" AVRCP 13");
        }
        if ((i2 & 512) > 0) {
            stringBuffer.append(" AVRCP 14");
        }
        return stringBuffer.toString();
    }

    static IBluetooth a() {
        synchronized (BluetoothDevice.class) {
            if (T == null) {
                T = BluetoothAdapter.a().a(Q);
            }
        }
        return T;
    }

    BluetoothDevice(String str) {
        a();
        if (!BluetoothAdapter.d(str)) {
            throw new IllegalArgumentException(str + " is not a valid Bluetooth address");
        }
        this.U = str;
    }

    public boolean equals(Object obj) {
        if (obj instanceof BluetoothDevice) {
            return this.U.equals(((BluetoothDevice) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return this.U.hashCode();
    }

    public String toString() {
        return this.U;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.U);
    }

    public String b() {
        return this.U;
    }

    public String c() {
        if (T == null) {
            Log.e(R, "BT not enabled. Cannot get Remote Device name");
            return null;
        }
        try {
            return T.g(this);
        } catch (RemoteException e2) {
            Log.e(R, "", e2);
            return null;
        }
    }

    public int d() {
        if (T == null) {
            Log.e(R, "BT not enabled. Cannot get Remote Device type");
            return 0;
        }
        try {
            return T.h(this);
        } catch (RemoteException e2) {
            Log.e(R, "", e2);
            return 0;
        }
    }

    public int e() {
        if (T == null) {
            Log.e(R, "BT not enabled. Cannot get Remote Device Alias");
            return 0;
        }
        try {
            return T.i(this);
        } catch (RemoteException e2) {
            Log.e(R, "", e2);
            return 0;
        }
    }

    public boolean f() {
        if (T == null) {
            Log.e(R, "BT not enabled. Cannot create bond to Remote Device");
            return false;
        }
        try {
            return T.a(this);
        } catch (RemoteException e2) {
            Log.e(R, "", e2);
            return false;
        }
    }

    public boolean g() {
        if (T == null) {
            Log.e(R, "BT not enabled. Cannot remove Remote Device bond");
            return false;
        }
        try {
            return T.b(this);
        } catch (RemoteException e2) {
            Log.e(R, "", e2);
            return false;
        }
    }

    public int h() {
        if (T == null) {
            Log.e(R, "BT not enabled. Cannot get bond state");
            return 10;
        }
        try {
            return T.d(this);
        } catch (RemoteException e2) {
            Log.e(R, "", e2);
            return 10;
        } catch (NullPointerException e3) {
            Log.e(R, "NullPointerException for getBondState() of device (" + b() + ")", e3);
            return 10;
        }
    }

    public boolean i() {
        if (T == null) {
            Log.e(R, "BT not enabled. Cannot connect all profiles from Remote Device");
            return false;
        }
        try {
            return T.e(this);
        } catch (RemoteException e2) {
            Log.e(R, "", e2);
            return false;
        }
    }

    public boolean j() {
        if (T == null) {
            Log.e(R, "BT not enabled. Cannot disconnect all profiles from Remote Device");
            return false;
        }
        try {
            return T.f(this);
        } catch (RemoteException e2) {
            Log.e(R, "", e2);
            return false;
        }
    }
}
