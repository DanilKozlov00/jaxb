package ecarx.bluetooth;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class BluetoothContact implements Parcelable {
    public static final int A = 3;
    public static final int B = 4;
    public static final int C = 5;
    public static final Parcelable.Creator<BluetoothContact> CREATOR = new Parcelable.Creator() { // from class: ecarx.bluetooth.BluetoothContact.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BluetoothContact createFromParcel(Parcel parcel) {
            return new BluetoothContact(parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.createIntArray(), parcel.createStringArray(), parcel.readInt(), parcel.createByteArray(), parcel.createIntArray(), parcel.createStringArray(), parcel.createIntArray(), parcel.createStringArray());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BluetoothContact[] newArray(int i2) {
            return new BluetoothContact[i2];
        }
    };
    public static final int D = 6;
    public static final int a = 1;
    public static final int b = 2;
    public static final int c = 3;
    public static final int d = 4;
    public static final int e = 5;
    public static final int f = 6;
    public static final int g = 7;
    public static final int h = 8;
    public static final int i = 0;
    public static final int j = 1;
    public static final int k = 2;
    public static final int l = 3;
    public static final int m = 4;
    public static final int n = 5;
    public static final int o = 6;
    public static final int p = 7;
    public static final int q = 8;
    public static final int r = 0;
    public static final int s = 1;
    public static final int t = 2;
    public static final int u = 3;
    public static final int v = 4;
    public static final int w = 5;
    public static final int x = 0;
    public static final int y = 1;
    public static final int z = 2;
    private String E;
    private int F;
    private String G;
    private String H;
    private String I;
    private int[] J;
    private String[] K;
    private int L;
    private byte[] M;
    private int[] N;
    private String[] O;
    private int[] P;
    private String[] Q;

    public BluetoothContact() {
    }

    public void a(BluetoothContact bluetoothContact) {
        this.E = bluetoothContact.E;
        this.F = bluetoothContact.F;
        this.G = bluetoothContact.G;
        this.H = bluetoothContact.H;
        this.I = bluetoothContact.I;
        this.J = bluetoothContact.J;
        this.K = bluetoothContact.K;
        this.L = bluetoothContact.L;
        this.M = (bluetoothContact.M == null || bluetoothContact.M.length <= 0) ? null : bluetoothContact.M;
        this.N = bluetoothContact.N;
        this.O = bluetoothContact.O;
        this.P = bluetoothContact.P;
        this.Q = bluetoothContact.Q;
    }

    public BluetoothContact(String str, int i2, String str2, String str3, String str4, int[] iArr, String[] strArr, int i3, byte[] bArr, int[] iArr2, String[] strArr2, int[] iArr3, String[] strArr3) {
        this.E = str;
        this.F = i2;
        this.G = str2;
        this.H = str3;
        this.I = str4;
        this.J = iArr;
        this.K = strArr;
        this.L = i3;
        this.M = (bArr == null || bArr.length <= 0) ? null : bArr;
        this.N = iArr2;
        this.O = strArr2;
        this.P = iArr3;
        this.Q = strArr3;
    }

    public String a() {
        return this.E;
    }

    public int b() {
        return this.F;
    }

    public String c() {
        return this.G;
    }

    public String d() {
        return this.H;
    }

    public String e() {
        return this.I;
    }

    public int[] f() {
        return this.J;
    }

    public String[] g() {
        return this.K;
    }

    public int h() {
        return this.L;
    }

    public byte[] i() {
        return this.M;
    }

    public int[] j() {
        return this.N;
    }

    public String[] k() {
        return this.O;
    }

    public int[] l() {
        return this.P;
    }

    public String[] m() {
        return this.Q;
    }

    public String toString() {
        int i2;
        StringBuilder sb = new StringBuilder("===NfPbapContact ");
        switch (this.F) {
            case 1:
                sb.append("Sim");
                break;
            case 2:
                sb.append("Memory");
                break;
            case 3:
                sb.append("Speed Dial");
                break;
            case 4:
                sb.append("Favorite");
                break;
            case 5:
                sb.append("Missed Calls");
                break;
            case 6:
                sb.append("Received Calls");
                break;
            case 7:
                sb.append("Dialed Calls");
                break;
            case 8:
                sb.append("Combine Calllogs");
                break;
            default:
                sb.append(this.F);
                break;
        }
        sb.append("===\n   RemoteAddress: ");
        sb.append(this.E + "\n");
        sb.append("   Name: " + this.G + "|" + this.H + "|" + this.I + "\n");
        if (this.K != null) {
            for (int i3 = 0; i3 < this.K.length; i3++) {
                sb.append("   Number: (" + c(this.J[i3]) + ") " + this.K[i3] + "\n");
            }
        }
        if (this.M != null && this.M.length > 0) {
            sb.append("   Photo: yes\n");
        } else {
            sb.append("   Photo: no\n");
        }
        if (this.O != null) {
            for (int i4 = 0; i4 < this.O.length; i4++) {
                sb.append("   e-mail: (" + a(this.N[i4]) + ") " + this.O[i4] + "\n");
            }
        }
        if (this.Q != null) {
            for (int i5 = 0; i5 < this.Q.length; i5++) {
                sb.append("   Address: (" + b(this.P[i5]) + ") " + this.Q[i5] + "\n");
            }
        }
        switch (this.F) {
            case 1:
                i2 = 23;
                break;
            case 2:
                i2 = 26;
                break;
            case 3:
                i2 = 30;
                break;
            case 4:
                i2 = 28;
                break;
            case 5:
                i2 = 32;
                break;
            case 6:
                i2 = 34;
                break;
            case 7:
                i2 = 32;
                break;
            case 8:
                i2 = 36;
                break;
            default:
                i2 = 21;
                break;
        }
        for (int i6 = 0; i6 < i2; i6++) {
            sb.append("=");
        }
        return sb.toString();
    }

    private String a(int i2) {
        switch (i2) {
            case 0:
                return "Null";
            case 1:
                return "Pref";
            case 2:
                return "Internet";
            case 3:
                return "X400";
            case 4:
                return "Work";
            case 5:
                return "Home";
            default:
                return "Unknown";
        }
    }

    private String b(int i2) {
        switch (i2) {
            case 0:
                return "Null";
            case 1:
                return "Pref";
            case 2:
                return "International";
            case 3:
                return "Postal";
            case 4:
                return "Parcel";
            case 5:
                return "Work";
            case 6:
                return "Home";
            default:
                return "Unknown";
        }
    }

    private String c(int i2) {
        switch (i2) {
            case 0:
                return "Null";
            case 1:
                return "Pref";
            case 2:
                return "Work";
            case 3:
                return "Home";
            case 4:
                return "Voice";
            case 5:
                return "Fax";
            case 6:
                return "Msg";
            case 7:
                return "Cell";
            case 8:
                return "Pager";
            default:
                return "Unknown";
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.E);
        parcel.writeInt(this.F);
        parcel.writeString(this.G);
        parcel.writeString(this.H);
        parcel.writeString(this.I);
        parcel.writeIntArray(this.J);
        parcel.writeStringArray(this.K);
        parcel.writeInt(this.L);
        parcel.writeByteArray(this.M != null ? this.M : new byte[0]);
        parcel.writeIntArray(this.N);
        parcel.writeStringArray(this.O);
        parcel.writeIntArray(this.P);
        parcel.writeStringArray(this.Q);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
