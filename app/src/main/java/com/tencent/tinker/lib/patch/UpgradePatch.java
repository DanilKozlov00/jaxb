package com.tencent.tinker.lib.patch;

import android.content.Context;
import android.os.Build;
import com.tencent.tinker.lib.service.PatchResult;
import com.tencent.tinker.lib.tinker.Tinker;
import com.tencent.tinker.lib.util.TinkerLog;
import com.tencent.tinker.lib.util.UpgradePatchRetry;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;
import com.tencent.tinker.loader.shareutil.SharePatchInfo;
import com.tencent.tinker.loader.shareutil.ShareSecurityCheck;
import com.tencent.tinker.loader.shareutil.ShareTinkerInternals;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class UpgradePatch extends AbstractPatch {
    private static final String TAG = "Tinker.UpgradePatch";

    @Override // com.tencent.tinker.lib.patch.AbstractPatch
    public boolean tryPatch(Context context, String str, PatchResult patchResult) throws Throwable {
        SharePatchInfo sharePatchInfo;
        Tinker tinkerWith = Tinker.with(context);
        File file = new File(str);
        if (!tinkerWith.isTinkerEnabled() || !ShareTinkerInternals.isTinkerEnableWithSharedPreferences(context)) {
            TinkerLog.e(TAG, "UpgradePatch tryPatch:patch is disabled, just return", new Object[0]);
            return false;
        }
        if (!SharePatchFileUtil.isLegalFile(file)) {
            TinkerLog.e(TAG, "UpgradePatch tryPatch:patch file is not found, just return", new Object[0]);
            return false;
        }
        ShareSecurityCheck shareSecurityCheck = new ShareSecurityCheck(context);
        int iCheckTinkerPackage = ShareTinkerInternals.checkTinkerPackage(context, tinkerWith.getTinkerFlags(), file, shareSecurityCheck);
        if (iCheckTinkerPackage != 0) {
            TinkerLog.e(TAG, "UpgradePatch tryPatch:onPatchPackageCheckFail", new Object[0]);
            tinkerWith.getPatchReporter().onPatchPackageCheckFail(file, iCheckTinkerPackage);
            return false;
        }
        String md5 = SharePatchFileUtil.getMD5(file);
        if (md5 == null) {
            TinkerLog.e(TAG, "UpgradePatch tryPatch:patch md5 is null, just return", new Object[0]);
            return false;
        }
        patchResult.patchVersion = md5;
        TinkerLog.i(TAG, "UpgradePatch tryPatch:patchMd5:%s", md5);
        String absolutePath = tinkerWith.getPatchDirectory().getAbsolutePath();
        File patchInfoLockFile = SharePatchFileUtil.getPatchInfoLockFile(absolutePath);
        File patchInfoFile = SharePatchFileUtil.getPatchInfoFile(absolutePath);
        HashMap<String, String> packagePropertiesIfPresent = shareSecurityCheck.getPackagePropertiesIfPresent();
        if (packagePropertiesIfPresent == null) {
            TinkerLog.e(TAG, "UpgradePatch packageProperties is null, do we process a valid patch apk ?", new Object[0]);
            return false;
        }
        String str2 = packagePropertiesIfPresent.get("is_protected_app");
        boolean z = (str2 == null || str2.isEmpty() || "0".equals(str2)) ? false : true;
        SharePatchInfo andCheckPropertyWithLock = SharePatchInfo.readAndCheckPropertyWithLock(patchInfoFile, patchInfoLockFile);
        if (andCheckPropertyWithLock != null) {
            if (andCheckPropertyWithLock.oldVersion == null || andCheckPropertyWithLock.newVersion == null || andCheckPropertyWithLock.oatDir == null) {
                TinkerLog.e(TAG, "UpgradePatch tryPatch:onPatchInfoCorrupted", new Object[0]);
                tinkerWith.getPatchReporter().onPatchInfoCorrupted(file, andCheckPropertyWithLock.oldVersion, andCheckPropertyWithLock.newVersion);
                return false;
            }
            if (!ShareTinkerInternals.isNullOrNil(andCheckPropertyWithLock.newVersion) && andCheckPropertyWithLock.newVersion.equals(md5) && !andCheckPropertyWithLock.isRemoveNewVersion) {
                TinkerLog.e(TAG, "patch already applied, md5: %s", md5);
                UpgradePatchRetry.getInstance(context).onPatchResetMaxCheck(md5);
                return true;
            }
            if (!SharePatchFileUtil.checkIfMd5Valid(md5)) {
                TinkerLog.e(TAG, "UpgradePatch tryPatch:onPatchVersionCheckFail md5 %s is valid", md5);
                tinkerWith.getPatchReporter().onPatchVersionCheckFail(file, andCheckPropertyWithLock, md5);
                return false;
            }
            sharePatchInfo = new SharePatchInfo(andCheckPropertyWithLock.oldVersion, md5, z, false, Build.FINGERPRINT, andCheckPropertyWithLock.oatDir.equals(ShareConstants.INTERPRET_DEX_OPTIMIZE_PATH) ? ShareConstants.CHANING_DEX_OPTIMIZE_PATH : andCheckPropertyWithLock.oatDir);
        } else {
            sharePatchInfo = new SharePatchInfo("", md5, z, false, Build.FINGERPRINT, "odex");
        }
        String str3 = absolutePath + "/" + SharePatchFileUtil.getPatchVersionDirectory(md5);
        TinkerLog.i(TAG, "UpgradePatch tryPatch:patchVersionDirectory:%s", str3);
        File file2 = new File(str3 + "/" + SharePatchFileUtil.getPatchVersionFile(md5));
        try {
            if (!md5.equals(SharePatchFileUtil.getMD5(file2))) {
                SharePatchFileUtil.copyFileUsingStream(file, file2);
                TinkerLog.w(TAG, "UpgradePatch copy patch file, src file: %s size: %d, dest file: %s size:%d", file.getAbsolutePath(), Long.valueOf(file.length()), file2.getAbsolutePath(), Long.valueOf(file2.length()));
            }
            if (!DexDiffPatchInternal.tryRecoverDexFiles(tinkerWith, shareSecurityCheck, context, str3, file2)) {
                TinkerLog.e(TAG, "UpgradePatch tryPatch:new patch recover, try patch dex failed", new Object[0]);
                return false;
            }
            if (!BsDiffPatchInternal.tryRecoverLibraryFiles(tinkerWith, shareSecurityCheck, context, str3, file2)) {
                TinkerLog.e(TAG, "UpgradePatch tryPatch:new patch recover, try patch library failed", new Object[0]);
                return false;
            }
            if (!ResDiffPatchInternal.tryRecoverResourceFiles(tinkerWith, shareSecurityCheck, context, str3, file2)) {
                TinkerLog.e(TAG, "UpgradePatch tryPatch:new patch recover, try patch resource failed", new Object[0]);
                return false;
            }
            if (!DexDiffPatchInternal.waitAndCheckDexOptFile(file, tinkerWith)) {
                TinkerLog.e(TAG, "UpgradePatch tryPatch:new patch recover, check dex opt file failed", new Object[0]);
                return false;
            }
            if (!SharePatchInfo.rewritePatchInfoFileWithLock(patchInfoFile, sharePatchInfo, patchInfoLockFile)) {
                TinkerLog.e(TAG, "UpgradePatch tryPatch:new patch recover, rewrite patch info failed", new Object[0]);
                tinkerWith.getPatchReporter().onPatchInfoCorrupted(file, sharePatchInfo.oldVersion, sharePatchInfo.newVersion);
                return false;
            }
            UpgradePatchRetry.getInstance(context).onPatchResetMaxCheck(md5);
            TinkerLog.w(TAG, "UpgradePatch tryPatch: done, it is ok", new Object[0]);
            return true;
        } catch (IOException e) {
            TinkerLog.e(TAG, "UpgradePatch tryPatch:copy patch file fail from %s to %s", file.getPath(), file2.getPath());
            tinkerWith.getPatchReporter().onPatchTypeExtractFail(file, file2, file.getName(), 1);
            return false;
        }
    }
}
