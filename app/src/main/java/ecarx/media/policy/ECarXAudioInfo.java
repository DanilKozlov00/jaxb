package ecarx.media.policy;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class ECarXAudioInfo implements Parcelable, Cloneable {
    public static final Parcelable.Creator<ECarXAudioInfo> CREATOR = new Parcelable.Creator<ECarXAudioInfo>() { // from class: ecarx.media.policy.ECarXAudioInfo.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ECarXAudioInfo createFromParcel(Parcel parcel) {
            return new ECarXAudioInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ECarXAudioInfo[] newArray(int i) {
            return new ECarXAudioInfo[i];
        }
    };
    public static final int a = -1;
    public static final int b = -2;
    public static final int c = -1;
    public static final int d = 0;
    public static final int e = 0;
    private static final String u = "ECarXAudioInfo";
    public String f;
    public int g;
    public int h;
    public IECarXAudioPolicyNotifier i;
    public int j;
    public int k;
    public String l;
    public int m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;

    public ECarXAudioInfo(int i, String str, int i2, IECarXAudioPolicyNotifier iECarXAudioPolicyNotifier) {
        this.f = str;
        this.g = i;
        this.h = i2;
        this.i = iECarXAudioPolicyNotifier;
        this.j = 0;
        this.k = 0;
        this.l = null;
        this.m = -1;
        this.n = false;
        this.o = -2;
        this.p = -2;
        this.q = 0;
        this.r = -1;
        this.s = -1;
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e2) {
            Log.e(u, "ECarXAudioInfo clone CloneNotSupportedException:" + e2.toString());
            return null;
        }
    }

    public String a() {
        return this.f;
    }

    public int b() {
        return this.g;
    }

    public int c() {
        return this.h;
    }

    public IECarXAudioPolicyNotifier d() {
        return this.i;
    }

    public int e() {
        return this.k;
    }

    public String f() {
        return this.l;
    }

    public int g() {
        return this.m;
    }

    public boolean h() {
        return this.n;
    }

    public int i() {
        return this.p;
    }

    public int j() {
        return this.q;
    }

    public int k() {
        return this.s;
    }

    public int l() {
        return this.t;
    }

    public ECarXAudioInfo(Parcel parcel) {
        this.f = parcel.readString();
        this.g = parcel.readInt();
        this.h = parcel.readInt();
        this.j = parcel.readInt();
        this.k = parcel.readInt();
        this.l = parcel.readString();
        this.m = parcel.readInt();
        if (parcel.readInt() == 1) {
            this.n = true;
        } else {
            this.n = false;
        }
        this.o = parcel.readInt();
        this.p = parcel.readInt();
        this.q = parcel.readInt();
        this.s = parcel.readInt();
        this.t = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f);
        parcel.writeInt(this.g);
        parcel.writeInt(this.h);
        parcel.writeInt(this.j);
        parcel.writeInt(this.k);
        parcel.writeString(this.l);
        parcel.writeInt(this.m);
        if (this.n) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
        }
        parcel.writeInt(this.o);
        parcel.writeInt(this.p);
        parcel.writeInt(this.q);
        parcel.writeInt(this.s);
        parcel.writeInt(this.t);
    }
}
