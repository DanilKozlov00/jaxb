package com.ecarx.config_plugin.utils.impl;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.ecarx.config_plugin.repo.entity.ECarxIdRes;
import com.google.gson.Gson;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

/* JADX INFO: loaded from: classes.dex */
public class EcarxIdUtil {
    public static final String a = "ecarx_config";
    public static final String b = "/mnt/product/vr";
    public static final String c = "9ba45bfd500642328ec03ad8ef1b6e75";
    private static final byte[] d = {18, 52, 86, 120, -112, -85, -51, -17};

    public static ECarxIdRes a() {
        Gson gson = new Gson();
        String strB = b();
        return !TextUtils.isEmpty(strB) ? (ECarxIdRes) gson.fromJson(strB, ECarxIdRes.class) : new ECarxIdRes("", "", "", SysApiImplUtils.b(), 500);
    }

    private static String b() {
        String str;
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream(new File(b, a));
            try {
                byte[] bArr = new byte[fileInputStream.available()];
                fileInputStream.read(bArr);
                fileInputStream.close();
                str = new String(bArr, "UTF-8");
            } catch (Exception e) {
                e = e;
                str = null;
            }
        } catch (Exception e2) {
            e = e2;
            str = null;
            fileInputStream = null;
        }
        try {
            str = c(str);
            Log.i("EcarxIdUtil", "read result: " + str);
            return str;
        } catch (Exception e3) {
            e = e3;
            e.printStackTrace();
            Log.i("EcarxIdUtil", "read ex： " + e.getMessage());
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                    return str;
                } catch (Exception e4) {
                    e4.printStackTrace();
                    return str;
                }
            }
            return str;
        }
    }

    public static void a(String str, String str2, String str3, String str4, int i) {
        FileOutputStream fileOutputStream;
        if (TextUtils.isEmpty(str) && !TextUtils.isEmpty(a().getEcarxId())) {
            Log.i("EcarxIdUtil", "save return  ");
            return;
        }
        String json = new Gson().toJson(new ECarxIdRes(str, str2, str3, str4, i));
        Log.i("EcarxIdUtil", "save content: " + json);
        try {
            fileOutputStream = new FileOutputStream(new File(b, a));
        } catch (Exception e) {
            e = e;
            fileOutputStream = null;
        }
        try {
            fileOutputStream.write(b(json).getBytes());
            fileOutputStream.close();
        } catch (Exception e2) {
            e = e2;
            e.printStackTrace();
            Log.i("EcarxIdUtil", "save ex:" + e.getMessage());
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        }
    }

    public static void a(String str) {
        FileOutputStream fileOutputStream;
        String json = new Gson().toJson(new ECarxIdRes("", "", "", str, 500));
        Log.i("EcarxIdUtil", "envtype change clearEcarxId : ");
        try {
            fileOutputStream = new FileOutputStream(new File(b, a));
            try {
                fileOutputStream.write(b(json).getBytes());
                fileOutputStream.close();
            } catch (Exception e) {
                e = e;
                e.printStackTrace();
                Log.i("EcarxIdUtil", "save ex:" + e.getMessage());
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            }
        } catch (Exception e3) {
            e = e3;
            fileOutputStream = null;
        }
    }

    public static String b(String str) throws Exception {
        DESKeySpec dESKeySpec = new DESKeySpec(c.getBytes("utf-8"));
        IvParameterSpec ivParameterSpec = new IvParameterSpec(d);
        SecretKey secretKeyGenerateSecret = SecretKeyFactory.getInstance("DES").generateSecret(dESKeySpec);
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        cipher.init(1, secretKeyGenerateSecret, ivParameterSpec);
        return Base64.encodeToString(cipher.doFinal(str.getBytes("utf-8")), 2);
    }

    public static String c(String str) throws Exception {
        DESKeySpec dESKeySpec = new DESKeySpec(c.getBytes("utf-8"));
        IvParameterSpec ivParameterSpec = new IvParameterSpec(d);
        SecretKey secretKeyGenerateSecret = SecretKeyFactory.getInstance("DES").generateSecret(dESKeySpec);
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        cipher.init(2, secretKeyGenerateSecret, ivParameterSpec);
        return new String(cipher.doFinal(Base64.decode(str, 2)), "UTF-8");
    }
}
