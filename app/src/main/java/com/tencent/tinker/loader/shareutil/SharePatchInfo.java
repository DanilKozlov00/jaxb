package com.tencent.tinker.loader.shareutil;

import android.os.Build;
import android.util.Log;
import com.ecarx.uploadlog.UploadService;
import com.tencent.tinker.loader.TinkerRuntimeException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/* JADX INFO: loaded from: classes.dex */
public class SharePatchInfo {
    public static final String DEFAULT_DIR = "odex";
    public static final String FINGER_PRINT = "print";
    public static final String IS_PROTECTED_APP = "is_protected_app";
    public static final String IS_REMOVE_NEW_VERSION = "is_remove_new_version";
    public static final int MAX_EXTRACT_ATTEMPTS = 2;
    public static final String NEW_VERSION = "new";
    public static final String OAT_DIR = "dir";
    public static final String OLD_VERSION = "old";
    private static final String TAG = "Tinker.PatchInfo";
    public String fingerPrint;
    public boolean isProtectedApp;
    public boolean isRemoveNewVersion;
    public String newVersion;
    public String oatDir;
    public String oldVersion;

    public SharePatchInfo(String str, String str2, boolean z, boolean z2, String str3, String str4) {
        this.oldVersion = str;
        this.newVersion = str2;
        this.isProtectedApp = z;
        this.isRemoveNewVersion = z2;
        this.fingerPrint = str3;
        this.oatDir = str4;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x003b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.tencent.tinker.loader.shareutil.SharePatchInfo readAndCheckPropertyWithLock(java.io.File r4, java.io.File r5) throws java.lang.Throwable {
        /*
            r0 = 0
            if (r4 == 0) goto L5
            if (r5 != 0) goto L6
        L5:
            return r0
        L6:
            java.io.File r1 = r5.getParentFile()
            boolean r2 = r1.exists()
            if (r2 != 0) goto L13
            r1.mkdirs()
        L13:
            com.tencent.tinker.loader.shareutil.ShareFileLockHelper r2 = com.tencent.tinker.loader.shareutil.ShareFileLockHelper.getFileLock(r5)     // Catch: java.lang.Exception -> L2c java.lang.Throwable -> L4a
            com.tencent.tinker.loader.shareutil.SharePatchInfo r0 = readAndCheckProperty(r4)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L4d
            if (r2 == 0) goto L5
            r2.close()     // Catch: java.io.IOException -> L21
            goto L5
        L21:
            r1 = move-exception
            java.lang.String r2 = "Tinker.PatchInfo"
            java.lang.String r3 = "releaseInfoLock error"
            android.util.Log.w(r2, r3, r1)
            goto L5
        L2c:
            r1 = move-exception
            r2 = r0
        L2e:
            com.tencent.tinker.loader.TinkerRuntimeException r0 = new com.tencent.tinker.loader.TinkerRuntimeException     // Catch: java.lang.Throwable -> L37
            java.lang.String r3 = "readAndCheckPropertyWithLock fail"
            r0.<init>(r3, r1)     // Catch: java.lang.Throwable -> L37
            throw r0     // Catch: java.lang.Throwable -> L37
        L37:
            r0 = move-exception
            r1 = r0
        L39:
            if (r2 == 0) goto L3e
            r2.close()     // Catch: java.io.IOException -> L3f
        L3e:
            throw r1
        L3f:
            r0 = move-exception
            java.lang.String r2 = "Tinker.PatchInfo"
            java.lang.String r3 = "releaseInfoLock error"
            android.util.Log.w(r2, r3, r0)
            goto L3e
        L4a:
            r1 = move-exception
            r2 = r0
            goto L39
        L4d:
            r0 = move-exception
            r1 = r0
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.tinker.loader.shareutil.SharePatchInfo.readAndCheckPropertyWithLock(java.io.File, java.io.File):com.tencent.tinker.loader.shareutil.SharePatchInfo");
    }

    public static boolean rewritePatchInfoFileWithLock(File file, SharePatchInfo sharePatchInfo, File file2) {
        if (file == null || sharePatchInfo == null || file2 == null) {
            return false;
        }
        File parentFile = file2.getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        ShareFileLockHelper fileLock = null;
        try {
            try {
                fileLock = ShareFileLockHelper.getFileLock(file2);
                boolean zRewritePatchInfoFile = rewritePatchInfoFile(file, sharePatchInfo);
                if (fileLock != null) {
                    try {
                        fileLock.close();
                        return zRewritePatchInfoFile;
                    } catch (IOException e) {
                        Log.i(TAG, "releaseInfoLock error", e);
                        return zRewritePatchInfoFile;
                    }
                }
                return zRewritePatchInfoFile;
            } catch (Throwable th) {
                if (fileLock != null) {
                    try {
                        fileLock.close();
                    } catch (IOException e2) {
                        Log.i(TAG, "releaseInfoLock error", e2);
                    }
                }
                throw th;
            }
        } catch (Exception e3) {
            throw new TinkerRuntimeException("rewritePatchInfoFileWithLock fail", e3);
        }
    }

    private static SharePatchInfo readAndCheckProperty(File file) throws Throwable {
        FileInputStream fileInputStream;
        int i = 0;
        String property = null;
        String property2 = null;
        String property3 = null;
        boolean z = false;
        boolean z2 = false;
        String property4 = null;
        boolean z3 = false;
        while (i < 2 && !z3) {
            int i2 = i + 1;
            Properties properties = new Properties();
            try {
                fileInputStream = new FileInputStream(file);
            } catch (IOException e) {
                e = e;
                fileInputStream = null;
            } catch (Throwable th) {
                th = th;
                fileInputStream = null;
            }
            try {
                try {
                    properties.load(fileInputStream);
                    property = properties.getProperty("old");
                    property2 = properties.getProperty("new");
                    String property5 = properties.getProperty("is_protected_app");
                    z = (property5 == null || property5.isEmpty() || "0".equals(property5)) ? false : true;
                    String property6 = properties.getProperty(IS_REMOVE_NEW_VERSION);
                    z2 = (property6 == null || property6.isEmpty() || "0".equals(property6)) ? false : true;
                    property3 = properties.getProperty(FINGER_PRINT);
                    property4 = properties.getProperty(OAT_DIR);
                    SharePatchFileUtil.closeQuietly(fileInputStream);
                } catch (IOException e2) {
                    e = e2;
                    Log.w(TAG, "read property failed, e:" + e);
                    SharePatchFileUtil.closeQuietly(fileInputStream);
                }
                if (property == null) {
                    i = i2;
                } else if (property2 == null) {
                    i = i2;
                } else if ((!property.equals("") && !SharePatchFileUtil.checkIfMd5Valid(property)) || !SharePatchFileUtil.checkIfMd5Valid(property2)) {
                    Log.w(TAG, "path info file  corrupted:" + file.getAbsolutePath());
                    i = i2;
                } else {
                    i = i2;
                    z3 = true;
                }
            } catch (Throwable th2) {
                th = th2;
                SharePatchFileUtil.closeQuietly(fileInputStream);
                throw th;
            }
        }
        if (z3) {
            return new SharePatchInfo(property, property2, z, z2, property3, property4);
        }
        return null;
    }

    private static boolean rewritePatchInfoFile(File file, SharePatchInfo sharePatchInfo) throws Throwable {
        FileOutputStream fileOutputStream;
        if (file == null || sharePatchInfo == null) {
            return false;
        }
        if (ShareTinkerInternals.isNullOrNil(sharePatchInfo.fingerPrint)) {
            sharePatchInfo.fingerPrint = Build.FINGERPRINT;
        }
        if (ShareTinkerInternals.isNullOrNil(sharePatchInfo.oatDir)) {
            sharePatchInfo.oatDir = "odex";
        }
        Log.i(TAG, "rewritePatchInfoFile file path:" + file.getAbsolutePath() + " , oldVer:" + sharePatchInfo.oldVersion + ", newVer:" + sharePatchInfo.newVersion + ", isProtectedApp:" + (sharePatchInfo.isProtectedApp ? 1 : 0) + ", isRemoveNewVersion:" + (sharePatchInfo.isRemoveNewVersion ? 1 : 0) + ", fingerprint:" + sharePatchInfo.fingerPrint + ", oatDir:" + sharePatchInfo.oatDir);
        File parentFile = file.getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        int i = 0;
        boolean z = false;
        while (i < 2 && !z) {
            int i2 = i + 1;
            Properties properties = new Properties();
            properties.put("old", sharePatchInfo.oldVersion);
            properties.put("new", sharePatchInfo.newVersion);
            properties.put("is_protected_app", sharePatchInfo.isProtectedApp ? UploadService.a : "0");
            properties.put(IS_REMOVE_NEW_VERSION, sharePatchInfo.isRemoveNewVersion ? UploadService.a : "0");
            properties.put(FINGER_PRINT, sharePatchInfo.fingerPrint);
            properties.put(OAT_DIR, sharePatchInfo.oatDir);
            try {
                fileOutputStream = new FileOutputStream(file, false);
            } catch (Exception e) {
                e = e;
                fileOutputStream = null;
            } catch (Throwable th) {
                th = th;
                fileOutputStream = null;
            }
            try {
                try {
                    properties.store(fileOutputStream, "from old version:" + sharePatchInfo.oldVersion + " to new version:" + sharePatchInfo.newVersion);
                    SharePatchFileUtil.closeQuietly(fileOutputStream);
                } catch (Exception e2) {
                    e = e2;
                    Log.w(TAG, "write property failed, e:" + e);
                    SharePatchFileUtil.closeQuietly(fileOutputStream);
                }
                SharePatchInfo andCheckProperty = readAndCheckProperty(file);
                z = andCheckProperty != null && andCheckProperty.oldVersion.equals(sharePatchInfo.oldVersion) && andCheckProperty.newVersion.equals(sharePatchInfo.newVersion);
                if (!z) {
                    file.delete();
                }
                i = i2;
            } catch (Throwable th2) {
                th = th2;
                SharePatchFileUtil.closeQuietly(fileOutputStream);
                throw th;
            }
        }
        return z;
    }
}
