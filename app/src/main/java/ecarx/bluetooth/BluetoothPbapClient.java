package ecarx.bluetooth;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import ecarx.bluetooth.BluetoothProfile;
import ecarx.bluetooth.IBluetoothPbap;
import ecarx.bluetooth.IBluetoothPbapCallback;
import ecarx.bluetooth.IBluetoothStateChangeCallback;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class BluetoothPbapClient implements BluetoothProfile {
    public static final int A = 32768;
    public static final int B = 65536;
    public static final int C = 131072;
    public static final int D = 262144;
    public static final int E = 524288;
    public static final int F = 1048576;
    public static final int G = 2097152;
    public static final int H = 4194304;
    public static final int I = 8388608;
    public static final int J = 16777216;
    public static final int K = 33554432;
    public static final int L = 67108864;
    public static final int M = 134217728;
    public static final int N = 268435456;
    public static final int O = 1;
    public static final int P = 2;
    public static final int Q = 3;
    public static final int R = 4;
    public static final int S = 5;
    public static final int T = 6;
    public static final int U = 7;
    public static final int V = 8;
    public static final int W = 431;
    public static final String a = "ecarx.bluetooth.pbap.profile.action.CONNECTION_STATE_CHANGED";
    private static final String ar = "BluetoothPbapClient";
    private static final boolean as = true;
    private static final boolean at = false;
    private static final int au = 1;
    private static final int av = 2;
    private static final int aw = 3;
    private static final int ax = 4;
    private static final int ay = 5;
    private static final int az = 6;
    public static final int b = -1;
    public static final int c = 0;
    public static final int d = 1;
    public static final int e = 2;
    public static final int f = 3;
    public static final int g = 4;
    public static final int h = 5;
    public static final int i = 0;
    public static final int j = 1;
    public static final int k = 2;
    public static final int l = 1;
    public static final int m = 2;
    public static final int n = 4;
    public static final int o = 8;
    public static final int p = 16;
    public static final int q = 32;
    public static final int r = 64;
    public static final int s = 128;
    public static final int t = 256;
    public static final int u = 512;
    public static final int v = 1024;
    public static final int w = 2048;
    public static final int x = 4096;
    public static final int y = 8192;
    public static final int z = 16384;
    private IBluetoothPbap aA;
    private final Context aB;
    private BluetoothProfile.ServiceListener aC;
    private List<EventListener> aE;
    private final IBluetoothStateChangeCallback aF = new IBluetoothStateChangeCallback.Stub() { // from class: ecarx.bluetooth.BluetoothPbapClient.1
        @Override // ecarx.bluetooth.IBluetoothStateChangeCallback
        public void a(boolean z2) {
            Log.d(BluetoothPbapClient.ar, "onBluetoothStateChange: up=" + z2);
            if (!z2) {
                BluetoothPbapClient.this.j();
                return;
            }
            synchronized (BluetoothPbapClient.this.aI) {
                try {
                } catch (Exception e2) {
                    Log.e(BluetoothPbapClient.ar, "", e2);
                }
                if (BluetoothPbapClient.this.aA == null && !BluetoothPbapClient.this.aB.bindService(new Intent(IBluetoothPbap.class.getName()), BluetoothPbapClient.this.aI, 0)) {
                    Log.e(BluetoothPbapClient.ar, "Could not bind to Bluetooth PBAP Service");
                }
            }
        }
    };
    private final Handler aG = new Handler() { // from class: ecarx.bluetooth.BluetoothPbapClient.2
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            for (EventListener eventListener : BluetoothPbapClient.this.aE) {
                switch (message.what) {
                    case 1:
                        eventListener.a(EventListener.SyncState.values()[message.arg1], EventListener.SyncState.values()[message.arg2]);
                        continue;
                    case 2:
                        eventListener.a(message.arg1);
                        continue;
                    case 3:
                        eventListener.a((BluetoothContact) message.obj);
                        continue;
                    case 4:
                        eventListener.b(message.arg1);
                        continue;
                    case 5:
                        eventListener.a((BluetoothCallLog) message.obj);
                        break;
                }
                if (message.arg1 == 0) {
                    Log.d(BluetoothPbapClient.ar, "MESSAGE_BLUETOOTH_PBAP_CLEAN_DATABASE 0");
                    eventListener.a(true);
                } else {
                    Log.d(BluetoothPbapClient.ar, "MESSAGE_BLUETOOTH_PBAP_CLEAN_DATABASE 1");
                    eventListener.a(false);
                }
            }
        }
    };
    private IBluetoothPbapCallback aH = new IBluetoothPbapCallback.Stub() { // from class: ecarx.bluetooth.BluetoothPbapClient.3
        @Override // ecarx.bluetooth.IBluetoothPbapCallback
        public void a(int i2, int i3) throws RemoteException {
            BluetoothPbapClient.this.aG.sendMessage(BluetoothPbapClient.this.aG.obtainMessage(1, i2, i3, null));
        }

        @Override // ecarx.bluetooth.IBluetoothPbapCallback
        public void a(boolean z2) throws RemoteException {
            if (z2) {
                BluetoothPbapClient.this.aG.sendMessage(BluetoothPbapClient.this.aG.obtainMessage(6, 0, 0, null));
            } else {
                BluetoothPbapClient.this.aG.sendMessage(BluetoothPbapClient.this.aG.obtainMessage(6, 1, 0, null));
            }
        }

        @Override // ecarx.bluetooth.IBluetoothPbapCallback
        public void a(int i2) throws RemoteException {
            BluetoothPbapClient.this.aG.sendMessage(BluetoothPbapClient.this.aG.obtainMessage(2, i2, 0, null));
        }

        @Override // ecarx.bluetooth.IBluetoothPbapCallback
        public void a(BluetoothContact bluetoothContact) throws RemoteException {
            BluetoothPbapClient.this.aG.sendMessage(BluetoothPbapClient.this.aG.obtainMessage(3, 0, 0, bluetoothContact));
        }

        @Override // ecarx.bluetooth.IBluetoothPbapCallback
        public void b(int i2) throws RemoteException {
            BluetoothPbapClient.this.aG.sendMessage(BluetoothPbapClient.this.aG.obtainMessage(4, i2, 0, null));
        }

        @Override // ecarx.bluetooth.IBluetoothPbapCallback
        public void a(BluetoothCallLog bluetoothCallLog) throws RemoteException {
            BluetoothPbapClient.this.aG.sendMessage(BluetoothPbapClient.this.aG.obtainMessage(5, 0, 0, bluetoothCallLog));
        }
    };
    private ServiceConnection aI = new ServiceConnection() { // from class: ecarx.bluetooth.BluetoothPbapClient.4
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            BluetoothPbapClient.b("Proxy object connected");
            BluetoothPbapClient.this.aA = IBluetoothPbap.Stub.a(iBinder);
            if (BluetoothPbapClient.this.aC != null) {
                BluetoothPbapClient.this.aC.a(6, BluetoothPbapClient.this);
            }
            if (BluetoothPbapClient.this.aA != null) {
                try {
                    BluetoothPbapClient.this.aA.a(BluetoothPbapClient.this.aH);
                } catch (RemoteException e2) {
                    Log.e(BluetoothPbapClient.ar, "Unable to register BluetoothPbapCallback", e2);
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            BluetoothPbapClient.b("Proxy object disconnected:" + Thread.currentThread().getId());
            BluetoothPbapClient.this.aA = null;
            if (BluetoothPbapClient.this.aC != null) {
                BluetoothPbapClient.this.aC.c(6);
            }
        }
    };
    private BluetoothAdapter aD = BluetoothAdapter.a();

    public interface EventListener {

        public enum SyncState {
            SYNC_STATE_STARTED,
            SYNC_STATE_FINISHED,
            SYNC_STATE_ABORTED
        }

        void a(int i);

        void a(BluetoothCallLog bluetoothCallLog);

        void a(BluetoothContact bluetoothContact);

        void a(SyncState syncState, SyncState syncState2);

        void a(boolean z);

        void b(int i);
    }

    BluetoothPbapClient(Context context, BluetoothProfile.ServiceListener serviceListener) {
        this.aB = context;
        this.aC = serviceListener;
        IBluetoothManager iBluetoothManagerS = this.aD.s();
        if (iBluetoothManagerS != null) {
            try {
                iBluetoothManagerS.a(this.aF);
            } catch (RemoteException e2) {
                Log.e(ar, "", e2);
            }
        }
        if (!context.bindService(new Intent(IBluetoothPbap.class.getName()), this.aI, 0)) {
            Log.e(ar, "Could not bind to Bluetooth Pbap Service");
        }
        this.aE = new ArrayList();
    }

    protected void finalize() throws Throwable {
        try {
            a();
        } finally {
            super.finalize();
        }
    }

    public synchronized void a() {
        IBluetoothManager iBluetoothManagerS = this.aD.s();
        if (iBluetoothManagerS != null) {
            try {
                iBluetoothManagerS.b(this.aF);
            } catch (Exception e2) {
                Log.e(ar, "", e2);
            }
            j();
            this.aC = null;
            this.aI = null;
            b("[debug>>] closed:" + Thread.currentThread().getId());
        } else {
            j();
            this.aC = null;
            this.aI = null;
            b("[debug>>] closed:" + Thread.currentThread().getId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        b("[debug>>] doUnbind:" + Thread.currentThread().getId());
        synchronized (this.aI) {
            if (this.aA != null) {
                try {
                    this.aA.b(this.aH);
                    this.aB.unbindService(this.aI);
                    this.aA = null;
                } catch (Exception e2) {
                    Log.e(ar, "", e2);
                }
            }
        }
    }

    public void a(EventListener eventListener) {
        b("registerEventListener()");
        if (this.aE != null && !this.aE.contains(eventListener)) {
            b("registerEventListener()--listener=" + eventListener);
            this.aE.add(eventListener);
        }
    }

    public void b(EventListener eventListener) {
        this.aE.remove(eventListener);
    }

    @Override // ecarx.bluetooth.BluetoothProfile
    public List<BluetoothDevice> b() {
        if (this.aA != null && k()) {
            try {
                return this.aA.d();
            } catch (RemoteException e2) {
                Log.e(ar, "Stack:" + Log.getStackTraceString(new Throwable()));
                return new ArrayList();
            }
        }
        if (this.aA == null) {
            Log.w(ar, "Proxy not attached to service");
        }
        return new ArrayList();
    }

    @Override // ecarx.bluetooth.BluetoothProfile
    public List<BluetoothDevice> a(int[] iArr) {
        if (this.aA != null && k()) {
            try {
                return this.aA.a(iArr);
            } catch (RemoteException e2) {
                Log.e(ar, "Stack:" + Log.getStackTraceString(new Throwable()));
                return new ArrayList();
            }
        }
        if (this.aA == null) {
            Log.w(ar, "Proxy not attached to service");
        }
        return new ArrayList();
    }

    @Override // ecarx.bluetooth.BluetoothProfile
    public int c(BluetoothDevice bluetoothDevice) {
        if (this.aA != null && k() && b(bluetoothDevice)) {
            try {
                return this.aA.c(bluetoothDevice);
            } catch (RemoteException e2) {
                Log.e(ar, "Stack:" + Log.getStackTraceString(new Throwable()));
                return 0;
            }
        }
        if (this.aA != null) {
            return 0;
        }
        Log.w(ar, "Proxy not attached to service");
        return 0;
    }

    public boolean a(BluetoothDevice bluetoothDevice) {
        b("connect(" + bluetoothDevice + ")");
        if (this.aA != null && k() && b(bluetoothDevice)) {
            try {
                return this.aA.a(bluetoothDevice);
            } catch (RemoteException e2) {
                Log.e(ar, "Stack:" + Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        if (this.aA != null) {
            return false;
        }
        Log.w(ar, "Proxy not attached to service");
        return false;
    }

    public boolean c() {
        b("disconnect()");
        if (this.aA != null) {
            try {
                this.aA.c();
                return true;
            } catch (RemoteException e2) {
                Log.e(ar, e2.toString());
            }
        } else {
            Log.w(ar, "Proxy not attached to service");
            b(Log.getStackTraceString(new Throwable()));
        }
        return false;
    }

    public boolean a(int i2) {
        b("in staratContactSync()");
        if (this.aA != null && k()) {
            try {
                b("call staratContactSync()");
                return this.aA.a(i2);
            } catch (RemoteException e2) {
                Log.e(ar, "Stack:" + Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        if (this.aA != null) {
            return false;
        }
        Log.w(ar, "Proxy not attached to service");
        return false;
    }

    public boolean d() {
        b("in staratContactSync()");
        if (this.aA != null && k()) {
            try {
                b("call staratContactSync()");
                return this.aA.e();
            } catch (RemoteException e2) {
                Log.e(ar, "Stack:" + Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        if (this.aA != null) {
            return false;
        }
        Log.w(ar, "Proxy not attached to service");
        return false;
    }

    public boolean e() {
        b("in startCallLogSync()");
        if (this.aA != null && k()) {
            try {
                b("call startCallLogSync()");
                return this.aA.b(65535);
            } catch (RemoteException e2) {
                Log.e(ar, "Stack:" + Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        if (this.aA != null) {
            return false;
        }
        Log.w(ar, "Proxy not attached to service");
        return false;
    }

    public boolean b(int i2) {
        b("startCallLogSync()");
        if (this.aA != null && k()) {
            try {
                return this.aA.b(i2);
            } catch (RemoteException e2) {
                Log.e(ar, "Stack:" + Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        if (this.aA != null) {
            return false;
        }
        Log.w(ar, "Proxy not attached to service");
        return false;
    }

    public boolean f() {
        b("cancelSync");
        if (this.aA != null && k()) {
            try {
                return this.aA.f();
            } catch (RemoteException e2) {
                Log.e(ar, "Stack:" + Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        if (this.aA != null) {
            return false;
        }
        Log.w(ar, "Proxy not attached to service");
        return false;
    }

    public int g() {
        Log.d(ar, "getSyncState");
        b("getSyncState");
        if (this.aA != null && k()) {
            try {
                return this.aA.g();
            } catch (RemoteException e2) {
                Log.e(ar, "Stack:" + Log.getStackTraceString(new Throwable()));
                return 0;
            }
        }
        if (this.aA != null) {
            return 0;
        }
        Log.w(ar, "Proxy not attached to service");
        return 0;
    }

    public boolean h() {
        b("isPbapDownloading");
        if (this.aA != null && k()) {
            try {
                return this.aA.h();
            } catch (RemoteException e2) {
                Log.e(ar, "Stack:" + Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        if (this.aA != null) {
            return false;
        }
        Log.w(ar, "Proxy not attached to service");
        return false;
    }

    public boolean i() {
        Log.d(ar, "reqPbapCleanDatabase");
        b("reqPbapCleanDatabase");
        if (this.aA != null && k()) {
            try {
                return this.aA.i();
            } catch (RemoteException e2) {
                Log.e(ar, "Stack:" + Log.getStackTraceString(new Throwable()));
            }
        }
        if (this.aA == null) {
            Log.w(ar, "Proxy not attached to service");
        }
        return false;
    }

    private boolean k() {
        return this.aD.d() == 12;
    }

    private boolean b(BluetoothDevice bluetoothDevice) {
        return bluetoothDevice != null && BluetoothAdapter.d(bluetoothDevice.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(String str) {
        Log.d(ar, str);
    }
}
