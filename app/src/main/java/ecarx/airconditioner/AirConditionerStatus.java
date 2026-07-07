package ecarx.airconditioner;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class AirConditionerStatus implements Parcelable {
    public static final int A = 40;
    public static final int B = 41;
    public static final int C = 42;
    public static final Parcelable.Creator<AirConditionerStatus> CREATOR = new Parcelable.Creator<AirConditionerStatus>() { // from class: ecarx.airconditioner.AirConditionerStatus.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AirConditionerStatus[] newArray(int i2) {
            return new AirConditionerStatus[i2];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AirConditionerStatus createFromParcel(Parcel parcel) {
            AirConditionerStatus airConditionerStatus = new AirConditionerStatus();
            airConditionerStatus.ah = parcel.readInt();
            airConditionerStatus.an = parcel.readInt();
            airConditionerStatus.X = parcel.readInt();
            airConditionerStatus.Z = parcel.readInt();
            airConditionerStatus.aA = parcel.readInt();
            airConditionerStatus.as = parcel.readInt();
            airConditionerStatus.at = parcel.readInt();
            airConditionerStatus.aC = parcel.readInt();
            airConditionerStatus.ab = parcel.readInt();
            airConditionerStatus.ad = parcel.readInt();
            airConditionerStatus.af = parcel.readInt();
            airConditionerStatus.ap = parcel.readInt();
            airConditionerStatus.ar = parcel.readInt();
            airConditionerStatus.av = parcel.readInt();
            airConditionerStatus.aw = parcel.readInt();
            airConditionerStatus.aE = parcel.readInt();
            airConditionerStatus.ag = parcel.readInt();
            airConditionerStatus.ai = parcel.readInt();
            airConditionerStatus.aj = parcel.readInt();
            airConditionerStatus.ak = parcel.readInt();
            airConditionerStatus.al = parcel.readInt();
            airConditionerStatus.am = parcel.readInt();
            airConditionerStatus.aF = parcel.readInt();
            airConditionerStatus.aG = parcel.readInt() == 1;
            return airConditionerStatus;
        }
    };
    public static final int D = 43;
    public static final int E = 44;
    public static final int F = 45;
    public static final int G = 46;
    public static final int H = 47;
    public static final int I = 48;
    public static final int J = 49;
    public static final int K = 50;
    public static final int L = 51;
    public static final int M = 52;
    public static final int N = 53;
    public static final int O = 1;
    public static final int P = 0;
    public static final int Q = 0;
    public static final int R = 1;
    public static final int S = 0;
    public static final int T = 1;
    public static final int U = 0;
    public static final int V = 1;
    public static final int a = Integer.MIN_VALUE;
    public static final int b = 255;
    public static final int c = 255;
    public static final int d = 0;
    public static final int e = 1;
    public static final int f = 2;
    public static final int g = 3;
    public static final int h = 4;
    public static final int i = 5;
    public static final int j = 6;
    public static final int k = 7;
    public static final int l = 8;
    public static final int m = 9;
    public static final int n = 10;
    public static final int o = 11;
    public static final int p = 12;
    public static final int q = 13;
    public static final int r = 14;
    public static final int s = 15;
    public static final int t = 16;
    public static final int u = 17;
    public static final int v = 18;
    public static final int w = 19;
    public static final int x = 20;
    public static final int y = 21;
    public static final int z = 22;
    public int ah;
    public int an;
    public int W = 0;
    public int X = Integer.MIN_VALUE;
    public int Y = 0;
    public int Z = Integer.MIN_VALUE;
    public int aa = 0;
    public int ab = Integer.MIN_VALUE;
    public int ac = 0;
    public int ad = Integer.MIN_VALUE;
    public int ae = 0;
    public int af = Integer.MIN_VALUE;
    public int ag = Integer.MIN_VALUE;
    public int ai = Integer.MIN_VALUE;
    public int aj = Integer.MIN_VALUE;
    public int ak = Integer.MIN_VALUE;
    public int al = Integer.MIN_VALUE;
    public int am = Integer.MIN_VALUE;
    public int ao = 0;
    public int ap = Integer.MIN_VALUE;
    public int aq = 0;
    public int ar = Integer.MIN_VALUE;
    public int as = Integer.MIN_VALUE;
    public int at = Integer.MIN_VALUE;
    public int au = 0;
    public int av = Integer.MIN_VALUE;
    public int aw = Integer.MIN_VALUE;
    public int ax = 0;
    public int ay = 0;
    public int az = 0;
    public int aA = Integer.MIN_VALUE;
    public int aB = 0;
    public int aC = Integer.MIN_VALUE;
    public int aD = 0;
    public int aE = Integer.MIN_VALUE;
    public int aF = Integer.MIN_VALUE;
    public boolean aG = false;

    public static class AQSLevel {
        public static final int a = 0;
        public static final int b = 1;
        public static final int c = 2;
        public static final int d = 3;
        private static final int e = 0;
        private static final int f = 1;
        private static final int g = 2;
        private static final int h = 3;
    }

    public static class AutoControlStatus {
        public static final int a = 0;
        public static final int b = 1;
    }

    public static class BlowerLevel {
        public static final int a = 0;
        public static final int b = 1;
        public static final int c = 2;
        public static final int d = 3;
        public static final int e = 4;
        public static final int f = 5;
        public static final int g = 6;
        public static final int h = 7;
        public static final int i = 0;
        public static final int j = 15;
    }

    public static class FLowMode {
        public static final int a = 0;
        public static final int b = 1;
        public static final int c = 2;
        public static final int d = 3;
        public static final int e = 4;
        public static final int f = 5;
        public static final int g = 6;
        public static final int h = 7;
    }

    public static class IONSWorkingMode {
        public static final int a = 0;
        public static final int b = 1;
        public static final int c = 2;
        public static final int d = 3;
        public static final int e = 7;
    }

    public static class LoopMode {
        public static final int a = 0;
        public static final int b = 1;
        public static final int c = 2;
        public static final int d = 3;
        private static final int e = 0;
        private static final int f = 1;
        private static final int g = 2;
        private static final int h = 3;
    }

    public static class TempFlag {
        public static final int a = 0;
        public static final int b = 1;
    }

    public static class TempLevel {
        public static final int a = 0;
        public static final int b = 1;
        public static final int c = 2;
        public static final int d = 3;
        public static final int e = 4;
        public static final int f = 5;
        public static final int g = 6;
        public static final int h = 7;
        public static final int i = 8;
        public static final int j = 9;
        public static final int k = 10;
        public static final int l = 11;
        public static final int m = 12;
        public static final int n = 13;
        public static final int o = 14;
        public static final int p = 15;
        public static final int q = 16;
        public static final int r = 0;
        public static final int s = 1;
        public static final int t = 16;
    }

    public static float a(int i2) {
        return (i2 * 0.5f) - 40.0f;
    }

    public static float b(int i2) {
        return (((i2 * 0.5f) - 40.0f) * 1.8f) + 32.0f;
    }

    public static float c(int i2) {
        return i2 + 16.0f;
    }

    public static float d(int i2) {
        float f2 = i2 - 16.0f;
        float f3 = f2 >= 1.0f ? f2 : 1.0f;
        if (f3 > 16.0f) {
            return 16.0f;
        }
        return f3;
    }

    public static float e(int i2) {
        return ((i2 + 16.0f) * 1.8f) + 32.0f;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.ah);
        parcel.writeInt(this.an);
        parcel.writeInt(this.X);
        parcel.writeInt(this.Z);
        parcel.writeInt(this.aA);
        parcel.writeInt(this.as);
        parcel.writeInt(this.at);
        parcel.writeInt(this.aC);
        parcel.writeInt(this.ab);
        parcel.writeInt(this.ad);
        parcel.writeInt(this.af);
        parcel.writeInt(this.ap);
        parcel.writeInt(this.ar);
        parcel.writeInt(this.av);
        parcel.writeInt(this.aw);
        parcel.writeInt(this.aE);
        parcel.writeInt(this.ag);
        parcel.writeInt(this.ai);
        parcel.writeInt(this.aj);
        parcel.writeInt(this.ak);
        parcel.writeInt(this.al);
        parcel.writeInt(this.am);
        parcel.writeInt(this.aF);
        parcel.writeInt(this.aG ? 1 : 0);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("mDeviceConnected: " + this.aG + "\n");
        stringBuffer.append("mAmbTemp: " + this.ah + "\n");
        stringBuffer.append("mAmbTempFlag: " + this.an + "\n");
        stringBuffer.append("mPowerStatus: " + this.X + "\n");
        stringBuffer.append("mBlowerStatus: " + this.Z + "\n");
        stringBuffer.append("mFlowMode: " + this.aA + "\n");
        stringBuffer.append("mIONSSwitch: " + this.as + "\n");
        stringBuffer.append("mAQSLevel: " + this.at + "\n");
        stringBuffer.append("mACAuto: " + this.aC + "\n");
        stringBuffer.append("mACStatus: " + this.ab + "\n");
        stringBuffer.append("mMAXACStatus: " + this.ad + "\n");
        stringBuffer.append("mLoopMode: " + this.af + "\n");
        stringBuffer.append("mLSetTemp: " + this.ap + "\n");
        stringBuffer.append("mRSetTemp: " + this.ar + "\n");
        stringBuffer.append("mRearDef: " + this.av + "\n");
        stringBuffer.append("mMAXRearDefReq: " + this.aw + "\n");
        stringBuffer.append("mDual: " + this.aE + "\n");
        return stringBuffer.toString();
    }
}
