package ecarx.auxvideo;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class AuxVideo {
    public static final int a = 1;
    public static final int b = 2;
    public static final int c = 4;
    public static final int d = 0;
    public static final int e = 1;
    public static final int f = 2;
    public static final int g = 7;
    public static final int h = 0;
    public static final int i = 0;
    public static final int j = -1;
    private static final String k = AuxVideo.class.getSimpleName();

    public static native int disable_color_key();

    public static native int enable_color_key();

    public static native int getAuxVideoLock();

    public static native int getAuxVideoState();

    public static native int getAuxVideoTunnel();

    public static native int setAuxVideoTunnel();

    public static native int setAuxVideoTunnelBack();

    public static native int start();

    public static native int stop();

    static {
        try {
            Log.i("JNI", "Trying to load libauxvideo_jni.so*******************************************");
            System.loadLibrary("auxvideo_jni");
        } catch (UnsatisfiedLinkError e2) {
            Log.e("JNI", "WARING:could not load libauxvideo_jni.so");
        }
    }
}
