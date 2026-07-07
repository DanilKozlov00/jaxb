package com.ecarx.config.aidl.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class EcarxIdInfo implements Parcelable {
    public static final Parcelable.Creator<EcarxIdInfo> CREATOR = new Parcelable.Creator<EcarxIdInfo>() { // from class: com.ecarx.config.aidl.model.EcarxIdInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EcarxIdInfo createFromParcel(Parcel parcel) {
            return new EcarxIdInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EcarxIdInfo[] newArray(int i) {
            return new EcarxIdInfo[i];
        }
    };
    private String etDeviceId;
    private String etManufacturer;
    private String etOemModel;
    private String etPartnum;
    private String etProjectCode;
    private String etSn;
    private String etSupplierCode;

    public EcarxIdInfo() {
    }

    public EcarxIdInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.etManufacturer = str;
        this.etOemModel = str2;
        this.etSupplierCode = str3;
        this.etProjectCode = str4;
        this.etDeviceId = str5;
        this.etSn = str6;
        this.etPartnum = str7;
    }

    public EcarxIdInfo(Parcel parcel) {
        this.etManufacturer = parcel.readString();
        this.etOemModel = parcel.readString();
        this.etSupplierCode = parcel.readString();
        this.etProjectCode = parcel.readString();
        this.etDeviceId = parcel.readString();
        this.etSn = parcel.readString();
        this.etPartnum = parcel.readString();
    }

    public String getEtManufacturer() {
        return this.etManufacturer;
    }

    public void setEtManufacturer(String str) {
        this.etManufacturer = str;
    }

    public String getEtOemModel() {
        return this.etOemModel;
    }

    public void setEtOemModel(String str) {
        this.etOemModel = str;
    }

    public String getEtSupplierCode() {
        return this.etSupplierCode;
    }

    public void setEtSupplierCode(String str) {
        this.etSupplierCode = str;
    }

    public String getEtProjectCode() {
        return this.etProjectCode;
    }

    public void setEtProjectCode(String str) {
        this.etProjectCode = str;
    }

    public String getEtDeviceId() {
        return this.etDeviceId;
    }

    public void setEtDeviceId(String str) {
        this.etDeviceId = str;
    }

    public String getEtSn() {
        return this.etSn;
    }

    public void setEtSn(String str) {
        this.etSn = str;
    }

    public String getEtPartnum() {
        return this.etPartnum;
    }

    public void setEtPartnum(String str) {
        this.etPartnum = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.etManufacturer);
        parcel.writeString(this.etOemModel);
        parcel.writeString(this.etSupplierCode);
        parcel.writeString(this.etProjectCode);
        parcel.writeString(this.etDeviceId);
        parcel.writeString(this.etSn);
        parcel.writeString(this.etPartnum);
    }

    public String toString() {
        return "EcarxIdInfo{etManufacturer='" + this.etManufacturer + "', etOemModel='" + this.etOemModel + "', etSupplierCode='" + this.etSupplierCode + "', etProjectCode='" + this.etProjectCode + "', etDeviceId='" + this.etDeviceId + "', etSn='" + this.etSn + "', etPartnum='" + this.etPartnum + "'}";
    }
}
