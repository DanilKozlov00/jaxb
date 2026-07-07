package ecarx.app;

import android.os.IBinder;
import android.os.ServiceManager;
import android.view.IWindowManager;

/* JADX INFO: loaded from: classes.dex */
public class ServiceManagerHelper {
    public static void a(String str, IBinder iBinder) {
        ServiceManager.addService(str, iBinder, false);
    }

    public static void a(String str, IBinder iBinder, boolean z) {
        ServiceManager.addService(str, iBinder, z);
    }

    public static IBinder a(String str) {
        return ServiceManager.getService(str);
    }

    public static IBinder b(String str) {
        return ServiceManager.checkService(str);
    }

    public static void a(int i, float f) {
        try {
            IWindowManager.Stub.asInterface(ServiceManager.getService("window")).setAnimationScale(i, f);
        } catch (Exception e) {
        }
    }

    public static float a(int i) {
        try {
            return IWindowManager.Stub.asInterface(ServiceManager.getService("window")).getAnimationScale(i);
        } catch (Exception e) {
            return 0.0f;
        }
    }
}
