package ecarx.gyro;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class GyroNative {
    public static native int close_gyro();

    public static native int open_gyro();

    public static native int read_gyro(int[] iArr, int i);

    static {
        try {
            Log.i("JNI", "Trying to load libgyro_jni.so******");
            System.loadLibrary("gyro_jni");
        } catch (UnsatisfiedLinkError e) {
            Log.e("JNI", "Waring: could not laod libgyro_jni.so");
        }
    }
}
