package ecarx.media;

import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.util.Log;
import ecarx.app.ContextHelper;
import ecarx.media.IECarXAudioService;
import ecarx.provider.ECarXSettings;

/* JADX INFO: loaded from: classes.dex */
public class ECarXAudioManager {
    public static final int a = 1;
    public static final int b = -1;
    public static final int c = 0;
    public static final int d = -2;
    public static final int e = -1;
    public static final int f = 0;
    public static final int g = 1;
    public static final int h = 2;
    public static final int i = 3;
    public static final int j = 4;
    public static final int k = 5;
    public static final int l = 6;
    public static final int m = 7;
    public static final int n = 10;
    public static final int o = 11;
    public static final int p = 12;
    private static String r = "ECarXAudioManager";
    private static boolean s = false;
    private static boolean t;
    private static IECarXAudioService u;
    private final Context q;
    private AudioManager v;
    private IBinder w = new Binder();

    static {
        t = s;
    }

    public ECarXAudioManager(Context context) {
        this.q = context;
        if (!q() && !p()) {
            throw new RuntimeException("ECARX Audio Service not available!");
        }
    }

    private boolean p() {
        IBinder service = ServiceManager.getService(ContextHelper.b);
        if (service == null) {
            Log.e(r, "Can't connect to ECarXAudioService, start and retry again !!! ");
            Intent intent = new Intent();
            intent.setAction("android.intent.action.START_ECARXAUDIO_SERVICE");
            intent.addCategory("android.intent.category.ECARXAUDIO");
            this.q.startService(intent);
            return false;
        }
        u = IECarXAudioService.Stub.a(service);
        Log.i(r, "Success connect to ECarXAudioService !!! ");
        return true;
    }

    private static boolean q() {
        return "google_sdk".equals(Build.PRODUCT) || "sdk".equals(Build.PRODUCT);
    }

    public void a(int i2, int i3) {
        if (!q()) {
            try {
                u.a(i2, i3);
            } catch (RemoteException e2) {
                Log.e(r, "Dead object in setEQGain", e2);
                p();
            }
        }
    }

    public int a(int i2) {
        if (q()) {
            return 0;
        }
        try {
            return u.a(i2);
        } catch (RemoteException e2) {
            Log.e(r, "Dead object in getEQGain", e2);
            p();
            return 0;
        }
    }

    public int a() {
        if (q()) {
            return 0;
        }
        try {
            return u.a();
        } catch (RemoteException e2) {
            Log.e(r, "Dead object in getEQNum", e2);
            p();
            return 0;
        }
    }

    public void b(int i2) {
        if (!q()) {
            try {
                u.b(i2);
            } catch (RemoteException e2) {
                Log.e(r, "Dead object in setDefaultEQ", e2);
                p();
            }
        }
    }

    public void b() {
        if (!q()) {
            try {
                u.b();
            } catch (RemoteException e2) {
                Log.e(r, "Dead object in restoreEQ", e2);
                p();
            }
        }
    }

    public void c(int i2) {
        if (!q()) {
            try {
                u.c(i2);
            } catch (RemoteException e2) {
                Log.e(r, "Dead object in setEQMode", e2);
                p();
            }
        }
    }

    public int c() {
        if (q()) {
            return 0;
        }
        try {
            return u.c();
        } catch (RemoteException e2) {
            Log.e(r, "Dead object in getEQMode", e2);
            p();
            return 0;
        }
    }

    public int d() {
        if (q()) {
            return 0;
        }
        try {
            return u.d();
        } catch (RemoteException e2) {
            Log.e(r, "Dead object in getFadeNum", e2);
            p();
            return 0;
        }
    }

    public int e() {
        if (q()) {
            return 0;
        }
        try {
            return u.e();
        } catch (RemoteException e2) {
            Log.e(r, "Dead object in getFade", e2);
            p();
            return 0;
        }
    }

    public int f() {
        if (q()) {
            return 0;
        }
        try {
            return u.f();
        } catch (RemoteException e2) {
            Log.e(r, "Dead object in getBalanceNum", e2);
            p();
            return 0;
        }
    }

    public int g() {
        if (q()) {
            return 0;
        }
        try {
            return u.g();
        } catch (RemoteException e2) {
            Log.e(r, "Dead object in getBalance", e2);
            p();
            return 0;
        }
    }

