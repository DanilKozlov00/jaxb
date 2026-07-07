package com.ecarx.framework;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class NotifyModel implements Serializable {

    @SerializedName("businessType")
    String businessType;

    @SerializedName("filename")
    String filename;

    @SerializedName("messageId")
    String messageId;

    @SerializedName("requestId")
    String requestId;

    @SerializedName("uploadType")
    String uploadType;

    public String getRequestId() {
        return TextUtils.isEmpty(this.requestId) ? "requestId_empty_so_default" : this.requestId;
    }

    public String getFilename() {
        return TextUtils.isEmpty(this.filename) ? "filename_empty_so_default.zip" : this.filename;
    }

    public String getUploadType() {
        return this.uploadType;
    }

    public String getMessageId() {
        return this.messageId;
    }

    public String getBusinessType() {
        return this.businessType;
    }

    public void setRequestId(String str) {
        this.requestId = str;
    }

    public void setFilename(String str) {
        this.filename = str;
    }

    public void setUploadType(String str) {
        this.uploadType = str;
    }

    public void setMessageId(String str) {
        this.messageId = str;
    }

    public void setBusinessType(String str) {
        this.businessType = str;
    }

    public String toString() {
        return "NotifyModel{requestId='" + this.requestId + "', filename='" + this.filename + "', uploadType='" + this.uploadType + "', messageId='" + this.messageId + "', businessType='" + this.businessType + "'}";
    }
}
