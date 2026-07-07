package ecarx.minirecovery;

import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.SystemProperties;
import android.os.storage.IMountService;
import android.util.Slog;

/* JADX INFO: loaded from: classes.dex */
public class MiniRecNative {
    public static final int a = 1;
    public static final int b = 2;
    public static final int c = 3;
    private static final String d = "MiniRecNative";

    public static native int getBootSystem();

    public static native int getOtaInstallPercent();

    public static native int setBootComplete(int i);

    public static native int setBootSystem(int i);

    public static native int setMfgCmd(int i);

    public static native int setOtaInstallPercent(int i);

    public static native int setRecoveryCmd(String str, int i);

    public static native int setSystemVersion(int i, String str);

    static {
        try {
            Slog.e(d, String.format("Trying to load libminirecovery_jni.so", new Object[0]));
            System.loadLibrary("minirecovery_jni");
        } catch (UnsatisfiedLinkError e) {
            Slog.e(d, String.format("load libminirecovery_jni.so error", new Object[0]));
        }
    }

    static IMountService a() {
        IBinder service = ServiceManager.getService("mount");
        if (service != null) {
            return IMountService.Stub.asInterface(service);
        }
        return null;
    }

    public int a(String str) {
        IMountService iMountServiceA = a();
        if (iMountServiceA == null) {
            Slog.w(d, "----------MountService null");
            return -1;
        }
        try {
            return iMountServiceA.minirecoveryinstall(str);
        } catch (RemoteException e) {
            Slog.e(d, "Failed to find minirecovery install path:", e);
            return -1;
        }
    }

    public int b() {
        IMountService iMountServiceA = a();
        if (iMountServiceA == null) {
            Slog.w(d, "----------MountService null");
            return -1;
        }
        try {
            return iMountServiceA.minirecoverysync();
        } catch (RemoteException e) {
            Slog.e(d, "Failed to sync system", e);
            return -1;
        }
    }

    public void c() {
        int bootSystem = getBootSystem();
        Slog.d(d, "---------switchBootsystem current system:" + bootSystem);
        if (bootSystem == 1) {
            setBootSystem(2);
        } else {
            setBootSystem(1);
        }
    }

    public void d() {
        setMfgCmd(3);
    }

    public static String a(int i) {
        String str;
        if (1 == i) {
            str = "ro.build.systema.version";
        } else {
            str = "ro.build.systemb.version";
        }
        return SystemProperties.get(str, SystemProperties.get("ro.build.system.version"));
    }

    public static int b(int i) {
        String str;
        if (1 == i) {
            str = "ro.build.version.a.incremental";
        } else {
            str = "ro.build.version.b.incremental";
        }
        return SystemProperties.getInt(str, SystemProperties.getInt("ro.build.version.incremental", 0));
    }
}
