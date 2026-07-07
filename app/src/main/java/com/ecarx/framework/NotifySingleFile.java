package com.ecarx.framework;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class NotifySingleFile implements Serializable {
    String filePath;

    @SerializedName("filename")
    String filename;

    @SerializedName("requestId")
    String requestId;

    public NotifySingleFile(String str, String str2, String str3) {
        this.requestId = str;
        this.filename = str2;
        this.filePath = str3;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public void setRequestId(String str) {
        this.requestId = str;
    }

    public String getFilename() {
        return this.filename;
    }

    public void setFilename(String str) {
        this.filename = str;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public void setFilePath(String str) {
        this.filePath = str;
    }

    public String toString() {
        return "NotifySingleFile{requestId='" + this.requestId + "', filename='" + this.filename + "', filePath='" + this.filePath + "'}";
    }
}
