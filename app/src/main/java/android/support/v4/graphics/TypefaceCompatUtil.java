package android.support.v4.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.os.Process;
import android.os.StrictMode;
import android.support.annotation.Nullable;
import android.support.annotation.RequiresApi;
import android.support.annotation.RestrictTo;
import android.util.Log;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class TypefaceCompatUtil {
    private static final String CACHE_FILE_PREFIX = ".font";
    private static final String TAG = "TypefaceCompatUtil";

    private TypefaceCompatUtil() {
    }

    @Nullable
    public static File getTempFile(Context context) {
        String str = CACHE_FILE_PREFIX + Process.myPid() + "-" + Process.myTid() + "-";
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 < 100) {
                File file = new File(context.getCacheDir(), str + i2);
                if (!file.createNewFile()) {
                    i = i2 + 1;
                } else {
                    return file;
                }
            } else {
                return null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0031  */
    @android.support.annotation.RequiresApi(19)
    @android.support.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.nio.ByteBuffer mmap(java.io.File r9) throws java.lang.Throwable {
        /*
            r6 = 0
            java.io.FileInputStream r7 = new java.io.FileInputStream     // Catch: java.io.IOException -> L24
            r7.<init>(r9)     // Catch: java.io.IOException -> L24
            r8 = 0
            java.nio.channels.FileChannel r0 = r7.getChannel()     // Catch: java.lang.Throwable -> L2b java.lang.Throwable -> L40
            long r4 = r0.size()     // Catch: java.lang.Throwable -> L2b java.lang.Throwable -> L40
            java.nio.channels.FileChannel$MapMode r1 = java.nio.channels.FileChannel.MapMode.READ_ONLY     // Catch: java.lang.Throwable -> L2b java.lang.Throwable -> L40
            r2 = 0
            java.nio.MappedByteBuffer r0 = r0.map(r1, r2, r4)     // Catch: java.lang.Throwable -> L2b java.lang.Throwable -> L40
            if (r7 == 0) goto L1e
            if (r6 == 0) goto L27
            r7.close()     // Catch: java.lang.Throwable -> L1f java.io.IOException -> L24
        L1e:
            return r0
        L1f:
            r1 = move-exception
            r8.addSuppressed(r1)     // Catch: java.io.IOException -> L24
            goto L1e
        L24:
            r0 = move-exception
            r0 = r6
            goto L1e
        L27:
            r7.close()     // Catch: java.io.IOException -> L24
            goto L1e
        L2b:
            r0 = move-exception
            throw r0     // Catch: java.lang.Throwable -> L2d
        L2d:
            r1 = move-exception
            r2 = r0
        L2f:
            if (r7 == 0) goto L36
            if (r2 == 0) goto L3c
            r7.close()     // Catch: java.io.IOException -> L24 java.lang.Throwable -> L37
        L36:
            throw r1     // Catch: java.io.IOException -> L24
        L37:
            r0 = move-exception
            r2.addSuppressed(r0)     // Catch: java.io.IOException -> L24
            goto L36
        L3c:
            r7.close()     // Catch: java.io.IOException -> L24
            goto L36
        L40:
            r0 = move-exception
            r1 = r0
            r2 = r6
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v4.graphics.TypefaceCompatUtil.mmap(java.io.File):java.nio.ByteBuffer");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0075  */
    @android.support.annotation.RequiresApi(19)
    @android.support.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.nio.ByteBuffer mmap(android.content.Context r11, android.os.CancellationSignal r12, android.net.Uri r13) throws java.lang.Throwable {
        /*
            r6 = 0
            android.content.ContentResolver r0 = r11.getContentResolver()
            java.lang.String r1 = "r"
            android.os.ParcelFileDescriptor r7 = r0.openFileDescriptor(r13, r1, r12)     // Catch: java.io.IOException -> L1d
            r8 = 0
            if (r7 != 0) goto L24
            if (r7 == 0) goto L16
            if (r6 == 0) goto L20
            r7.close()     // Catch: java.lang.Throwable -> L18 java.io.IOException -> L1d
        L16:
            r0 = r6
        L17:
            return r0
        L18:
            r0 = move-exception
            r8.addSuppressed(r0)     // Catch: java.io.IOException -> L1d
            goto L16
        L1d:
            r0 = move-exception
            r0 = r6
            goto L17
        L20:
            r7.close()     // Catch: java.io.IOException -> L1d
            goto L16
        L24:
            java.io.FileInputStream r9 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L57 java.lang.Throwable -> L67
            java.io.FileDescriptor r0 = r7.getFileDescriptor()     // Catch: java.lang.Throwable -> L57 java.lang.Throwable -> L67
            r9.<init>(r0)     // Catch: java.lang.Throwable -> L57 java.lang.Throwable -> L67
            r10 = 0
            java.nio.channels.FileChannel r0 = r9.getChannel()     // Catch: java.lang.Throwable -> L6f java.lang.Throwable -> L8d
            long r4 = r0.size()     // Catch: java.lang.Throwable -> L6f java.lang.Throwable -> L8d
            java.nio.channels.FileChannel$MapMode r1 = java.nio.channels.FileChannel.MapMode.READ_ONLY     // Catch: java.lang.Throwable -> L6f java.lang.Throwable -> L8d
            r2 = 0
            java.nio.MappedByteBuffer r0 = r0.map(r1, r2, r4)     // Catch: java.lang.Throwable -> L6f java.lang.Throwable -> L8d
            if (r9 == 0) goto L45
            if (r6 == 0) goto L63
            r9.close()     // Catch: java.lang.Throwable -> L52 java.lang.Throwable -> L67
        L45:
            if (r7 == 0) goto L17
            if (r6 == 0) goto L6b
            r7.close()     // Catch: java.io.IOException -> L1d java.lang.Throwable -> L4d
            goto L17
        L4d:
            r1 = move-exception
            r8.addSuppressed(r1)     // Catch: java.io.IOException -> L1d
            goto L17
        L52:
            r1 = move-exception
            r10.addSuppressed(r1)     // Catch: java.lang.Throwable -> L57 java.lang.Throwable -> L67
            goto L45
        L57:
            r0 = move-exception
            throw r0     // Catch: java.lang.Throwable -> L59
        L59:
            r1 = move-exception
            r2 = r0
        L5b:
            if (r7 == 0) goto L62
            if (r2 == 0) goto L89
            r7.close()     // Catch: java.io.IOException -> L1d java.lang.Throwable -> L84
        L62:
            throw r1     // Catch: java.io.IOException -> L1d
        L63:
            r9.close()     // Catch: java.lang.Throwable -> L57 java.lang.Throwable -> L67
            goto L45
        L67:
            r0 = move-exception
            r1 = r0
            r2 = r6
            goto L5b
        L6b:
            r7.close()     // Catch: java.io.IOException -> L1d
            goto L17
        L6f:
            r0 = move-exception
            throw r0     // Catch: java.lang.Throwable -> L71
        L71:
            r1 = move-exception
            r2 = r0
        L73:
            if (r9 == 0) goto L7a
            if (r2 == 0) goto L80
            r9.close()     // Catch: java.lang.Throwable -> L67 java.lang.Throwable -> L7b
        L7a:
            throw r1     // Catch: java.lang.Throwable -> L57 java.lang.Throwable -> L67
        L7b:
            r0 = move-exception
            r2.addSuppressed(r0)     // Catch: java.lang.Throwable -> L57 java.lang.Throwable -> L67
            goto L7a
        L80:
            r9.close()     // Catch: java.lang.Throwable -> L57 java.lang.Throwable -> L67
            goto L7a
        L84:
            r0 = move-exception
            r2.addSuppressed(r0)     // Catch: java.io.IOException -> L1d
            goto L62
        L89:
            r7.close()     // Catch: java.io.IOException -> L1d
            goto L62
        L8d:
            r0 = move-exception
            r1 = r0
            r2 = r6
            goto L73
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v4.graphics.TypefaceCompatUtil.mmap(android.content.Context, android.os.CancellationSignal, android.net.Uri):java.nio.ByteBuffer");
    }

    @RequiresApi(19)
    @Nullable
    public static ByteBuffer copyToDirectBuffer(Context context, Resources resources, int i) {
        ByteBuffer byteBufferMmap = null;
        File tempFile = getTempFile(context);
        if (tempFile != null) {
            try {
                if (copyToFile(tempFile, resources, i)) {
                    byteBufferMmap = mmap(tempFile);
                }
            } finally {
                tempFile.delete();
            }
        }
        return byteBufferMmap;
    }

    public static boolean copyToFile(File file, InputStream inputStream) throws Throwable {
        FileOutputStream fileOutputStream;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        try {
            try {
                fileOutputStream = new FileOutputStream(file, false);
            } catch (IOException e) {
                e = e;
                fileOutputStream = null;
            } catch (Throwable th) {
                th = th;
                closeQuietly(null);
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                throw th;
            }
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        closeQuietly(fileOutputStream);
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                        return true;
                    }
                    fileOutputStream.write(bArr, 0, i);
                }
            } catch (IOException e2) {
                e = e2;
                Log.e(TAG, "Error copying resource contents to temp file: " + e.getMessage());
                closeQuietly(fileOutputStream);
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                return false;
            }
        } catch (Throwable th2) {
            th = th2;
            closeQuietly(null);
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
            throw th;
        }
    }

    public static boolean copyToFile(File file, Resources resources, int i) {
        InputStream inputStreamOpenRawResource = null;
        try {
            inputStreamOpenRawResource = resources.openRawResource(i);
            return copyToFile(file, inputStreamOpenRawResource);
        } finally {
            closeQuietly(inputStreamOpenRawResource);
        }
    }

    public static void closeQuietly(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
            }
        }
    }
}
