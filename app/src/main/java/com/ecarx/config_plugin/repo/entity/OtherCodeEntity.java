package com.ecarx.config_plugin.repo.entity;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes.dex */
public class OtherCodeEntity {

    @SerializedName("dvrId")
    private String dvrId;

    @SerializedName("ihuPlatform")
    private String ihuPlatform;

    @SerializedName("tspAuth")
    private String tspAuth;

    @SerializedName("tspEnv")
    private String tspEnv;

    @SerializedName("xdsn")
    private String xdsn;

    public String getXdsn() {
        return this.xdsn;
    }

    public void setXdsn(String str) {
        this.xdsn = str;
    }

    public String getDvrId() {
        return this.dvrId;
    }

    public void setDvrId(String str) {
        this.dvrId = str;
    }

    public String getIhuPlatform() {
        return this.ihuPlatform;
    }

    public void setIhuPlatform(String str) {
        this.ihuPlatform = str;
    }

    public String getTspAuth() {
        return this.tspAuth;
    }

    public void setTspAuth(String str) {
        this.tspAuth = str;
    }

    public String getTspEnv() {
        return this.tspEnv;
    }

    public void setTspEnv(String str) {
        this.tspEnv = str;
    }

    public String toString() {
        return "xdsn=" + this.xdsn + "&dvrId=" + this.dvrId + "&ihuPlatform=" + this.ihuPlatform + "&tspAuth=" + this.tspAuth + "&tspEnv=" + this.tspEnv;
    }
}
