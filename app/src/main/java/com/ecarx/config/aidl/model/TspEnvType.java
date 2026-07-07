package com.ecarx.config.aidl.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public enum TspEnvType implements Parcelable {
    testing("testing"),
    staging("staging"),
    production("production");

    public static final Parcelable.Creator<TspEnvType> CREATOR = new Parcelable.Creator<TspEnvType>() { // from class: com.ecarx.config.aidl.model.TspEnvType.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TspEnvType createFromParcel(Parcel parcel) {
            return TspEnvType.valueOf(parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TspEnvType[] newArray(int i) {
            return new TspEnvType[i];
        }
    };
    private final String value;

    TspEnvType(String str) {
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
        return "TspEnvType{value='" + this.value + "'}";
    }
}
