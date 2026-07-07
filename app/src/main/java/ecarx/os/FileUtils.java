package ecarx.os;

import android.os.ServiceManager;
import android.os.storage.IMountService;
import android.os.storage.StorageVolume;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class FileUtils {
    public static final int S_IRGRP = 32;
    public static final int S_IROTH = 4;
    public static final int S_IRUSR = 256;
    public static final int S_IRWXG = 56;
    public static final int S_IRWXO = 7;
    public static final int S_IRWXU = 448;
    public static final int S_IWGRP = 16;
    public static final int S_IWOTH = 2;
    public static final int S_IWUSR = 128;
    public static final int S_IXGRP = 8;
    public static final int S_IXOTH = 1;
    public static final int S_IXUSR = 64;

    public static int setPermissions(String str, int i, int i2, int i3) {
        return android.os.FileUtils.setPermissions(str, i, i2, i3);
    }

    public static int getFatVolumeId(String str) {
        int i;
        try {
        } catch (Exception e) {
            Log.e("FileUtils", "couldn't talk to MountService", e);
        }
        for (StorageVolume storageVolume : IMountService.Stub.asInterface(ServiceManager.getService("mount")).getVolumeList()) {
            if (str.equals(storageVolume.getPath())) {
                return storageVolume.getFatVolumeId();
            }
            return -1;
        }
        return -1;
    }

    public static int unmoutFatVolume(String str) {
        try {
            Environment.getMs().unmountVolume(str, true, false);
            return -1;
        } catch (Exception e) {
            Log.e("FileUtils", "couldn't talk to MountService", e);
            return -1;
        }
    }

    public static boolean sync(FileOutputStream fileOutputStream) {
        return android.os.FileUtils.sync(fileOutputStream);
    }

    public static boolean copyFile(File file, File file2) {
        return android.os.FileUtils.copyFile(file, file2);
    }

    public static boolean copyToFile(InputStream inputStream, File file) {
        return android.os.FileUtils.copyToFile(inputStream, file);
    }

    public static boolean isFilenameSafe(File file) {
        return android.os.FileUtils.isFilenameSafe(file);
    }

    public static String readTextFile(File file, int i, String str) throws IOException {
        return android.os.FileUtils.readTextFile(file, i, str);
    }
}
