package ecarx.vehicleconfig;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class ComfortSettingStatus implements Parcelable {
    public static final Parcelable.Creator<ComfortSettingStatus> CREATOR = new Parcelable.Creator<ComfortSettingStatus>() { // from class: ecarx.vehicleconfig.ComfortSettingStatus.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ComfortSettingStatus[] newArray(int i2) {
            return new ComfortSettingStatus[i2];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ComfortSettingStatus createFromParcel(Parcel parcel) {
            ComfortSettingStatus comfortSettingStatus = new ComfortSettingStatus();
            comfortSettingStatus.y = parcel.readInt();
            comfortSettingStatus.z = parcel.readInt();
            comfortSettingStatus.A = parcel.readInt();
            comfortSettingStatus.B = parcel.readInt();
            comfortSettingStatus.C = parcel.readInt();
            comfortSettingStatus.D = parcel.readInt();
            comfortSettingStatus.E = parcel.readInt();
            comfortSettingStatus.F = parcel.readInt();
            comfortSettingStatus.G = parcel.readInt();
            comfortSettingStatus.H = parcel.readInt();
            comfortSettingStatus.I = parcel.readInt();
            comfortSettingStatus.J = parcel.readInt();
            return comfortSettingStatus;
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
    public static final int m = 151;
    public static final int n = 152;
    public static final int o = 153;
    public static final int p = 154;
    public static final int q = 155;
    public static final int r = 156;
    public static final int s = 157;
    public static final int t = 158;
    public static final int u = 159;
    public static final int v = 160;
    public static final int w = 161;
    public static final int x = 162;
    public int y = Integer.MIN_VALUE;
    public int z = Integer.MIN_VALUE;
    public int A = Integer.MIN_VALUE;
    public int B = Integer.MIN_VALUE;
    public int C = Integer.MIN_VALUE;
    public int D = Integer.MIN_VALUE;
    public int E = Integer.MIN_VALUE;
    public int F = Integer.MIN_VALUE;
    public int G = Integer.MIN_VALUE;
    public int H = Integer.MIN_VALUE;
    public int I = Integer.MIN_VALUE;
    public int J = Integer.MIN_VALUE;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.y);
        parcel.writeInt(this.z);
        parcel.writeInt(this.A);
        parcel.writeInt(this.B);
        parcel.writeInt(this.C);
        parcel.writeInt(this.D);
        parcel.writeInt(this.E);
        parcel.writeInt(this.F);
        parcel.writeInt(this.G);
        parcel.writeInt(this.H);
        parcel.writeInt(this.I);
        parcel.writeInt(this.J);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Comfort Setting :===============\n");
        stringBuffer.append("mSeatComityStatus: " + this.y + "\n");
        stringBuffer.append("mRKEMemoryStatus:" + this.z + "\n");
        stringBuffer.append("mAdjustAccordStatus: " + this.A + "\n");
        stringBuffer.append("mMirrorAutoDownStatus:" + this.B + "\n");
        stringBuffer.append("mMirrorFoldStatus:" + this.C + "\n");
        stringBuffer.append("mAntiTheftStatus: " + this.D + "\n");
        stringBuffer.append("mLookForCarStatus:" + this.E + "\n");
        stringBuffer.append("mAutoLockStatus: " + this.F + "\n");
        stringBuffer.append("mAutoUnlockStatus:" + this.G + "\n");
        stringBuffer.append("mRemoteUnlockStatus:" + this.H + "\n");
        stringBuffer.append("mFatigueDriveStatus:" + this.I + "\n");
        stringBuffer.append("mAFSStatus:" + this.J + "\n");
        return stringBuffer.toString();
    }
}
