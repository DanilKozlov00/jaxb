package com.ecarx.config_plugin.repo.entity;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes.dex */
public class AppInfoEntity {

    @SerializedName("pkgName")
    private String pkgName;

    @SerializedName("versionCode")
    private long versionCode;

    @SerializedName("versionName")
    private String versionName;

    public String getPkgName() {
        return this.pkgName;
    }

    public void setPkgName(String str) {
        this.pkgName = str;
    }

    public String getVersionName() {
        return this.versionName;
    }

    public void setVersionName(String str) {
        this.versionName = str;
    }

    public long getVersionCode() {
        return this.versionCode;
    }

    public void setVersionCode(long j) {
        this.versionCode = j;
    }

    public String toString() {
        return "AppInfoEntity{pkgName='" + this.pkgName + "', versionName='" + this.versionName + "', versionCode=" + this.versionCode + '}';
    }
}
