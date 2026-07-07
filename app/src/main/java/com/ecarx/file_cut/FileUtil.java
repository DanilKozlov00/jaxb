package com.ecarx.file_cut;

import android.util.Log;
import com.ecarx.framework.AppPlugins;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class FileUtil {
    public static final String a = ".suc";
    public static final long b = 5000000;
    public static final int c = 10000;
    public static final String d = "/sdcard/upload_log_tmp/";
    public static final String e = "/sdcard/upload_log_zip/";
    public static final String f = ".part";
    public static final String g = "success";

    public static void a(File file) {
        if (!file.exists()) {
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            try {
                file.createNewFile();
            } catch (IOException e2) {
                AppPlugins.a(FileUtil.class.getName(), e2);
            }
        }
    }

    public static void a() {
        b(new File(d));
    }

    private static void b(File file) {
        if (file.exists()) {
            if (file.isDirectory()) {
                if (file.listFiles() != null) {
                    for (File file2 : file.listFiles()) {
                        b(file2);
                    }
                } else {
                    return;
                }
            }
            Log.e("fileUtil", file.getAbsolutePath());
            file.delete();
        }
    }

    public static boolean a(String str) {
        File file = new File(str);
        if (!file.exists()) {
            return false;
        }
        String[] list = file.list();
        if (list == null) {
            return true;
        }
        for (String str2 : list) {
            File file2 = new File(str, str2);
            if (file2.isDirectory()) {
                a(file2.getAbsolutePath());
            }
            file2.delete();
        }
        return true;
    }

    public static String a(String[] strArr) {
        File file = new File(e);
        if (!file.exists()) {
            file.mkdirs();
        } else {
            a(e);
        }
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(new FileOutputStream("/sdcard/upload_log_zip/log.zip"));
            for (String str : strArr) {
                File file2 = new File(str);
                a(file2.getParent() + File.separator, file2.getName(), file2.getParent(), zipOutputStream);
            }
            zipOutputStream.finish();
            zipOutputStream.close();
            return "/sdcard/upload_log_zip/log.zip";
        } catch (Exception e2) {
            Log.e("FileUtil", "ZipFolder " + e2.getMessage());
            return null;
        }
    }

    private static boolean a(String str, String str2, String str3, ZipOutputStream zipOutputStream) {
        if (zipOutputStream == null) {
            return false;
        }
        File file = new File(str + str2);
        try {
            if (file.isFile()) {
                ZipEntry zipEntry = new ZipEntry(str.replace(str3, "") + str2);
                FileInputStream fileInputStream = new FileInputStream(file);
                zipOutputStream.putNextEntry(zipEntry);
                byte[] bArr = new byte[4096];
                while (true) {
                    int i = fileInputStream.read(bArr);
                    if (i == -1) {
                        break;
                    }
                    zipOutputStream.write(bArr, 0, i);
                }
                zipOutputStream.closeEntry();
            } else {
                String[] list = file.list();
                if (list.length <= 0) {
                    zipOutputStream.putNextEntry(new ZipEntry(str2 + File.separator));
                    zipOutputStream.closeEntry();
                }
                for (int i2 = 0; i2 < list.length; i2++) {
                    Log.i("FileUtil", "fileList " + list[i2]);
                    a(str + str2 + "/", list[i2], str3, zipOutputStream);
                }
            }
            return true;
        } catch (Exception e2) {
            Log.e("FileUtil", "ZipFiles " + e2.getMessage());
            return false;
        }
    }
}
