package ecarx.bluetooth;

import android.content.Context;
import android.media.AudioManager;
import android.util.Log;
import ecarx.bluetooth.BluetoothHeadset;
import ecarx.bluetooth.BluetoothProfile;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ECarXBluetoothCarHeadset {
    private static final String b = ECarXBluetoothCarHeadset.class.getSimpleName();
    private static ECarXBluetoothCarHeadset h;
    private AudioManager c;
    private final Context d;
    private BluetoothHeadset e;
    private BluetoothDevice f;
    private boolean g = false;
    private List<HeadsetEventListener> i = new ArrayList();
    private BluetoothProfile.ServiceListener j = new BluetoothProfile.ServiceListener() { // from class: ecarx.bluetooth.ECarXBluetoothCarHeadset.1
        @Override // ecarx.bluetooth.BluetoothProfile.ServiceListener
        public void a(int i, BluetoothProfile bluetoothProfile) {
            ECarXBluetoothCarHeadset.this.e = (BluetoothHeadset) bluetoothProfile;
            ECarXBluetoothCarHeadset.this.g = true;
            ECarXBluetoothCarHeadset.this.e.a(ECarXBluetoothCarHeadset.this.a);
            ECarXBluetoothCarHeadset.this.a(2);
        }

        @Override // ecarx.bluetooth.BluetoothProfile.ServiceListener
        public void c(int i) {
            Log.d(ECarXBluetoothCarHeadset.b, "onServiceDisconnected...");
            ECarXBluetoothCarHeadset.this.g = false;
            ECarXBluetoothCarHeadset.this.a(0);
            if (ECarXBluetoothCarHeadset.this.e != null) {
                ECarXBluetoothCarHeadset.this.e.b(ECarXBluetoothCarHeadset.this.a);
            }
            ECarXBluetoothCarHeadset.this.e = null;
        }
    };
    BluetoothHeadset.EventListener a = new BluetoothHeadset.EventListener() { // from class: ecarx.bluetooth.ECarXBluetoothCarHeadset.2
        @Override // ecarx.bluetooth.BluetoothHeadset.EventListener
        public void a(BluetoothHeadset.EventListener.Event event, int i, String str) {
            Log.d(ECarXBluetoothCarHeadset.b, "event --->" + event + " i ---> [" + i + "] , s---> " + str);
            switch (AnonymousClass3.a[event.ordinal()]) {
                case 1:
                    ECarXBluetoothCarHeadset.this.u();
                    break;
                case 2:
                    ECarXBluetoothCarHeadset.this.v();
                    break;
                case 3:
                    ECarXBluetoothCarHeadset.this.b(str);
                    break;
                case 4:
                    ECarXBluetoothCarHeadset.this.d(str);
                    break;
                case 5:
                    ECarXBluetoothCarHeadset.this.e(str);
                    break;
                case 7:
                    ECarXBluetoothCarHeadset.this.w();
                    break;
                case 8:
                    ECarXBluetoothCarHeadset.this.x();
                    ECarXBluetoothCarHeadset.this.a(0);
                    break;
                case 9:
                    ECarXBluetoothCarHeadset.this.f(str);
                    break;
                case 10:
                    ECarXBluetoothCarHeadset.this.b(i);
                    break;
                case 11:
                    ECarXBluetoothCarHeadset.this.c(str);
                    break;
            }
        }
    };

    public interface HeadsetEventListener {
        void a();

        void a(int i);

        void a(String str);

        void a(boolean z);

        void b();

        void b(String str);

        void c();

        void c(String str);

        void d();

        void d(String str);

        void e(String str);

        void f(String str);
    }

    private ECarXBluetoothCarHeadset(Context context) {
        this.d = context;
        t();
        this.c = new AudioManager(context);
    }

    public BluetoothDevice a() {
        return this.f;
    }

    private void t() {
        BluetoothAdapter.a().a(this.d, this.j, 1);
    }

    /* JADX INFO: renamed from: ecarx.bluetooth.ECarXBluetoothCarHeadset$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] a = new int[BluetoothHeadset.EventListener.Event.values().length];

        static {
            try {
                a[BluetoothHeadset.EventListener.Event.EVENT_HFP_AUDIO_ESTABLISHED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[BluetoothHeadset.EventListener.Event.EVENT_HFP_AUDIO_RELEASED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                a[BluetoothHeadset.EventListener.Event.EVENT_HFP_INCOMING_CALL.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                a[BluetoothHeadset.EventListener.Event.EVENT_HFP_ONGOING_CALL.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                a[BluetoothHeadset.EventListener.Event.EVENT_HFP_OUTGOING_CALL.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                a[BluetoothHeadset.EventListener.Event.EVENT_HFP_PHONE_INFO.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                a[BluetoothHeadset.EventListener.Event.EVENT_HFP_SERVICE_ESTABLISHED.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                a[BluetoothHeadset.EventListener.Event.EVENT_HFP_SERVICE_RELEASED.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                a[BluetoothHeadset.EventListener.Event.EVENT_HFP_STANDBY.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                a[BluetoothHeadset.EventListener.Event.EVENT_HFP_RINGING.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
            try {
                a[BluetoothHeadset.EventListener.Event.EVENT_HFP_ONGOING_WAITING.ordinal()] = 11;
            } catch (NoSuchFieldError e11) {
            }
            try {
                a[BluetoothHeadset.EventListener.Event.EVENT_HFP_ALERTING.ordinal()] = 12;
            } catch (NoSuchFieldError e12) {
            }
        }
    }

    public static ECarXBluetoothCarHeadset a(Context context) {
        if (h == null) {
            synchronized (ECarXBluetoothCarHeadset.class) {
                if (h == null) {
                    h = new ECarXBluetoothCarHeadset(context);
                }
            }
        }
        return h;
    }

    public boolean a(BluetoothDevice bluetoothDevice) {
        if (this.e == null) {
            return false;
        }
        this.f = bluetoothDevice;
        List<BluetoothDevice> listB = this.e.b();
        if (listB != null) {
            Iterator<BluetoothDevice> it = listB.iterator();
            while (it.hasNext()) {
                this.e.b(it.next());
            }
        }
        return this.e.a(bluetoothDevice);
    }

    public boolean b(BluetoothDevice bluetoothDevice) {
        if (this.e == null) {
            return false;
        }
        this.f = null;
        List<BluetoothDevice> listB = this.e.b();
        if (listB.isEmpty() || !listB.get(0).equals(bluetoothDevice)) {
            return false;
        }
        if (this.e.d(bluetoothDevice) > 100) {
            this.e.a(bluetoothDevice, 100);
        }
        return this.e.b(bluetoothDevice);
    }

    public BluetoothDevice b() {
        return this.f;
    }

    public int c(BluetoothDevice bluetoothDevice) {
        return this.e.d(bluetoothDevice);
    }

    public void a(BluetoothDevice bluetoothDevice, int i) {
        this.e.a(bluetoothDevice, i);
    }

    public void d(BluetoothDevice bluetoothDevice) {
        this.f = bluetoothDevice;
    }

    public boolean e(BluetoothDevice bluetoothDevice) {
        return BluetoothAdapter.a().c(1) == 2;
    }

    public int f(BluetoothDevice bluetoothDevice) {
        if (this.e == null) {
            return 0;
        }
        return this.e.c(bluetoothDevice);
    }

    public boolean c() {
        return this.g;
    }

    public boolean d() {
        return e() == 2;
    }

    public int e() {
        return BluetoothAdapter.a().c(1);
    }

    public boolean f() {
        if (this.e != null) {
            return this.e.c();
        }
        return false;
    }

    public void a(HeadsetEventListener headsetEventListener) {
        synchronized (this.i) {
            if (!this.i.contains(headsetEventListener)) {
                this.i.add(headsetEventListener);
            }
        }
    }

    public void b(HeadsetEventListener headsetEventListener) {
        synchronized (this.i) {
            this.i.remove(headsetEventListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u() {
        synchronized (this.i) {
            Iterator<HeadsetEventListener> it = this.i.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        synchronized (this.i) {
            Iterator<HeadsetEventListener> it = this.i.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        synchronized (this.i) {
            Iterator<HeadsetEventListener> it = this.i.iterator();
            while (it.hasNext()) {
                it.next().a(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        synchronized (this.i) {
            for (HeadsetEventListener headsetEventListener : this.i) {
                Log.d(b, " waitingCall number : " + str);
                headsetEventListener.e(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(String str) {
        synchronized (this.i) {
            Iterator<HeadsetEventListener> it = this.i.iterator();
            while (it.hasNext()) {
                it.next().c(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w() {
        synchronized (this.i) {
            Iterator<HeadsetEventListener> it = this.i.iterator();
            while (it.hasNext()) {
                it.next().c();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(String str) {
        synchronized (this.i) {
            Iterator<HeadsetEventListener> it = this.i.iterator();
            while (it.hasNext()) {
                it.next().b(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        synchronized (this.i) {
            Iterator<HeadsetEventListener> it = this.i.iterator();
            while (it.hasNext()) {
                it.next().d();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        synchronized (this.i) {
            Iterator<HeadsetEventListener> it = this.i.iterator();
            while (it.hasNext()) {
                it.next().a(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(String str) {
        synchronized (this.i) {
            Iterator<HeadsetEventListener> it = this.i.iterator();
            while (it.hasNext()) {
                it.next().d(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i) {
        boolean z = false;
        if (i == 0) {
            z = true;
        } else if (i == 1) {
        }
        synchronized (this.i) {
            Iterator<HeadsetEventListener> it = this.i.iterator();
            while (it.hasNext()) {
                it.next().a(z);
            }
        }
    }

    public boolean g() {
        if (this.e != null) {
            boolean zH = this.e.h();
            Log.d(b, " answerCall result : " + zH);
            return zH;
        }
        Log.d(b, " answerCall error, mService is null");
        return false;
    }

    public boolean h() {
        if (this.e != null) {
            boolean zI = this.e.i();
            Log.d(b, " cancelCall result : " + zI);
            return zI;
        }
        Log.d(b, " hangup error, mService is null");
        return false;
    }

    public boolean a(String str) {
        if (this.e != null) {
            boolean zA = this.e.a(str);
            Log.d(b, " dial result : " + zA);
            return zA;
        }
        Log.d(b, " dial error : " + str + " , mService is null");
        return false;
    }

    public List<HfpClientCall> i() {
        if (this.e != null) {
            return this.e.g();
        }
        Log.d(b, " getHfpCallList error mService is null");
        return null;
    }

    public boolean a(char c) {
        if (this.e != null) {
            boolean zA = this.e.a(c);
            Log.d(b, " transferDTMF result : " + zA);
            return zA;
        }
        Log.d(b, " transferDTMF error, mService is null");
        return false;
    }

    public void g(BluetoothDevice bluetoothDevice) {
        if (this.e != null) {
            Log.d(b, " acceptIncomingConnect result : " + this.e.i(bluetoothDevice));
        } else {
            Log.d(b, " transferDTMF error, mService is null");
        }
    }

    public boolean j() {
        if (this.e != null) {
            boolean zE = this.e.e();
            if (this.c != null) {
                Log.d(b, " setVoiceFadeout process ");
                this.c.setVoiceFadeInOut(false);
            }
            Log.d(b, " connectAudio result : " + zE);
            return zE;
        }
        Log.d(b, " connectAudio error, mService is null");
        return false;
    }

    public boolean k() {
        if (this.e != null) {
            if (this.c != null) {
                Log.d(b, " setVoiceFadeIn process ");
                this.c.setVoiceFadeInOut(true);
            }
            boolean zF = this.e.f();
            Log.d(b, " disconnectAudio result : " + zF);
            return zF;
        }
        Log.d(b, " disconnectAudio error, mService is null");
        return false;
    }

    public boolean a(boolean z) {
        if (this.e != null) {
            boolean zB = this.e.b(z);
            Log.d(b, " phoneMicMuteCtrl result : " + zB);
            return zB;
        }
        Log.d(b, " phoneMicMuteCtrl error, mService is null");
        return false;
    }

    public boolean l() {
        if (this.e != null) {
            boolean zJ = this.e.j();
            Log.d(b, " getMicMuteState result : " + zJ);
            return zJ;
        }
        Log.d(b, " getMicMuteState error, mService is null");
        return false;
    }

    public void b(boolean z) {
        if (this.e != null) {
            this.e.a(z);
        } else {
            Log.d(b, " roamChanged error, mService is null");
        }
    }

    public String m() {
        if (this.e != null) {
            return this.e.l();
        }
        Log.d(b, "getSubscriberNumber error, mService is null");
        return null;
    }

    public boolean n() {
        if (this.e != null) {
            boolean zN = this.e.n();
            Log.d(b, " isHfpRemoteTelecomServiceOn result : " + zN);
            return zN;
        }
        Log.d(b, " isHfpRemoteTelecomServiceOn error, mService is null");
        return false;
    }

    public void a(int i, int i2, int i3, String str, int i4) {
        if (this.e != null) {
            this.e.a(i, i2, i3, str, i4);
        } else {
            Log.d(b, " mService error, mService is null");
        }
    }

    public boolean o() {
        if (this.e != null && this.f != null) {
            Log.d(b, " startVoiceRecognition result : " + this.e.e(this.f));
            return false;
        }
        Log.d(b, " startVoiceRecognition error, mService is null");
        return false;
    }

    public boolean p() {
        if (this.e != null && this.f != null) {
            Log.d(b, " stopVoiceRecognition result : " + this.e.f(this.f));
            return false;
        }
        Log.d(b, " stopVoiceRecognition error, mService is null");
        return false;
    }

    public void q() {
        if (this.e != null && this.f != null) {
            Log.d(b, " startScoUsingVirtualVoiceCall result : " + this.e.l(this.f));
        } else {
            Log.d(b, " startScoUsingVirtualVoiceCall error, mService is null");
        }
    }

    public void r() {
        if (this.e != null && this.f != null) {
            Log.d(b, " stopScoUsingVirtualVoiceCall result : " + this.e.m(this.f));
        } else {
            Log.d(b, " stopScoUsingVirtualVoiceCall error, mService is null");
        }
    }
}
