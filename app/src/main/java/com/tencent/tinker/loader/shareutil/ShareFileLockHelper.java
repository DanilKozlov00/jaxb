package com.tencent.tinker.loader.shareutil;

import android.util.Log;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;

/* JADX INFO: loaded from: classes.dex */
public class ShareFileLockHelper implements Closeable {
    public static final int LOCK_WAIT_EACH_TIME = 10;
    public static final int MAX_LOCK_ATTEMPTS = 3;
    private static final String TAG = "Tinker.FileLockHelper";
    private final FileLock fileLock;
    private final FileOutputStream outputStream;

    private ShareFileLockHelper(File file) throws IOException {
        this.outputStream = new FileOutputStream(file);
        Exception exc = null;
        FileLock fileLockLock = null;
        int i = 0;
        while (i < 3) {
            i++;
            try {
                fileLockLock = this.outputStream.getChannel().lock();
            } catch (Exception e) {
                Log.e(TAG, "getInfoLock Thread failed time:10");
                exc = e;
            }
            if (fileLockLock != null) {
                break;
            } else {
                Thread.sleep(10L);
            }
        }
        if (fileLockLock == null) {
            throw new IOException("Tinker Exception:FileLockHelper lock file failed: " + file.getAbsolutePath(), exc);
        }
        this.fileLock = fileLockLock;
    }

    public static ShareFileLockHelper getFileLock(File file) throws IOException {
        return new ShareFileLockHelper(file);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            if (this.fileLock != null) {
                this.fileLock.release();
            }
        } finally {
            if (this.outputStream != null) {
                this.outputStream.close();
            }
        }
    }
}
