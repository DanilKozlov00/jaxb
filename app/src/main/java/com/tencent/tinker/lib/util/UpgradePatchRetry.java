package com.tencent.tinker.lib.util;

import android.content.Context;
import android.content.Intent;
import com.ecarx.uploadlog.UploadService;
import com.tencent.tinker.commons.util.StreamUtil;
import com.tencent.tinker.lib.service.TinkerPatchService;
import com.tencent.tinker.lib.tinker.Tinker;
import com.tencent.tinker.lib.tinker.TinkerInstaller;
import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/* JADX INFO: loaded from: classes.dex */
public class UpgradePatchRetry {
    private static final String RETRY_COUNT_PROPERTY = "times";
    private static final String RETRY_FILE_MD5_PROPERTY = "md5";
    private static final String RETRY_INFO_NAME = "patch.retry";
    private static final int RETRY_MAX_COUNT = 20;
    private static final String TAG = "Tinker.UpgradePatchRetry";
    private static final String TEMP_PATCH_NAME = "temp.apk";
    private static UpgradePatchRetry sInstance;
    private Context context;
    private boolean isRetryEnable = true;
    private int maxRetryCount = 20;
    private File retryInfoFile;
    private File tempPatchFile;

    public UpgradePatchRetry(Context context) {
        this.retryInfoFile = null;
        this.tempPatchFile = null;
        this.context = null;
        this.context = context;
        this.retryInfoFile = new File(SharePatchFileUtil.getPatchTempDirectory(context), RETRY_INFO_NAME);
        this.tempPatchFile = new File(SharePatchFileUtil.getPatchTempDirectory(context), TEMP_PATCH_NAME);
    }

    public static UpgradePatchRetry getInstance(Context context) {
        if (sInstance == null) {
            sInstance = new UpgradePatchRetry(context);
        }
        return sInstance;
    }

    public void setRetryEnable(boolean z) {
        this.isRetryEnable = z;
    }

    public void setMaxRetryCount(int i) {
        if (i <= 0) {
            TinkerLog.e(TAG, "max count must large than 0", new Object[0]);
        } else {
            this.maxRetryCount = i;
        }
    }

    public boolean onPatchRetryLoad() {
        if (!this.isRetryEnable) {
            TinkerLog.w(TAG, "onPatchRetryLoad retry disabled, just return", new Object[0]);
            return false;
        }
        if (!Tinker.with(this.context).isMainProcess()) {
            TinkerLog.w(TAG, "onPatchRetryLoad retry is not main process, just return", new Object[0]);
            return false;
        }
        if (!this.retryInfoFile.exists()) {
            TinkerLog.w(TAG, "onPatchRetryLoad retry info not exist, just return", new Object[0]);
            return false;
        }
        if (TinkerServiceInternals.isTinkerPatchServiceRunning(this.context)) {
            TinkerLog.w(TAG, "onPatchRetryLoad tinker service is running, just return", new Object[0]);
            return false;
        }
        String absolutePath = this.tempPatchFile.getAbsolutePath();
        if (absolutePath == null || !new File(absolutePath).exists()) {
            TinkerLog.w(TAG, "onPatchRetryLoad patch file: %s is not exist, just return", absolutePath);
            return false;
        }
        TinkerLog.w(TAG, "onPatchRetryLoad patch file: %s is exist, retry to patch", absolutePath);
        TinkerInstaller.onReceiveUpgradePatch(this.context, absolutePath);
        return true;
    }

    public void onPatchServiceStart(Intent intent) {
        RetryInfo retryInfo;
        if (!this.isRetryEnable) {
            TinkerLog.w(TAG, "onPatchServiceStart retry disabled, just return", new Object[0]);
            return;
        }
        if (intent == null) {
            TinkerLog.e(TAG, "onPatchServiceStart intent is null, just return", new Object[0]);
            return;
        }
        String patchPathExtra = TinkerPatchService.getPatchPathExtra(intent);
        if (patchPathExtra == null) {
            TinkerLog.w(TAG, "onPatchServiceStart patch path is null, just return", new Object[0]);
            return;
        }
        File file = new File(patchPathExtra);
        String md5 = SharePatchFileUtil.getMD5(file);
        if (md5 == null) {
            TinkerLog.w(TAG, "onPatchServiceStart patch md5 is null, just return", new Object[0]);
            return;
        }
        if (this.retryInfoFile.exists()) {
            retryInfo = RetryInfo.readRetryProperty(this.retryInfoFile);
            if (retryInfo.md5 == null || retryInfo.times == null || !md5.equals(retryInfo.md5)) {
                copyToTempFile(file);
                retryInfo.md5 = md5;
                retryInfo.times = UploadService.a;
            } else {
                int i = Integer.parseInt(retryInfo.times);
                if (i >= this.maxRetryCount) {
                    SharePatchFileUtil.safeDeleteFile(this.tempPatchFile);
                    TinkerLog.w(TAG, "onPatchServiceStart retry more than max count, delete retry info file!", new Object[0]);
                    return;
                }
                retryInfo.times = String.valueOf(i + 1);
            }
        } else {
            copyToTempFile(file);
            retryInfo = new RetryInfo(md5, UploadService.a);
        }
        RetryInfo.writeRetryProperty(this.retryInfoFile, retryInfo);
    }

