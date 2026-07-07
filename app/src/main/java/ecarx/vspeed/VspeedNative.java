package ecarx.vspeed;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class VspeedNative {
    public static native int close_vspeed();

    public static native int open_vspeed();

    public static native int read_vspeed(int[] iArr, int i);

    static {
        try {
            Log.i("JNI", "Trying to load libvspeed_jni.so******");
            System.loadLibrary("vspeed_jni");
        } catch (UnsatisfiedLinkError e) {
            Log.e("JNI", "Waring: could not laod libvspeed_jni.so");
        }
    }
}
