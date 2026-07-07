package com.tencent.tinker.loader;

import android.os.Build;
import android.util.Log;
import com.tencent.tinker.loader.shareutil.ShareFileLockHelper;
import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;
import dalvik.system.DexFile;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class TinkerDexOptimizer {
    private static final String INTERPRET_LOCK_FILE_NAME = "interpret.lock";
    private static final String TAG = "Tinker.ParallelDex";

    public interface ResultCallback {
        void onFailed(File file, File file2, Throwable th);

        void onStart(File file, File file2);

        void onSuccess(File file, File file2, File file3);
    }

    public static boolean optimizeAll(Collection<File> collection, File file, ResultCallback resultCallback) {
        return optimizeAll(collection, file, false, null, resultCallback);
    }

    public static boolean optimizeAll(Collection<File> collection, File file, boolean z, String str, ResultCallback resultCallback) {
        ArrayList arrayList = new ArrayList(collection);
        Collections.sort(arrayList, new Comparator<File>() { // from class: com.tencent.tinker.loader.TinkerDexOptimizer.1
            @Override // java.util.Comparator
            public int compare(File file2, File file3) {
                long length = file2.length() - file3.length();
                if (length > 0) {
                    return 1;
                }
                if (length == 0) {
                    return 0;
                }
                return -1;
            }
        });
        Collections.reverse(arrayList);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!new OptimizeWorker((File) it.next(), file, z, str, resultCallback).run()) {
                return false;
            }
        }
        return true;
    }

    private static class OptimizeWorker {
        private static String targetISA = null;
        private final ResultCallback callback;
        private final File dexFile;
        private final File optimizedDir;
        private final boolean useInterpretMode;

        OptimizeWorker(File file, File file2, boolean z, String str, ResultCallback resultCallback) {
            this.dexFile = file;
            this.optimizedDir = file2;
            this.useInterpretMode = z;
            this.callback = resultCallback;
            targetISA = str;
        }

        public boolean run() {
            try {
            } catch (Throwable th) {
                Log.e(TinkerDexOptimizer.TAG, "Failed to optimize dex: " + this.dexFile.getAbsolutePath(), th);
                if (this.callback != null) {
                    this.callback.onFailed(this.dexFile, this.optimizedDir, th);
                    return false;
                }
            }
            if (!SharePatchFileUtil.isLegalFile(this.dexFile) && this.callback != null) {
                this.callback.onFailed(this.dexFile, this.optimizedDir, new IOException("dex file " + this.dexFile.getAbsolutePath() + " is not exist!"));
                return false;
            }
            if (this.callback != null) {
                this.callback.onStart(this.dexFile, this.optimizedDir);
            }
            String strOptimizedPathFor = SharePatchFileUtil.optimizedPathFor(this.dexFile, this.optimizedDir);
            if (this.useInterpretMode) {
                interpretDex2Oat(this.dexFile.getAbsolutePath(), strOptimizedPathFor);
            } else {
                DexFile.loadDex(this.dexFile.getAbsolutePath(), strOptimizedPathFor, 0);
            }
            if (this.callback != null) {
                this.callback.onSuccess(this.dexFile, this.optimizedDir, new File(strOptimizedPathFor));
            }
            return true;
        }

        private void interpretDex2Oat(String str, String str2) throws IOException {
            File file = new File(str2);
            if (!file.exists()) {
                file.getParentFile().mkdirs();
            }
            ShareFileLockHelper fileLock = null;
            try {
                fileLock = ShareFileLockHelper.getFileLock(new File(file.getParentFile(), TinkerDexOptimizer.INTERPRET_LOCK_FILE_NAME));
                ArrayList arrayList = new ArrayList();
                arrayList.add("dex2oat");
                if (Build.VERSION.SDK_INT >= 24) {
                    arrayList.add("--runtime-arg");
                    arrayList.add("-classpath");
                    arrayList.add("--runtime-arg");
                    arrayList.add("&");
                }
                arrayList.add("--dex-file=" + str);
                arrayList.add("--oat-file=" + str2);
                arrayList.add("--instruction-set=" + targetISA);
                if (Build.VERSION.SDK_INT > 25) {
                    arrayList.add("--compiler-filter=quicken");
                } else {
                    arrayList.add("--compiler-filter=interpret-only");
                }
                ProcessBuilder processBuilder = new ProcessBuilder(arrayList);
                processBuilder.redirectErrorStream(true);
                Process processStart = processBuilder.start();
                StreamConsumer.consumeInputStream(processStart.getInputStream());
                StreamConsumer.consumeInputStream(processStart.getErrorStream());
                try {
                    int iWaitFor = processStart.waitFor();
                    if (iWaitFor != 0) {
                        throw new IOException("dex2oat works unsuccessfully, exit code: " + iWaitFor);
                    }
                    if (fileLock != null) {
                        try {
                            fileLock.close();
                        } catch (IOException e) {
                            Log.w(TinkerDexOptimizer.TAG, "release interpret Lock error", e);
                        }
                    }
                } catch (InterruptedException e2) {
                    throw new IOException("dex2oat is interrupted, msg: " + e2.getMessage(), e2);
                }
            } catch (Throwable th) {
                if (fileLock != null) {
                    try {
                        fileLock.close();
                    } catch (IOException e3) {
                        Log.w(TinkerDexOptimizer.TAG, "release interpret Lock error", e3);
                    }
                }
                throw th;
            }
        }
    }

    private static class StreamConsumer {
        static final Executor STREAM_CONSUMER = Executors.newSingleThreadExecutor();

        private StreamConsumer() {
        }

        static void consumeInputStream(final InputStream inputStream) {
            STREAM_CONSUMER.execute(new Runnable() { // from class: com.tencent.tinker.loader.TinkerDexOptimizer.StreamConsumer.1
                /* JADX WARN: Code restructure failed: missing block: B:32:?, code lost:
                
                    return;
                 */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public void run() {
                    /*
                        r2 = this;
                        java.io.InputStream r0 = r1
                        if (r0 != 0) goto L5
                    L4:
                        return
                    L5:
                        r0 = 256(0x100, float:3.59E-43)
                        byte[] r0 = new byte[r0]
                    L9:
                        java.io.InputStream r1 = r1     // Catch: java.io.IOException -> L19 java.lang.Throwable -> L22
                        int r1 = r1.read(r0)     // Catch: java.io.IOException -> L19 java.lang.Throwable -> L22
                        if (r1 > 0) goto L9
                        java.io.InputStream r0 = r1     // Catch: java.lang.Exception -> L17
                        r0.close()     // Catch: java.lang.Exception -> L17
                        goto L4
                    L17:
                        r0 = move-exception
                        goto L4
                    L19:
                        r0 = move-exception
                        java.io.InputStream r0 = r1     // Catch: java.lang.Exception -> L20
                        r0.close()     // Catch: java.lang.Exception -> L20
                        goto L4
                    L20:
                        r0 = move-exception
                        goto L4
                    L22:
                        r0 = move-exception
                        java.io.InputStream r1 = r1     // Catch: java.lang.Exception -> L29
                        r1.close()     // Catch: java.lang.Exception -> L29
                    L28:
                        throw r0
                    L29:
                        r1 = move-exception
                        goto L28
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.tencent.tinker.loader.TinkerDexOptimizer.StreamConsumer.AnonymousClass1.run():void");
                }
            });
        }
    }
}
