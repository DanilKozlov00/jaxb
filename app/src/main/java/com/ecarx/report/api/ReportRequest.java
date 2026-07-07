package com.ecarx.report.api;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes.dex */
public class ReportRequest {

    @SerializedName("fileUrl")
    private String fileUrl;

    @SerializedName("requestId")
    private String requestId;

    @SerializedName("uploadSlice")
    private String uploadSlice;

    @SerializedName("uploadStatus")
    private String uploadStatus;

    @SerializedName("uploadTime")
    private Long uploadTime;

    public ReportRequest(String str, String str2, String str3, Long l, String str4) {
        this.requestId = str;
        this.uploadStatus = str2;
        this.fileUrl = str3;
        this.uploadTime = l;
        this.uploadSlice = str4;
    }
}
