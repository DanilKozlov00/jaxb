package ecarx.vehicleconfig;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class VehicleFunctionConfig implements Parcelable {
    public static final Parcelable.Creator<VehicleFunctionConfig> CREATOR = new Parcelable.Creator<VehicleFunctionConfig>() { // from class: ecarx.vehicleconfig.VehicleFunctionConfig.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public VehicleFunctionConfig[] newArray(int i2) {
            return new VehicleFunctionConfig[i2];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public VehicleFunctionConfig createFromParcel(Parcel parcel) {
            VehicleFunctionConfig vehicleFunctionConfig = new VehicleFunctionConfig();
            vehicleFunctionConfig.y = parcel.readInt();
            vehicleFunctionConfig.z = parcel.readInt();
            vehicleFunctionConfig.A = parcel.readInt();
            vehicleFunctionConfig.B = parcel.readInt();
            vehicleFunctionConfig.C = parcel.readInt();
            vehicleFunctionConfig.D = parcel.readInt();
            vehicleFunctionConfig.E = parcel.readInt();
            vehicleFunctionConfig.F = parcel.readInt();
            vehicleFunctionConfig.G = parcel.readInt();
            vehicleFunctionConfig.H = parcel.readInt();
            vehicleFunctionConfig.I = parcel.readInt();
            return vehicleFunctionConfig;
        }
    };
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 0;
    public static final int d = 1;
    public static final int e = 0;
    public static final int f = 1;
    public static final int g = 0;
    public static final int h = 1;
    public static final int i = 0;
    public static final int j = 1;
    public static final int k = 0;
    public static final int l = 1;
    public static final int m = 2;
    public static final int n = 0;
    public static final int o = 1;
    public static final int p = 0;
    public static final int q = 1;
    public static final int r = 2;
    public static final int s = 0;
    public static final int t = 1;
    public static final int u = 0;
    public static final int v = 1;
    public static final int w = 0;
    public static final int x = 1;
    public int y = 1;
    public int z = 1;
    public int A = 1;
    public int B = 0;
    public int C = 1;
    public int D = 2;
    public int E = 0;
    public int F = 1;
    public int G = 1;
    public int H = 1;
    public int I = 0;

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
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("VehicleFunctionConfig configurations :===============\n");
        stringBuffer.append("mFRSFunction: " + this.y + "\n");
        stringBuffer.append("mFCSFunction: " + this.z + "\n");
        stringBuffer.append("m360Camera: " + this.A + "\n");
        stringBuffer.append("mRearCamera: " + this.B + "\n");
        stringBuffer.append("mAirConditionerArea: " + this.C + "\n");
        stringBuffer.append("mPDCType: " + this.D + "\n");
        stringBuffer.append("mTBOXAssembly: " + this.E + "\n");
        stringBuffer.append("mTransmissionType: " + this.F + "\n");
        stringBuffer.append("mAudioChannel: " + this.G + "\n");
        stringBuffer.append("mSWCRightKeys: " + this.H + "\n");
        stringBuffer.append("mSWCLeftKeys: " + this.I + "\n");
        return stringBuffer.toString();
    }
}
