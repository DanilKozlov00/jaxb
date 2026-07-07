package com.tencent.tinker.loader;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;
import com.tencent.tinker.loader.shareutil.ShareTinkerInternals;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.Thread;

/* JADX INFO: loaded from: classes.dex */
public class TinkerUncaughtHandler implements Thread.UncaughtExceptionHandler {
    private static final String TAG = "Tinker.UncaughtHandler";
    private final Context context;
    private final File crashFile;
    private final Thread.UncaughtExceptionHandler ueh = Thread.getDefaultUncaughtExceptionHandler();

    public TinkerUncaughtHandler(Context context) {
        this.context = context;
        this.crashFile = SharePatchFileUtil.getPatchLastCrashFile(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v8 */
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) throws Throwable {
        PrintWriter printWriter;
        Log.e(TAG, "TinkerUncaughtHandler catch exception:" + Log.getStackTraceString(th));
        this.ueh.uncaughtException(thread, th);
        if (this.crashFile != null && (Thread.getDefaultUncaughtExceptionHandler() instanceof TinkerUncaughtHandler)) {
            File parentFile = this.crashFile.getParentFile();
            ?? Exists = parentFile.exists();
            if (Exists == 0 && !parentFile.mkdirs()) {
                Log.e(TAG, "print crash file error: create directory fail!");
                return;
            }
            try {
                try {
                    printWriter = new PrintWriter(new FileWriter(this.crashFile, false));
                } catch (IOException e) {
                    e = e;
                    printWriter = null;
                } catch (Throwable th2) {
                    th = th2;
                    Exists = 0;
                    SharePatchFileUtil.closeQuietly(Exists);
                    throw th;
                }
                try {
                    printWriter.println("process:" + ShareTinkerInternals.getProcessName(this.context));
                    printWriter.println(ShareTinkerInternals.getExceptionCauseString(th));
                    SharePatchFileUtil.closeQuietly(printWriter);
                    Exists = printWriter;
                } catch (IOException e2) {
                    e = e2;
                    Log.e(TAG, "print crash file error:" + Log.getStackTraceString(e));
                    SharePatchFileUtil.closeQuietly(printWriter);
                    Exists = printWriter;
                }
                Process.killProcess(Process.myPid());
            } catch (Throwable th3) {
                th = th3;
                SharePatchFileUtil.closeQuietly(Exists);
                throw th;
            }
        }
    }
}
