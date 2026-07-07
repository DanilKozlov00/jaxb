package ecarx.tbox;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class GPSInfoParcel implements Parcelable {
    public static final Parcelable.Creator<GPSInfoParcel> CREATOR = new Parcelable.Creator<GPSInfoParcel>() { // from class: ecarx.tbox.GPSInfoParcel.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public GPSInfoParcel[] newArray(int i) {
            return new GPSInfoParcel[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public GPSInfoParcel createFromParcel(Parcel parcel) {
            GPSInfoParcel gPSInfoParcel = new GPSInfoParcel();
            gPSInfoParcel.a = parcel.readLong();
            gPSInfoParcel.b = parcel.readDouble();
            gPSInfoParcel.c = parcel.readDouble();
            gPSInfoParcel.d = parcel.readDouble();
            gPSInfoParcel.e = parcel.readLong();
            return gPSInfoParcel;
        }
    };
    private static final String f = "TB_GPSInfoParcel";
    public long a;
    public double b;
    public double c;
    public double d;
    public long e;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.a);
        parcel.writeDouble(this.b);
        parcel.writeDouble(this.c);
        parcel.writeDouble(this.d);
        parcel.writeLong(this.e);
    }
}
