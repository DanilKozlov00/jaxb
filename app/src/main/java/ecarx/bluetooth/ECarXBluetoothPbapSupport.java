package ecarx.bluetooth;

import android.content.Context;
import android.util.Log;
import ecarx.bluetooth.BluetoothPbapClient;
import ecarx.bluetooth.BluetoothProfile;

/* JADX INFO: loaded from: classes.dex */
public class ECarXBluetoothPbapSupport implements BluetoothPbapClient.EventListener, BluetoothProfile.ServiceListener {
    private static final String a = "BluetoothSupport";
    private static ECarXBluetoothPbapSupport b;
    private BluetoothPbapClient c;
    private Callback d;

    public interface Callback {
        void a(int i);

        void a(BluetoothCallLog bluetoothCallLog);

        void a(BluetoothContact bluetoothContact);

        void a(BluetoothPbapClient.EventListener.SyncState syncState, BluetoothPbapClient.EventListener.SyncState syncState2);

        void a(boolean z);

        void b(int i);
    }

    private ECarXBluetoothPbapSupport(Context context) {
        BluetoothAdapter.a().a(context, this, 6);
    }

    public static ECarXBluetoothPbapSupport a(Context context) {
        if (b == null) {
            b = new ECarXBluetoothPbapSupport(context);
        }
        return b;
    }

    public void a(Callback callback) {
        this.d = callback;
    }

    @Override // ecarx.bluetooth.BluetoothProfile.ServiceListener
    public void a(int i, BluetoothProfile bluetoothProfile) {
        Log.d(a, "onServiceConnected");
        this.c = (BluetoothPbapClient) bluetoothProfile;
        this.c.a(this);
    }

    @Override // ecarx.bluetooth.BluetoothProfile.ServiceListener
    public void c(int i) {
        Log.d(a, "onServiceDisconnected");
        if (this.c != null) {
            this.c.b(this);
        }
        this.c = null;
    }

    @Override // ecarx.bluetooth.BluetoothPbapClient.EventListener
    public void b(int i) {
        if (this.d != null) {
            this.d.b(i);
        }
    }

    @Override // ecarx.bluetooth.BluetoothPbapClient.EventListener
    public void a(BluetoothCallLog bluetoothCallLog) {
        if (this.d != null) {
            this.d.a(bluetoothCallLog);
        }
    }

    @Override // ecarx.bluetooth.BluetoothPbapClient.EventListener
    public void a(int i) {
        if (this.d != null) {
            this.d.a(i);
        }
    }

    @Override // ecarx.bluetooth.BluetoothPbapClient.EventListener
    public void a(BluetoothContact bluetoothContact) {
        if (this.d != null) {
            this.d.a(bluetoothContact);
        }
    }

    @Override // ecarx.bluetooth.BluetoothPbapClient.EventListener
    public void a(BluetoothPbapClient.EventListener.SyncState syncState, BluetoothPbapClient.EventListener.SyncState syncState2) {
        if (this.d != null) {
            this.d.a(syncState, syncState2);
        }
    }

    @Override // ecarx.bluetooth.BluetoothPbapClient.EventListener
    public void a(boolean z) {
        Log.d(a, "onContactCleanDatabase 0");
        if (this.d != null) {
            Log.d(a, "onContactCleanDatabase 1");
            this.d.a(z);
        }
    }

    public boolean d(int i) {
        if (this.c != null) {
            return this.c.a(i);
        }
        return false;
    }

    @Deprecated
    public boolean a() {
        if (this.c != null) {
            return this.c.d();
        }
        return false;
    }

    public boolean b() {
        if (this.c != null) {
            return this.c.e();
        }
        return false;
    }

    public boolean e(int i) {
        if (this.c != null) {
            return this.c.b(i);
        }
        return false;
    }

    public boolean c() {
        if (this.c != null) {
            return this.c.f();
        }
        return false;
    }

    public int d() {
        if (this.c != null) {
            return this.c.g();
        }
        return 0;
    }

    public boolean e() {
        Log.d(a, "reqPbapCleanDatabase");
        if (this.c != null) {
            return this.c.i();
        }
        return false;
    }

    public boolean f() {
        if (this.c != null) {
            return this.c.h();
        }
        return false;
    }
}
