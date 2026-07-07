package com.ecarx.config_plugin.repo.entity;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes.dex */
public class VehicleCodeEntity {

    @SerializedName("dmsCarSeries")
    private String dmsCarSeries;

    @SerializedName("operatorCode")
    private String operatorCode;

    @SerializedName("model")
    private String projectCode;

    @SerializedName("manufacture")
    private String supplierCode;

    @SerializedName("vehicleModel")
    private String vehicleModel = "";

    @SerializedName("vehicleSeries")
    private String vehicleType;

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

    public String getVehicleType() {
        return this.vehicleType;
    }

    public void setVehicleType(String str) {
        this.vehicleType = str;
    }

    public String getVehicleModel() {
        return this.vehicleModel;
    }

    public void setVehicleModel(String str) {
        this.vehicleModel = str;
    }

    public String getDmsCarSeries() {
        return this.dmsCarSeries;
    }

    public void setDmsCarSeries(String str) {
        this.dmsCarSeries = str;
    }

    public String getOperatorCode() {
        return this.operatorCode;
    }

    public void setOperatorCode(String str) {
        this.operatorCode = str;
    }

    public String toString() {
        return "manufacture=" + this.supplierCode + "&model=" + this.projectCode + "&vehicleSeries=" + this.vehicleType + "&dmsCarSeries=" + this.dmsCarSeries + "&vehicleModel=" + this.vehicleModel + "&operatorCode=" + this.operatorCode;
    }
}
