package com.ecarx.uploadlog.api;

/* JADX INFO: loaded from: classes.dex */
public class CheckFileUploadedRequest {
    private String fileName;
    private String serviceName;

    public CheckFileUploadedRequest(String str, String str2) {
        this.serviceName = str;
        this.fileName = str2;
    }
}
