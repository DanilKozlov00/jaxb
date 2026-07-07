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
import ecarx.bluetooth.IBluetoothHeadset;
import ecarx.bluetooth.IBluetoothHeadsetCallback;
import ecarx.bluetooth.IBluetoothStateChangeCallback;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class BluetoothHeadset implements BluetoothProfile {
    public static final String a = "ecarx.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED";
    public static final String b = "ecarx.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED";
    public static final int c = 10;
    public static final int d = 12;
    private static final String e = "ECarXBluetoothHeadset";
    private static final boolean f = true;
    private static final boolean g = true;
    private static final int h = 11;
    private static final int i = 1;
    private Context j;
    private BluetoothProfile.ServiceListener k;
    private IBluetoothHeadset l;
    private BluetoothAdapter m;
    private List<EventListener> n;
    private final Handler o = new Handler() { // from class: ecarx.bluetooth.BluetoothHeadset.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    EventListener.Event[] eventArrValues = EventListener.Event.values();
                    if (message.arg1 < eventArrValues.length) {
                        Log.d(BluetoothHeadset.e, "handleMessage onHfpEvent(" + eventArrValues[message.arg1] + ")");
                        int i2 = 0;
                        Iterator it = BluetoothHeadset.this.n.iterator();
                        while (true) {
                            int i3 = i2;
                            if (!it.hasNext()) {
                                break;
                            } else {
                                EventListener eventListener = (EventListener) it.next();
                                if (eventListener != null) {
                                    int i4 = i3 + 1;
                                    Log.d(BluetoothHeadset.e, "notify listener[" + i4 + ":" + BluetoothHeadset.this.n.size() + "]:" + eventListener.getClass().getSimpleName() + ":" + eventListener);
                                    eventListener.a(eventArrValues[message.arg1], message.arg2, (String) message.obj);
                                    i2 = i4;
                                } else {
                                    i2 = i3;
                                }
                            }
                        }
                    }
                    break;
            }
        }
    };
    private final IBluetoothStateChangeCallback p = new IBluetoothStateChangeCallback.Stub() { // from class: ecarx.bluetooth.BluetoothHeadset.2
        /* JADX WARN: Removed duplicated region for block: B:13:0x006a A[Catch: all -> 0x006c, DONT_GENERATE, TRY_ENTER, TryCatch #1 {, blocks: (B:8:0x0032, B:10:0x003a, B:12:0x0061, B:13:0x006a, B:19:0x0070), top: B:21:0x0032, inners: #0 }] */
        @Override // ecarx.bluetooth.IBluetoothStateChangeCallback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void a(boolean r6) {
            /*
                r5 = this;
                java.lang.String r0 = "ECarXBluetoothHeadset"
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = "onBluetoothStateChange: up="
                java.lang.StringBuilder r1 = r1.append(r2)
                java.lang.StringBuilder r1 = r1.append(r6)
                java.lang.String r1 = r1.toString()
                android.util.Log.d(r0, r1)
                if (r6 != 0) goto L2b
                java.lang.String r0 = "ECarXBluetoothHeadset"
                java.lang.String r1 = "try Unbinding service..."
                android.util.Log.d(r0, r1)
                ecarx.bluetooth.BluetoothHeadset r0 = ecarx.bluetooth.BluetoothHeadset.this
                ecarx.bluetooth.BluetoothHeadset.b(r0)
            L2a:
                return
            L2b:
                ecarx.bluetooth.BluetoothHeadset r0 = ecarx.bluetooth.BluetoothHeadset.this
                android.content.ServiceConnection r1 = ecarx.bluetooth.BluetoothHeadset.c(r0)
                monitor-enter(r1)
                ecarx.bluetooth.BluetoothHeadset r0 = ecarx.bluetooth.BluetoothHeadset.this     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6f
                ecarx.bluetooth.IBluetoothHeadset r0 = ecarx.bluetooth.BluetoothHeadset.d(r0)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6f
                if (r0 != 0) goto L6a
                java.lang.String r0 = "ECarXBluetoothHeadset"
                java.lang.String r2 = "Binding service..."
                android.util.Log.d(r0, r2)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6f
                ecarx.bluetooth.BluetoothHeadset r0 = ecarx.bluetooth.BluetoothHeadset.this     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6f
                android.content.Context r0 = ecarx.bluetooth.BluetoothHeadset.e(r0)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6f
                android.content.Intent r2 = new android.content.Intent     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6f
                java.lang.Class<ecarx.bluetooth.IBluetoothHeadset> r3 = ecarx.bluetooth.IBluetoothHeadset.class
                java.lang.String r3 = r3.getName()     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6f
                r2.<init>(r3)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6f
                ecarx.bluetooth.BluetoothHeadset r3 = ecarx.bluetooth.BluetoothHeadset.this     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6f
                android.content.ServiceConnection r3 = ecarx.bluetooth.BluetoothHeadset.c(r3)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6f
                r4 = 0
                boolean r0 = r0.bindService(r2, r3, r4)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6f
                if (r0 != 0) goto L6a
                java.lang.String r0 = "ECarXBluetoothHeadset"
                java.lang.String r2 = "Could not bind to Bluetooth Headset Service ."
                android.util.Log.e(r0, r2)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6f
            L6a:
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L6c
                goto L2a
            L6c:
                r0 = move-exception
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L6c
                throw r0
            L6f:
                r0 = move-exception
                java.lang.String r2 = "ECarXBluetoothHeadset"
                java.lang.String r3 = ""
                android.util.Log.e(r2, r3, r0)     // Catch: java.lang.Throwable -> L6c
                goto L6a
            */
            throw new UnsupportedOperationException("Method not decompiled: ecarx.bluetooth.BluetoothHeadset.AnonymousClass2.a(boolean):void");
        }
    };
    private final IBluetoothHeadsetCallback q = new IBluetoothHeadsetCallback.Stub() { // from class: ecarx.bluetooth.BluetoothHeadset.3
        @Override // ecarx.bluetooth.IBluetoothHeadsetCallback
        public void a(int i2, String str, int i3, String str2) throws RemoteException {
            Log.e(BluetoothHeadset.e, "IBluetoothHeadsetCallback onHfpEvent ,,, ");
            BluetoothHeadset.this.o.sendMessage(BluetoothHeadset.this.o.obtainMessage(1, i2, i3, str2));
        }
    };
    private ServiceConnection r = new ServiceConnection() { // from class: ecarx.bluetooth.BluetoothHeadset.4
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Log.d(BluetoothHeadset.e, "Proxy object connected className " + componentName);
            BluetoothHeadset.this.l = IBluetoothHeadset.Stub.a(iBinder);
            Log.d(BluetoothHeadset.e, "mService is null :" + (BluetoothHeadset.this.l == null) + "| mServiceListener is null :" + (BluetoothHeadset.this.k == null) + "| mHeadsetCallback is null :" + (BluetoothHeadset.this.q == null));
            if (BluetoothHeadset.this.k != null) {
                BluetoothHeadset.this.k.a(1, BluetoothHeadset.this);
            }
            if (BluetoothHeadset.this.l != null) {
                try {
                    BluetoothHeadset.this.l.a(BluetoothHeadset.this.q);
                } catch (RemoteException e2) {
                    Log.e(BluetoothHeadset.e, "Unable to register BluetoothHeadsetCallback", e2);
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Log.d(BluetoothHeadset.e, "Proxy object disconnected");
            BluetoothHeadset.this.l = null;
            if (BluetoothHeadset.this.k != null) {
                BluetoothHeadset.this.k.c(1);
            }
        }
    };

    public interface EventListener {

        public enum Event {
            EVENT_HFP_SERVICE_ESTABLISHED,
            EVENT_HFP_SERVICE_RELEASED,
            EVENT_HFP_AUDIO_ESTABLISHED,
            EVENT_HFP_AUDIO_RELEASED,
            EVENT_HFP_RINGING,
            EVENT_HFP_INCOMING_CALL,
            EVENT_HFP_ONGOING_CALL,
            EVENT_HFP_OUTGOING_CALL,
            EVENT_HFP_STANDBY,
            EVENT_HFP_PHONE_INFO,
            EVENT_HFP_SIGNAL_STRENGTH_IND,
            EVENT_HFP_BATTERY_IND,
            EVENT_HFP_NETWORK_OPERATOR_IND,
            EVENT_HFP_ONGOING_WAITING,
            EVENT_HFP_ALERTING
        }

        void a(Event event, int i, String str);
    }

    BluetoothHeadset(Context context, BluetoothProfile.ServiceListener serviceListener) {
        this.j = null;
        if (this.j == null) {
            synchronized (BluetoothHeadset.class) {
                if (this.j == null) {
                    this.j = context;
                    this.k = serviceListener;
                    this.m = BluetoothAdapter.a();
                    IBluetoothManager iBluetoothManagerS = this.m.s();
                    if (iBluetoothManagerS != null) {
                        try {
                            Log.d(e, " mgr.registerStateChangeCallback(mBluetoothStateChangeCallback)");
                            iBluetoothManagerS.a(this.p);
                        } catch (RemoteException e2) {
                            Log.e(e, "", e2);
                        }
                    }
                    this.n = new ArrayList();
                    if (!context.bindService(new Intent(IBluetoothHeadset.class.getName()), this.r, 0)) {
                        Log.e(e, "Could not bind to Bluetooth Headset Service");
                    } else {
                        Log.e(e, "Bind to Bluetooth Headset Service..." + toString());
                    }
                }
            }
        }
    }

    public void a() {
        b("close()");
        IBluetoothManager iBluetoothManagerS = this.m.s();
        if (iBluetoothManagerS != null) {
            try {
                iBluetoothManagerS.b(this.p);
            } catch (Exception e2) {
                Log.e(e, "", e2);
            }
        }
        o();
        b("[debug>>] closed:" + Thread.currentThread().getId());
        this.k = null;
        this.r = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        synchronized (this.r) {
            b("[debug>>] doUnbind:" + Thread.currentThread().getId());
            if (this.l != null) {
                try {
                    this.l.b(this.q);
                    this.j.unbindService(this.r);
                    this.l = null;
                } catch (Exception e2) {
                    Log.e(e, "", e2);
                }
            }
        }
    }

    public boolean a(BluetoothDevice bluetoothDevice) {
        b("connect(" + bluetoothDevice + ")");
        if (this.l != null && p() && n(bluetoothDevice)) {
            try {
                return this.l.a(bluetoothDevice);
            } catch (RemoteException e2) {
                Log.e(e, Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        if (this.l != null) {
            return false;
        }
        Log.w(e, "Proxy not attached to service");
        return false;
    }

    public boolean b(BluetoothDevice bluetoothDevice) {
        b("disconnect(" + bluetoothDevice + ")");
        if (this.l != null && p() && n(bluetoothDevice)) {
            try {
                return this.l.b(bluetoothDevice);
            } catch (RemoteException e2) {
                Log.e(e, Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        if (this.l != null) {
            return false;
        }
        Log.w(e, "Proxy not attached to service");
        return false;
    }

    @Override // ecarx.bluetooth.BluetoothProfile
    public List<BluetoothDevice> b() {
        b("getConnectedDevices()");
        if (this.l != null && p()) {
            try {
                return this.l.a();
            } catch (RemoteException e2) {
                Log.e(e, Log.getStackTraceString(new Throwable()));
                return new ArrayList();
            }
        }
        if (this.l == null) {
            Log.w(e, "Proxy not attached to service");
        }
        return new ArrayList();
    }

    @Override // ecarx.bluetooth.BluetoothProfile
    public List<BluetoothDevice> a(int[] iArr) {
        b("getDevicesMatchingStates()");
        if (this.l != null && p()) {
            try {
                return this.l.a(iArr);
            } catch (RemoteException e2) {
                Log.e(e, Log.getStackTraceString(new Throwable()));
                return new ArrayList();
            }
        }
        if (this.l == null) {
            Log.w(e, "Proxy not attached to service");
        }
        return new ArrayList();
    }

    @Override // ecarx.bluetooth.BluetoothProfile
    public int c(BluetoothDevice bluetoothDevice) {
        b("getConnectionState(" + bluetoothDevice + ")");
        if (this.l != null && p() && n(bluetoothDevice)) {
            try {
                return this.l.c(bluetoothDevice);
            } catch (RemoteException e2) {
                Log.e(e, Log.getStackTraceString(new Throwable()));
                return 0;
            }
        }
        if (this.l != null) {
            return 0;
        }
        Log.w(e, "Proxy not attached to service");
        return 0;
    }

    public boolean a(BluetoothDevice bluetoothDevice, int i2) {
        b("setPriority(" + bluetoothDevice + ", " + i2 + ")");
        if (this.l != null && p() && n(bluetoothDevice)) {
            if (i2 != 0 && i2 != 100) {
                return false;
            }
            try {
                return this.l.a(bluetoothDevice, i2);
            } catch (RemoteException e2) {
                Log.e(e, Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        if (this.l != null) {
            return false;
        }
        Log.w(e, "Proxy not attached to service");
        return false;
    }

    public int d(BluetoothDevice bluetoothDevice) {
        b("getPriority(" + bluetoothDevice + ")");
        if (this.l != null && p() && n(bluetoothDevice)) {
            try {
                return this.l.d(bluetoothDevice);
            } catch (RemoteException e2) {
                Log.e(e, Log.getStackTraceString(new Throwable()));
                return 0;
            }
        }
        if (this.l != null) {
            return 0;
        }
        Log.w(e, "Proxy not attached to service");
        return 0;
    }

    public boolean e(BluetoothDevice bluetoothDevice) {
        b("startVoiceRecognition()");
        if (this.l != null && p() && n(bluetoothDevice)) {
            try {
                return this.l.e(bluetoothDevice);
            } catch (RemoteException e2) {
                Log.e(e, Log.getStackTraceString(new Throwable()));
            }
        }
        if (this.l == null) {
            Log.w(e, "Proxy not attached to service");
        }
        return false;
    }

    public boolean f(BluetoothDevice bluetoothDevice) {
        b("stopVoiceRecognition()");
        if (this.l != null && p() && n(bluetoothDevice)) {
            try {
                return this.l.f(bluetoothDevice);
            } catch (RemoteException e2) {
                Log.e(e, Log.getStackTraceString(new Throwable()));
            }
        }
        if (this.l == null) {
            Log.w(e, "Proxy not attached to service");
        }
        return false;
    }

    public boolean g(BluetoothDevice bluetoothDevice) {
        b("isAudioConnected()");
        if (this.l != null && p() && n(bluetoothDevice)) {
            try {
                return this.l.g(bluetoothDevice);
            } catch (RemoteException e2) {
                Log.e(e, Log.getStackTraceString(new Throwable()));
            }
        }
        if (this.l == null) {
            Log.w(e, "Proxy not attached to service");
        }
        return false;
    }

    public int h(BluetoothDevice bluetoothDevice) {
        b("getBatteryUsageHint()");
        if (this.l != null && p() && n(bluetoothDevice)) {
            try {
                return this.l.h(bluetoothDevice);
            } catch (RemoteException e2) {
                Log.e(e, Log.getStackTraceString(new Throwable()));
            }
        }
        if (this.l == null) {
            Log.w(e, "Proxy not attached to service");
        }
        return -1;
    }

    public static boolean a(Context context) {
        return false;
    }

    public boolean i(BluetoothDevice bluetoothDevice) {
        b("acceptIncomingConnect()");
        if (this.l != null && p() && n(bluetoothDevice)) {
            try {
                return this.l.i(bluetoothDevice);
            } catch (RemoteException e2) {
                Log.e(e, Log.getStackTraceString(new Throwable()));
            }
        }
        if (this.l == null) {
            Log.w(e, "Proxy not attached to service");
        }
        return false;
    }

    public boolean j(BluetoothDevice bluetoothDevice) {
        return false;
    }

    public int k(BluetoothDevice bluetoothDevice) {
        return 10;
    }

    public boolean c() {
        b("isAudioOn()");
        if (this.l != null && p()) {
            try {
                return this.l.e();
            } catch (RemoteException e2) {
                Log.e(e, Log.getStackTraceString(new Throwable()));
            }
        }
        if (this.l == null) {
            Log.w(e, "Proxy not attached to service");
        }
        return false;
    }

    public boolean d() {
        b("isConnected()");
        if (this.l != null && p()) {
            try {
                return this.l.f();
            } catch (RemoteException e2) {
                Log.e(e, Log.getStackTraceString(new Throwable()));
            }
        }
        if (this.l == null) {
            Log.w(e, "Proxy not attached to service");
        }
        return false;
    }

    public boolean e() {
        if (this.l != null && p()) {
            try {
                return this.l.g();
            } catch (RemoteException e2) {
                Log.e(e, e2.toString());
            }
        } else {
            Log.w(e, "Proxy not attached to service");
            Log.d(e, Log.getStackTraceString(new Throwable()));
        }
        return false;
    }

    public boolean f() {
        if (this.l != null && p()) {
            try {
                return this.l.h();
            } catch (RemoteException e2) {
                Log.e(e, e2.toString());
            }
        } else {
            Log.w(e, "Proxy not attached to service");
            Log.d(e, Log.getStackTraceString(new Throwable()));
        }
        return false;
    }

    public boolean l(BluetoothDevice bluetoothDevice) {
        return false;
    }

    public boolean m(BluetoothDevice bluetoothDevice) {
        return false;
    }

    public void a(int i2, int i3, int i4, String str, int i5) {
    }

    public void a(boolean z) {
    }

    public void a(int i2, int i3, int i4, int i5, boolean z, String str, int i6) {
    }

    public boolean a(BluetoothDevice bluetoothDevice, String str, String str2) {
        b("sendVendorSpecificResultCode()");
        return false;
    }

    private boolean p() {
        return this.m.d() == 12;
    }

    private boolean q() {
        return this.m.d() == 10;
    }

    private boolean n(BluetoothDevice bluetoothDevice) {
        return bluetoothDevice != null && BluetoothAdapter.d(bluetoothDevice.b());
    }

    private static void b(String str) {
        Log.d(e, str);
    }

    public void a(EventListener eventListener) {
        Log.d(e, "registerEventListener start");
        if (this.n != null) {
            if (eventListener != null) {
                Log.d(e, "registerEventListener:" + eventListener.getClass().getSimpleName() + ":" + eventListener);
            }
            if (eventListener != null && this.n != null && !this.n.contains(eventListener)) {
                this.n.add(eventListener);
            }
        }
    }

    public void b(EventListener eventListener) {
        Log.d(e, "unregisterEventListener start");
        if (this.n != null) {
            if (eventListener != null) {
                Log.d(e, "unregisterEventListener:" + eventListener.getClass().getSimpleName() + ":" + eventListener);
            }
            this.n.remove(eventListener);
        }
    }

    public boolean a(String str) {
        if (this.l != null && p()) {
            try {
                return this.l.a(str);
            } catch (RemoteException e2) {
                Log.e(e, e2.toString());
            }
        } else {
            Log.w(e, "Proxy not attached to service");
            Log.d(e, Log.getStackTraceString(new Throwable()));
        }
        return false;
    }

    public List<HfpClientCall> g() {
        if (this.l != null && p()) {
            try {
                return this.l.i();
            } catch (RemoteException e2) {
                Log.e(e, e2.toString());
            }
        } else {
            Log.w(e, "Proxy not attached to service");
            Log.d(e, Log.getStackTraceString(new Throwable()));
        }
        return null;
    }

    public boolean h() {
        if (this.l != null && p()) {
            try {
                return this.l.j();
            } catch (RemoteException e2) {
                Log.e(e, e2.toString());
            }
        } else {
            Log.w(e, "Proxy not attached to service");
            Log.d(e, Log.getStackTraceString(new Throwable()));
        }
        return false;
    }

    public boolean i() {
        if (this.l != null && p()) {
            try {
                return this.l.k();
            } catch (RemoteException e2) {
                Log.e(e, e2.toString());
            }
        } else {
            Log.w(e, "Proxy not attached to service");
            Log.d(e, Log.getStackTraceString(new Throwable()));
        }
        return false;
    }

    public boolean a(char c2) {
        if (this.l != null && p()) {
            try {
                return this.l.a(c2);
            } catch (RemoteException e2) {
                Log.e(e, e2.toString());
            }
        } else {
            Log.w(e, "Proxy not attached to service");
            Log.d(e, Log.getStackTraceString(new Throwable()));
        }
        return false;
    }

    public boolean b(boolean z) {
        b("phoneMicMuteCtrl");
        if (this.l != null && p() && d()) {
            try {
                return this.l.b(z);
            } catch (RemoteException e2) {
                Log.e(e, e2.toString());
            }
        } else {
            Log.w(e, "Proxy not attached to service");
            Log.d(e, Log.getStackTraceString(new Throwable()));
        }
        return false;
    }

    public boolean j() {
        b("getMicMuteState()");
        if (this.l != null && p() && d()) {
            try {
                return this.l.l();
            } catch (RemoteException e2) {
                Log.e(e, Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        if (this.l != null) {
            return false;
        }
        Log.w(e, "Proxy not attached to service");
        return false;
    }

    public String k() {
        b("getNetworkOperator()");
        if (this.l != null && p() && d()) {
            try {
                return this.l.b();
            } catch (RemoteException e2) {
                Log.e(e, Log.getStackTraceString(new Throwable()));
                return null;
            }
        }
        if (this.l != null) {
            return null;
        }
        Log.w(e, "Proxy not attached to service");
        return null;
    }

    public String l() {
        b("getSubscriberNumber()");
        if (this.l != null && p() && d()) {
            try {
                return this.l.c();
            } catch (RemoteException e2) {
                Log.e(e, Log.getStackTraceString(new Throwable()));
                return null;
            }
        }
        if (this.l != null) {
            return null;
        }
        Log.w(e, "Proxy not attached to service");
        return null;
    }

    public int m() {
        b("getSignalStrength()");
        if (this.l != null && p() && d()) {
            try {
                return this.l.d();
            } catch (RemoteException e2) {
                Log.e(e, Log.getStackTraceString(new Throwable()));
                return 0;
            }
        }
        if (this.l != null) {
            return 0;
        }
        Log.w(e, "Proxy not attached to service");
        return 0;
    }

    public boolean n() {
        b("isHfpRemoteTelecomServiceOn()");
        if (this.l != null && p() && d()) {
            try {
                return this.l.m();
            } catch (RemoteException e2) {
                Log.e(e, Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        if (this.l != null) {
            return false;
        }
        Log.w(e, "Proxy not attached to service");
        return false;
    }
}
