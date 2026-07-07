package com.ecarx.config.aidl.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public enum MachineInfoKey implements Parcelable {
    vin("vin"),
    ihu("ihu"),
    msisdn("msisdn"),
    iccid("iccid"),
    tboxId("tboxId"),
    imsi("imsi"),
    imei("imei"),
    dvrId("dvrId"),
    xdsn("xdsn"),
    mcuHwVersion("mcuHwVersion"),
    mcuSwVersion("mcuSwVersion"),
    projectCode("projectCode"),
    supplierCode("supplierCode"),
    vehicleType("vehicleType"),
    appId("appId");

    public static final Parcelable.Creator<MachineInfoKey> CREATOR = new Parcelable.Creator<MachineInfoKey>() { // from class: com.ecarx.config.aidl.model.MachineInfoKey.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MachineInfoKey createFromParcel(Parcel parcel) {
            return MachineInfoKey.valueOf(parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MachineInfoKey[] newArray(int i) {
            return new MachineInfoKey[i];
        }
    };
    private final String value;

    MachineInfoKey(String str) {
        this.value = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.value);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getValue() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "MachineInfoKey{value='" + this.value + "'}";
    }
}
