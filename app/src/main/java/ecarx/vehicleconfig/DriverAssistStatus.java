package ecarx.vehicleconfig;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class DriverAssistStatus implements Parcelable {
    public static final Parcelable.Creator<DriverAssistStatus> CREATOR = new Parcelable.Creator<DriverAssistStatus>() { // from class: ecarx.vehicleconfig.DriverAssistStatus.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DriverAssistStatus[] newArray(int i2) {
            return new DriverAssistStatus[i2];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DriverAssistStatus createFromParcel(Parcel parcel) {
            DriverAssistStatus driverAssistStatus = new DriverAssistStatus();
            driverAssistStatus.r = parcel.readInt();
            driverAssistStatus.s = parcel.readInt();
            driverAssistStatus.t = parcel.readInt();
            driverAssistStatus.u = parcel.readInt();
            driverAssistStatus.v = parcel.readInt();
            driverAssistStatus.w = parcel.readInt();
            return driverAssistStatus;
        }
    };
    public static final int a = 1;
    public static final int b = 0;
    public static final int c = 0;
    public static final int d = 1;
    public static final int e = 2;
    public static final int f = 0;
    public static final int g = 1;
    public static final int h = 2;
    public static final int i = 0;
    public static final int j = 1;
    public static final int k = 2;
    public static final int l = 201;
    public static final int m = 202;
    public static final int n = 203;
    public static final int o = 204;
    public static final int p = 205;
    public static final int q = 206;
    public int r = Integer.MIN_VALUE;
    public int s = Integer.MIN_VALUE;
    public int t = Integer.MIN_VALUE;
    public int u = Integer.MIN_VALUE;
    public int v = Integer.MIN_VALUE;
    public int w = Integer.MIN_VALUE;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.r);
        parcel.writeInt(this.s);
        parcel.writeInt(this.t);
        parcel.writeInt(this.u);
        parcel.writeInt(this.v);
        parcel.writeInt(this.w);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Driver-Assist Setting :===============\n");
        stringBuffer.append("mDACModeStatus: " + this.r + "\n");
        stringBuffer.append("mDACIntStatus:" + this.s + "\n");
        stringBuffer.append("mDACSenStatus: " + this.t + "\n");
        stringBuffer.append("mDLASetting:" + this.u + "\n");
        stringBuffer.append("mSLISetting:" + this.v + "\n");
        stringBuffer.append("mBSDSetting:" + this.w + "\n");
        return stringBuffer.toString();
    }
}
