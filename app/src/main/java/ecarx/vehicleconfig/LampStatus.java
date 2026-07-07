package ecarx.vehicleconfig;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class LampStatus implements Parcelable {
    public static final Parcelable.Creator<LampStatus> CREATOR = new Parcelable.Creator<LampStatus>() { // from class: ecarx.vehicleconfig.LampStatus.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LampStatus[] newArray(int i2) {
            return new LampStatus[i2];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LampStatus createFromParcel(Parcel parcel) {
            LampStatus lampStatus = new LampStatus();
            lampStatus.w = parcel.readInt();
            lampStatus.x = parcel.readInt();
            lampStatus.y = parcel.readInt();
            lampStatus.z = parcel.readInt();
            lampStatus.A = parcel.readInt();
            return lampStatus;
        }
    };
    public static final int a = 1;
    public static final int b = 0;
    public static final int c = 0;
    public static final int d = 1;
    public static final int e = 2;
    public static final int f = 3;
    public static final int g = 0;
    public static final int h = 1;
    public static final int i = 2;
    public static final int j = 3;
    public static final int k = 0;
    public static final int l = 1;
    public static final int m = 2;
    public static final int n = 0;
    public static final int o = 1;
    public static final int p = 2;
    public static final int q = 3;
    public static final int r = 101;
    public static final int s = 102;
    public static final int t = 103;
    public static final int u = 104;
    public static final int v = 105;
    public int w = Integer.MIN_VALUE;
    public int x = Integer.MIN_VALUE;
    public int y = Integer.MIN_VALUE;
    public int z = Integer.MIN_VALUE;
    public int A = Integer.MIN_VALUE;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.w);
        parcel.writeInt(this.x);
        parcel.writeInt(this.y);
        parcel.writeInt(this.z);
        parcel.writeInt(this.A);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Lamp Setting :===============\n");
        stringBuffer.append("mWelcomeLightStatus: " + this.w + "\n");
        stringBuffer.append("mAmbienceLightStatus:" + this.x + "\n");
        stringBuffer.append("mAutoFollowMeSetting: " + this.y + "\n");
        stringBuffer.append("mFollowMeSetting:" + this.z + "\n");
        stringBuffer.append("mDashBoardColorSetting:" + this.A + "\n");
        return stringBuffer.toString();
    }
}