    public boolean onPatchListenerCheck(String str) throws Throwable {
        int i;
        if (!this.isRetryEnable) {
            TinkerLog.w(TAG, "onPatchListenerCheck retry disabled, just return", new Object[0]);
            return true;
        }
        if (!this.retryInfoFile.exists()) {
            TinkerLog.w(TAG, "onPatchListenerCheck retry file is not exist, just return", new Object[0]);
            return true;
        }
        if (str == null) {
            TinkerLog.w(TAG, "onPatchListenerCheck md5 is null, just return", new Object[0]);
            return true;
        }
        RetryInfo retryProperty = RetryInfo.readRetryProperty(this.retryInfoFile);
        if (!str.equals(retryProperty.md5) || (i = Integer.parseInt(retryProperty.times)) < this.maxRetryCount) {
            return true;
        }
        TinkerLog.w(TAG, "onPatchListenerCheck, retry count %d must exceed than max retry count", Integer.valueOf(i));
        SharePatchFileUtil.safeDeleteFile(this.tempPatchFile);
        return false;
    }

    public boolean onPatchResetMaxCheck(String str) {
        if (!this.isRetryEnable) {
            TinkerLog.w(TAG, "onPatchResetMaxCheck retry disabled, just return", new Object[0]);
        } else if (!this.retryInfoFile.exists()) {
            TinkerLog.w(TAG, "onPatchResetMaxCheck retry file is not exist, just return", new Object[0]);
        } else if (str == null) {
            TinkerLog.w(TAG, "onPatchResetMaxCheck md5 is null, just return", new Object[0]);
        } else {
            RetryInfo retryProperty = RetryInfo.readRetryProperty(this.retryInfoFile);
            if (str.equals(retryProperty.md5)) {
                TinkerLog.i(TAG, "onPatchResetMaxCheck, reset max check to 1", new Object[0]);
                retryProperty.times = UploadService.a;
                RetryInfo.writeRetryProperty(this.retryInfoFile, retryProperty);
            }
        }
        return true;
    }

    public void onPatchServiceResult() {
        if (!this.isRetryEnable) {
            TinkerLog.w(TAG, "onPatchServiceResult retry disabled, just return", new Object[0]);
        } else if (this.tempPatchFile.exists()) {
            SharePatchFileUtil.safeDeleteFile(this.tempPatchFile);
        }
    }

    private void copyToTempFile(File file) throws Throwable {
        if (!file.getAbsolutePath().equals(this.tempPatchFile.getAbsolutePath())) {
            TinkerLog.w(TAG, "try copy file: %s to %s", file.getAbsolutePath(), this.tempPatchFile.getAbsolutePath());
            try {
                SharePatchFileUtil.copyFileUsingStream(file, this.tempPatchFile);
            } catch (IOException e) {
                TinkerLog.e(TAG, "fail to copy file: %s to %s", file.getAbsolutePath(), this.tempPatchFile.getAbsolutePath());
            }
        }
    }

    static class RetryInfo {
        String md5;
        String times;

        RetryInfo(String str, String str2) {
            this.md5 = str;
            this.times = str2;
        }

        static RetryInfo readRetryProperty(File file) throws Throwable {
            FileInputStream fileInputStream;
            String property;
            String property2 = null;
            Properties properties = new Properties();
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    try {
                        properties.load(fileInputStream);
                        property = properties.getProperty(UpgradePatchRetry.RETRY_FILE_MD5_PROPERTY);
                    } catch (Throwable th) {
                        th = th;
                        StreamUtil.closeQuietly(fileInputStream);
                        throw th;
                    }
                } catch (IOException e) {
                    e = e;
                    property = null;
                }
            } catch (IOException e2) {
                e = e2;
                fileInputStream = null;
                property = null;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = null;
                StreamUtil.closeQuietly(fileInputStream);
                throw th;
            }
            try {
                property2 = properties.getProperty(UpgradePatchRetry.RETRY_COUNT_PROPERTY);
                StreamUtil.closeQuietly(fileInputStream);
            } catch (IOException e3) {
                e = e3;
                TinkerLog.e(UpgradePatchRetry.TAG, "fail to readRetryProperty:" + e, new Object[0]);
                StreamUtil.closeQuietly(fileInputStream);
            }
            return new RetryInfo(property, property2);
        }

        static void writeRetryProperty(File file, RetryInfo retryInfo) throws Throwable {
            FileOutputStream fileOutputStream;
            if (retryInfo != null) {
                File parentFile = file.getParentFile();
                if (!parentFile.exists()) {
                    parentFile.mkdirs();
                }
                Properties properties = new Properties();
                properties.put(UpgradePatchRetry.RETRY_FILE_MD5_PROPERTY, retryInfo.md5);
                properties.put(UpgradePatchRetry.RETRY_COUNT_PROPERTY, retryInfo.times);
                try {
                    fileOutputStream = new FileOutputStream(file, false);
                } catch (Exception e) {
                    e = e;
                    fileOutputStream = null;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = null;
                    StreamUtil.closeQuietly(fileOutputStream);
                    throw th;
                }
                try {
                    try {
                        properties.store(fileOutputStream, (String) null);
                        StreamUtil.closeQuietly(fileOutputStream);
                    } catch (Throwable th2) {
                        th = th2;
                        StreamUtil.closeQuietly(fileOutputStream);
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    TinkerLog.printErrStackTrace(UpgradePatchRetry.TAG, e, "retry write property fail", new Object[0]);
                    StreamUtil.closeQuietly(fileOutputStream);
                }
            }
        }
    }
}
