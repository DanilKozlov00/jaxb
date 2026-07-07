package com.ecarx.config_plugin.repo.entity;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes.dex */
public class EcarxInfoBody {

    @SerializedName("deviceId")
    private String deviceId;

    @SerializedName("hwVersion")
    private String hwVersion;

    @SerializedName("hwVersionCode")
    private String hwVersionCode;

    @SerializedName("manufacturer")
    private String manufacturer;

    @SerializedName("oemModel")
    private String oemModel;

    @SerializedName("partNumber")
    private String partNumber;

    @SerializedName("productDate")
    private String productDate;

    @SerializedName("projectCode")
    private String projectCode;

    @SerializedName("sn")
    private String sn = "";

    @SerializedName("supplierCode")
    private String supplierCode;

    @SerializedName("swVersion")
    private String swVersion;

    @SerializedName("swVersionCode")
    private String swVersionCode;

    @SerializedName("type")
    private String type;

    public String getPartNumber() {
        return this.partNumber;
    }

    public void setPartNumber(String str) {
        this.partNumber = str;
    }

    public String getManufacturer() {
        return this.manufacturer;
    }

    public void setManufacturer(String str) {
        this.manufacturer = str;
    }

    public String getOemModel() {
        return this.oemModel;
    }

    public void setOemModel(String str) {
        this.oemModel = str;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String str) {
        this.type = str;
    }

    public String getSupplierCode() {
        return this.supplierCode;
    }

    public void setSupplierCode(String str) {
        this.supplierCode = str;
    }

    public String getProjectCode() {
        return this.projectCode;
    }

    public void setProjectCode(String str) {
        this.projectCode = str;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public String getSn() {
        return this.sn;
    }

    public void setSn(String str) {
        this.sn = str;
    }

    public String getProductDate() {
        return this.productDate;
    }

    public void setProductDate(String str) {
        this.productDate = str;
    }

    public String getSwVersion() {
        return this.swVersion;
    }

    public void setSwVersion(String str) {
        this.swVersion = str;
    }

    public String getSwVersionCode() {
        return this.swVersionCode;
    }

    public void setSwVersionCode(String str) {
        this.swVersionCode = str;
    }

    public String getHwVersion() {
        return this.hwVersion;
    }

    public void setHwVersion(String str) {
        this.hwVersion = str;
    }

    public String getHwVersionCode() {
        return this.hwVersionCode;
    }

    public void setHwVersionCode(String str) {
        this.hwVersionCode = str;
    }

    public String toString() {
        return "EcarxInfoBody{manufacturer='" + this.manufacturer + "', oemModel='" + this.oemModel + "', type='" + this.type + "', supplierCode='" + this.supplierCode + "', projectCode='" + this.projectCode + "', deviceId='" + this.deviceId + "', sn='" + this.sn + "', productDate='" + this.productDate + "', swVersion='" + this.swVersion + "', swVersionCode='" + this.swVersionCode + "', hwVersion='" + this.hwVersion + "', hwVersionCode='" + this.hwVersionCode + "', partNumber='" + this.partNumber + "'}";
    }
}
