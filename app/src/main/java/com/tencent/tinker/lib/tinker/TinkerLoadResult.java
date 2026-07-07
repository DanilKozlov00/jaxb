package com.tencent.tinker.lib.tinker;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.tencent.tinker.lib.util.TinkerLog;
import com.tencent.tinker.loader.TinkerRuntimeException;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import com.tencent.tinker.loader.shareutil.ShareIntentUtil;
import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;
import com.tencent.tinker.loader.shareutil.SharePatchInfo;
import com.tencent.tinker.loader.shareutil.ShareTinkerInternals;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class TinkerLoadResult {
    private static final String TAG = "Tinker.TinkerLoadResult";
    public long costTime;
    public String currentVersion;
    public File dexDirectory;
    public HashMap<String, String> dexes;
    public File libraryDirectory;
    public HashMap<String, String> libs;
    public int loadCode;
    public String oatDir;
    public HashMap<String, String> packageConfig;
    public SharePatchInfo patchInfo;
    public File patchVersionDirectory;
    public File patchVersionFile;
    public File resourceDirectory;
    public File resourceFile;
    public boolean systemOTA;
    public boolean useInterpretMode;
    public boolean versionChanged;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public boolean parseTinkerResult(Context context, Intent intent) {
        Tinker tinkerWith = Tinker.with(context);
        this.loadCode = ShareIntentUtil.getIntentReturnCode(intent);
        this.costTime = ShareIntentUtil.getIntentPatchCostTime(intent);
        this.systemOTA = ShareIntentUtil.getBooleanExtra(intent, ShareIntentUtil.INTENT_PATCH_SYSTEM_OTA, false);
        this.oatDir = ShareIntentUtil.getStringExtra(intent, ShareIntentUtil.INTENT_PATCH_OAT_DIR);
        this.useInterpretMode = ShareConstants.INTERPRET_DEX_OPTIMIZE_PATH.equals(this.oatDir);
        boolean zIsMainProcess = tinkerWith.isMainProcess();
        TinkerLog.i(TAG, "parseTinkerResult loadCode:%d, process name:%s, main process:%b, systemOTA:%b, fingerPrint:%s, oatDir:%s, useInterpretMode:%b", Integer.valueOf(this.loadCode), ShareTinkerInternals.getProcessName(context), Boolean.valueOf(zIsMainProcess), Boolean.valueOf(this.systemOTA), Build.FINGERPRINT, this.oatDir, Boolean.valueOf(this.useInterpretMode));
        String stringExtra = ShareIntentUtil.getStringExtra(intent, ShareIntentUtil.INTENT_PATCH_OLD_VERSION);
        String stringExtra2 = ShareIntentUtil.getStringExtra(intent, ShareIntentUtil.INTENT_PATCH_NEW_VERSION);
        File patchDirectory = tinkerWith.getPatchDirectory();
        File patchInfoFile = tinkerWith.getPatchInfoFile();
        if (stringExtra != null && stringExtra2 != null) {
            if (zIsMainProcess) {
                this.currentVersion = stringExtra2;
            } else {
                this.currentVersion = stringExtra;
            }
            TinkerLog.i(TAG, "parseTinkerResult oldVersion:%s, newVersion:%s, current:%s", stringExtra, stringExtra2, this.currentVersion);
            String patchVersionDirectory = SharePatchFileUtil.getPatchVersionDirectory(this.currentVersion);
            if (!ShareTinkerInternals.isNullOrNil(patchVersionDirectory)) {
                this.patchVersionDirectory = new File(patchDirectory.getAbsolutePath() + "/" + patchVersionDirectory);
                this.patchVersionFile = new File(this.patchVersionDirectory.getAbsolutePath(), SharePatchFileUtil.getPatchVersionFile(this.currentVersion));
                this.dexDirectory = new File(this.patchVersionDirectory, "dex");
                this.libraryDirectory = new File(this.patchVersionDirectory, ShareConstants.SO_PATH);
                this.resourceDirectory = new File(this.patchVersionDirectory, ShareConstants.RES_PATH);
                this.resourceFile = new File(this.resourceDirectory, ShareConstants.RES_NAME);
            }
            this.patchInfo = new SharePatchInfo(stringExtra, stringExtra2, ShareIntentUtil.getBooleanExtra(intent, ShareIntentUtil.INTENT_IS_PROTECTED_APP, false), false, Build.FINGERPRINT, this.oatDir);
            this.versionChanged = !stringExtra.equals(stringExtra2);
        }
        Throwable intentPatchException = ShareIntentUtil.getIntentPatchException(intent);
        if (intentPatchException != null) {
            TinkerLog.i(TAG, "Tinker load have exception loadCode:%d", Integer.valueOf(this.loadCode));
            int i = -1;
            switch (this.loadCode) {
                case ShareConstants.ERROR_LOAD_PATCH_UNCAUGHT_EXCEPTION /* -25 */:
                    i = -4;
                    break;
                case -23:
                    i = -3;
                    break;
                case -20:
                    i = -1;
                    break;
                case ShareConstants.ERROR_LOAD_PATCH_VERSION_DEX_LOAD_EXCEPTION /* -14 */:
                    i = -2;
                    break;
            }
            tinkerWith.getLoadReporter().onLoadException(intentPatchException, i);
            return false;
        }
        switch (this.loadCode) {
            case ShareConstants.ERROR_LOAD_GET_INTENT_FAIL /* -10000 */:
                TinkerLog.e(TAG, "can't get the right intent return code", new Object[0]);
                throw new TinkerRuntimeException("can't get the right intent return code");
            case -24:
                if (this.resourceFile == null) {
                    TinkerLog.e(TAG, "resource file md5 mismatch, but patch resource file not found!", new Object[0]);
                    throw new TinkerRuntimeException("resource file md5 mismatch, but patch resource file not found!");
                }
                TinkerLog.e(TAG, "patch resource file md5 is mismatch: %s", this.resourceFile.getAbsolutePath());
                tinkerWith.getLoadReporter().onLoadFileMd5Mismatch(this.resourceFile, 6);
                return false;
            case -22:
                if (this.patchVersionDirectory != null) {
                    TinkerLog.e(TAG, "patch resource file not found:%s", this.resourceFile.getAbsolutePath());
                    tinkerWith.getLoadReporter().onLoadFileNotFound(this.resourceFile, 6, false);
                    return false;
                }
                TinkerLog.e(TAG, "patch resource file not found, warning why the path is null!!!!", new Object[0]);
                throw new TinkerRuntimeException("patch resource file not found, warning why the path is null!!!!");
            case -21:
                if (this.patchVersionDirectory != null) {
                    TinkerLog.e(TAG, "patch resource file directory not found:%s", this.resourceDirectory.getAbsolutePath());
                    tinkerWith.getLoadReporter().onLoadFileNotFound(this.resourceDirectory, 6, true);
                    return false;
                }
                TinkerLog.e(TAG, "patch resource file directory not found, warning why the path is null!!!!", new Object[0]);
                throw new TinkerRuntimeException("patch resource file directory not found, warning why the path is null!!!!");
            case ShareConstants.ERROR_LOAD_PATCH_REWRITE_PATCH_INFO_FAIL /* -19 */:
                TinkerLog.i(TAG, "rewrite patch info file corrupted", new Object[0]);
                tinkerWith.getLoadReporter().onLoadPatchInfoCorrupted(stringExtra, stringExtra2, patchInfoFile);
                return false;
            case ShareConstants.ERROR_LOAD_PATCH_VERSION_LIB_FILE_NOT_EXIST /* -18 */:
                String stringExtra3 = ShareIntentUtil.getStringExtra(intent, ShareIntentUtil.INTENT_PATCH_MISSING_LIB_PATH);
                if (stringExtra3 != null) {
                    TinkerLog.e(TAG, "patch lib file not found:%s", stringExtra3);
                    tinkerWith.getLoadReporter().onLoadFileNotFound(new File(stringExtra3), 5, false);
                    return false;
                }
                TinkerLog.e(TAG, "patch lib file not found, but path is null!!!!", new Object[0]);
                throw new TinkerRuntimeException("patch lib file not found, but path is null!!!!");
            case ShareConstants.ERROR_LOAD_PATCH_VERSION_LIB_DIRECTORY_NOT_EXIST /* -17 */:
                if (this.patchVersionDirectory != null) {
                    TinkerLog.e(TAG, "patch lib file directory not found:%s", this.libraryDirectory.getAbsolutePath());
                    tinkerWith.getLoadReporter().onLoadFileNotFound(this.libraryDirectory, 5, true);
                    return false;
                }
                TinkerLog.e(TAG, "patch lib file directory not found, warning why the path is null!!!!", new Object[0]);
                throw new TinkerRuntimeException("patch lib file directory not found, warning why the path is null!!!!");
            case ShareConstants.ERROR_LOAD_PATCH_OTA_INTERPRET_ONLY_EXCEPTION /* -16 */:
                tinkerWith.getLoadReporter().onLoadInterpret(2, ShareIntentUtil.getIntentInterpretException(intent));
                return false;
            case ShareConstants.ERROR_LOAD_PATCH_GET_OTA_INSTRUCTION_SET_EXCEPTION /* -15 */:
                tinkerWith.getLoadReporter().onLoadInterpret(1, ShareIntentUtil.getIntentInterpretException(intent));
                return false;
            case ShareConstants.ERROR_LOAD_PATCH_VERSION_DEX_MD5_MISMATCH /* -13 */:
                String stringExtra4 = ShareIntentUtil.getStringExtra(intent, ShareIntentUtil.INTENT_PATCH_MISMATCH_DEX_PATH);
                if (stringExtra4 == null) {
                    TinkerLog.e(TAG, "patch dex file md5 is mismatch, but path is null!!!!", new Object[0]);
                    throw new TinkerRuntimeException("patch dex file md5 is mismatch, but path is null!!!!");
                }
                TinkerLog.e(TAG, "patch dex file md5 is mismatch: %s", stringExtra4);
                tinkerWith.getLoadReporter().onLoadFileMd5Mismatch(new File(stringExtra4), 3);
                return false;
            case ShareConstants.ERROR_LOAD_PATCH_VERSION_DEX_CLASSLOADER_NULL /* -12 */:
                TinkerLog.e(TAG, "patch dex load fail, classloader is null", new Object[0]);
                return false;
            case ShareConstants.ERROR_LOAD_PATCH_VERSION_DEX_OPT_FILE_NOT_EXIST /* -11 */:
                String stringExtra5 = ShareIntentUtil.getStringExtra(intent, ShareIntentUtil.INTENT_PATCH_MISSING_DEX_PATH);
                if (stringExtra5 != null) {
                    TinkerLog.e(TAG, "patch dex opt file not found:%s", stringExtra5);
                    tinkerWith.getLoadReporter().onLoadFileNotFound(new File(stringExtra5), 4, false);
                    return false;
                }
                TinkerLog.e(TAG, "patch dex opt file not found, but path is null!!!!", new Object[0]);
                throw new TinkerRuntimeException("patch dex opt file not found, but path is null!!!!");
            case ShareConstants.ERROR_LOAD_PATCH_VERSION_DEX_FILE_NOT_EXIST /* -10 */:
                String stringExtra6 = ShareIntentUtil.getStringExtra(intent, ShareIntentUtil.INTENT_PATCH_MISSING_DEX_PATH);
                if (stringExtra6 != null) {
                    TinkerLog.e(TAG, "patch dex file not found:%s", stringExtra6);
                    tinkerWith.getLoadReporter().onLoadFileNotFound(new File(stringExtra6), 3, false);
                    return false;
                }
                TinkerLog.e(TAG, "patch dex file not found, but path is null!!!!", new Object[0]);
                throw new TinkerRuntimeException("patch dex file not found, but path is null!!!!");
            case -9:
                if (this.dexDirectory != null) {
                    TinkerLog.e(TAG, "patch dex file directory not found:%s", this.dexDirectory.getAbsolutePath());
                    tinkerWith.getLoadReporter().onLoadFileNotFound(this.dexDirectory, 3, true);
                    return false;
                }
                TinkerLog.e(TAG, "patch dex file directory not found, warning why the path is null!!!!", new Object[0]);
                throw new TinkerRuntimeException("patch dex file directory not found, warning why the path is null!!!!");
            case -8:
                TinkerLog.i(TAG, "patch package check fail", new Object[0]);
                if (this.patchVersionFile == null) {
                    throw new TinkerRuntimeException("error patch package check fail , but file is null");
                }
                tinkerWith.getLoadReporter().onLoadPackageCheckFail(this.patchVersionFile, intent.getIntExtra(ShareIntentUtil.INTENT_PATCH_PACKAGE_PATCH_CHECK, ShareConstants.ERROR_LOAD_GET_INTENT_FAIL));
                return false;
            case -7:
                TinkerLog.e(TAG, "patch version file not found, current version:%s", this.currentVersion);
                if (this.patchVersionFile == null) {
                    throw new TinkerRuntimeException("error load patch version file not exist, but file is null");
                }
                tinkerWith.getLoadReporter().onLoadFileNotFound(this.patchVersionFile, 1, false);
                return false;
            case -6:
                TinkerLog.e(TAG, "patch version directory not found, current version:%s", this.currentVersion);
                tinkerWith.getLoadReporter().onLoadFileNotFound(this.patchVersionDirectory, 1, true);
                return false;
            case -5:
                TinkerLog.e(TAG, "path info blank, wait main process to restart", new Object[0]);
                return false;
            case -4:
                TinkerLog.e(TAG, "path info corrupted", new Object[0]);
                tinkerWith.getLoadReporter().onLoadPatchInfoCorrupted(stringExtra, stringExtra2, patchInfoFile);
                return false;
            case -3:
            case -2:
                TinkerLog.w(TAG, "can't find patch file, is ok, just return", new Object[0]);
                return false;
            case -1:
                TinkerLog.w(TAG, "tinker is disable, just return", new Object[0]);
                return false;
            case 0:
                TinkerLog.i(TAG, "oh yeah, tinker load all success", new Object[0]);
                tinkerWith.setTinkerLoaded(true);
                this.dexes = ShareIntentUtil.getIntentPatchDexPaths(intent);
                this.libs = ShareIntentUtil.getIntentPatchLibsPaths(intent);
                this.packageConfig = ShareIntentUtil.getIntentPackageConfig(intent);
                if (this.useInterpretMode) {
                    tinkerWith.getLoadReporter().onLoadInterpret(0, null);
                }
                if (zIsMainProcess && this.versionChanged) {
                    tinkerWith.getLoadReporter().onLoadPatchVersionChanged(stringExtra, stringExtra2, patchDirectory, this.patchVersionDirectory.getName());
                }
                return true;
            default:
                return false;
        }
    }

    public String getPackageConfigByName(String str) {
        if (this.packageConfig != null) {
            return this.packageConfig.get(str);
        }
        return null;
    }
}
