package ecarx.vehicleconfig;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class DispinfoSettingStatus {
    public static final int A = 7;
    public static final int B = 8;
    public static final int C = 0;
    public static final int D = 1;
    public static final int E = 2;
    public static final int F = 3;
    public static final int G = 4;
    public static final int H = 5;
    public static final int I = 6;
    public static final int J = 7;
    public static final int K = 0;
    public static final int L = 1;
    public static final int M = 2;
    public static final int N = 3;
    public static final int O = 4;
    public static final int P = 5;
    public static final int Q = 6;
    public static final int R = 7;
    public static final int S = 0;
    public static final int T = 1;
    public static final int U = 2;
    public static final int V = 3;
    public static final int W = 4;
    public static final int X = 5;
    public static final int Y = 6;
    public static final int Z = 7;
    public static final int a = 0;
    public static final Parcelable.Creator<DispinfoSettingStatus> aI = new Parcelable.Creator<DispinfoSettingStatus>() { // from class: ecarx.vehicleconfig.DispinfoSettingStatus.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DispinfoSettingStatus[] newArray(int i2) {
            return new DispinfoSettingStatus[i2];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DispinfoSettingStatus createFromParcel(Parcel parcel) {
            DispinfoSettingStatus dispinfoSettingStatus = new DispinfoSettingStatus();
            dispinfoSettingStatus.av = parcel.readInt();
            dispinfoSettingStatus.aw = parcel.readInt();
            dispinfoSettingStatus.ax = parcel.readInt();
            dispinfoSettingStatus.ay = parcel.readInt();
            dispinfoSettingStatus.az = parcel.readInt();
            dispinfoSettingStatus.aA = parcel.readInt();
            dispinfoSettingStatus.aB = parcel.readInt();
            dispinfoSettingStatus.aC = parcel.readInt();
            dispinfoSettingStatus.aD = parcel.readInt();
            dispinfoSettingStatus.aE = parcel.readInt();
            dispinfoSettingStatus.aF = parcel.readInt();
            dispinfoSettingStatus.aG = parcel.readInt();
            dispinfoSettingStatus.aH = parcel.readInt();
            return dispinfoSettingStatus;
        }
    };
    public static final int aa = 0;
    public static final int ab = 1;
    public static final int ac = 2;
    public static final int ad = 3;
    public static final int ae = 0;
    public static final int af = 1;
    public static final int ag = 401;
    public static final int ah = 402;
    public static final int ai = 403;
    public static final int aj = 404;
    public static final int ak = 405;
    public static final int al = 406;
    public static final int am = 407;
    public static final int an = 408;
    public static final int ao = 409;
    public static final int ap = 410;
    public static final int aq = 411;
    public static final int ar = 412;
    public static final int as = 413;
    public static final int at = 414;
    public static final int au = 415;
    public static final int b = 1;
    public static final int c = 2;
    public static final int d = 3;
    public static final int e = 0;
    public static final int f = 1;
    public static final int g = 2;
    public static final int h = 3;
    public static final int i = 4;
    public static final int j = 0;
    public static final int k = 1;
    public static final int l = 2;
    public static final int m = 3;
    public static final int n = 4;
    public static final int o = 5;
    public static final int p = 6;
    public static final int q = 7;
    public static final int r = 0;
    public static final int s = 1;
    public static final int t = 0;
    public static final int u = 1;
    public static final int v = 2;
    public static final int w = 3;
    public static final int x = 4;
    public static final int y = 5;
    public static final int z = 6;
    public int av = Integer.MIN_VALUE;
    public int aw = Integer.MIN_VALUE;
    public int ax = Integer.MIN_VALUE;
    public int ay = Integer.MIN_VALUE;
    public int az = Integer.MIN_VALUE;
    public int aA = Integer.MIN_VALUE;
    public int aB = Integer.MIN_VALUE;
    public int aC = Integer.MIN_VALUE;
    public int aD = Integer.MIN_VALUE;
    public int aE = Integer.MIN_VALUE;
    public int aF = Integer.MIN_VALUE;
    public int aG = Integer.MIN_VALUE;
    public int aH = Integer.MIN_VALUE;

    public int a() {
        return 0;
    }

    public void a(Parcel parcel, int i2) {
        parcel.writeInt(this.av);
        parcel.writeInt(this.aw);
        parcel.writeInt(this.ax);
        parcel.writeInt(this.ay);
        parcel.writeInt(this.az);
        parcel.writeInt(this.aA);
        parcel.writeInt(this.aB);
        parcel.writeInt(this.aC);
        parcel.writeInt(this.aD);
        parcel.writeInt(this.aE);
        parcel.writeInt(this.aF);
        parcel.writeInt(this.aG);
        parcel.writeInt(this.aH);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("dispinfo Setting :===============\n");
        stringBuffer.append("mAMFMStatus: " + this.av + "\n");
        stringBuffer.append("mPhoneStatus:" + this.aw + "\n");
        stringBuffer.append("mDrivingDirection: " + this.ax + "\n");
        stringBuffer.append("mLangDisplay:" + this.ay + "\n");
        stringBuffer.append("mMusicInputType:" + this.az + "\n");
        stringBuffer.append("mNextRoad: " + this.aA + "\n");
        stringBuffer.append("mTurnDirection:" + this.aB + "\n");
        stringBuffer.append("mPageChangeCtrl: " + this.aC + "\n");
        stringBuffer.append("mAMFrequency: " + this.aD + "\n");
        stringBuffer.append("mFMFrequency: " + this.aE + "\n");
        stringBuffer.append("mSteeringSwitchMode: " + this.aF + "\n");
        stringBuffer.append("mTurningDistance: " + this.aG + "\n");
        stringBuffer.append("mTurningDistanceOff: " + this.aH + "\n");
        return stringBuffer.toString();
    }
}
