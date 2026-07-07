package com.ecarx.uploadlog.api;

import io.reactivex.Observable;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.http.Body;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;
import retrofit2.http.Path;

/* JADX INFO: loaded from: classes.dex */
public interface UploadApi {
    @POST("upload/resource/oss/uploadFile")
    Observable<CheckFileCodeMsg> checkFileUploaded(@Body CheckFileUploadedRequest checkFileUploadedRequest);

    @POST("upload/resource/oss/uploadedPart")
    Observable<CheckCodeMsg> checkPartUpload(@Body CheckPartUploadedRequest checkPartUploadedRequest);

    @POST("upload/resource/oss/{serviceName}/uploadPart")
    @Multipart
    Observable<CodeMsg> fileUpload(@Path("serviceName") String str, @Part("key") RequestBody requestBody, @Part("fileName") RequestBody requestBody2, @Part("chunk") RequestBody requestBody3, @Part("chunks") RequestBody requestBody4, @Part("fileSize") RequestBody requestBody5, @Part MultipartBody.Part part);

    @POST("upload/resource")
    @Multipart
    Observable<UploadCodeMsg> upload(@Part MultipartBody.Part part);
}
