package ecarx.canbus;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class Seatbelt implements Parcelable {
    public static final Parcelable.Creator<Seatbelt> CREATOR = new Parcelable.Creator<Seatbelt>() { // from class: ecarx.canbus.Seatbelt.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Seatbelt[] newArray(int i) {
            return new Seatbelt[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Seatbelt createFromParcel(Parcel parcel) {
            Seatbelt seatbelt = new Seatbelt();
            seatbelt.a = parcel.readInt() == 1;
            seatbelt.b = parcel.readInt() == 1;
            seatbelt.c = parcel.readInt() == 1;
            seatbelt.e = parcel.readInt() == 1;
            seatbelt.d = parcel.readInt() == 1;
            return seatbelt;
        }
    };
    private static final int f = 1;
    private static final int g = 2;
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;

    public Seatbelt() {
    }

    public Seatbelt(int i) {
        a(i);
    }

    public void a(int i) {
        this.a = 2 == (i & 3);
        this.b = 2 == ((i >> 2) & 3);
        this.c = 2 == ((i >> 10) & 3);
        this.e = 2 == ((i >> 12) & 3);
        this.d = 2 == ((i >> 14) & 3);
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
        parcel.writeInt(this.e ? 1 : 0);
        parcel.writeInt(this.d ? 1 : 0);
    }

    public String toString() {
        return "driverSeatbeltOn=" + this.a + " frontPassengerSeatbeltOn=" + this.b + " rearLeftPassengerSeatbeltOn=" + this.c + " rearMiddlePassengerSeatbeltOn=" + this.e + " rearRightPassengerSeatbeltOn=" + this.d;
    }
}
