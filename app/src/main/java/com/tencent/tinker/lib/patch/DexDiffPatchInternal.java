package com.tencent.tinker.lib.patch;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.SystemClock;
import com.tencent.tinker.commons.dexpatcher.DexPatchApplier;
import com.tencent.tinker.commons.util.StreamUtil;
import com.tencent.tinker.lib.reporter.PatchReporter;
import com.tencent.tinker.lib.tinker.Tinker;
import com.tencent.tinker.lib.util.TinkerLog;
import com.tencent.tinker.loader.TinkerDexOptimizer;
import com.tencent.tinker.loader.TinkerRuntimeException;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import com.tencent.tinker.loader.shareutil.ShareDexDiffPatchInfo;
import com.tencent.tinker.loader.shareutil.ShareElfFile;
import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;
import com.tencent.tinker.loader.shareutil.ShareSecurityCheck;
import com.tencent.tinker.loader.shareutil.ShareTinkerInternals;
import com.tencent.tinker.ziputils.ziputil.TinkerZipEntry;
import com.tencent.tinker.ziputils.ziputil.TinkerZipFile;
import com.tencent.tinker.ziputils.ziputil.TinkerZipOutputStream;
import com.tencent.tinker.ziputils.ziputil.TinkerZipUtil;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class DexDiffPatchInternal extends BasePatchInternal {
    protected static final int MAX_WAIT_COUNT = 120;
    protected static final String TAG = "Tinker.DexDiffPatchInternal";
    protected static final int WAIT_ASYN_OAT_TIME = 10000;
    private static ArrayList<File> optFiles = new ArrayList<>();
    private static ArrayList<ShareDexDiffPatchInfo> patchList = new ArrayList<>();
    private static HashMap<ShareDexDiffPatchInfo, File> classNDexInfo = new HashMap<>();
    private static boolean isVmArt = ShareTinkerInternals.isVmArt();

    protected static boolean tryRecoverDexFiles(Tinker tinker, ShareSecurityCheck shareSecurityCheck, Context context, String str, File file) {
        if (!tinker.isEnabledForDex()) {
            TinkerLog.w(TAG, "patch recover, dex is not enabled", new Object[0]);
            return true;
        }
        String str2 = shareSecurityCheck.getMetaContentMap().get(ShareConstants.DEX_META_FILE);
        if (str2 == null) {
            TinkerLog.w(TAG, "patch recover, dex is not contained", new Object[0]);
            return true;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zPatchDexExtractViaDexDiff = patchDexExtractViaDexDiff(context, str, str2, file);
        TinkerLog.i(TAG, "recover dex result:%b, cost:%d", Boolean.valueOf(zPatchDexExtractViaDexDiff), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        return zPatchDexExtractViaDexDiff;
    }

    protected static boolean waitAndCheckDexOptFile(File file, Tinker tinker) {
        if (optFiles.isEmpty()) {
            return true;
        }
        int size = patchList.size() * 30;
        int i = size <= 120 ? size : 120;
        TinkerLog.i(TAG, "raw dex count: %d, dex opt dex count: %d, final wait times: %d", Integer.valueOf(patchList.size()), Integer.valueOf(optFiles.size()), Integer.valueOf(i));
        for (int i2 = 0; i2 < i; i2++) {
            if (!checkAllDexOptFile(optFiles, i2 + 1)) {
                try {
                    Thread.sleep(10000L);
                } catch (InterruptedException e) {
                    TinkerLog.e(TAG, "thread sleep InterruptedException e:" + e, new Object[0]);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (File file2 : optFiles) {
            TinkerLog.i(TAG, "check dex optimizer file exist: %s, size %d", file2.getPath(), Long.valueOf(file2.length()));
            if (!SharePatchFileUtil.isLegalFile(file2) && !SharePatchFileUtil.shouldAcceptEvenIfIllegal(file2)) {
                TinkerLog.e(TAG, "final parallel dex optimizer file %s is not exist, return false", file2.getName());
                arrayList.add(file2);
            }
        }
        if (!arrayList.isEmpty()) {
            tinker.getPatchReporter().onPatchDexOptFail(file, arrayList, new TinkerRuntimeException(ShareConstants.CHECK_DEX_OAT_EXIST_FAIL));
            return false;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            Throwable th = null;
            for (File file3 : optFiles) {
                if (!SharePatchFileUtil.shouldAcceptEvenIfIllegal(file3)) {
                    TinkerLog.i(TAG, "check dex optimizer file format: %s, size %d", file3.getName(), Long.valueOf(file3.length()));
                    try {
                        if (ShareElfFile.getFileTypeByMagic(file3) == 1) {
                            try {
                                try {
                                    StreamUtil.closeQuietly(new ShareElfFile(file3));
                                } catch (Throwable th2) {
                                    StreamUtil.closeQuietly(null);
                                    throw th2;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                TinkerLog.e(TAG, "final parallel dex optimizer file %s is not elf format, return false", file3.getName());
                                arrayList.add(file3);
                                StreamUtil.closeQuietly(null);
                            }
                        }
                        th = th;
                    } catch (IOException e2) {
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                tinker.getPatchReporter().onPatchDexOptFail(file, arrayList, th == null ? new TinkerRuntimeException(ShareConstants.CHECK_DEX_OAT_FORMAT_FAIL) : new TinkerRuntimeException(ShareConstants.CHECK_DEX_OAT_FORMAT_FAIL, th));
                return false;
            }
        }
        return true;
    }

    private static boolean patchDexExtractViaDexDiff(Context context, String str, String str2, File file) {
        String str3 = str + "/dex/";
        if (!extractDexDiffInternals(context, str3, str2, file, 3)) {
            TinkerLog.w(TAG, "patch recover, extractDiffInternals fail", new Object[0]);
            return false;
        }
        File[] fileArrListFiles = new File(str3).listFiles();
        ArrayList arrayList = new ArrayList();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                String name = file2.getName();
                if (file2.isFile() && (name.endsWith(ShareConstants.DEX_SUFFIX) || name.endsWith(ShareConstants.JAR_SUFFIX) || name.endsWith(".apk"))) {
                    arrayList.add(file2);
                }
            }
        }
        TinkerLog.i(TAG, "legal files to do dexopt: " + arrayList, new Object[0]);
        return dexOptimizeDexFiles(context, arrayList, str + "/odex/", file);
    }

    private static boolean checkClassNDexFiles(String str) {
        boolean z;
        if (patchList.isEmpty() || !isVmArt) {
            return false;
        }
        File file = null;
        ShareDexDiffPatchInfo shareDexDiffPatchInfo = null;
        for (ShareDexDiffPatchInfo shareDexDiffPatchInfo2 : patchList) {
            File file2 = new File(str + shareDexDiffPatchInfo2.realName);
            if (ShareConstants.CLASS_N_PATTERN.matcher(file2.getName()).matches()) {
                classNDexInfo.put(shareDexDiffPatchInfo2, file2);
            }
            if (!shareDexDiffPatchInfo2.rawName.startsWith(ShareConstants.TEST_DEX_NAME)) {
                file2 = file;
                shareDexDiffPatchInfo2 = shareDexDiffPatchInfo;
            }
            file = file2;
            shareDexDiffPatchInfo = shareDexDiffPatchInfo2;
        }
        if (shareDexDiffPatchInfo != null) {
            classNDexInfo.put(ShareTinkerInternals.changeTestDexToClassN(shareDexDiffPatchInfo, classNDexInfo.size() + 1), file);
        }
        File file3 = new File(str, ShareConstants.CLASS_N_APK_NAME);
        if (file3.exists()) {
            Iterator<ShareDexDiffPatchInfo> it = classNDexInfo.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = true;
                    break;
                }
                ShareDexDiffPatchInfo next = it.next();
                if (!SharePatchFileUtil.verifyDexFileMd5(file3, next.rawName, next.destMd5InArt)) {
                    TinkerLog.e(TAG, "verify dex file md5 error, entry name; %s, file len: %d", next.rawName, Long.valueOf(file3.length()));
                    z = false;
                    break;
                }
            }
            if (!z) {
                SharePatchFileUtil.safeDeleteFile(file3);
            }
        } else {
            z = false;
        }
        if (z) {
            Iterator<File> it2 = classNDexInfo.values().iterator();
            while (it2.hasNext()) {
                SharePatchFileUtil.safeDeleteFile(it2.next());
            }
        }
        return z;
    }

    private static boolean mergeClassNDexFiles(Context context, File file, String str) throws Throwable {
        TinkerZipOutputStream tinkerZipOutputStream;
        boolean z;
        InputStream inputStream;
        TinkerZipFile tinkerZipFile;
        if (patchList.isEmpty() || !isVmArt) {
            return true;
        }
        File file2 = new File(str, ShareConstants.CLASS_N_APK_NAME);
        if (classNDexInfo.isEmpty()) {
            TinkerLog.w(TAG, "classNDexInfo size: %d, no need to merge classN dex files", Integer.valueOf(classNDexInfo.size()));
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        TinkerZipOutputStream tinkerZipOutputStream2 = null;
        try {
            tinkerZipOutputStream = new TinkerZipOutputStream(new BufferedOutputStream(new FileOutputStream(file2)));
        } catch (Throwable th) {
            th = th;
        }
        try {
            for (ShareDexDiffPatchInfo shareDexDiffPatchInfo : classNDexInfo.keySet()) {
                File file3 = classNDexInfo.get(shareDexDiffPatchInfo);
                if (shareDexDiffPatchInfo.isJarMode) {
                    try {
                        tinkerZipFile = new TinkerZipFile(file3);
                        try {
                            TinkerZipEntry entry = tinkerZipFile.getEntry("classes.dex");
                            TinkerZipEntry tinkerZipEntry = new TinkerZipEntry(entry, shareDexDiffPatchInfo.rawName);
                            inputStream = tinkerZipFile.getInputStream(entry);
                            try {
                                TinkerZipUtil.extractTinkerEntry(tinkerZipEntry, inputStream, tinkerZipOutputStream);
                                StreamUtil.closeQuietly(inputStream);
                                StreamUtil.closeQuietly(tinkerZipFile);
                            } catch (Throwable th2) {
                                th = th2;
                                StreamUtil.closeQuietly(inputStream);
                                StreamUtil.closeQuietly(tinkerZipFile);
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            inputStream = null;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        inputStream = null;
                        tinkerZipFile = null;
                    }
                } else {
                    TinkerZipUtil.extractLargeModifyFile(new TinkerZipEntry(shareDexDiffPatchInfo.rawName), file3, Long.parseLong(shareDexDiffPatchInfo.newOrPatchedDexCrC), tinkerZipOutputStream);
                }
            }
            StreamUtil.closeQuietly(tinkerZipOutputStream);
            z = true;
        } catch (Throwable th5) {
            th = th5;
            tinkerZipOutputStream2 = tinkerZipOutputStream;
            try {
                TinkerLog.printErrStackTrace(TAG, th, "merge classN file", new Object[0]);
                StreamUtil.closeQuietly(tinkerZipOutputStream2);
                z = false;
            } catch (Throwable th6) {
                th = th6;
                tinkerZipOutputStream = tinkerZipOutputStream2;
                StreamUtil.closeQuietly(tinkerZipOutputStream);
                throw th;
            }
        }
        if (z) {
            Iterator<ShareDexDiffPatchInfo> it = classNDexInfo.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ShareDexDiffPatchInfo next = it.next();
                if (!SharePatchFileUtil.verifyDexFileMd5(file2, next.rawName, next.destMd5InArt)) {
                    z = false;
                    TinkerLog.e(TAG, "verify dex file md5 error, entry name; %s, file len: %d", next.rawName, Long.valueOf(file2.length()));
                    break;
                }
            }
        }
        if (z) {
            Iterator<File> it2 = classNDexInfo.values().iterator();
            while (it2.hasNext()) {
                SharePatchFileUtil.safeDeleteFile(it2.next());
            }
        } else {
            TinkerLog.e(TAG, "merge classN dex error, try delete temp file", new Object[0]);
            SharePatchFileUtil.safeDeleteFile(file2);
            Tinker.with(context).getPatchReporter().onPatchTypeExtractFail(file, file2, file2.getName(), 7);
        }
        TinkerLog.i(TAG, "merge classN dex file %s, result: %b, size: %d, use: %dms", file2.getPath(), Boolean.valueOf(z), Long.valueOf(file2.length()), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        return z;
    }

    private static boolean dexOptimizeDexFiles(Context context, List<File> list, String str, File file) {
        Tinker tinkerWith = Tinker.with(context);
        optFiles.clear();
        if (list != null) {
            File file2 = new File(str);
            if (!file2.exists() && !file2.mkdirs()) {
                TinkerLog.w(TAG, "patch recover, make optimizeDexDirectoryFile fail", new Object[0]);
                return false;
            }
            Iterator<File> it = list.iterator();
            while (it.hasNext()) {
                optFiles.add(new File(SharePatchFileUtil.optimizedPathFor(it.next(), file2)));
            }
            TinkerLog.i(TAG, "patch recover, try to optimize dex file count:%d, optimizeDexDirectory:%s", Integer.valueOf(list.size()), str);
            final Vector vector = new Vector();
            final Throwable[] thArr = new Throwable[1];
            TinkerDexOptimizer.optimizeAll(list, file2, new TinkerDexOptimizer.ResultCallback() { // from class: com.tencent.tinker.lib.patch.DexDiffPatchInternal.1
                long startTime;

                @Override // com.tencent.tinker.loader.TinkerDexOptimizer.ResultCallback
                public void onStart(File file3, File file4) {
                    this.startTime = System.currentTimeMillis();
                    TinkerLog.i(DexDiffPatchInternal.TAG, "start to parallel optimize dex %s, size: %d", file3.getPath(), Long.valueOf(file3.length()));
                }

                @Override // com.tencent.tinker.loader.TinkerDexOptimizer.ResultCallback
                public void onSuccess(File file3, File file4, File file5) {
                    TinkerLog.i(DexDiffPatchInternal.TAG, "success to parallel optimize dex %s, opt file:%s, opt file size: %d, use time %d", file3.getPath(), file5.getPath(), Long.valueOf(file5.length()), Long.valueOf(System.currentTimeMillis() - this.startTime));
                }

                @Override // com.tencent.tinker.loader.TinkerDexOptimizer.ResultCallback
                public void onFailed(File file3, File file4, Throwable th) {
                    TinkerLog.i(DexDiffPatchInternal.TAG, "fail to parallel optimize dex %s use time %d", file3.getPath(), Long.valueOf(System.currentTimeMillis() - this.startTime));
                    vector.add(file3);
                    thArr[0] = th;
                }
            });
            if (!vector.isEmpty()) {
                tinkerWith.getPatchReporter().onPatchDexOptFail(file, vector, thArr[0]);
                return false;
            }
        }
        return true;
    }

    private static boolean checkAllDexOptFile(ArrayList<File> arrayList, int i) {
        for (File file : arrayList) {
            if (!SharePatchFileUtil.isLegalFile(file) && !SharePatchFileUtil.shouldAcceptEvenIfIllegal(file)) {
                TinkerLog.e(TAG, "parallel dex optimizer file %s is not exist, just wait %d times", file.getName(), Integer.valueOf(i));
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v16, types: [java.util.zip.ZipEntry] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v27, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.zip.ZipFile] */
    /* JADX WARN: Type inference failed for: r7v33, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v59, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v60, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v66, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v68 */
    /* JADX WARN: Type inference failed for: r7v69 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v70 */
    /* JADX WARN: Type inference failed for: r7v71 */
    /* JADX WARN: Type inference failed for: r7v72 */
    /* JADX WARN: Type inference failed for: r7v73 */
    /* JADX WARN: Type inference failed for: r7v74 */
    /* JADX WARN: Type inference failed for: r7v75 */
    /* JADX WARN: Type inference failed for: r7v76 */
    /* JADX WARN: Type inference failed for: r7v77 */
    /* JADX WARN: Type inference failed for: r7v78 */
    /* JADX WARN: Type inference failed for: r7v79 */
    /* JADX WARN: Type inference failed for: r7v80 */
    /* JADX WARN: Type inference failed for: r7v81 */
    /* JADX WARN: Type inference failed for: r7v82 */
    /* JADX WARN: Type inference failed for: r7v83 */
    /* JADX WARN: Type inference failed for: r7v84 */
    /* JADX WARN: Type inference failed for: r7v85 */
    /* JADX WARN: Type inference failed for: r7v86 */
    /* JADX WARN: Type inference failed for: r7v87 */
    /* JADX WARN: Type inference failed for: r7v88 */
    /* JADX WARN: Type inference failed for: r7v89 */
    /* JADX WARN: Type inference failed for: r7v90 */
    private static boolean extractDexDiffInternals(Context context, String str, String str2, File file, int i) throws Throwable {
        Throwable th;
        ZipFile zipFile;
        Throwable th2;
        boolean z;
        patchList.clear();
        ShareDexDiffPatchInfo.parseDexDiffPatchInfo(str2, patchList);
        if (patchList.isEmpty()) {
            TinkerLog.w(TAG, "extract patch list is empty! type:%s:", ShareTinkerInternals.getTypeString(i));
            return true;
        }
        File file2 = new File(str);
        if (!file2.exists()) {
            file2.mkdirs();
        }
        Tinker tinkerWith = Tinker.with(context);
        ZipFile zipFile2 = null;
        ?? r7 = 0;
        r7 = 0;
        ?? entry = 0;
        ?? r72 = 0;
        ?? r73 = 0;
        r7 = 0;
        try {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            if (applicationInfo == null) {
                TinkerLog.w(TAG, "applicationInfo == null!!!!", new Object[0]);
                z = false;
                SharePatchFileUtil.closeZip(null);
                SharePatchFileUtil.closeZip(null);
            } else {
                ZipFile zipFile3 = new ZipFile(applicationInfo.sourceDir);
                try {
                    zipFile2 = new ZipFile(file);
                } catch (Throwable th3) {
                    th2 = th3;
                    zipFile = zipFile3;
                }
                try {
                    if (checkClassNDexFiles(str)) {
                        String str3 = "class n dex file %s is already exist, and md5 match, just continue";
                        TinkerLog.w(TAG, "class n dex file %s is already exist, and md5 match, just continue", ShareConstants.CLASS_N_APK_NAME);
                        SharePatchFileUtil.closeZip(zipFile3);
                        SharePatchFileUtil.closeZip(zipFile2);
                        z = true;
                        r7 = str3;
                    } else {
                        Iterator<ShareDexDiffPatchInfo> it = patchList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                ShareDexDiffPatchInfo next = it.next();
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                String str4 = next.path.equals("") ? next.rawName : next.path + "/" + next.rawName;
                                String str5 = next.dexDiffMd5;
                                String str6 = next.oldDexCrC;
                                if (isVmArt || !next.destMd5InDvm.equals("0")) {
                                    String str7 = isVmArt ? next.destMd5InArt : next.destMd5InDvm;
                                    if (!SharePatchFileUtil.checkIfMd5Valid(str7)) {
                                        TinkerLog.w(TAG, "meta file md5 invalid, type:%s, name: %s, md5: %s", ShareTinkerInternals.getTypeString(i), next.rawName, str7);
                                        PatchReporter patchReporter = tinkerWith.getPatchReporter();
                                        int metaCorruptedCode = BasePatchInternal.getMetaCorruptedCode(i);
                                        patchReporter.onPatchPackageCheckFail(file, metaCorruptedCode);
                                        SharePatchFileUtil.closeZip(zipFile3);
                                        SharePatchFileUtil.closeZip(zipFile2);
                                        z = false;
                                        r7 = metaCorruptedCode;
                                        break;
                                    }
                                    File file3 = new File(str + next.realName);
                                    if (!file3.exists()) {
                                        file3.getParentFile().mkdirs();
                                    } else if (SharePatchFileUtil.verifyDexFileMd5(file3, str7)) {
                                        entry = "dex file %s is already exist, and md5 match, just continue";
                                        TinkerLog.w(TAG, "dex file %s is already exist, and md5 match, just continue", file3.getPath());
                                    } else {
                                        TinkerLog.w(TAG, "have a mismatch corrupted dex " + file3.getPath(), new Object[0]);
                                        file3.delete();
                                    }
                                    entry = zipFile2.getEntry(str4);
                                    ZipEntry entry2 = zipFile3.getEntry(str4);
                                    if (str6.equals("0")) {
                                        if (entry == 0) {
                                            TinkerLog.w(TAG, "patch entry is null. path:" + str4, new Object[0]);
                                            PatchReporter patchReporter2 = tinkerWith.getPatchReporter();
                                            String str8 = next.rawName;
                                            patchReporter2.onPatchTypeExtractFail(file, file3, str8, i);
                                            SharePatchFileUtil.closeZip(zipFile3);
                                            SharePatchFileUtil.closeZip(zipFile2);
                                            z = false;
                                            r7 = str8;
                                            break;
                                        }
                                        if (!extractDexFile(zipFile2, entry, file3, next)) {
                                            TinkerLog.w(TAG, "Failed to extract raw patch file " + file3.getPath(), new Object[0]);
                                            PatchReporter patchReporter3 = tinkerWith.getPatchReporter();
                                            String str9 = next.rawName;
                                            patchReporter3.onPatchTypeExtractFail(file, file3, str9, i);
                                            SharePatchFileUtil.closeZip(zipFile3);
                                            SharePatchFileUtil.closeZip(zipFile2);
                                            z = false;
                                            r7 = str9;
                                            break;
                                        }
                                    } else if (str5.equals("0")) {
                                        entry = isVmArt;
                                        if (entry == 0) {
                                            continue;
                                        } else {
                                            if (entry2 == null) {
                                                TinkerLog.w(TAG, "apk entry is null. path:" + str4, new Object[0]);
                                                PatchReporter patchReporter4 = tinkerWith.getPatchReporter();
                                                String str10 = next.rawName;
                                                patchReporter4.onPatchTypeExtractFail(file, file3, str10, i);
                                                SharePatchFileUtil.closeZip(zipFile3);
                                                SharePatchFileUtil.closeZip(zipFile2);
                                                z = false;
                                                r7 = str10;
                                                break;
                                            }
                                            entry = String.valueOf(entry2.getCrc());
                                            if (!entry.equals(str6)) {
                                                TinkerLog.e(TAG, "apk entry %s crc is not equal, expect crc: %s, got crc: %s", new Object[]{str4, str6, entry});
                                                PatchReporter patchReporter5 = tinkerWith.getPatchReporter();
                                                String str11 = next.rawName;
                                                patchReporter5.onPatchTypeExtractFail(file, file3, str11, i);
                                                SharePatchFileUtil.closeZip(zipFile3);
                                                SharePatchFileUtil.closeZip(zipFile2);
                                                z = false;
                                                r7 = str11;
                                                break;
                                            }
                                            extractDexFile(zipFile3, entry2, file3, next);
                                            if (!SharePatchFileUtil.verifyDexFileMd5(file3, str7)) {
                                                TinkerLog.w(TAG, "Failed to recover dex file when verify patched dex: " + file3.getPath(), new Object[0]);
                                                PatchReporter patchReporter6 = tinkerWith.getPatchReporter();
                                                String str12 = next.rawName;
                                                patchReporter6.onPatchTypeExtractFail(file, file3, str12, i);
                                                SharePatchFileUtil.safeDeleteFile(file3);
                                                SharePatchFileUtil.closeZip(zipFile3);
                                                SharePatchFileUtil.closeZip(zipFile2);
                                                z = false;
                                                r7 = str12;
                                                break;
                                            }
                                        }
                                    } else {
                                        if (entry == 0) {
                                            TinkerLog.w(TAG, "patch entry is null. path:" + str4, new Object[0]);
                                            PatchReporter patchReporter7 = tinkerWith.getPatchReporter();
                                            String str13 = next.rawName;
                                            patchReporter7.onPatchTypeExtractFail(file, file3, str13, i);
                                            SharePatchFileUtil.closeZip(zipFile3);
                                            SharePatchFileUtil.closeZip(zipFile2);
                                            z = false;
                                            r7 = str13;
                                            break;
                                        }
                                        if (!SharePatchFileUtil.checkIfMd5Valid(str5)) {
                                            TinkerLog.w(TAG, "meta file md5 invalid, type:%s, name: %s, md5: %s", ShareTinkerInternals.getTypeString(i), next.rawName, str5);
                                            PatchReporter patchReporter8 = tinkerWith.getPatchReporter();
                                            int metaCorruptedCode2 = BasePatchInternal.getMetaCorruptedCode(i);
                                            patchReporter8.onPatchPackageCheckFail(file, metaCorruptedCode2);
                                            SharePatchFileUtil.closeZip(zipFile3);
                                            SharePatchFileUtil.closeZip(zipFile2);
                                            z = false;
                                            r7 = metaCorruptedCode2;
                                            break;
                                        }
                                        if (entry2 == null) {
                                            TinkerLog.w(TAG, "apk entry is null. path:" + str4, new Object[0]);
                                            PatchReporter patchReporter9 = tinkerWith.getPatchReporter();
                                            String str14 = next.rawName;
                                            patchReporter9.onPatchTypeExtractFail(file, file3, str14, i);
                                            SharePatchFileUtil.closeZip(zipFile3);
                                            SharePatchFileUtil.closeZip(zipFile2);
                                            z = false;
                                            r7 = str14;
                                            break;
                                        }
                                        String strValueOf = String.valueOf(entry2.getCrc());
                                        if (!strValueOf.equals(str6)) {
                                            TinkerLog.e(TAG, "apk entry %s crc is not equal, expect crc: %s, got crc: %s", str4, str6, strValueOf);
                                            PatchReporter patchReporter10 = tinkerWith.getPatchReporter();
                                            String str15 = next.rawName;
                                            patchReporter10.onPatchTypeExtractFail(file, file3, str15, i);
                                            SharePatchFileUtil.closeZip(zipFile3);
                                            SharePatchFileUtil.closeZip(zipFile2);
                                            z = false;
                                            r7 = str15;
                                            break;
                                        }
                                        patchDexFile(zipFile3, zipFile2, entry2, entry, next, file3);
                                        if (!SharePatchFileUtil.verifyDexFileMd5(file3, str7)) {
                                            TinkerLog.w(TAG, "Failed to recover dex file when verify patched dex: " + file3.getPath(), new Object[0]);
                                            PatchReporter patchReporter11 = tinkerWith.getPatchReporter();
                                            String str16 = next.rawName;
                                            patchReporter11.onPatchTypeExtractFail(file, file3, str16, i);
                                            SharePatchFileUtil.safeDeleteFile(file3);
                                            SharePatchFileUtil.closeZip(zipFile3);
                                            SharePatchFileUtil.closeZip(zipFile2);
                                            z = false;
                                            r7 = str16;
                                            break;
                                        }
                                        entry = "success recover dex file: %s, size: %d, use time: %d";
                                        TinkerLog.w(TAG, "success recover dex file: %s, size: %d, use time: %d", file3.getPath(), Long.valueOf(file3.length()), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                                    }
                                } else {
                                    entry = "patch dex %s is only for art, just continue";
                                    TinkerLog.w(TAG, "patch dex %s is only for art, just continue", str4);
                                }
                            } else if (mergeClassNDexFiles(context, file, str)) {
                                SharePatchFileUtil.closeZip(zipFile3);
                                SharePatchFileUtil.closeZip(zipFile2);
                                z = true;
                                r7 = entry;
                            } else {
                                SharePatchFileUtil.closeZip(zipFile3);
                                SharePatchFileUtil.closeZip(zipFile2);
                                z = false;
                                r7 = entry;
                            }
                        }
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    r73 = zipFile2;
                    zipFile = zipFile3;
                    SharePatchFileUtil.closeZip(zipFile);
                    SharePatchFileUtil.closeZip(r73);
                    throw th2;
                }
            }
            return z;
        } catch (Throwable th5) {
            th = th5;
            zipFile = zipFile2;
            r72 = r7;
        }
    }

    private static boolean extractDexToJar(ZipFile zipFile, ZipEntry zipEntry, File file, String str) throws Throwable {
        BufferedInputStream bufferedInputStream;
        ZipOutputStream zipOutputStream;
        boolean zVerifyDexFileMd5 = false;
        int i = 0;
        while (i < 2 && !zVerifyDexFileMd5) {
            int i2 = i + 1;
            TinkerLog.i(TAG, "try Extracting " + file.getPath(), new Object[0]);
            try {
                zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file)));
                try {
                    bufferedInputStream = new BufferedInputStream(zipFile.getInputStream(zipEntry));
                } catch (Throwable th) {
                    th = th;
                    bufferedInputStream = null;
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedInputStream = null;
                zipOutputStream = null;
            }
            try {
                byte[] bArr = new byte[16384];
                zipOutputStream.putNextEntry(new ZipEntry("classes.dex"));
                for (int i3 = bufferedInputStream.read(bArr); i3 != -1; i3 = bufferedInputStream.read(bArr)) {
                    zipOutputStream.write(bArr, 0, i3);
                }
                zipOutputStream.closeEntry();
                StreamUtil.closeQuietly(bufferedInputStream);
                StreamUtil.closeQuietly(zipOutputStream);
                zVerifyDexFileMd5 = SharePatchFileUtil.verifyDexFileMd5(file, str);
                TinkerLog.i(TAG, "isExtractionSuccessful: %b", Boolean.valueOf(zVerifyDexFileMd5));
                if (!zVerifyDexFileMd5 && (!file.delete() || file.exists())) {
                    TinkerLog.e(TAG, "Failed to delete corrupted dex " + file.getPath(), new Object[0]);
                }
                i = i2;
            } catch (Throwable th3) {
                th = th3;
                StreamUtil.closeQuietly(bufferedInputStream);
                StreamUtil.closeQuietly(zipOutputStream);
                throw th;
            }
        }
        return zVerifyDexFileMd5;
    }

    private static boolean extractDexFile(ZipFile zipFile, ZipEntry zipEntry, File file, ShareDexDiffPatchInfo shareDexDiffPatchInfo) throws IOException {
        String str = isVmArt ? shareDexDiffPatchInfo.destMd5InArt : shareDexDiffPatchInfo.destMd5InDvm;
        String str2 = shareDexDiffPatchInfo.rawName;
        boolean z = shareDexDiffPatchInfo.isJarMode;
        if (SharePatchFileUtil.isRawDexFile(str2) && z) {
            return extractDexToJar(zipFile, zipEntry, file, str);
        }
        return extract(zipFile, zipEntry, file, str, true);
    }

    private static void patchDexFile(ZipFile zipFile, ZipFile zipFile2, ZipEntry zipEntry, ZipEntry zipEntry2, ShareDexDiffPatchInfo shareDexDiffPatchInfo, File file) throws Throwable {
        BufferedInputStream bufferedInputStream;
        BufferedInputStream bufferedInputStream2;
        BufferedInputStream bufferedInputStream3;
        BufferedInputStream bufferedInputStream4;
        ZipOutputStream zipOutputStream;
        ZipInputStream zipInputStream;
        ZipEntry nextEntry;
        ZipOutputStream zipOutputStream2 = null;
        try {
            bufferedInputStream3 = new BufferedInputStream(zipFile.getInputStream(zipEntry));
            if (zipEntry2 != null) {
                try {
                    bufferedInputStream4 = new BufferedInputStream(zipFile2.getInputStream(zipEntry2));
                } catch (Throwable th) {
                    th = th;
                    bufferedInputStream = null;
                    bufferedInputStream2 = bufferedInputStream3;
                    StreamUtil.closeQuietly(bufferedInputStream2);
                    StreamUtil.closeQuietly(bufferedInputStream);
                    throw th;
                }
            } else {
                bufferedInputStream4 = null;
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedInputStream = null;
            bufferedInputStream2 = null;
        }
        try {
            boolean zIsRawDexFile = SharePatchFileUtil.isRawDexFile(shareDexDiffPatchInfo.rawName);
            if (!zIsRawDexFile || shareDexDiffPatchInfo.isJarMode) {
                try {
                    zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file)));
                } catch (Throwable th3) {
                    th = th3;
                }
                try {
                    zipOutputStream.putNextEntry(new ZipEntry("classes.dex"));
                    if (!zIsRawDexFile) {
                        try {
                            zipInputStream = new ZipInputStream(bufferedInputStream3);
                            do {
                                try {
                                    nextEntry = zipInputStream.getNextEntry();
                                    if (nextEntry == null) {
                                        break;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    StreamUtil.closeQuietly(zipInputStream);
                                    throw th;
                                }
                            } while (!"classes.dex".equals(nextEntry.getName()));
                            if (nextEntry == null) {
                                throw new TinkerRuntimeException("can't recognize zip dex format file:" + file.getAbsolutePath());
                            }
                            new DexPatchApplier(zipInputStream, bufferedInputStream4).executeAndSaveTo(zipOutputStream);
                            StreamUtil.closeQuietly(zipInputStream);
                        } catch (Throwable th5) {
                            th = th5;
                            zipInputStream = null;
                        }
                    } else {
                        new DexPatchApplier(bufferedInputStream3, bufferedInputStream4).executeAndSaveTo(zipOutputStream);
                    }
                    zipOutputStream.closeEntry();
                    StreamUtil.closeQuietly(zipOutputStream);
                } catch (Throwable th6) {
                    th = th6;
                    zipOutputStream2 = zipOutputStream;
                    StreamUtil.closeQuietly(zipOutputStream2);
                    throw th;
                }
            } else {
                new DexPatchApplier(bufferedInputStream3, bufferedInputStream4).executeAndSaveTo(file);
            }
            StreamUtil.closeQuietly(bufferedInputStream3);
            StreamUtil.closeQuietly(bufferedInputStream4);
        } catch (Throwable th7) {
            th = th7;
            bufferedInputStream = bufferedInputStream4;
            bufferedInputStream2 = bufferedInputStream3;
            StreamUtil.closeQuietly(bufferedInputStream2);
            StreamUtil.closeQuietly(bufferedInputStream);
            throw th;
        }
    }
}
