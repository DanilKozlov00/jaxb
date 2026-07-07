package com.ecarx.config_plugin.repo.entity;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes.dex */
public class SixCodeEntity {

    @SerializedName("iccid")
    private String iccid;

    @SerializedName("ihuId")
    private String ihuId;

    @SerializedName("imei")
    private String imei;

    @SerializedName("imsi")
    private String imsi;

    @SerializedName("msisdn")
    private String msisdn;

    @SerializedName("tboxId")
    private String tboxId;

    @SerializedName("vin")
    private String vin;

    public String getVin() {
        return this.vin;
    }

    public void setVin(String str) {
        this.vin = str;
    }

    public String getIhuId() {
        return this.ihuId;
    }

    public void setIhuId(String str) {
        this.ihuId = str;
    }

    public String getTboxId() {
        return this.tboxId;
    }

    public void setTboxId(String str) {
        this.tboxId = str;
    }

    public String getIccid() {
        return this.iccid;
    }

    public void setIccid(String str) {
        this.iccid = str;
    }

    public String getMsisdn() {
        return this.msisdn;
    }

    public void setMsisdn(String str) {
        this.msisdn = str;
    }

    public String getImsi() {
        return this.imsi;
    }

    public void setImsi(String str) {
        this.imsi = str;
    }

    public String getImei() {
        return this.imei;
    }

    public void setImei(String str) {
        this.imei = str;
    }

    public String toString() {
        return "vin=" + this.vin + "&ihuId=" + this.ihuId + "&tboxId=" + this.tboxId + "&iccid=" + this.iccid + "&msisdn=" + this.msisdn + "&imsi=" + this.imsi + "&imei=" + this.imei;
    }
}
