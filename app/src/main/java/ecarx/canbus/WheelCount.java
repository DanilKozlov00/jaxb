package ecarx.canbus;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class WheelCount implements Parcelable {
    public static final Parcelable.Creator<WheelCount> CREATOR = new Parcelable.Creator<WheelCount>() { // from class: ecarx.canbus.WheelCount.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WheelCount[] newArray(int i) {
            return new WheelCount[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WheelCount createFromParcel(Parcel parcel) {
            WheelCount wheelCount = new WheelCount();
            wheelCount.b = parcel.readInt();
            wheelCount.c = parcel.readInt();
            return wheelCount;
        }
    };
    public static final int a = Integer.MIN_VALUE;
    public int b;
    public int c;

    public WheelCount(int i, int i2) {
        this.b = i;
        this.c = i2;
    }

    public WheelCount() {
    }

    public void a(int i, int i2) {
        this.b = i;
        this.c = i2;
    }

    public int a() {
        return this.b;
    }

    public int b() {
        return this.c;
    }

    public void a(int i) {
        this.b = i;
    }

    public void b(int i) {
        this.c = i;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
    }

    public String toString() {
        return "rightWheelCount=" + this.b + " leftWheelCount=" + this.c;
    }
}
