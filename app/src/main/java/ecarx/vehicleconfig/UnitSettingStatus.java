package ecarx.vehicleconfig;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class UnitSettingStatus implements Parcelable {
    public static final Parcelable.Creator<UnitSettingStatus> CREATOR = new Parcelable.Creator<UnitSettingStatus>() { // from class: ecarx.vehicleconfig.UnitSettingStatus.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public UnitSettingStatus[] newArray(int i2) {
            return new UnitSettingStatus[i2];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public UnitSettingStatus createFromParcel(Parcel parcel) {
            UnitSettingStatus unitSettingStatus = new UnitSettingStatus();
            unitSettingStatus.m = parcel.readInt();
            unitSettingStatus.n = parcel.readInt();
            unitSettingStatus.o = parcel.readInt();
            return unitSettingStatus;
        }
    };
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 0;
    public static final int d = 1;
    public static final int e = 2;
    public static final int f = 3;
    public static final int g = 0;
    public static final int h = 1;
    public static final int i = 2;
    public static final int j = 251;
    public static final int k = 252;
    public static final int l = 253;
    public int m = Integer.MIN_VALUE;
    public int n = Integer.MIN_VALUE;
    public int o = Integer.MIN_VALUE;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.m);
        parcel.writeInt(this.n);
        parcel.writeInt(this.o);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Unit Setting :===============\n");
        stringBuffer.append("mTempUnitStatus: " + this.m + "\n");
        stringBuffer.append("mFuelConsUnitStatus:" + this.n + "\n");
        stringBuffer.append("mPressUnitStatus: " + this.o + "\n");
        return stringBuffer.toString();
    }
}
