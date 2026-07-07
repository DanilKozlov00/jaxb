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
import ecarx.bluetooth.IBluetoothA2dp;
import ecarx.bluetooth.IBluetoothAvrcpEventListener;
import ecarx.bluetooth.IBluetoothStateChangeCallback;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class BluetoothA2dp implements BluetoothProfile {
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 2;
    public static final int d = 3;
    public static final int e = 4;
    public static final int f = 255;
    public static final String g = "ecarx.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED";
    public static final String h = "ecarx.bluetooth.a2dp.profile.action.PLAYING_STATE_CHANGED";
    public static final int i = 10;
    public static final int j = 11;
    private static final String k = "BluetoothA2dp";
    private static final boolean l = true;
    private static final boolean m = false;
    private static final int n = 1;
    private Context o;
    private BluetoothProfile.ServiceListener p;
    private IBluetoothA2dp q;
    private final Handler t = new Handler() { // from class: ecarx.bluetooth.BluetoothA2dp.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    int i2 = message.arg1;
                    int i3 = message.arg2;
                    BluetoothAvrcpMediaInfo bluetoothAvrcpMediaInfo = (BluetoothAvrcpMediaInfo) message.obj;
                    AvrcpEventListener.AvrcpEvent[] avrcpEventArrValues = AvrcpEventListener.AvrcpEvent.values();
                    if (i2 < avrcpEventArrValues.length) {
                        Log.d(BluetoothA2dp.k, "received event:" + i2);
                        for (AvrcpEventListener avrcpEventListener : BluetoothA2dp.this.s) {
                            if (avrcpEventListener != null) {
                                avrcpEventListener.a(avrcpEventArrValues[i2], bluetoothAvrcpMediaInfo, i3);
                            }
                        }
                    }
                    break;
            }
        }
    };
    private final IBluetoothStateChangeCallback u = new IBluetoothStateChangeCallback.Stub() { // from class: ecarx.bluetooth.BluetoothA2dp.2
        @Override // ecarx.bluetooth.IBluetoothStateChangeCallback
        public void a(boolean z) {
            Log.d(BluetoothA2dp.k, "onBluetoothStateChange: up=" + z);
            if (!z) {
                BluetoothA2dp.this.i();
                return;
            }
            synchronized (BluetoothA2dp.this.w) {
                try {
                } catch (Exception e2) {
                    Log.e(BluetoothA2dp.k, "", e2);
                }
                if (BluetoothA2dp.this.q == null && !BluetoothA2dp.this.o.bindService(new Intent(IBluetoothA2dp.class.getName()), BluetoothA2dp.this.w, 0)) {
                    Log.e(BluetoothA2dp.k, "Could not bind to Bluetooth A2DP Service");
                }
            }
        }
    };
    private final IBluetoothAvrcpEventListener v = new IBluetoothAvrcpEventListener.Stub() { // from class: ecarx.bluetooth.BluetoothA2dp.3
        @Override // ecarx.bluetooth.IBluetoothAvrcpEventListener
        public void a(int i2, BluetoothAvrcpMediaInfo bluetoothAvrcpMediaInfo, long j2) throws RemoteException {
            BluetoothA2dp.this.t.sendMessage(BluetoothA2dp.this.t.obtainMessage(1, i2, (int) j2, bluetoothAvrcpMediaInfo));
        }
    };
    private ServiceConnection w = new ServiceConnection() { // from class: ecarx.bluetooth.BluetoothA2dp.4
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Log.d(BluetoothA2dp.k, "[debug>>] Proxy object connected");
            BluetoothA2dp.this.q = IBluetoothA2dp.Stub.a(iBinder);
            if (BluetoothA2dp.this.p != null) {
                BluetoothA2dp.this.p.a(2, BluetoothA2dp.this);
            }
            if (BluetoothA2dp.this.q != null) {
                try {
                    BluetoothA2dp.this.q.a(BluetoothA2dp.this.v);
                } catch (RemoteException e2) {
                    Log.e(BluetoothA2dp.k, "Unable to register IBluetoothAvrcpEventListener", e2);
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Log.d(BluetoothA2dp.k, "[debug>>]Proxy object disconnected");
            BluetoothA2dp.this.q = null;
            if (BluetoothA2dp.this.p != null) {
                BluetoothA2dp.this.p.c(2);
            }
        }
    };
    private BluetoothAdapter r = BluetoothAdapter.a();
    private List<AvrcpEventListener> s = new ArrayList();

    public interface AvrcpEventListener {

        public enum AvrcpEvent {
            AVRCP_EVENT_MEDIA_INFO_CHANGED,
            AVRCP_EVENT_MEDIA_PLAYBACK_POS_CHANGED,
            AVRCP_EVENT_NEDIA_TRACK_CHANGED
        }

        void a(AvrcpEvent avrcpEvent, BluetoothAvrcpMediaInfo bluetoothAvrcpMediaInfo, long j);
    }

    public enum RemoteControlCommand {
        RC_COMMAND_PLAY,
        RC_COMMAND_STOP,
        RC_COMMAND_PAUSE,
        RC_COMMAND_FORWARD,
        RC_COMMAND_BACKWARD,
        RC_COMMAND_POWER,
        RC_COMMAND_VOLUME_UP,
        RC_COMMAND_VOLUME_DOWN,
        RC_COMMAND_MUTE,
        RC_COMMAND_RECORD,
        RC_COMMAND_START_REWIND,
        RC_COMMAND_STOP_REWIND,
        RC_COMMAND_START_FAST_FORWARD,
        RC_COMMAND_STOP_FAST_FORWARD,
        RC_COMMAND_EJECT
    }

    BluetoothA2dp(Context context, BluetoothProfile.ServiceListener serviceListener) {
        this.o = context;
        this.p = serviceListener;
        IBluetoothManager iBluetoothManagerS = this.r.s();
        if (iBluetoothManagerS != null) {
            try {
                iBluetoothManagerS.a(this.u);
            } catch (RemoteException e2) {
                Log.e(k, "", e2);
            }
        }
        if (!context.bindService(new Intent(IBluetoothA2dp.class.getName()), this.w, 0)) {
            Log.e(k, "Could not bind to Bluetooth A2DP Service");
        } else {
            Log.e(k, "Bind to Bluetooth Bluetooth A2DP Service...");
        }
    }

    public void a() {
        IBluetoothManager iBluetoothManagerS = this.r.s();
        if (iBluetoothManagerS != null) {
            try {
                iBluetoothManagerS.b(this.u);
            } catch (Exception e2) {
                Log.e(k, "", e2);
            }
        }
        i();
        this.p = null;
        this.w = null;
        a("[debug>>]  closed:" + Thread.currentThread().getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        a("[debug>>]  doUnbind:" + Thread.currentThread().getId());
        synchronized (this.w) {
            if (this.q != null) {
                try {
                    this.q.b(this.v);
                    this.o.unbindService(this.w);
                    this.q = null;
                } catch (Exception e2) {
                    Log.e(k, "", e2);
                }
            }
        }
    }

    public void finalize() {
        a();
    }

    public boolean a(BluetoothDevice bluetoothDevice) {
        a("connect(" + bluetoothDevice + ")");
        if (this.q != null && j() && g(bluetoothDevice)) {
            try {
                return this.q.a(bluetoothDevice);
            } catch (RemoteException e2) {
                Log.e(k, "Stack:" + Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        if (this.q != null) {
            return false;
        }
        Log.w(k, "Proxy not attached to service");
        return false;
    }

    public boolean b(BluetoothDevice bluetoothDevice) {
        a("disconnect(" + bluetoothDevice + ")");
        if (this.q != null && j() && g(bluetoothDevice)) {
            try {
                return this.q.b(bluetoothDevice);
            } catch (RemoteException e2) {
                Log.e(k, "Stack:" + Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        if (this.q != null) {
            return false;
        }
        Log.w(k, "Proxy not attached to service");
        return false;
    }

    @Override // ecarx.bluetooth.BluetoothProfile
    public List<BluetoothDevice> b() {
        if (this.q != null && j()) {
            try {
                return this.q.a();
            } catch (RemoteException e2) {
                Log.e(k, "Stack:" + Log.getStackTraceString(new Throwable()));
                return new ArrayList();
            }
        }
        if (this.q == null) {
            Log.w(k, "Proxy not attached to service");
        }
        return new ArrayList();
    }

    @Override // ecarx.bluetooth.BluetoothProfile
    public List<BluetoothDevice> a(int[] iArr) {
        if (this.q != null && j()) {
            try {
                return this.q.a(iArr);
            } catch (RemoteException e2) {
                Log.e(k, "Stack:" + Log.getStackTraceString(new Throwable()));
                return new ArrayList();
            }
        }
        if (this.q == null) {
            Log.w(k, "Proxy not attached to service");
        }
        return new ArrayList();
    }

    @Override // ecarx.bluetooth.BluetoothProfile
    public int c(BluetoothDevice bluetoothDevice) {
        if (this.q != null && j() && g(bluetoothDevice)) {
            try {
                return this.q.c(bluetoothDevice);
            } catch (RemoteException e2) {
                Log.e(k, "Stack:" + Log.getStackTraceString(new Throwable()));
                return 0;
            }
        }
        if (this.q != null) {
            return 0;
        }
        Log.w(k, "Proxy not attached to service");
        return 0;
    }

    public boolean a(BluetoothDevice bluetoothDevice, int i2) {
        a("setPriority(" + bluetoothDevice + ", " + i2 + ")");
        if (this.q != null && j() && g(bluetoothDevice)) {
            if (i2 != 0 && i2 != 100) {
                return false;
            }
            try {
                return this.q.a(bluetoothDevice, i2);
            } catch (RemoteException e2) {
                Log.e(k, "Stack:" + Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        if (this.q != null) {
            return false;
        }
        Log.w(k, "Proxy not attached to service");
        return false;
    }

    public int d(BluetoothDevice bluetoothDevice) {
        if (this.q != null && j() && g(bluetoothDevice)) {
            try {
                return this.q.d(bluetoothDevice);
            } catch (RemoteException e2) {
                Log.e(k, "Stack:" + Log.getStackTraceString(new Throwable()));
                return 0;
            }
        }
        if (this.q != null) {
            return 0;
        }
        Log.w(k, "Proxy not attached to service");
        return 0;
    }

    public boolean c() {
        Log.d(k, "isAvrcpAbsoluteVolumeSupported");
        if (this.q == null) {
            Log.w(k, "Proxy not attached to service");
            return false;
        }
        return false;
    }

    public void a(int i2) {
        Log.d(k, "adjustAvrcpAbsoluteVolume");
        if (this.q == null) {
            Log.w(k, "Proxy not attached to service");
        }
    }

    public void b(int i2) {
        Log.d(k, "setAvrcpAbsoluteVolume");
        if (this.q == null) {
            Log.w(k, "Proxy not attached to service");
        }
    }

    public boolean e(BluetoothDevice bluetoothDevice) {
        if (this.q != null && j() && g(bluetoothDevice)) {
            try {
                return this.q.e(bluetoothDevice);
            } catch (RemoteException e2) {
                Log.e(k, "Stack:" + Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        if (this.q != null) {
            return false;
        }
        Log.w(k, "Proxy not attached to service");
        return false;
    }

    public boolean f(BluetoothDevice bluetoothDevice) {
        if (!j() || g(bluetoothDevice)) {
        }
        return false;
    }

    public static String c(int i2) {
        switch (i2) {
            case 0:
                return "disconnected";
            case 1:
                return "connecting";
            case 2:
                return "connected";
            case 3:
                return "disconnecting";
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            default:
                return "<unknown state " + i2 + ">";
            case 10:
                return "playing";
            case 11:
                return "not playing";
        }
    }

    private boolean j() {
        return this.r.d() == 12;
    }

    private boolean g(BluetoothDevice bluetoothDevice) {
        return bluetoothDevice != null && BluetoothAdapter.d(bluetoothDevice.b());
    }

    private static void a(String str) {
        Log.d(k, str);
    }

    public void a(AvrcpEventListener avrcpEventListener) {
        this.s.add(avrcpEventListener);
    }

    public void b(AvrcpEventListener avrcpEventListener) {
        this.s.remove(avrcpEventListener);
    }

    public boolean a(RemoteControlCommand remoteControlCommand) {
        a("remoteControl(" + remoteControlCommand + ")");
        if (this.q != null && j()) {
            try {
                return this.q.a(remoteControlCommand.ordinal());
            } catch (RemoteException e2) {
                Log.e(k, "Stack:" + Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        if (this.q != null) {
            return false;
        }
        Log.w(k, "Proxy not attached to service");
        return false;
    }

    public boolean d() {
        a("isAVRCPReady ");
        if (this.q != null) {
            try {
                return this.q.b();
            } catch (RemoteException e2) {
                Log.e(k, "Stack:" + Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        if (this.q != null) {
            return false;
        }
        Log.w(k, "Proxy not attached to service");
        return false;
    }

    public boolean e() {
        a("cgetCurrentPlayingInfo()");
        if (this.q != null && j()) {
            try {
                return this.q.c();
            } catch (RemoteException e2) {
                Log.e(k, "Stack:" + Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        if (this.q != null) {
            return false;
        }
        Log.w(k, "Proxy not attached to service");
        return false;
    }

    public boolean f() {
        a("getCurrentPlayStatus()");
        if (this.q != null && j()) {
            try {
                return this.q.d();
            } catch (RemoteException e2) {
                Log.e(k, "Stack:" + Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        if (this.q != null) {
            return false;
        }
        Log.w(k, "Proxy not attached to service");
        return false;
    }

    public void g() {
        Log.w(k, "audioEnable");
        if (this.q != null) {
            try {
                this.q.e();
            } catch (RemoteException e2) {
                Log.e(k, "Stack:" + Log.getStackTraceString(new Throwable()));
            }
        }
    }

    public void h() {
        Log.w(k, "audioDisable");
        if (this.q != null) {
            try {
                this.q.f();
            } catch (RemoteException e2) {
                Log.e(k, "Stack:" + Log.getStackTraceString(new Throwable()));
            }
        }
    }
}
