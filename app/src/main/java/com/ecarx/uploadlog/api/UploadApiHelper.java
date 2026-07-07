package com.ecarx.uploadlog.api;

import android.util.Base64;
import com.ecarx.framework.AppPlugins;
import com.ecarx.uploadlog.interfacies.Upload;
import com.google.gson.Gson;
import io.reactivex.Observable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* JADX INFO: loaded from: classes.dex */
public class UploadApiHelper {
    private static final String appSecret = "upload";
    static Gson gson = new Gson();
    private static MessageDigest md;

    public static Observable<CodeMsg> upload(UploadApi uploadApi, File file, String str, String str2, String str3, int i, int i2) {
        MultipartBody.Part partCreateFormData = MultipartBody.Part.createFormData("file", str3, RequestBody.create(MediaType.parse("multipart/form-data"), file));
        new String(Base64.encodeToString(stringMd5(("/upload/resource/oss/ihulog/uploadPartchunk" + i2 + "chunks" + i2 + "fileName" + str3 + "fileSize" + str2 + "key" + str + appSecret).replaceAll("\\s*", "")).toUpperCase().getBytes(), 0));
        return uploadApi.fileUpload(Upload.a, RequestBody.create(MediaType.parse("multipart/form-data"), str), RequestBody.create(MediaType.parse("multipart/form-data"), str3), RequestBody.create(MediaType.parse("multipart/form-data"), String.valueOf(i2)), RequestBody.create(MediaType.parse("multipart/form-data"), String.valueOf(i)), RequestBody.create(MediaType.parse("multipart/form-data"), str2), partCreateFormData);
    }

    public static Observable<CheckCodeMsg> checkPartUpload(UploadApi uploadApi, String str, String str2) {
        CheckPartUploadedRequest checkPartUploadedRequest = new CheckPartUploadedRequest(Upload.a, str, str2);
        new String(Base64.encodeToString(stringMd5((gson.toJson(checkPartUploadedRequest) + appSecret).replaceAll("\\s*", "")).toUpperCase().getBytes(), 0));
        return uploadApi.checkPartUpload(checkPartUploadedRequest);
    }

    public static Observable<CheckFileCodeMsg> checkFileUpload(UploadApi uploadApi, String str) {
        CheckFileUploadedRequest checkFileUploadedRequest = new CheckFileUploadedRequest(Upload.a, str);
        new String(Base64.encodeToString(stringMd5((gson.toJson(checkFileUploadedRequest) + appSecret).replaceAll("\\s*", "")).toUpperCase().getBytes(), 0));
        return uploadApi.checkFileUploaded(checkFileUploadedRequest);
    }

    public static String stringMd5(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            return byteArrayToHex(messageDigest.digest());
        } catch (NoSuchAlgorithmException e) {
            return null;
        }
    }

    private static String byteArrayToHex(byte[] bArr) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        char[] cArr2 = new char[bArr.length * 2];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            byte b = bArr[i];
            int i3 = i2 + 1;
            cArr2[i2] = cArr[(b >>> 4) & 15];
            cArr2[i3] = cArr[b & 15];
            i++;
            i2 = i3 + 1;
        }
        return new String(cArr2);
    }

    public static String md5(File file) {
        try {
            if (md == null) {
                md = MessageDigest.getInstance("MD5");
            }
        } catch (NoSuchAlgorithmException e) {
            AppPlugins.a(NoSuchAlgorithmException.class.getName(), e);
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[1024];
            while (true) {
                int i = fileInputStream.read(bArr, 0, 1024);
                if (i != -1) {
                    md.update(bArr, 0, i);
                } else {
                    return new BigInteger(1, md.digest()).toString(16);
                }
            }
        } catch (FileNotFoundException e2) {
            AppPlugins.a(NoSuchAlgorithmException.class.getName(), e2);
            return "";
        } catch (IOException e3) {
            AppPlugins.a(NoSuchAlgorithmException.class.getName(), e3);
            return "";
        }
    }
}
