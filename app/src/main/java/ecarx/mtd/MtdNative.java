package ecarx.mtd;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class MtdNative {
    public static native int mtd_set_recovery_boot(String str);

    static {
        try {
            System.loadLibrary("mtd_jni");
        } catch (UnsatisfiedLinkError e) {
            Log.e("JNI", "WARING:could not load libmtd_jni.so");
        }
    }
}
