package ecarx.media;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import ecarx.media.IIPodService;

/* JADX INFO: loaded from: classes.dex */
public class ECarXIPodManager {
    private static String b = "ECarXIPodManager";
    private static boolean c = true;
    private static boolean d;
    private final Context a;
    private IIPodService e = null;
    private boolean f = false;
    private ServiceConnection g = new ServiceConnection() { // from class: ecarx.media.ECarXIPodManager.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Log.i(ECarXIPodManager.b, "IPod: Service Connected");
            ECarXIPodManager.this.e = IIPodService.Stub.a(iBinder);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Log.i(ECarXIPodManager.b, "IPod: Service Connected");
            ECarXIPodManager.this.e = null;
        }
    };

    static {
        d = c;
    }

    public ECarXIPodManager(Context context) {
        this.a = context;
        u();
    }

    private void u() {
        this.a.bindService(new Intent(IIPodService.class.getName()), this.g, 0);
    }

    int a() {
        if (this.e == null) {
            Log.e(b, "play() : IPodService not connected !");
            return -1;
        }
        try {
            return this.e.a();
        } catch (Exception e) {
            Log.e(b, "play() : Exception -- " + e);
            u();
            return -1;
        }
    }

    int b() {
        if (this.e == null) {
            Log.e(b, "pause() : IPodService not connected !");
            return -1;
        }
        try {
            return this.e.b();
        } catch (Exception e) {
            Log.e(b, "pause() : Exception -- " + e);
            u();
            return -1;
        }
    }

    int c() {
        if (this.e == null) {
            Log.e(b, "stop() : IPodService not connected !");
            return -1;
        }
        try {
            return this.e.c();
        } catch (Exception e) {
            Log.e(b, "stop() : Exception -- " + e);
            u();
            return -1;
        }
    }

    int d() {
        if (this.e == null) {
            Log.e(b, "prev() : IPodService not connected !");
            return -1;
        }
        try {
            return this.e.d();
        } catch (Exception e) {
            Log.e(b, "prev() : Exception -- " + e);
            u();
            return -1;
        }
    }

    int e() {
        if (this.e == null) {
            Log.e(b, "next() : IPodService not connected !");
            return -1;
        }
        try {
            return this.e.e();
        } catch (Exception e) {
            Log.e(b, "next() : Exception -- " + e);
            u();
            return -1;
        }
    }

    int f() {
        if (this.e == null) {
            Log.e(b, "currentTrackInfo() : IPodService not connected !");
            return -1;
        }
        try {
            return this.e.f();
        } catch (Exception e) {
            Log.e(b, "currentTrackInfo() : Exception -- " + e);
            u();
            return -1;
        }
    }

    int a(int i) {
        if (this.e == null) {
            Log.e(b, "setShuffle() : IPodService not connected !");
            return -1;
        }
        try {
            return this.e.a(i);
        } catch (Exception e) {
            Log.e(b, "setShuffle() : Exception -- " + e);
            u();
            return -1;
        }
    }

    int g() {
        if (this.e == null) {
            Log.e(b, "getShuffle() : IPodService not connected !");
            return -1;
        }
        try {
            return this.e.g();
        } catch (Exception e) {
            Log.e(b, "getShuffle() : Exception -- " + e);
            u();
            return -1;
        }
    }

    int b(int i) {
        if (this.e == null) {
            Log.e(b, "setRepeat() : IPodService not connected !");
            return -1;
        }
        try {
            return this.e.b(i);
        } catch (Exception e) {
            Log.e(b, "setRepeat() : Exception -- " + e);
            u();
            return -1;
        }
    }

    int h() {
        if (this.e == null) {
            Log.e(b, "getRepeat() : IPodService not connected !");
            return -1;
        }
        try {
            return this.e.h();
        } catch (Exception e) {
            Log.e(b, "getRepeat() : Exception -- " + e);
            u();
            return -1;
        }
    }

    int c(int i) {
        if (this.e == null) {
            Log.e(b, "setCategory() : IPodService not connected !");
            return -1;
        }
        try {
            return this.e.c(i);
        } catch (Exception e) {
            Log.e(b, "setCategory() : Exception -- " + e);
            u();
            return -1;
        }
    }

    int d(int i) {
        if (this.e == null) {
            Log.e(b, "setHierarchy() : IPodService not connected !");
            return -1;
        }
        try {
            return this.e.d(i);
        } catch (Exception e) {
            Log.e(b, "setHierarchy() : Exception -- " + e);
            u();
            return -1;
        }
    }

    int i() {
        if (this.e == null) {
            Log.e(b, "getCategory() : IPodService not connected !");
            return -1;
        }
        try {
            return this.e.i();
        } catch (Exception e) {
            Log.e(b, "getCategory() : Exception -- " + e);
            u();
            return -1;
        }
    }

    int e(int i) {
        if (this.e == null) {
            Log.e(b, "selectDB() : IPodService not connected !");
            return -1;
        }
        try {
            return this.e.e(i);
        } catch (Exception e) {
            Log.e(b, "selectDB() : Exception -- " + e);
            u();
            return -1;
        }
    }

    int a(int i, int i2) {
        if (this.e == null) {
            Log.e(b, "getRecords() : IPodService not connected !");
            return -1;
        }
        try {
            return this.e.a(i, i2);
        } catch (Exception e) {
            Log.e(b, "getRecords() : Exception -- " + e);
            u();
            return -1;
        }
    }

    int j() {
        if (this.e == null) {
            Log.e(b, "getRecordCount() : IPodService not connected !");
            return -1;
        }
        try {
            return this.e.j();
        } catch (Exception e) {
            Log.e(b, "getRecordCount() : Exception -- " + e);
            u();
            return -1;
        }
    }

    String f(int i) {
        if (this.e == null) {
            Log.e(b, "getRecord() : IPodService not connected !");
            return null;
        }
        try {
            return this.e.f(i);
        } catch (Exception e) {
            Log.e(b, "getRecord() : Exception -- " + e);
            u();
            return null;
        }
    }

    int a(int i, int[] iArr, boolean z) {
        if (this.e == null) {
            Log.e(b, "getVideoCategories() : IPodService not connected !");
            return -1;
        }
        try {
            return this.e.a(i, iArr, z);
        } catch (Exception e) {
            Log.e(b, "getVideoCategories() : Exception -- " + e);
            u();
            return -1;
        }
    }

    int b(int i, int[] iArr, boolean z) {
        if (this.e == null) {
            Log.e(b, "getAudioCategories() : IPodService not connected !");
            return -1;
        }
        try {
            return this.e.b(i, iArr, z);
        } catch (Exception e) {
            Log.e(b, "getAudioCategories() : Exception -- " + e);
            u();
            return -1;
        }
    }

    int k() {
        if (this.e == null) {
            Log.e(b, "startFFW() : IPodService not connected !");
            return -1;
        }
        try {
            return this.e.k();
        } catch (Exception e) {
            Log.e(b, "startFFW() : Exception -- " + e);
            u();
            return -1;
        }
    }

    int l() {
        if (this.e == null) {
            Log.e(b, "startRew() : IPodService not connected !");
            return -1;
        }
        try {
            return this.e.l();
        } catch (Exception e) {
            Log.e(b, "startRew() : Exception -- " + e);
            u();
            return -1;
        }
    }

    int m() {
        if (this.e == null) {
            Log.e(b, "stopFFWREW() : IPodService not connected !");
            return -1;
        }
        try {
            return this.e.m();
        } catch (Exception e) {
            Log.e(b, "stopFFWREW() : Exception -- " + e);
            u();
            return -1;
        }
    }

    int g(int i) {
        if (this.e == null) {
            Log.e(b, "setPosition() : IPodService not connected !");
            return -1;
        }
        try {
            return this.e.g(i);
        } catch (Exception e) {
            Log.e(b, "setPosition() : Exception -- " + e);
            u();
            return -1;
        }
    }

    boolean n() {
        if (this.e == null) {
            Log.e(b, "isOnGettingArtwork() : IPodService not connected !");
            return false;
        }
        try {
            return this.e.n();
        } catch (Exception e) {
            Log.e(b, "isOnGettingArtwork() : Exception -- " + e);
            u();
            return false;
        }
    }

    int o() {
        if (this.e == null) {
            Log.e(b, "getPlayState() : IPodService not connected !");
            return -1;
        }
        try {
            return this.e.o();
        } catch (Exception e) {
            Log.e(b, "getPlayState() : Exception -- " + e);
            u();
            return -1;
        }
    }

    boolean p() {
        if (this.e == null) {
            Log.e(b, "isIPodConnected() : IPodService not connected !");
            return false;
        }
        try {
            return this.e.p();
        } catch (Exception e) {
            Log.e(b, "isIPodConnected() : Exception -- " + e);
            u();
            return false;
        }
    }

    boolean q() {
        if (this.e == null) {
            Log.e(b, "isAudioMode() : IPodService not connected !");
            return false;
        }
        try {
            return this.e.q();
        } catch (Exception e) {
            Log.e(b, "isAudioMode() : Exception -- " + e);
            u();
            return false;
        }
    }

    int r() {
        if (this.e == null) {
            Log.e(b, "enterVideoOutMode() : IPodService not connected !");
            return -1;
        }
        try {
            this.e.r();
            return 1;
        } catch (Exception e) {
            Log.e(b, "enterVideoOutMode() : Exception -- " + e);
            u();
            return -1;
        }
    }

    int s() {
        if (this.e == null) {
            Log.e(b, "exitVideoOutMode() : IPodService not connected !");
            return -1;
        }
        try {
            this.e.s();
            return 1;
        } catch (Exception e) {
            Log.e(b, "exitVideoOutMode() : Exception -- " + e);
            u();
            return -1;
        }
    }

    int h(int i) {
        if (this.e == null) {
            Log.e(b, "getVideoOutOptions() : IPodService not connected !");
            return -1;
        }
        try {
            return this.e.h(i);
        } catch (Exception e) {
            Log.e(b, "getVideoOutOptions() : Exception -- " + e);
            u();
            return -1;
        }
    }

    int i(int i) {
        if (this.e == null) {
            Log.e(b, "setVideoOutOptions() : IPodService not connected !");
            return -1;
        }
        try {
            this.e.i(i);
            return 1;
        } catch (Exception e) {
            Log.e(b, "setVideoOutOptions() : Exception -- " + e);
            u();
            return -1;
        }
    }

    int j(int i) {
        if (this.e == null) {
            Log.e(b, "setIpodStateChange() : IPodService not connected !");
            return -1;
        }
        try {
            this.e.j(i);
            return 1;
        } catch (Exception e) {
            Log.e(b, "setIpodStateChange() : Exception -- " + e);
            u();
            return -1;
        }
    }

    int k(int i) {
        if (this.e == null) {
            Log.e(b, "vo_action() : IPodService not connected !");
            return -1;
        }
        try {
            this.e.k(i);
            return 1;
        } catch (Exception e) {
            Log.e(b, "vo_action() : Exception -- " + e);
            u();
            return -1;
        }
    }

    int l(int i) {
        if (this.e == null) {
            Log.e(b, "setCategories() : IPodService not connected !");
            return -1;
        }
        try {
            this.e.l(i);
            return 1;
        } catch (Exception e) {
            Log.e(b, "setCategories() : Exception -- " + e);
            u();
            return -1;
        }
    }
}
