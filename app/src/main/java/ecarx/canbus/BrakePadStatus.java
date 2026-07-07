package ecarx.canbus;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class BrakePadStatus implements Parcelable {
    public static final Parcelable.Creator<BrakePadStatus> CREATOR = new Parcelable.Creator<BrakePadStatus>() { // from class: ecarx.canbus.BrakePadStatus.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BrakePadStatus[] newArray(int i) {
            return new BrakePadStatus[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BrakePadStatus createFromParcel(Parcel parcel) {
            BrakePadStatus brakePadStatus = new BrakePadStatus();
            brakePadStatus.a = parcel.readInt();
            brakePadStatus.b = parcel.readInt();
            return brakePadStatus;
        }
    };
    public int a;
    public int b;

    public BrakePadStatus(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public BrakePadStatus() {
    }

    public int a() {
        return this.a;
    }

    public int b() {
        return this.b;
    }

    public void a(int i) {
        this.a = i;
    }

    public void b(int i) {
        this.b = i;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
    }

    public void a(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public String toString() {
        return "mFrontPadStatus=" + this.a + " mRearPadStatus=" + this.b;
    }
}
