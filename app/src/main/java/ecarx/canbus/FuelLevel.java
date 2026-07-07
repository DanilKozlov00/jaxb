package ecarx.canbus;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class FuelLevel implements Parcelable {
    public static final Parcelable.Creator<FuelLevel> CREATOR = new Parcelable.Creator<FuelLevel>() { // from class: ecarx.canbus.FuelLevel.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public FuelLevel[] newArray(int i) {
            return new FuelLevel[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public FuelLevel createFromParcel(Parcel parcel) {
            FuelLevel fuelLevel = new FuelLevel();
            fuelLevel.b = parcel.readInt();
            fuelLevel.c = parcel.readInt();
            fuelLevel.d = parcel.readFloat();
            return fuelLevel;
        }
    };
    public static final int a = Integer.MIN_VALUE;
    public int b = Integer.MIN_VALUE;
    public int c = Integer.MIN_VALUE;
    public float d = -2.1474836E9f;

    public FuelLevel(int i, int i2, float f) {
        a(this.b, this.c, f);
    }

    public FuelLevel() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        parcel.writeFloat(this.d);
    }

    public void a(int i, int i2, float f) {
        this.b = i;
        this.c = i2;
        this.d = f;
    }

    public String toString() {
        return "mCapacity=" + this.b + " mRemain=" + this.c + " mPercentage=" + this.d;
    }
}
