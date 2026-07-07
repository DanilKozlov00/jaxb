package ecarx.bluetooth;

import android.content.Context;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class ECarXBluetoothA2dpSink {
    public static final String a = "ecarx.bluetooth.a2dpsink.action.SINK_STATE_CHANGED";
    public static final int b = 0;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    public static final int f = 4;
    public static final int g = 1000;
    public static final int h = 100;
    public static final int i = 0;
    public static final int j = -1;
    public static final String k = "ecarx.bluetooth.a2dp.extra.SINK_STATE";
    public static final String l = "ecarx.bluetooth.a2dp.extra.PREVIOUS_SINK_STATE";
    private static final String m = ECarXBluetoothA2dpSink.class.getSimpleName();
    private ECarXBluetoothA2dpSupport n;

    public interface ServiceListener {
        void a();

        void b();
    }

    public ECarXBluetoothA2dpSink(Context context, ServiceListener serviceListener) {
        this.n = ECarXBluetoothA2dpSupport.a(context);
    }

    public synchronized void a() {
        this.n.c();
    }

    public BluetoothDevice b() {
        if (this.n == null) {
            return null;
        }
        return this.n.d();
    }

    public int a(BluetoothDevice bluetoothDevice) {
        if (this.n == null) {
            return 0;
        }
        return this.n.a(bluetoothDevice);
    }

    public boolean b(BluetoothDevice bluetoothDevice) {
        int iA = a(bluetoothDevice);
        return iA == 2 || iA == 4;
    }

    public boolean c(BluetoothDevice bluetoothDevice) {
        if (this.n != null) {
            return this.n.b(bluetoothDevice);
        }
        if (this.n == null) {
            Log.w(m, "Proxy not attached to service");
        }
        return false;
    }

    public boolean d(BluetoothDevice bluetoothDevice) {
        if (this.n != null) {
            return this.n.c(bluetoothDevice);
        }
        if (this.n == null) {
            Log.w(m, "Proxy not attached to service");
        }
        return false;
    }

    public int e(BluetoothDevice bluetoothDevice) {
        return this.n.d(bluetoothDevice);
    }

    public boolean a(int i2) {
        return this.n.a(i2);
    }

    public boolean c() {
        return this.n.f();
    }

    public boolean d() {
        Log.d(m, "isA2dpPlaying --- ");
        BluetoothDevice bluetoothDeviceB = b();
        if (bluetoothDeviceB != null && this.n != null) {
            return this.n.e(bluetoothDeviceB);
        }
        Log.d(m, "isA2dpPlaying --- current devices is null, return false;");
        return false;
    }

    public void e() {
        Log.w(m, "audioEnable");
        if (this.n == null) {
            Log.w(m, "Proxy not attached to service");
        } else {
            this.n.g();
        }
    }

    public void f() {
        Log.w(m, "audioDisable");
        if (this.n == null) {
            Log.w(m, "Proxy not attached to service");
        } else {
            this.n.h();
        }
    }
}
