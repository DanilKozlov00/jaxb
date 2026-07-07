package ecarx.canbus;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class LightStatus implements Parcelable {
    public static final Parcelable.Creator<LightStatus> CREATOR = new Parcelable.Creator<LightStatus>() { // from class: ecarx.canbus.LightStatus.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LightStatus[] newArray(int i) {
            return new LightStatus[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LightStatus createFromParcel(Parcel parcel) {
            LightStatus lightStatus = new LightStatus();
            lightStatus.h = parcel.readInt();
            lightStatus.i = parcel.readInt();
            lightStatus.j = parcel.readInt();
            lightStatus.k = parcel.readInt();
            lightStatus.l = parcel.readInt();
            lightStatus.m = parcel.readInt();
            lightStatus.n = parcel.readInt();
            lightStatus.o = parcel.readInt();
            lightStatus.p = parcel.readInt();
            lightStatus.q = parcel.readInt();
            return lightStatus;
        }
    };
    public static final int a = Integer.MIN_VALUE;
    public static final int b = 1;
    public static final int c = 0;
    public static final int d = 0;
    public static final int e = 1;
    public static final int f = 2;
    public static final int g = 3;
    private static final String r = "LightStatus";
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;

    public LightStatus() {
    }

    public LightStatus(int i) {
        a(i);
    }

    public void a(int i) {
        if (i == Integer.MIN_VALUE) {
            a("setStatus lightStatusValue == INVALID_COMPOSITE_STATUS");
            return;
        }
        this.h = i & 3;
        this.i = (i >> 2) & 3;
        this.j = (i >> 4) & 3;
        this.k = (i >> 6) & 3;
        this.l = (i >> 8) & 3;
        this.o = (i >> 10) & 3;
        this.m = (i >> 12) & 3;
        this.n = (i >> 14) & 3;
        this.q = (i >> 16) & 3;
        this.p = (i >> 18) & 3;
    }

    private static void a(String str) {
        Log.w(r, str);
    }

    public int a() {
        return this.h;
    }

    public int b() {
        return this.i;
    }

    public int c() {
        return this.j;
    }

    public int d() {
        return this.k;
    }

    public int e() {
        return this.l;
    }

    public int f() {
        return this.m;
    }

    public int g() {
        return this.n;
    }

    public void b(int i) {
        this.h = i;
    }

    public void c(int i) {
        this.i = i;
    }

    public void d(int i) {
        this.j = i;
    }

    public void e(int i) {
        this.k = i;
    }

    public void f(int i) {
        this.l = i;
    }

    public void g(int i) {
        this.m = i;
    }

    public void h(int i) {
        this.n = i;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.h);
        parcel.writeInt(this.i);
        parcel.writeInt(this.j);
        parcel.writeInt(this.k);
        parcel.writeInt(this.l);
        parcel.writeInt(this.m);
        parcel.writeInt(this.n);
        parcel.writeInt(this.o);
        parcel.writeInt(this.p);
        parcel.writeInt(this.q);
    }

    public String toString() {
        return "directionL=" + this.h + ",directionR=" + this.i + ",fogFront=" + this.j + ",fogRea=" + this.k + ",mainBeam=" + this.l + ",sideLight=" + this.m + ",ebdLamp" + this.n + ",dayLight=" + this.q;
    }
}
