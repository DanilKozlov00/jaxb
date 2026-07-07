package ecarx.vehicleconfig;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.tinker.android.dx.instruction.Opcodes;

/* JADX INFO: loaded from: classes.dex */
public final class DoorAndLockStatus implements Parcelable {
    public static final int A = 317;
    public static final int B = 318;
    public static final int C = 319;
    public static final Parcelable.Creator<DoorAndLockStatus> CREATOR = new Parcelable.Creator<DoorAndLockStatus>() { // from class: ecarx.vehicleconfig.DoorAndLockStatus.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DoorAndLockStatus[] newArray(int i2) {
            return new DoorAndLockStatus[i2];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DoorAndLockStatus createFromParcel(Parcel parcel) {
            DoorAndLockStatus doorAndLockStatus = new DoorAndLockStatus();
            doorAndLockStatus.E = parcel.readInt();
            doorAndLockStatus.F = parcel.readInt();
            doorAndLockStatus.G = parcel.readInt();
            doorAndLockStatus.H = parcel.readInt();
            doorAndLockStatus.I = parcel.readInt();
            doorAndLockStatus.J = parcel.readInt();
            doorAndLockStatus.K = parcel.readInt();
            doorAndLockStatus.L = parcel.readInt();
            doorAndLockStatus.M = parcel.readInt();
            doorAndLockStatus.N = parcel.readInt();
            doorAndLockStatus.O = parcel.readInt();
            doorAndLockStatus.P = parcel.readInt();
            doorAndLockStatus.Q = parcel.readInt();
            doorAndLockStatus.R = parcel.readInt();
            doorAndLockStatus.S = parcel.readInt();
            doorAndLockStatus.T = parcel.readInt();
            doorAndLockStatus.U = parcel.readInt();
            doorAndLockStatus.V = parcel.readInt();
            doorAndLockStatus.W = parcel.readInt();
            doorAndLockStatus.X = parcel.readInt();
            doorAndLockStatus.Y = parcel.readInt();
            return doorAndLockStatus;
        }
    };
    public static final int D = 320;
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 0;
    public static final int d = 1;
    public static final int e = 0;
    public static final int f = 1;
    public static final int g = 0;
    public static final int h = 1;
    public static final int i = 2;
    public static final int j = 1;
    public static final int k = 301;
    public static final int l = 302;
    public static final int m = 303;
    public static final int n = 304;
    public static final int o = 305;
    public static final int p = 306;
    public static final int q = 307;
    public static final int r = 308;
    public static final int s = 309;
    public static final int t = 310;
    public static final int u = 311;
    public static final int v = 312;
    public static final int w = 313;
    public static final int x = 314;
    public static final int y = 315;
    public static final int z = 316;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;

    public DoorAndLockStatus() {
        this.E = 0;
        this.F = Integer.MIN_VALUE;
        this.G = 1;
        this.H = Integer.MIN_VALUE;
        this.I = 1;
        this.J = Integer.MIN_VALUE;
        this.K = 0;
        this.L = Integer.MIN_VALUE;
        this.M = 1;
        this.N = Integer.MIN_VALUE;
        this.O = 1;
        this.P = Integer.MIN_VALUE;
        this.Q = 0;
        this.R = 0;
        this.S = 0;
        this.T = Opcodes.NEG_FLOAT;
        this.U = Opcodes.NEG_FLOAT;
        this.V = Opcodes.NEG_FLOAT;
        this.W = Opcodes.NEG_FLOAT;
        this.X = Opcodes.NEG_FLOAT;
        this.Y = 0;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Door Lock Setting :===============\n");
        stringBuffer.append("mRKELock: " + this.E + "\n");
        stringBuffer.append("mK15OffAutoLock:" + this.G + "\n");
        stringBuffer.append("mAutoCloseWin: " + this.I + "\n");
        stringBuffer.append("mAutoClosePosLamp:" + this.K + "\n");
        stringBuffer.append("mRKELockStatus: " + this.F + "\n");
        stringBuffer.append("mK15OffAutoLockStatus:" + this.H + "\n");
        stringBuffer.append("mAutoCloseWinStatus: " + this.J + "\n");
        stringBuffer.append("mAutoClosePosLampStatus:" + this.L + "\n");
        stringBuffer.append("mRearMirrorAutoFoldStatus:" + this.N + "\n");
        stringBuffer.append("mRLSModeEnableStatus:" + this.P + "\n");
        stringBuffer.append("mATWarnTypeSet:" + this.Q + "\n");
        stringBuffer.append("mTrunkAjarControlCommand:" + this.R + "\n");
        stringBuffer.append("mSunroofTiltControl:" + this.S + "\n");
        stringBuffer.append("mDrvControlCommand:" + this.T + "\n");
        stringBuffer.append("mPasControlCommand:" + this.U + "\n");
        stringBuffer.append("mRLDControlCommand:" + this.V + "\n");
        stringBuffer.append("mRRDControlCommand:" + this.W + "\n");
        stringBuffer.append("mSunroofHorizontalControl:" + this.X + "\n");
        stringBuffer.append("mSunroofControl:" + this.Y + "\n");
        return stringBuffer.toString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.E);
        parcel.writeInt(this.F);
        parcel.writeInt(this.G);
        parcel.writeInt(this.H);
        parcel.writeInt(this.I);
        parcel.writeInt(this.J);
        parcel.writeInt(this.K);
        parcel.writeInt(this.L);
        parcel.writeInt(this.M);
        parcel.writeInt(this.N);
        parcel.writeInt(this.O);
        parcel.writeInt(this.P);
        parcel.writeInt(this.Q);
        parcel.writeInt(this.R);
        parcel.writeInt(this.S);
        parcel.writeInt(this.T);
        parcel.writeInt(this.U);
        parcel.writeInt(this.V);
        parcel.writeInt(this.W);
        parcel.writeInt(this.X);
        parcel.writeInt(this.Y);
    }

    protected DoorAndLockStatus(Parcel parcel) {
        this.E = 0;
        this.F = Integer.MIN_VALUE;
        this.G = 1;
        this.H = Integer.MIN_VALUE;
        this.I = 1;
        this.J = Integer.MIN_VALUE;
        this.K = 0;
        this.L = Integer.MIN_VALUE;
        this.M = 1;
        this.N = Integer.MIN_VALUE;
        this.O = 1;
        this.P = Integer.MIN_VALUE;
        this.Q = 0;
        this.R = 0;
        this.S = 0;
        this.T = Opcodes.NEG_FLOAT;
        this.U = Opcodes.NEG_FLOAT;
        this.V = Opcodes.NEG_FLOAT;
        this.W = Opcodes.NEG_FLOAT;
        this.X = Opcodes.NEG_FLOAT;
        this.Y = 0;
        this.E = parcel.readInt();
        this.F = parcel.readInt();
        this.G = parcel.readInt();
        this.H = parcel.readInt();
        this.I = parcel.readInt();
        this.J = parcel.readInt();
        this.K = parcel.readInt();
        this.L = parcel.readInt();
        this.M = parcel.readInt();
        this.N = parcel.readInt();
        this.O = parcel.readInt();
        this.P = parcel.readInt();
        this.Q = parcel.readInt();
        this.R = parcel.readInt();
        this.S = parcel.readInt();
        this.T = parcel.readInt();
        this.U = parcel.readInt();
        this.V = parcel.readInt();
        this.W = parcel.readInt();
        this.X = parcel.readInt();
        this.Y = parcel.readInt();
    }
}
