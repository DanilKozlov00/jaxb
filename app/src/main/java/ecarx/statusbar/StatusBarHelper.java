package ecarx.statusbar;

import android.os.ServiceManager;
import com.android.internal.statusbar.IStatusBarService;

/* JADX INFO: loaded from: classes.dex */
public class StatusBarHelper {
    public static final int a = 1;
    public static final int b = 2;
    public static final int c = 3;
    public static final int d = 4;
    public static final int e = 5;
    public static final int f = 6;
    public static final int g = 7;

    public void a(int i) {
        IStatusBarService.Stub.asInterface(ServiceManager.getService("statusbar"));
    }
}
