package ecarx.bcmconfig;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class BCMConfigStatus implements Parcelable {
    public static final Parcelable.Creator<BCMConfigStatus> CREATOR = new Parcelable.Creator<BCMConfigStatus>() { // from class: ecarx.bcmconfig.BCMConfigStatus.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BCMConfigStatus[] newArray(int i2) {
            return new BCMConfigStatus[i2];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BCMConfigStatus createFromParcel(Parcel parcel) {
            BCMConfigStatus bCMConfigStatus = new BCMConfigStatus();
            parcel.readIntArray(bCMConfigStatus.ao);
            bCMConfigStatus.k = parcel.readInt() == 1;
            bCMConfigStatus.l = parcel.readInt();
            bCMConfigStatus.n = parcel.readInt() == 1;
            bCMConfigStatus.o = parcel.readInt() == 1;
            bCMConfigStatus.m = parcel.readInt() == 1;
            bCMConfigStatus.p = parcel.readInt() == 1;
            bCMConfigStatus.q = parcel.readInt() == 1;
            bCMConfigStatus.r = parcel.readInt() == 1;
            bCMConfigStatus.s = parcel.readInt() == 1;
            bCMConfigStatus.t = parcel.readInt();
            bCMConfigStatus.u = parcel.readInt() == 1;
            bCMConfigStatus.v = parcel.readInt() == 1;
            bCMConfigStatus.w = parcel.readInt() == 1;
            bCMConfigStatus.x = parcel.readInt() == 1;
            bCMConfigStatus.y = parcel.readInt();
            bCMConfigStatus.z = parcel.readInt();
            bCMConfigStatus.A = parcel.readInt();
            bCMConfigStatus.B = parcel.readInt();
            bCMConfigStatus.C = parcel.readInt();
            bCMConfigStatus.J = parcel.readInt();
            bCMConfigStatus.K = parcel.readInt() == 1;
            bCMConfigStatus.L = parcel.readInt() == 1;
            bCMConfigStatus.M = parcel.readInt() == 1;
            bCMConfigStatus.N = parcel.readInt();
            bCMConfigStatus.S = parcel.readInt();
            bCMConfigStatus.T = parcel.readInt();
            bCMConfigStatus.U = parcel.readInt();
            bCMConfigStatus.V = parcel.readInt();
            bCMConfigStatus.W = parcel.readInt();
            bCMConfigStatus.X = parcel.readInt();
            bCMConfigStatus.Y = parcel.readInt();
            bCMConfigStatus.Z = parcel.readInt();
            bCMConfigStatus.aa = parcel.readInt();
            bCMConfigStatus.ab = parcel.readInt();
            bCMConfigStatus.ac = parcel.readInt();
            bCMConfigStatus.ah = parcel.readInt();
            bCMConfigStatus.am = parcel.readInt();
            bCMConfigStatus.an = parcel.readInt();
            return bCMConfigStatus;
        }
    };
    public static final int D = 0;
    public static final int E = 1;
    public static final int F = 2;
    public static final int G = 3;
    public static final int H = 4;
    public static final int I = 7;
    public static final int O = 0;
    public static final int P = 1;
    public static final int Q = 2;
    public static final int R = 3;
    public static final int a = 0;
    public static final int ad = 0;
    public static final int ae = 1;
    public static final int af = 2;
    public static final int ag = 3;
    public static final int ai = 0;
    public static final int aj = 1;
    public static final int ak = 2;
    public static final int al = 3;
    private static final String ap = "BCMConfigStatus";
    public static final int b = 1;
    public static final int c = 0;
    public static final int d = 1;
    public static final int e = 0;
    public static final int f = 1;
    public static final int g = 3;
    public static final int h = -1;
    public static final int i = -1;
    public static final int j = 8;
    private int[] ao = new int[8];
    public boolean k = true;
    public int l = 0;
    public boolean m = false;
    public boolean n = false;
    public boolean o = false;
    public boolean p = false;
    public boolean q = false;
    public boolean r = false;
    public boolean s = false;
    public int t = -1;
    public boolean u = false;
    public boolean v = false;
    public boolean w = false;
    public boolean x = false;
    public int y = -1;
    public int z = 3;
    public int A = 3;
    public int B = 3;
    public int C = 3;
    public int J = 7;
    public boolean K = false;
    public boolean L = false;
    public boolean M = false;
    public int N = 3;
    public int S = 0;
    public int T = 3;
    public int U = 3;
    public int V = 3;
    public int W = 3;
    public int X = 3;
    public int Y = 3;
    public int Z = 3;
    public int aa = 3;
    public int ab = 3;
    public int ac = 3;
    public int ah = 3;
    public int am = 3;
    public int an = 3;

    public boolean a(int[] iArr) {
        boolean z = false;
        synchronized (this.ao) {
            if (this.ao.length == iArr.length) {
                System.arraycopy(iArr, 0, this.ao, 0, iArr.length);
                z = true;
            }
        }
        return z;
    }

    public boolean b(int[] iArr) {
        boolean z = false;
        synchronized (this.ao) {
            if (this.ao.length == iArr.length) {
                System.arraycopy(this.ao, 0, iArr, 0, iArr.length);
                z = true;
            }
        }
        return z;
    }

    public int a(int i2) {
        return a(this.ao, i2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeIntArray(this.ao);
        parcel.writeInt(this.k ? 1 : 0);
        parcel.writeInt(this.l);
        parcel.writeInt(this.m ? 1 : 0);
        parcel.writeInt(this.n ? 1 : 0);
        parcel.writeInt(this.o ? 1 : 0);
        parcel.writeInt(this.p ? 1 : 0);
        parcel.writeInt(this.q ? 1 : 0);
        parcel.writeInt(this.r ? 1 : 0);
        parcel.writeInt(this.s ? 1 : 0);
        parcel.writeInt(this.t);
        parcel.writeInt(this.u ? 1 : 0);
        parcel.writeInt(this.v ? 1 : 0);
        parcel.writeInt(this.w ? 1 : 0);
        parcel.writeInt(this.x ? 1 : 0);
        parcel.writeInt(this.y);
        parcel.writeInt(this.z);
        parcel.writeInt(this.A);
        parcel.writeInt(this.B);
        parcel.writeInt(this.C);
        parcel.writeInt(this.J);
        parcel.writeInt(this.K ? 1 : 0);
        parcel.writeInt(this.L ? 1 : 0);
        parcel.writeInt(this.M ? 1 : 0);
        parcel.writeInt(this.N);
        parcel.writeInt(this.S);
        parcel.writeInt(this.T);
        parcel.writeInt(this.U);
        parcel.writeInt(this.V);
        parcel.writeInt(this.W);
        parcel.writeInt(this.X);
        parcel.writeInt(this.Y);
        parcel.writeInt(this.Z);
        parcel.writeInt(this.aa);
        parcel.writeInt(this.ab);
        parcel.writeInt(this.ac);
        parcel.writeInt(this.ah);
        parcel.writeInt(this.am);
        parcel.writeInt(this.an);
    }

    public String toString() {
        return String.format("Rawdata: 0x%02x, 0x%02x, 0x%02x, 0x%02x, 0x%02x, 0x%02x, 0x%02x, 0x%02x ", Integer.valueOf(this.ao[0]), Integer.valueOf(this.ao[1]), Integer.valueOf(this.ao[2]), Integer.valueOf(this.ao[3]), Integer.valueOf(this.ao[4]), Integer.valueOf(this.ao[5]), Integer.valueOf(this.ao[6]), Integer.valueOf(this.ao[7]));
    }

    public static int a(int[] iArr, int i2) {
        if (iArr.length < 8) {
            a("getBCMByte Invalid rawData length: " + iArr.length);
            return 0;
        }
        if (i2 > 7) {
            a("getBCMByte Invalid msbIdx: " + i2);
            return 0;
        }
        return iArr[i2];
    }

    public static boolean a(int[] iArr, int i2, int i3) {
        if (iArr.length < 8) {
            a("setBCMByte Invalid rawData length: " + iArr.length);
            return false;
        }
        if (i2 > 7) {
            a("setBCMByte Invalid msbIdx: " + i2);
            return false;
        }
        if (a(iArr, i2) != i3) {
            iArr[i2] = i3;
        }
        return true;
    }

    private static void a(String str) {
        Log.w(ap, str);
    }
}
