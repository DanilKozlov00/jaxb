package ecarx.bluetooth;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import ecarx.bluetooth.IBluetoothPbap;
import ecarx.bluetooth.IBluetoothStateChangeCallback;

/* JADX INFO: loaded from: classes.dex */
public class BluetoothPbap {
    public static final String a = "ecarx.bluetooth.sync.action.SYNC_FINISHED";
    public static final String b = "ecarx.bluetooth.sync.action.SYNC_FAILED";
    public static final String c = "reason";
    public static final int d = 1;
    public static final int e = 2;
    public static final int f = 3;
    public static final int g = 4;
    public static final int h = 2;
    public static final int i = 3;
    public static final int j = 4;
    public static final int k = 7;
    public static final int l = 8;
    public static final int m = 9;
    public static final String n = "ecarx.bluetooth.pbap.intent.PBAP_STATE";
    public static final String o = "ecarx.bluetooth.pbap.intent.PBAP_PREVIOUS_STATE";
    public static final String p = "ecarx.bluetooth.pbap.intent.action.PBAP_STATE_CHANGED";
    public static final int q = -1;
    public static final int r = 0;
    public static final int s = 1;
    public static final int t = 2;
    public static final int u = 0;
    public static final int v = 1;
    public static final int w = 2;
    private static final String x = "BluetoothPbap";
    private static final boolean y = true;
    private static final boolean z = false;
    private IBluetoothPbap A;
    private final Context B;
    private ServiceListener C;
    private final IBluetoothStateChangeCallback E = new IBluetoothStateChangeCallback.Stub() { // from class: ecarx.bluetooth.BluetoothPbap.1
        @Override // ecarx.bluetooth.IBluetoothStateChangeCallback
        public void a(boolean z2) {
            Log.d(BluetoothPbap.x, "onBluetoothStateChange: up=" + z2);
            if (!z2) {
                synchronized (BluetoothPbap.this.F) {
                    try {
                        BluetoothPbap.this.A = null;
                        BluetoothPbap.this.B.unbindService(BluetoothPbap.this.F);
                    } catch (Exception e2) {
                        Log.e(BluetoothPbap.x, "", e2);
                    }
                }
                return;
            }
            synchronized (BluetoothPbap.this.F) {
                try {
                } catch (Exception e3) {
                    Log.e(BluetoothPbap.x, "", e3);
                }
                if (BluetoothPbap.this.A == null && !BluetoothPbap.this.B.bindService(new Intent(IBluetoothPbap.class.getName()), BluetoothPbap.this.F, 0)) {
                    Log.e(BluetoothPbap.x, "Could not bind to Bluetooth PBAP Service");
                }
            }
        }
    };
    private ServiceConnection F = new ServiceConnection() { // from class: ecarx.bluetooth.BluetoothPbap.2
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            BluetoothPbap.b("Proxy object connected");
            BluetoothPbap.this.A = IBluetoothPbap.Stub.a(iBinder);
            if (BluetoothPbap.this.C != null) {
                BluetoothPbap.this.C.a(BluetoothPbap.this);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            BluetoothPbap.b("Proxy object disconnected");
            BluetoothPbap.this.A = null;
            if (BluetoothPbap.this.C != null) {
                BluetoothPbap.this.C.a();
            }
        }
    };
    private BluetoothAdapter D = BluetoothAdapter.a();

    public interface ServiceListener {
        void a();

        void a(BluetoothPbap bluetoothPbap);
    }

    public BluetoothPbap(Context context, ServiceListener serviceListener) {
        this.B = context;
        this.C = serviceListener;
        IBluetoothManager iBluetoothManagerS = this.D.s();
        if (iBluetoothManagerS != null) {
            try {
                iBluetoothManagerS.a(this.E);
            } catch (RemoteException e2) {
                Log.e(x, "", e2);
            }
        }
        if (!context.bindService(new Intent(IBluetoothPbap.class.getName()), this.F, 0)) {
            Log.e(x, "Could not bind to Bluetooth Pbap Service");
        } else {
            Log.e(x, "Bind to Bluetooth BluetoothPbap Service...");
        }
    }

