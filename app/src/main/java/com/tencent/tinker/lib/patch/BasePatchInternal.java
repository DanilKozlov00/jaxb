package com.tencent.tinker.lib.patch;

import com.tencent.tinker.commons.util.StreamUtil;
import com.tencent.tinker.lib.util.TinkerLog;
import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes.dex */
public class BasePatchInternal {
    protected static final String DEX_META_FILE = "assets/dex_meta.txt";
    protected static final String DEX_OPTIMIZE_PATH = "odex";
    protected static final String DEX_PATH = "dex";
    protected static final int MAX_EXTRACT_ATTEMPTS = 2;
    protected static final String RES_META_FILE = "assets/res_meta.txt";
    protected static final String SO_META_FILE = "assets/so_meta.txt";
    protected static final String SO_PATH = "lib";
    protected static final String TAG = "Tinker.BasePatchInternal";
    protected static final int TYPE_CLASS_N_DEX = 7;
    protected static final int TYPE_DEX = 3;
    protected static final int TYPE_Library = 5;
    protected static final int TYPE_RESOURCE = 6;

    public static boolean extract(ZipFile zipFile, ZipEntry zipEntry, File file, String str, boolean z) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        BufferedInputStream bufferedInputStream;
        boolean zVerifyFileMd5 = false;
        int i = 0;
        while (i < 2 && !zVerifyFileMd5) {
            int i2 = i + 1;
            TinkerLog.i(TAG, "try Extracting " + file.getPath(), new Object[0]);
            try {
                bufferedInputStream = new BufferedInputStream(zipFile.getInputStream(zipEntry));
                try {
                    BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file));
                    try {
                        byte[] bArr = new byte[16384];
                        while (true) {
                            int i3 = bufferedInputStream.read(bArr);
                            if (i3 <= 0) {
                                break;
                            }
                            bufferedOutputStream2.write(bArr, 0, i3);
                        }
                        StreamUtil.closeQuietly(bufferedOutputStream2);
                        StreamUtil.closeQuietly(bufferedInputStream);
                        if (str == null) {
                            zVerifyFileMd5 = true;
                        } else if (z) {
                            zVerifyFileMd5 = SharePatchFileUtil.verifyDexFileMd5(file, str);
                        } else {
                            zVerifyFileMd5 = SharePatchFileUtil.verifyFileMd5(file, str);
                        }
                        TinkerLog.i(TAG, "isExtractionSuccessful: %b", Boolean.valueOf(zVerifyFileMd5));
                        if (!zVerifyFileMd5 && (!file.delete() || file.exists())) {
                            TinkerLog.e(TAG, "Failed to delete corrupted dex " + file.getPath(), new Object[0]);
                        }
                        i = i2;
                    } catch (Throwable th) {
                        th = th;
                        bufferedOutputStream = bufferedOutputStream2;
                        StreamUtil.closeQuietly(bufferedOutputStream);
                        StreamUtil.closeQuietly(bufferedInputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bufferedOutputStream = null;
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedOutputStream = null;
                bufferedInputStream = null;
            }
        }
        return zVerifyFileMd5;
    }

    public static int getMetaCorruptedCode(int i) {
        if (i == 3) {
            return -3;
        }
        if (i == 5) {
            return -4;
        }
        if (i == 6) {
            return -8;
        }
        return 0;
    }
}
