package ecarx.bluetooth;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import ecarx.bluetooth.BluetoothA2dp;
import ecarx.bluetooth.BluetoothProfile;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ECarXBluetoothA2dpSupport implements BluetoothA2dp.AvrcpEventListener, BluetoothProfile.ServiceListener {
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 2;
    public static final int d = 3;
    public static final int e = 0;
    public static final int f = 1;
    public static final int g = 2;
    public static final int h = 4;
    private static final String j = "ECarXBluetoothA2dpSupport";
    private static ECarXBluetoothA2dpSupport m;
    private Context k;
    private IntentFilter l;
    private Callback n;
    protected BluetoothA2dp i = null;
    private BroadcastReceiver o = new BroadcastReceiver() { // from class: ecarx.bluetooth.ECarXBluetoothA2dpSupport.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals(BluetoothA2dp.h)) {
                Log.d(ECarXBluetoothA2dpSupport.j, "BluetoothA2dp.ACTION_PLAYING_STATE_CHANGED state=" + intent.getIntExtra(BluetoothProfile.X, 11));
                if (ECarXBluetoothA2dpSupport.this.n != null) {
                }
            } else if (!action.equals(BluetoothA2dp.g)) {
                if (action.equals("ecarx.bluetooth.service.a2dp.avrcp_action_pause")) {
                    Log.d(ECarXBluetoothA2dpSupport.j, "ecarx.bluetooth.service.a2dp.avrcp_action_pause");
                    if (ECarXBluetoothA2dpSupport.this.n != null) {
                        ECarXBluetoothA2dpSupport.this.n.a(11);
                        return;
                    }
                    return;
                }
                if (action.equals("ecarx.bluetooth.service.a2dp.avrcp_action_play")) {
                    Log.d(ECarXBluetoothA2dpSupport.j, "ecarx.bluetooth.service.a2dp.avrcp_action_play");
                    if (ECarXBluetoothA2dpSupport.this.n != null) {
                        ECarXBluetoothA2dpSupport.this.n.a(10);
                    }
                }
            }
        }
    };

    public enum A2DPControl {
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

    public interface Callback {
        void a();

        void a(int i);

        void a(int i, String str);

        void a(long j, long j2);
    }

    public static BluetoothA2dp.RemoteControlCommand a(A2DPControl a2DPControl) {
        switch (a2DPControl) {
            case RC_COMMAND_PLAY:
                return BluetoothA2dp.RemoteControlCommand.RC_COMMAND_PLAY;
            case RC_COMMAND_STOP:
                return BluetoothA2dp.RemoteControlCommand.RC_COMMAND_STOP;
            case RC_COMMAND_PAUSE:
                return BluetoothA2dp.RemoteControlCommand.RC_COMMAND_PAUSE;
            case RC_COMMAND_FORWARD:
                return BluetoothA2dp.RemoteControlCommand.RC_COMMAND_FORWARD;
            case RC_COMMAND_BACKWARD:
                return BluetoothA2dp.RemoteControlCommand.RC_COMMAND_BACKWARD;
            case RC_COMMAND_POWER:
                return BluetoothA2dp.RemoteControlCommand.RC_COMMAND_POWER;
            case RC_COMMAND_VOLUME_UP:
                return BluetoothA2dp.RemoteControlCommand.RC_COMMAND_VOLUME_UP;
            case RC_COMMAND_VOLUME_DOWN:
                return BluetoothA2dp.RemoteControlCommand.RC_COMMAND_VOLUME_DOWN;
            case RC_COMMAND_MUTE:
                return BluetoothA2dp.RemoteControlCommand.RC_COMMAND_MUTE;
            case RC_COMMAND_RECORD:
                return BluetoothA2dp.RemoteControlCommand.RC_COMMAND_RECORD;
            case RC_COMMAND_START_REWIND:
                return BluetoothA2dp.RemoteControlCommand.RC_COMMAND_START_REWIND;
            case RC_COMMAND_STOP_REWIND:
                return BluetoothA2dp.RemoteControlCommand.RC_COMMAND_STOP_REWIND;
            case RC_COMMAND_START_FAST_FORWARD:
                return BluetoothA2dp.RemoteControlCommand.RC_COMMAND_START_FAST_FORWARD;
            case RC_COMMAND_STOP_FAST_FORWARD:
                return BluetoothA2dp.RemoteControlCommand.RC_COMMAND_STOP_FAST_FORWARD;
            case RC_COMMAND_EJECT:
                return BluetoothA2dp.RemoteControlCommand.RC_COMMAND_EJECT;
            default:
                return BluetoothA2dp.RemoteControlCommand.RC_COMMAND_STOP;
        }
    }

    private ECarXBluetoothA2dpSupport(Context context) {
        this.l = null;
        this.k = context;
        this.l = new IntentFilter();
        this.l.addAction(BluetoothA2dp.h);
        this.l.addAction(BluetoothA2dp.g);
        this.l.addAction("ecarx.bluetooth.service.a2dp.avrcp_action_pause");
        this.l.addAction("ecarx.bluetooth.service.a2dp.avrcp_action_play");
        BluetoothAdapter.a().a(context, this, 2);
    }

    public static ECarXBluetoothA2dpSupport a(Context context) {
        if (m == null) {
            m = new ECarXBluetoothA2dpSupport(context);
        }
        return m;
    }

    public void a(Callback callback) {
        this.n = callback;
    }

    public void a() {
        this.k.registerReceiver(this.o, this.l);
    }

    public void b() {
        this.k.unregisterReceiver(this.o);
    }

    @Override // ecarx.bluetooth.BluetoothA2dp.AvrcpEventListener
    public void a(BluetoothA2dp.AvrcpEventListener.AvrcpEvent avrcpEvent, BluetoothAvrcpMediaInfo bluetoothAvrcpMediaInfo, long j2) {
        switch (avrcpEvent) {
            case AVRCP_EVENT_MEDIA_INFO_CHANGED:
                String str = bluetoothAvrcpMediaInfo.c;
                String str2 = bluetoothAvrcpMediaInfo.b;
                String str3 = bluetoothAvrcpMediaInfo.a;
                Log.d(j, "titile ---> " + str3 + " artist ---> " + str2 + " album ---> " + str);
                if (this.n != null) {
                    this.n.a(0, str3);
                    this.n.a(1, str2);
                    this.n.a(2, str);
                }
                break;
            case AVRCP_EVENT_MEDIA_PLAYBACK_POS_CHANGED:
                long j3 = bluetoothAvrcpMediaInfo.d;
                if (this.n != null) {
                    this.n.a(j3, j2);
                }
                break;
            case AVRCP_EVENT_NEDIA_TRACK_CHANGED:
                if (this.n != null) {
                    this.n.a();
                }
                break;
        }
    }

    @Override // ecarx.bluetooth.BluetoothProfile.ServiceListener
    public void a(int i, BluetoothProfile bluetoothProfile) {
        Log.d(j, "onServiceConnected");
        this.i = (BluetoothA2dp) bluetoothProfile;
        a();
        this.i.a(this);
    }

    @Override // ecarx.bluetooth.BluetoothProfile.ServiceListener
    public void c(int i) {
        Log.d(j, "onServiceDisconnected");
        b();
        if (this.i != null) {
            this.i.b(this);
        }
        this.i = null;
    }

    public synchronized void c() {
        this.i.a();
    }

    public BluetoothDevice d() {
        if (this.i == null) {
            return null;
        }
        List<BluetoothDevice> listB = this.i.b();
        if (listB.isEmpty()) {
            return null;
        }
        return new BluetoothDevice(listB.get(0).b());
    }

    public int a(BluetoothDevice bluetoothDevice) {
        if (this.i == null) {
            return 0;
        }
        return this.i.c(bluetoothDevice);
    }

    public boolean b(BluetoothDevice bluetoothDevice) {
        if (this.i != null && k() && f(bluetoothDevice)) {
            return this.i.a(bluetoothDevice);
        }
        if (this.i == null) {
            Log.w(j, "Proxy not attached to service");
        }
        return false;
    }

    public boolean c(BluetoothDevice bluetoothDevice) {
        if (this.i != null && k() && f(bluetoothDevice)) {
            return this.i.b(bluetoothDevice);
        }
        if (this.i == null) {
            Log.w(j, "Proxy not attached to service");
        }
        return false;
    }

    public int d(BluetoothDevice bluetoothDevice) {
        if (this.i != null) {
            return this.i.d(bluetoothDevice);
        }
        Log.w(j, "Proxy not attached to service");
        return -1;
    }

    private boolean k() {
        return BluetoothAdapter.a().d() == 12;
    }

    private boolean f(BluetoothDevice bluetoothDevice) {
        return bluetoothDevice != null && BluetoothAdapter.d(bluetoothDevice.b());
    }

    public boolean a(int i) {
        if (this.i != null) {
            return this.i.a(a(A2DPControl.values()[i]));
        }
        Log.w(j, "Proxy not attached to service");
        return false;
    }

    public boolean e() {
        if (this.i != null) {
            return this.i.d();
        }
        Log.w(j, "Proxy not attached to service");
        return false;
    }

    public boolean f() {
        return BluetoothAdapter.a().c(2) == 2;
    }

    public void g() {
        Log.w(j, "audioEnable");
        if (this.i == null) {
            Log.w(j, "Proxy not attached to service");
        } else {
            this.i.g();
        }
    }

    public void h() {
        Log.w(j, "audioDisable");
        if (this.i == null) {
            Log.w(j, "Proxy not attached to service");
        } else {
            this.i.h();
        }
    }

    public boolean e(BluetoothDevice bluetoothDevice) {
        Log.d(j, "isA2dpPlaying ---" + bluetoothDevice);
        if (this.i != null) {
            return this.i.e(bluetoothDevice);
        }
        Log.w(j, "Proxy not attached to service");
        return false;
    }

    public boolean i() {
        Log.d(j, "reqPlayingMedioInfo ---");
        if (this.i != null) {
            return this.i.e();
        }
        Log.w(j, "Proxy not attached to service");
        return false;
    }

    public boolean j() {
        Log.d(j, "getCurrentPlayStatus ---");
        if (this.i != null) {
            return this.i.f();
        }
        Log.w(j, "Proxy not attached to service");
        return false;
    }
}
