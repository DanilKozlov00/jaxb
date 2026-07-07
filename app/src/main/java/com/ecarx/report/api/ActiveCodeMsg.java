package com.ecarx.report.api;

import com.ecarx.file_cut.FileUtil;
import com.ecarx.framework.NotifyModel;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes.dex */
public class ActiveCodeMsg {

    @SerializedName("code")
    private String code;

    @SerializedName("data")
    private NotifyModel data;

    @SerializedName(FileUtil.g)
    private boolean success;

    public String getCode() {
        return this.code;
    }

    public NotifyModel getData() {
        return this.data;
    }

    public boolean isSuccess() {
        return this.success;
    }
}
