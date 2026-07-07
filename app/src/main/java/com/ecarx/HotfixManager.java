package com.ecarx;

import android.content.Context;
import android.util.Log;
import com.ecarx.config.BuildConfig;
import com.tencent.bugly.Bugly;
import com.tencent.bugly.beta.Beta;
import com.tencent.bugly.beta.interfaces.BetaPatchListener;

/* JADX INFO: loaded from: classes.dex */
public class HotfixManager {
    private static volatile HotfixManager a = null;
    private static final boolean b = false;
    private Context c;

    public static HotfixManager a(Context context) {
        if (a == null) {
            synchronized (HotfixManager.class) {
                if (a == null) {
                    a = new HotfixManager(context);
                }
            }
        }
        return a;
    }

    private HotfixManager(Context context) {
        this.c = context.getApplicationContext();
        d();
    }

    private void d() {
        Log.e("Tag", "HotfixManager init");
        Beta.enableHotfix = true;
        Beta.autoCheckUpgrade = false;
        Beta.canAutoDownloadPatch = true;
        Beta.canAutoPatch = false;
        Beta.canNotifyUserRestart = false;
        Bugly.setIsDevelopmentDevice(this.c, false);
        Beta.betaPatchListener = new BetaPatchListener() { // from class: com.ecarx.HotfixManager.1
            @Override // com.tencent.bugly.beta.interfaces.BetaPatchListener
            public void onPatchReceived(String str) {
                Log.e("Tag", "onPatchReceived " + str);
            }

            @Override // com.tencent.bugly.beta.interfaces.BetaPatchListener
            public void onDownloadReceived(long j, long j2) {
            }

            @Override // com.tencent.bugly.beta.interfaces.BetaPatchListener
            public void onDownloadSuccess(String str) {
                Log.w("Tag", "onDownloadSuccess " + str);
                Beta.applyDownloadedPatch();
            }

            @Override // com.tencent.bugly.beta.interfaces.BetaPatchListener
            public void onDownloadFailure(String str) {
                Log.w("Tag", "onDownloadFailure " + str);
            }

            @Override // com.tencent.bugly.beta.interfaces.BetaPatchListener
            public void onApplySuccess(String str) {
                Log.w("Tag", "onApplySuccess " + str);
            }

            @Override // com.tencent.bugly.beta.interfaces.BetaPatchListener
            public void onApplyFailure(String str) {
                Log.w("Tag", "onApplyFailure " + str);
            }

            @Override // com.tencent.bugly.beta.interfaces.BetaPatchListener
            public void onPatchRollback() {
                Log.w("Tag", "onPatchRollback ");
            }
        };
        Bugly.init(this.c, BuildConfig.g, false);
        Log.e("Tag", "Bugly init ");
    }

    public void a() {
        Log.e("check hotfix", "check hotfix");
        Beta.checkUpgrade(false, true);
    }

    public static void b() {
        Beta.installTinker();
    }

    public static void a(Object obj) {
        Beta.installTinker(obj);
    }

    public void c() {
        Beta.unInit();
    }
}