    public void b(int i2, int i3) {
        if (!q()) {
            try {
                u.b(i2, i3);
            } catch (RemoteException e2) {
                Log.e(r, "Dead object in setVolumeBalance", e2);
                p();
            }
        }
    }

    public void h() {
        if (!q()) {
            try {
                u.h();
            } catch (RemoteException e2) {
                Log.e(r, "Dead object in setDefaultVolumeBalance", e2);
                p();
            }
        }
    }

    public void i() {
        if (!q()) {
            try {
                u.i();
            } catch (RemoteException e2) {
                Log.e(r, "Dead object in restoreVolumeBalance", e2);
                p();
            }
        }
    }

    public void a(boolean z) {
        if (!q()) {
            try {
                u.a(z);
            } catch (RemoteException e2) {
                Log.e(r, "Dead object in enableLoudness", e2);
                p();
            }
        }
    }

    public void a(int[] iArr, int[] iArr2) {
        if (!q()) {
            try {
                u.a(iArr, iArr2);
            } catch (RemoteException e2) {
                Log.e(r, "Dead object in setVspeedVolumeParam", e2);
                p();
            }
        }
    }

    public void b(int[] iArr, int[] iArr2) {
        if (!q()) {
            try {
                u.b(iArr, iArr2);
            } catch (RemoteException e2) {
                Log.e(r, "Dead object in setVspeedVolumeParam", e2);
                p();
            }
        }
    }

    public void d(int i2) {
        if (!q()) {
            try {
                u.e(i2);
            } catch (RemoteException e2) {
                Log.e(r, "Dead object in setOutputVolume", e2);
                p();
            }
        }
    }

    public int j() {
        if (q()) {
            return 0;
        }
        try {
            return u.j();
        } catch (RemoteException e2) {
            Log.e(r, "Dead object in getOutputVolume", e2);
            p();
            return 0;
        }
    }

    public int k() {
        if (q()) {
            return 0;
        }
        try {
            return u.k();
        } catch (RemoteException e2) {
            Log.e(r, "Dead object in getOutputMaxVolume", e2);
            p();
            return 0;
        }
    }

    public void e(int i2) {
        if (!q()) {
            try {
                u.d(i2);
            } catch (RemoteException e2) {
                Log.e(r, "Dead object in saveOutputVolume", e2);
                p();
            }
        }
    }

    public int l() {
        int iK = k() / 2;
        int iK2 = k() / 4;
        int iJ = j();
        if (iJ <= iK) {
            iK = iJ < iK2 ? iK2 : iJ;
        }
        d(iK);
        return iK;
    }

    public boolean m() {
        if (q()) {
            return false;
        }
        try {
            return u.l();
        } catch (RemoteException e2) {
            Log.e(r, "Dead object in isMuteAll", e2);
            p();
            return false;
        }
    }

    public void n() {
        if (!q()) {
            try {
                u.m();
            } catch (RemoteException e2) {
                Log.e(r, "Dead object in muteAll", e2);
                p();
            }
        }
    }

    public void b(boolean z) {
        if (!q()) {
            try {
                u.b(z);
            } catch (RemoteException e2) {
                Log.e(r, "Dead object in setMute", e2);
                p();
            }
        }
    }

    public void f(int i2) {
        if (!q()) {
            try {
                u.f(i2);
            } catch (RemoteException e2) {
                Log.e(r, "Dead object in setChimeVolume", e2);
                p();
            }
        }
    }

    public boolean g(int i2) {
        if (this.v == null) {
            this.v = new AudioManager(this.q);
        }
        return this.v.isStreamMute(i2);
    }

    public int h(int i2) {
        if (this.v == null) {
            this.v = new AudioManager(this.q);
        }
        AudioManager audioManager = this.v;
        return AudioManager.DEFAULT_STREAM_VOLUME[i2];
    }

    public void c(boolean z) {
        if (this.v == null) {
            this.v = new AudioManager(this.q);
        }
        this.v.setTBoxScoOn(z);
    }

    public boolean o() {
        if (this.v == null) {
            this.v = new AudioManager(this.q);
        }
        return this.v.isTBoxScoOn();
    }

    public void i(int i2) {
        if (r()) {
            if (this.v == null) {
                this.v = new AudioManager(this.q);
            }
            this.v.playHardKeySoundEffect(i2);
        }
    }

    private boolean r() {
        return ECarXSettings.System.b(this.q.getContentResolver(), ECarXSettings.System.j, 1) != 0;
    }
}