    protected void finalize() throws Throwable {
        try {
            a();
        } finally {
            super.finalize();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0011 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void a() {
        /*
            r4 = this;
            monitor-enter(r4)
            ecarx.bluetooth.BluetoothAdapter r0 = r4.D     // Catch: java.lang.Throwable -> L33
            ecarx.bluetooth.IBluetoothManager r0 = r0.s()     // Catch: java.lang.Throwable -> L33
            if (r0 == 0) goto Le
            ecarx.bluetooth.IBluetoothStateChangeCallback r1 = r4.E     // Catch: java.lang.Exception -> L28 java.lang.Throwable -> L33
            r0.b(r1)     // Catch: java.lang.Exception -> L28 java.lang.Throwable -> L33
        Le:
            android.content.ServiceConnection r1 = r4.F     // Catch: java.lang.Throwable -> L33
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L33
            ecarx.bluetooth.IBluetoothPbap r0 = r4.A     // Catch: java.lang.Throwable -> L41
            if (r0 == 0) goto L22
            r0 = 0
            r4.A = r0     // Catch: java.lang.Exception -> L36 java.lang.Throwable -> L41
            android.content.Context r0 = r4.B     // Catch: java.lang.Exception -> L36 java.lang.Throwable -> L41
            android.content.ServiceConnection r2 = r4.F     // Catch: java.lang.Exception -> L36 java.lang.Throwable -> L41
            r0.unbindService(r2)     // Catch: java.lang.Exception -> L36 java.lang.Throwable -> L41
            r0 = 0
            r4.F = r0     // Catch: java.lang.Exception -> L36 java.lang.Throwable -> L41
        L22:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L41
            r0 = 0
            r4.C = r0     // Catch: java.lang.Throwable -> L33
            monitor-exit(r4)
            return
        L28:
            r0 = move-exception
            java.lang.String r1 = "BluetoothPbap"
            java.lang.String r2 = ""
            android.util.Log.e(r1, r2, r0)     // Catch: java.lang.Throwable -> L33
            goto Le
        L33:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        L36:
            r0 = move-exception
            java.lang.String r2 = "BluetoothPbap"
            java.lang.String r3 = ""
            android.util.Log.e(r2, r3, r0)     // Catch: java.lang.Throwable -> L41
            goto L22
        L41:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L41
            throw r0     // Catch: java.lang.Throwable -> L33
        */
        throw new UnsupportedOperationException("Method not decompiled: ecarx.bluetooth.BluetoothPbap.a():void");
    }

    public int b() {
        if (this.A != null) {
            try {
                return this.A.a();
            } catch (RemoteException e2) {
                Log.e(x, e2.toString());
            }
        } else {
            Log.w(x, "Proxy not attached to service");
            b(Log.getStackTraceString(new Throwable()));
        }
        return -1;
    }

    public BluetoothDevice c() {
        if (this.A != null) {
            try {
                return this.A.b();
            } catch (RemoteException e2) {
                Log.e(x, e2.toString());
            }
        } else {
            Log.w(x, "Proxy not attached to service");
            b(Log.getStackTraceString(new Throwable()));
        }
        return null;
    }

    public boolean a(BluetoothDevice bluetoothDevice) {
        if (this.A != null) {
            try {
                return this.A.b(bluetoothDevice);
            } catch (RemoteException e2) {
                Log.e(x, e2.toString());
            }
        } else {
            Log.w(x, "Proxy not attached to service");
            b(Log.getStackTraceString(new Throwable()));
        }
        return false;
    }

    public boolean d() {
        b("disconnect()");
        if (this.A != null) {
            try {
                this.A.c();
                return true;
            } catch (RemoteException e2) {
                Log.e(x, e2.toString());
            }
        } else {
            Log.w(x, "Proxy not attached to service");
            b(Log.getStackTraceString(new Throwable()));
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(String str) {
        Log.d(x, str);
    }
}
