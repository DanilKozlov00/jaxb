package ecarx.canbus;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class WheelSpeed implements Parcelable {
    public static final Parcelable.Creator<WheelSpeed> CREATOR = new Parcelable.Creator<WheelSpeed>() { // from class: ecarx.canbus.WheelSpeed.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WheelSpeed[] newArray(int i) {
            return new WheelSpeed[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WheelSpeed createFromParcel(Parcel parcel) {
            WheelSpeed wheelSpeed = new WheelSpeed();
            wheelSpeed.b = parcel.readInt();
            wheelSpeed.c = parcel.readInt();
            return wheelSpeed;
        }
    };
    public static final int a = Integer.MIN_VALUE;
    public int b;
    public int c;

    public WheelSpeed() {
    }

    public WheelSpeed(int i, int i2) {
        this.b = i;
        this.c = i2;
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
        return "rightWheelSpeed=" + this.b + ",leftWheelSpeed=" + this.c;
    }
}
