package ecarx.canbus;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class BatteryState implements Parcelable {
    public static final Parcelable.Creator<BatteryState> CREATOR = new Parcelable.Creator<BatteryState>() { // from class: ecarx.canbus.BatteryState.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BatteryState[] newArray(int i) {
            return new BatteryState[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BatteryState createFromParcel(Parcel parcel) {
            BatteryState batteryState = new BatteryState();
            batteryState.a = parcel.readInt();
            batteryState.b = parcel.readInt();
            return batteryState;
        }
    };
    public static final int c = Integer.MIN_VALUE;
    public int a;
    public int b;

    public BatteryState(int i, int i2) {
        a(i, i2);
    }

    public BatteryState() {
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
        return "mVoltageLevel=" + this.a + " mVoltageValue=" + this.b;
    }
}
