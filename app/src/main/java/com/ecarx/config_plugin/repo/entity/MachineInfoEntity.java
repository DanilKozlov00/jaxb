package com.ecarx.config_plugin.repo.entity;

/* JADX INFO: loaded from: classes.dex */
public class MachineInfoEntity {
    private String appId;
    private String dvrId;
    private String iccId;
    private String ihuId;
    private String imsi;
    private String msisdn;
    private String projectCode;
    private String supplierCode;
    private String tboxId;
    private String vehicleType;
    private String vinId;
    private String xdsn;

    public String getIhuId() {
        return this.ihuId;
    }

    public void setIhuId(String str) {
        this.ihuId = str;
    }

    public String getVinId() {
        return this.vinId;
    }

    public void setVinId(String str) {
        this.vinId = str;
    }

    public String getMsisdn() {
        return this.msisdn;
    }

    public void setMsisdn(String str) {
        this.msisdn = str;
    }

    public String getIccId() {
        return this.iccId;
    }

    public void setIccId(String str) {
        this.iccId = str;
    }

    public String getTboxId() {
        return this.tboxId;
    }

    public void setTboxId(String str) {
        this.tboxId = str;
    }

    public String getImsi() {
        return this.imsi;
    }

    public void setImsi(String str) {
        this.imsi = str;
    }

    public String getDvrId() {
        return this.dvrId;
    }

    public void setDvrId(String str) {
        this.dvrId = str;
    }

    public String getXdsn() {
        return this.xdsn;
    }

    public void setXdsn(String str) {
        this.xdsn = str;
    }

    public String getProjectCode() {
        return this.projectCode;
    }

    public void setProjectCode(String str) {
        this.projectCode = str;
    }

    public String getSupplierCode() {
        return this.supplierCode;
    }

    public void setSupplierCode(String str) {
        this.supplierCode = str;
    }

    public String getVehicleType() {
        return this.vehicleType;
    }

    public void setVehicleType(String str) {
        this.vehicleType = str;
    }

    public String getAppId() {
        return this.appId;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public String toString() {
        return "MachineInfoEntity{vinId='" + this.vinId + "', ihuId='" + this.ihuId + "', msisdn='" + this.msisdn + "', iccId='" + this.iccId + "', tboxId='" + this.tboxId + "', imsi='" + this.imsi + "', dvrId='" + this.dvrId + "', xdsn='" + this.xdsn + "', projectCode='" + this.projectCode + "', supplierCode='" + this.supplierCode + "', vehicleType='" + this.vehicleType + "', appId='" + this.appId + "'}";
    }
}
