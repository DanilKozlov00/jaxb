package ecarx.settings;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.IPackageDataObserver;
import android.util.Log;
import com.tencent.tinker.loader.hotplug.EnvConsts;

/* JADX INFO: loaded from: classes.dex */
public class ClearApplicationData {
    private static final String a = "cleardata";
    private ClearUserDataObserver b;
    private ClearCacheObserver c;

    class ClearUserDataObserver extends IPackageDataObserver.Stub {
        ClearUserDataObserver() {
        }

        public void a(String str, boolean z) {
        }
    }

    class ClearCacheObserver extends IPackageDataObserver.Stub {
        ClearCacheObserver() {
        }

        public void a(String str, boolean z) {
        }
    }

    public void a(Context context, String str) {
        if (this.b == null) {
            this.b = new ClearUserDataObserver();
        }
        if (!((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).clearApplicationUserData(str, this.b)) {
            Log.i(a, "Couldnt clear application user data for package:" + str);
        } else {
            Log.i(a, "has clear application user data for package:" + str);
        }
    }

    public void b(Context context, String str) {
        if (this.c == null) {
            this.c = new ClearCacheObserver();
        }
        context.getPackageManager().deleteApplicationCacheFiles(str, this.c);
        Log.i(a, "has clear application user cache for package:" + str);
    }
}
