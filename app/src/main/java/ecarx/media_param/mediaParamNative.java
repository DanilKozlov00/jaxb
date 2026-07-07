package ecarx.media_param;

import android.content.Context;
import android.util.Slog;

/* JADX INFO: loaded from: classes.dex */
public class mediaParamNative {
    private static final String a = "Media_Param";
    private static mediaParamNative b = null;
    private Context c;

    static native int nativeGetCameraBrightness(int i);

    static native int nativeGetCameraContrast(int i);

    static native int nativeGetLcdContrast();

    static native int nativeInit();

    static native int nativeSetCameraBrightness(int i, int i2);

    static native int nativeSetCameraContrast(int i, int i2);

    static native int nativeSetLcdContrast(int i);

    static {
        try {
            Slog.e(a, String.format("Trying to load libecarx_jni.so", new Object[0]));
            System.loadLibrary("ecarx_jni");
            nativeInit();
        } catch (UnsatisfiedLinkError e) {
            Slog.e(a, String.format("load libecarx_jni.so error", new Object[0]));
        }
    }

    public static mediaParamNative a(Context context) {
        if (b == null) {
            b = new mediaParamNative(context);
        }
        return b;
    }

    private mediaParamNative(Context context) {
        this.c = context;
        try {
            nativeInit();
        } catch (UnsatisfiedLinkError e) {
        }
    }

    public int a(int i) {
        int i2 = (int) (1.0f * i);
        Slog.d(a, "---------set lcd contrast to " + i);
        try {
            return nativeSetLcdContrast(i2);
        } catch (Exception e) {
            Slog.e(a, "Failed to set lcd contrast", e);
            return 0;
        }
    }

    public int a() {
        int iNativeGetLcdContrast = 0;
        Slog.d(a, "---------get lcd contrast");
        try {
            iNativeGetLcdContrast = nativeGetLcdContrast();
        } catch (Exception e) {
            Slog.e(a, "Failed to get lcd contrast", e);
        }
        Slog.d(a, "---------get lcd contrast :" + iNativeGetLcdContrast);
        return (int) (iNativeGetLcdContrast * 0.0f);
    }

    public int a(int i, int i2) {
        Slog.d(a, "---------set camera " + i + " contrast to " + i2);
        try {
            return nativeSetCameraContrast(i, i2);
        } catch (Exception e) {
            Slog.e(a, "Failed to set camera contrast", e);
            return -1;
        }
    }

    public int b(int i) {
        int iNativeGetCameraContrast = 0;
        Slog.d(a, "---------get camera contrast id " + i);
        try {
            iNativeGetCameraContrast = nativeGetCameraContrast(i);
        } catch (Exception e) {
            Slog.e(a, "Failed to get camera contrast", e);
        }
        Slog.d(a, "---------get camera contrast id " + i + " :" + iNativeGetCameraContrast);
        return iNativeGetCameraContrast;
    }

    public int b(int i, int i2) {
        Slog.d(a, "---------set camera " + i + " brightness to " + i2);
        try {
            return nativeSetCameraBrightness(i, i2);
        } catch (Exception e) {
            Slog.e(a, "Failed to set camera brightness", e);
            return 0;
        }
    }

    public int c(int i) {
        int iNativeGetCameraBrightness = 0;
        Slog.d(a, "---------get camera brightness id " + i);
        try {
            iNativeGetCameraBrightness = nativeGetCameraBrightness(i);
        } catch (Exception e) {
            Slog.e(a, "Failed to get camera brightnss", e);
        }
        Slog.d(a, "---------get camera brightness id " + i + " :" + iNativeGetCameraBrightness);
        return iNativeGetCameraBrightness;
    }
}
