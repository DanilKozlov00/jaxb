package ecarx.app;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class SWCStateHelper {
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 2;
    private static final String d = "SWCStateHelper";
    private static final boolean e = true;

    public static native int nativeGetSWCState();

    public static native boolean nativeSetSWCState(int i);

    public static int a() {
        int iNativeGetSWCState = nativeGetSWCState();
        Log.d(d, " getSWCState:" + iNativeGetSWCState);
        return iNativeGetSWCState;
    }

    public static boolean a(int i) {
        Log.d(d, "setSWCState :" + i);
        boolean zNativeSetSWCState = nativeSetSWCState(i);
        Log.d(d, "setSWCState ret :" + zNativeSetSWCState);
        return zNativeSetSWCState;
    }

    static {
        try {
            System.loadLibrary("ecarx_jni");
        } catch (UnsatisfiedLinkError e2) {
            Log.e(d, "WARING: could not load libecarx_jni.so");
        }
    }
}
