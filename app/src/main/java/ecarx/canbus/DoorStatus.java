package ecarx.canbus;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class DoorStatus implements Parcelable {
    public static final Parcelable.Creator<DoorStatus> CREATOR = new Parcelable.Creator<DoorStatus>() { // from class: ecarx.canbus.DoorStatus.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DoorStatus[] newArray(int i2) {
            return new DoorStatus[i2];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DoorStatus createFromParcel(Parcel parcel) {
            DoorStatus doorStatus = new DoorStatus();
            doorStatus.o = parcel.readInt();
            doorStatus.p = parcel.readInt();
            doorStatus.q = parcel.readInt();
            doorStatus.s = parcel.readInt();
            doorStatus.r = doorStatus.s;
            doorStatus.t = parcel.readInt();
            doorStatus.u = parcel.readInt();
            doorStatus.v = parcel.readInt();
            return doorStatus;
        }
    };
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 2;
    public static final int d = 3;
    public static final int e = 4;
    public static final int f = 0;
    public static final int g = 1;
    public static final int h = 2;
    public static final int i = 3;
    public static final int j = 0;
    public static final int k = 1;
    public static final int l = 2;
    public static final int m = 2;
    public static final int n = 1;
    private static final String w = "DoorStatus";
    public int o;
    public int p;
    public int q;

    @Deprecated
    public int r;
    public int s;
    public int t;
    public int u;
    public int v;

    public DoorStatus() {
    }

    public DoorStatus(int i2) {
        a(i2);
    }

    public void a(int i2) {
        a("setStatus " + i2);
        this.p = i2 & 7;
        this.q = (i2 >> 3) & 7;
        this.t = (i2 >> 6) & 7;
        this.u = (i2 >> 9) & 7;
        this.o = (i2 >> 12) & 7;
        this.s = (i2 >> 15) & 7;
        this.r = this.s;
        this.v = (i2 >> 18) & 7;
        a("setStatus int " + toString());
    }

    private static void a(String str) {
        Log.d(w, str);
    }

    public int a() {
        return this.o;
    }

    public int b() {
        return this.p;
    }

    public int c() {
        return this.q;
    }

    @Deprecated
    public int d() {
        return this.r;
    }

    public int e() {
        return this.t;
    }

    public int f() {
        return this.u;
    }

    public void b(int i2) {
        this.o = i2;
    }

    public void c(int i2) {
        this.p = i2;
    }

    public void d(int i2) {
        this.q = i2;
    }

    @Deprecated
    public void e(int i2) {
        this.r = i2;
    }

    public void f(int i2) {
        this.t = i2;
    }

    public void g(int i2) {
        this.u = i2;
    }

    public int g() {
        return this.v;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.o);
        parcel.writeInt(this.p);
        parcel.writeInt(this.q);
        parcel.writeInt(this.s);
        parcel.writeInt(this.t);
        parcel.writeInt(this.u);
        parcel.writeInt(this.v);
    }

    public String toString() {
        return "bonnetdoor=" + this.o + ",fldoor=" + this.p + ",frdoor=" + this.q + ",loadSpace=" + this.s + ",rLDoor=" + this.t + ",rRDoor=" + this.u + ",driverDoorLockStatus=" + this.v;
    }
}
