package ecarx.media;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class ECarXAudioSystem {
    public static final String a = "ECarXAudioSystem";
    public static final int b = 0;
    public static final int c = 1;
    public static final int d = 100;
    private static ErrorCallback e;

    public interface ErrorCallback {
        void a(int i);
    }

    public static native int enableLoudness(boolean z);

    public static native int getBalanceNum();

    public static native int getEQNum();

    public static native int getFadeNum();

    public static native int getOutputVolume();

    public static native int muteAll(boolean z);

    public static native int setChimeVolume(int i);

    public static native int setEQGain(int i, int i2);

    public static native int setEQMode(int i);

    public static native int setLoudness(int i);

    public static native int setOutputVolume(int i);

    public static native int setVolumeBalance(int i, int i2);

    public static native int setVolumeCoef(int i);

    public static native boolean test();

    static {
        try {
            System.loadLibrary("ecarx_media_jni");
            Log.i(a, "Loaded libecarx_media_jni.so...");
        } catch (UnsatisfiedLinkError e2) {
            Log.e(a, "WARING : could not load libecarx_media_jni.so");
        }
    }

    public static void a(ErrorCallback errorCallback) {
        e = errorCallback;
    }

    private static void a(int i) {
        if (e != null) {
            e.a(i);
        }
    }
}
