package com.tencent.tinker.lib.patch;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.SystemClock;
import com.tencent.tinker.bsdiff.BSPatch;
import com.tencent.tinker.commons.util.StreamUtil;
import com.tencent.tinker.lib.tinker.Tinker;
import com.tencent.tinker.lib.util.TinkerLog;
import com.tencent.tinker.loader.TinkerRuntimeException;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;
import com.tencent.tinker.loader.shareutil.ShareResPatchInfo;
import com.tencent.tinker.loader.shareutil.ShareSecurityCheck;
import com.tencent.tinker.loader.shareutil.ShareTinkerInternals;
import com.tencent.tinker.ziputils.ziputil.TinkerZipEntry;
import com.tencent.tinker.ziputils.ziputil.TinkerZipFile;
import com.tencent.tinker.ziputils.ziputil.TinkerZipOutputStream;
import com.tencent.tinker.ziputils.ziputil.TinkerZipUtil;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes.dex */
public class ResDiffPatchInternal extends BasePatchInternal {
    protected static final String TAG = "Tinker.ResDiffPatchInternal";

    protected static boolean tryRecoverResourceFiles(Tinker tinker, ShareSecurityCheck shareSecurityCheck, Context context, String str, File file) {
        if (!tinker.isEnabledForResource()) {
            TinkerLog.w(TAG, "patch recover, resource is not enabled", new Object[0]);
            return true;
        }
        String str2 = shareSecurityCheck.getMetaContentMap().get(ShareConstants.RES_META_FILE);
        if (str2 == null || str2.length() == 0) {
            TinkerLog.w(TAG, "patch recover, resource is not contained", new Object[0]);
            return true;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zPatchResourceExtractViaResourceDiff = patchResourceExtractViaResourceDiff(context, str, str2, file);
        TinkerLog.i(TAG, "recover resource result:%b, cost:%d", Boolean.valueOf(zPatchResourceExtractViaResourceDiff), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        return zPatchResourceExtractViaResourceDiff;
    }

    private static boolean patchResourceExtractViaResourceDiff(Context context, String str, String str2, File file) {
        if (extractResourceDiffInternals(context, str + "/" + ShareConstants.RES_PATH + "/", str2, file, 6)) {
            return true;
        }
        TinkerLog.w(TAG, "patch recover, extractDiffInternals fail", new Object[0]);
        return false;
    }

    private static boolean extractResourceDiffInternals(Context context, String str, String str2, File file, int i) {
        TinkerZipFile tinkerZipFile;
        TinkerZipFile tinkerZipFile2;
        TinkerZipOutputStream tinkerZipOutputStream;
        int i2;
        ShareResPatchInfo shareResPatchInfo = new ShareResPatchInfo();
        ShareResPatchInfo.parseAllResPatchInfo(str2, shareResPatchInfo);
        TinkerLog.i(TAG, "res dir: %s, meta: %s", str, shareResPatchInfo.toString());
        Tinker tinkerWith = Tinker.with(context);
        if (!SharePatchFileUtil.checkIfMd5Valid(shareResPatchInfo.resArscMd5)) {
            TinkerLog.w(TAG, "resource meta file md5 mismatch, type:%s, md5: %s", ShareTinkerInternals.getTypeString(i), shareResPatchInfo.resArscMd5);
            tinkerWith.getPatchReporter().onPatchPackageCheckFail(file, BasePatchInternal.getMetaCorruptedCode(i));
            return false;
        }
        File file2 = new File(str);
        File file3 = new File(file2, "res_temp");
        File file4 = new File(file2, ShareConstants.RES_NAME);
        if (!file4.exists()) {
            file4.getParentFile().mkdirs();
        } else {
            if (SharePatchFileUtil.checkResourceArscMd5(file4, shareResPatchInfo.resArscMd5)) {
                TinkerLog.w(TAG, "resource file %s is already exist, and md5 match, just return true", file4.getPath());
                return true;
            }
            TinkerLog.w(TAG, "have a mismatch corrupted resource " + file4.getPath(), new Object[0]);
            file4.delete();
        }
        try {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            if (applicationInfo == null) {
                TinkerLog.w(TAG, "applicationInfo == null!!!!", new Object[0]);
                return false;
            }
            String str3 = applicationInfo.sourceDir;
            if (!checkAndExtractResourceLargeFile(context, str3, file2, file3, file, shareResPatchInfo, i)) {
                return false;
            }
            try {
                tinkerZipOutputStream = new TinkerZipOutputStream(new BufferedOutputStream(new FileOutputStream(file4)));
                try {
                    TinkerZipFile tinkerZipFile3 = new TinkerZipFile(str3);
                    try {
                        TinkerZipFile tinkerZipFile4 = new TinkerZipFile(file);
                        try {
                            Enumeration<? extends TinkerZipEntry> enumerationEntries = tinkerZipFile3.entries();
                            int i3 = 0;
                            while (enumerationEntries.hasMoreElements()) {
                                TinkerZipEntry tinkerZipEntryNextElement = enumerationEntries.nextElement();
                                if (tinkerZipEntryNextElement == null) {
                                    throw new TinkerRuntimeException("zipEntry is null when get from oldApk");
                                }
                                String name = tinkerZipEntryNextElement.getName();
                                if (!name.contains("../")) {
                                    if (!ShareResPatchInfo.checkFileInPattern(shareResPatchInfo.patterns, name) || shareResPatchInfo.deleteRes.contains(name) || shareResPatchInfo.modRes.contains(name) || shareResPatchInfo.largeModRes.contains(name) || name.equals(ShareConstants.RES_MANIFEST)) {
                                        i2 = i3;
                                    } else {
                                        TinkerZipUtil.extractTinkerEntry(tinkerZipFile3, tinkerZipEntryNextElement, tinkerZipOutputStream);
                                        i2 = i3 + 1;
                                    }
                                    i3 = i2;
                                }
                            }
                            TinkerZipEntry entry = tinkerZipFile3.getEntry(ShareConstants.RES_MANIFEST);
                            if (entry == null) {
                                TinkerLog.w(TAG, "manifest patch entry is null. path:AndroidManifest.xml", new Object[0]);
                                tinkerWith.getPatchReporter().onPatchTypeExtractFail(file, file4, ShareConstants.RES_MANIFEST, i);
                                StreamUtil.closeQuietly(tinkerZipOutputStream);
                                StreamUtil.closeQuietly(tinkerZipFile3);
                                StreamUtil.closeQuietly(tinkerZipFile4);
                                SharePatchFileUtil.deleteDir(file3);
                                return false;
                            }
                            TinkerZipUtil.extractTinkerEntry(tinkerZipFile3, entry, tinkerZipOutputStream);
                            int i4 = i3 + 1;
                            for (String str4 : shareResPatchInfo.largeModRes) {
                                TinkerZipEntry entry2 = tinkerZipFile3.getEntry(str4);
                                if (entry2 == null) {
                                    TinkerLog.w(TAG, "large patch entry is null. path:" + str4, new Object[0]);
                                    tinkerWith.getPatchReporter().onPatchTypeExtractFail(file, file4, str4, i);
                                    StreamUtil.closeQuietly(tinkerZipOutputStream);
                                    StreamUtil.closeQuietly(tinkerZipFile3);
                                    StreamUtil.closeQuietly(tinkerZipFile4);
                                    SharePatchFileUtil.deleteDir(file3);
                                    return false;
                                }
                                ShareResPatchInfo.LargeModeInfo largeModeInfo = shareResPatchInfo.largeModMap.get(str4);
                                TinkerZipUtil.extractLargeModifyFile(entry2, largeModeInfo.file, largeModeInfo.crc, tinkerZipOutputStream);
                                i4++;
                            }
                            for (String str5 : shareResPatchInfo.addRes) {
                                TinkerZipEntry entry3 = tinkerZipFile4.getEntry(str5);
                                if (entry3 == null) {
                                    TinkerLog.w(TAG, "add patch entry is null. path:" + str5, new Object[0]);
                                    tinkerWith.getPatchReporter().onPatchTypeExtractFail(file, file4, str5, i);
                                    StreamUtil.closeQuietly(tinkerZipOutputStream);
                                    StreamUtil.closeQuietly(tinkerZipFile3);
                                    StreamUtil.closeQuietly(tinkerZipFile4);
                                    SharePatchFileUtil.deleteDir(file3);
                                    return false;
                                }
                                if (shareResPatchInfo.storeRes.containsKey(str5)) {
                                    TinkerZipUtil.extractLargeModifyFile(entry3, shareResPatchInfo.storeRes.get(str5), entry3.getCrc(), tinkerZipOutputStream);
                                } else {
                                    TinkerZipUtil.extractTinkerEntry(tinkerZipFile4, entry3, tinkerZipOutputStream);
                                }
                                i4++;
                            }
                            for (String str6 : shareResPatchInfo.modRes) {
                                TinkerZipEntry entry4 = tinkerZipFile4.getEntry(str6);
                                if (entry4 == null) {
                                    TinkerLog.w(TAG, "mod patch entry is null. path:" + str6, new Object[0]);
                                    tinkerWith.getPatchReporter().onPatchTypeExtractFail(file, file4, str6, i);
                                    StreamUtil.closeQuietly(tinkerZipOutputStream);
                                    StreamUtil.closeQuietly(tinkerZipFile3);
                                    StreamUtil.closeQuietly(tinkerZipFile4);
                                    SharePatchFileUtil.deleteDir(file3);
                                    return false;
                                }
                                if (shareResPatchInfo.storeRes.containsKey(str6)) {
                                    TinkerZipUtil.extractLargeModifyFile(entry4, shareResPatchInfo.storeRes.get(str6), entry4.getCrc(), tinkerZipOutputStream);
                                } else {
                                    TinkerZipUtil.extractTinkerEntry(tinkerZipFile4, entry4, tinkerZipOutputStream);
                                }
                                i4++;
                            }
                            tinkerZipOutputStream.setComment(tinkerZipFile3.getComment());
                            StreamUtil.closeQuietly(tinkerZipOutputStream);
                            StreamUtil.closeQuietly(tinkerZipFile3);
                            StreamUtil.closeQuietly(tinkerZipFile4);
                            SharePatchFileUtil.deleteDir(file3);
                            if (SharePatchFileUtil.checkResourceArscMd5(file4, shareResPatchInfo.resArscMd5)) {
                                TinkerLog.i(TAG, "final new resource file:%s, entry count:%d, size:%d", file4.getAbsolutePath(), Integer.valueOf(i4), Long.valueOf(file4.length()));
                                return true;
                            }
                            TinkerLog.i(TAG, "check final new resource file fail path:%s, entry count:%d, size:%d", file4.getAbsolutePath(), Integer.valueOf(i4), Long.valueOf(file4.length()));
                            SharePatchFileUtil.safeDeleteFile(file4);
                            tinkerWith.getPatchReporter().onPatchTypeExtractFail(file, file4, ShareConstants.RES_NAME, i);
                            return false;
                        } catch (Throwable th) {
                            th = th;
                            tinkerZipFile = tinkerZipFile4;
                            tinkerZipFile2 = tinkerZipFile3;
                            StreamUtil.closeQuietly(tinkerZipOutputStream);
                            StreamUtil.closeQuietly(tinkerZipFile2);
                            StreamUtil.closeQuietly(tinkerZipFile);
                            SharePatchFileUtil.deleteDir(file3);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        tinkerZipFile = null;
                        tinkerZipFile2 = tinkerZipFile3;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    tinkerZipFile = null;
                    tinkerZipFile2 = null;
                }
            } catch (Throwable th4) {
                th = th4;
                tinkerZipFile = null;
                tinkerZipFile2 = null;
                tinkerZipOutputStream = null;
            }
        } catch (Throwable th5) {
            throw new TinkerRuntimeException("patch " + ShareTinkerInternals.getTypeString(i) + " extract failed (" + th5.getMessage() + ").", th5);
        }
    }

    private static boolean checkAndExtractResourceLargeFile(Context context, String str, File file, File file2, File file3, ShareResPatchInfo shareResPatchInfo, int i) throws Throwable {
        ZipFile zipFile;
        ZipFile zipFile2;
        InputStream inputStream;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Tinker tinkerWith = Tinker.with(context);
        ZipFile zipFile3 = null;
        ZipFile zipFile4 = null;
        try {
            zipFile2 = new ZipFile(str);
            try {
                ZipEntry entry = zipFile2.getEntry(ShareConstants.RES_ARSC);
                File file4 = new File(file, ShareConstants.RES_ARSC);
                if (entry == null) {
                    TinkerLog.w(TAG, "resources apk entry is null. path:resources.arsc", new Object[0]);
                    tinkerWith.getPatchReporter().onPatchTypeExtractFail(file3, file4, ShareConstants.RES_ARSC, i);
                    SharePatchFileUtil.closeZip(zipFile2);
                    SharePatchFileUtil.closeZip(null);
                    return false;
                }
                String strValueOf = String.valueOf(entry.getCrc());
                if (!strValueOf.equals(shareResPatchInfo.arscBaseCrc)) {
                    TinkerLog.e(TAG, "resources.arsc's crc is not equal, expect crc: %s, got crc: %s", shareResPatchInfo.arscBaseCrc, strValueOf);
                    tinkerWith.getPatchReporter().onPatchTypeExtractFail(file3, file4, ShareConstants.RES_ARSC, i);
                    SharePatchFileUtil.closeZip(zipFile2);
                    SharePatchFileUtil.closeZip(null);
                    return false;
                }
                if (shareResPatchInfo.largeModRes.isEmpty() && shareResPatchInfo.storeRes.isEmpty()) {
                    TinkerLog.i(TAG, "no large modify or store resources, just return", new Object[0]);
                    SharePatchFileUtil.closeZip(zipFile2);
                    SharePatchFileUtil.closeZip(null);
                    return true;
                }
                zipFile = new ZipFile(file3);
                try {
                    for (String str2 : shareResPatchInfo.storeRes.keySet()) {
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        File file5 = new File(file2, str2);
                        SharePatchFileUtil.ensureFileDirectory(file5);
                        ZipEntry entry2 = zipFile.getEntry(str2);
                        if (entry2 == null) {
                            TinkerLog.w(TAG, "store patch entry is null. path:" + str2, new Object[0]);
                            tinkerWith.getPatchReporter().onPatchTypeExtractFail(file3, file5, str2, i);
                            SharePatchFileUtil.closeZip(zipFile2);
                            SharePatchFileUtil.closeZip(zipFile);
                            return false;
                        }
                        extract(zipFile, entry2, file5, null, false);
                        if (entry2.getSize() != file5.length()) {
                            TinkerLog.w(TAG, "resource meta file size mismatch, type:%s, name: %s, patch size: %d, file size; %d", ShareTinkerInternals.getTypeString(i), str2, Long.valueOf(entry2.getSize()), Long.valueOf(file5.length()));
                            tinkerWith.getPatchReporter().onPatchPackageCheckFail(file3, BasePatchInternal.getMetaCorruptedCode(i));
                            SharePatchFileUtil.closeZip(zipFile2);
                            SharePatchFileUtil.closeZip(zipFile);
                            return false;
                        }
                        shareResPatchInfo.storeRes.put(str2, file5);
                        TinkerLog.w(TAG, "success recover store file:%s, file size:%d, use time:%d", file5.getPath(), Long.valueOf(file5.length()), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2));
                    }
                    for (String str3 : shareResPatchInfo.largeModRes) {
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        ShareResPatchInfo.LargeModeInfo largeModeInfo = shareResPatchInfo.largeModMap.get(str3);
                        if (largeModeInfo == null) {
                            TinkerLog.w(TAG, "resource not found largeModeInfo, type:%s, name: %s", ShareTinkerInternals.getTypeString(i), str3);
                            tinkerWith.getPatchReporter().onPatchPackageCheckFail(file3, BasePatchInternal.getMetaCorruptedCode(i));
                            SharePatchFileUtil.closeZip(zipFile2);
                            SharePatchFileUtil.closeZip(zipFile);
                            return false;
                        }
                        largeModeInfo.file = new File(file2, str3);
                        SharePatchFileUtil.ensureFileDirectory(largeModeInfo.file);
                        if (!SharePatchFileUtil.checkIfMd5Valid(largeModeInfo.md5)) {
                            TinkerLog.w(TAG, "resource meta file md5 mismatch, type:%s, name: %s, md5: %s", ShareTinkerInternals.getTypeString(i), str3, largeModeInfo.md5);
                            tinkerWith.getPatchReporter().onPatchPackageCheckFail(file3, BasePatchInternal.getMetaCorruptedCode(i));
                            SharePatchFileUtil.closeZip(zipFile2);
                            SharePatchFileUtil.closeZip(zipFile);
                            return false;
                        }
                        ZipEntry entry3 = zipFile.getEntry(str3);
                        if (entry3 == null) {
                            TinkerLog.w(TAG, "large mod patch entry is null. path:" + str3, new Object[0]);
                            tinkerWith.getPatchReporter().onPatchTypeExtractFail(file3, largeModeInfo.file, str3, i);
                            SharePatchFileUtil.closeZip(zipFile2);
                            SharePatchFileUtil.closeZip(zipFile);
                            return false;
                        }
                        ZipEntry entry4 = zipFile2.getEntry(str3);
                        if (entry4 == null) {
                            TinkerLog.w(TAG, "resources apk entry is null. path:" + str3, new Object[0]);
                            tinkerWith.getPatchReporter().onPatchTypeExtractFail(file3, largeModeInfo.file, str3, i);
                            SharePatchFileUtil.closeZip(zipFile2);
                            SharePatchFileUtil.closeZip(zipFile);
                            return false;
                        }
                        InputStream inputStream2 = null;
                        try {
                            inputStream2 = zipFile2.getInputStream(entry4);
                            InputStream inputStream3 = zipFile.getInputStream(entry3);
                            try {
                                BSPatch.patchFast(inputStream2, inputStream3, largeModeInfo.file);
                                StreamUtil.closeQuietly(inputStream2);
                                StreamUtil.closeQuietly(inputStream3);
                                if (!SharePatchFileUtil.verifyFileMd5(largeModeInfo.file, largeModeInfo.md5)) {
                                    TinkerLog.w(TAG, "Failed to recover large modify file:%s", largeModeInfo.file.getPath());
                                    SharePatchFileUtil.safeDeleteFile(largeModeInfo.file);
                                    tinkerWith.getPatchReporter().onPatchTypeExtractFail(file3, largeModeInfo.file, str3, i);
                                    SharePatchFileUtil.closeZip(zipFile2);
                                    SharePatchFileUtil.closeZip(zipFile);
                                    return false;
                                }
                                TinkerLog.w(TAG, "success recover large modify file:%s, file size:%d, use time:%d", largeModeInfo.file.getPath(), Long.valueOf(largeModeInfo.file.length()), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis3));
                            } catch (Throwable th) {
                                th = th;
                                inputStream = inputStream3;
                                StreamUtil.closeQuietly(inputStream2);
                                StreamUtil.closeQuietly(inputStream);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            inputStream = null;
                        }
                    }
                    TinkerLog.w(TAG, "success recover all large modify and store resources use time:%d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    SharePatchFileUtil.closeZip(zipFile2);
                    SharePatchFileUtil.closeZip(zipFile);
                    return true;
                } catch (Throwable th3) {
                    th = th3;
                    SharePatchFileUtil.closeZip(zipFile2);
                    SharePatchFileUtil.closeZip(zipFile);
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                zipFile3 = zipFile2;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }
}
