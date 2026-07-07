package com.ecarx.report.api;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes.dex */
public class ActiveRequest {

    @SerializedName("continueUpload")
    private boolean continueUpload;

    @SerializedName("ihuId")
    private String ihuId;

    @SerializedName("remark")
    private String remark;

    public ActiveRequest(String str, String str2, boolean z) {
        this.ihuId = str;
        this.remark = str2;
        this.continueUpload = z;
    }
}
