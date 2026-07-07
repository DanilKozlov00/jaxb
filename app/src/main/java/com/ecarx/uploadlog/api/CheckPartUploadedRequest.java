package com.ecarx.uploadlog.api;

/* JADX INFO: loaded from: classes.dex */
public class CheckPartUploadedRequest {
    private String fileName;
    private String key;
    private String serviceName;

    public CheckPartUploadedRequest(String str, String str2, String str3) {
        this.serviceName = str;
        this.key = str2;
        this.fileName = str3;
    }
}
