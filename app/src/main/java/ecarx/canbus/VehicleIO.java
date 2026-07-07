package ecarx.canbus;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class VehicleIO implements Parcelable {
    public static final Parcelable.Creator<VehicleIO> CREATOR = new Parcelable.Creator<VehicleIO>() { // from class: ecarx.canbus.VehicleIO.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public VehicleIO[] newArray(int i) {
            return new VehicleIO[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public VehicleIO createFromParcel(Parcel parcel) {
            VehicleIO vehicleIO = new VehicleIO();
            vehicleIO.a = parcel.readInt() == 1;
            vehicleIO.b = parcel.readInt() == 1;
            vehicleIO.c = parcel.readInt() == 1;
            return vehicleIO;
        }
    };
    public boolean a;
    public boolean b;
    public boolean c;

    public VehicleIO() {
    }

    public VehicleIO(int i) {
        a(i);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a ? 1 : 0);
        parcel.writeInt(this.b ? 1 : 0);
        parcel.writeInt(this.c ? 1 : 0);
    }

    public void a(int i) {
        this.a = 1 == (i & 1);
        this.b = 1 == ((i >> 1) & 1);
        this.c = 1 == ((i >> 2) & 1);
    }

    public String toString() {
        return "ParkDetectOn=" + this.a + ",ReverseDetectOn" + this.b + ",AVINDetectOn=" + this.c;
    }
}
