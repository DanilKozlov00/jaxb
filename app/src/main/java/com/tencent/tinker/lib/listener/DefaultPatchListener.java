package com.tencent.tinker.lib.listener;

import android.content.Context;
import com.tencent.tinker.lib.service.TinkerPatchService;
import com.tencent.tinker.lib.tinker.Tinker;
import com.tencent.tinker.lib.tinker.TinkerLoadResult;
import com.tencent.tinker.lib.util.TinkerServiceInternals;
import com.tencent.tinker.lib.util.UpgradePatchRetry;
import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;
import com.tencent.tinker.loader.shareutil.SharePatchInfo;
import com.tencent.tinker.loader.shareutil.ShareTinkerInternals;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class DefaultPatchListener implements PatchListener {
    protected final Context context;

    public DefaultPatchListener(Context context) {
        this.context = context;
    }

    @Override // com.tencent.tinker.lib.listener.PatchListener
    public int onPatchReceived(String str) {
        int iPatchCheck = patchCheck(str, SharePatchFileUtil.getMD5(new File(str)));
        if (iPatchCheck == 0) {
            TinkerPatchService.runPatchService(this.context, str);
        } else {
            Tinker.with(this.context).getLoadReporter().onLoadPatchListenerReceiveFail(new File(str), iPatchCheck);
        }
        return iPatchCheck;
    }

    protected int patchCheck(String str, String str2) {
        TinkerLoadResult tinkerLoadResultIfPresent;
        Tinker tinkerWith = Tinker.with(this.context);
        if (!tinkerWith.isTinkerEnabled() || !ShareTinkerInternals.isTinkerEnableWithSharedPreferences(this.context)) {
            return -1;
        }
        if (!SharePatchFileUtil.isLegalFile(new File(str))) {
            return -2;
        }
        if (tinkerWith.isPatchProcess()) {
            return -4;
        }
        if (TinkerServiceInternals.isTinkerPatchServiceRunning(this.context)) {
            return -3;
        }
        if (ShareTinkerInternals.isVmJit()) {
            return -5;
        }
        Tinker tinkerWith2 = Tinker.with(this.context);
        if (tinkerWith2.isTinkerLoaded() && (tinkerLoadResultIfPresent = tinkerWith2.getTinkerLoadResultIfPresent()) != null && !tinkerLoadResultIfPresent.useInterpretMode && str2.equals(tinkerLoadResultIfPresent.currentVersion)) {
            return -6;
        }
        String absolutePath = tinkerWith.getPatchDirectory().getAbsolutePath();
        try {
            SharePatchInfo andCheckPropertyWithLock = SharePatchInfo.readAndCheckPropertyWithLock(SharePatchFileUtil.getPatchInfoFile(absolutePath), SharePatchFileUtil.getPatchInfoLockFile(absolutePath));
            if (andCheckPropertyWithLock != null && !ShareTinkerInternals.isNullOrNil(andCheckPropertyWithLock.newVersion)) {
                if (!andCheckPropertyWithLock.isRemoveNewVersion) {
                    return -6;
                }
            }
        } catch (Throwable th) {
        }
        if (!UpgradePatchRetry.getInstance(this.context).onPatchListenerCheck(str2)) {
            return -7;
        }
        return 0;
    }
}
