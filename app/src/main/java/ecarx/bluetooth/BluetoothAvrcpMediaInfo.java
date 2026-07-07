package ecarx.bluetooth;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class BluetoothAvrcpMediaInfo implements Parcelable {
    public static final Parcelable.Creator<BluetoothAvrcpMediaInfo> CREATOR = new Parcelable.Creator<BluetoothAvrcpMediaInfo>() { // from class: ecarx.bluetooth.BluetoothAvrcpMediaInfo.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BluetoothAvrcpMediaInfo createFromParcel(Parcel parcel) {
            return new BluetoothAvrcpMediaInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BluetoothAvrcpMediaInfo[] newArray(int i) {
            return new BluetoothAvrcpMediaInfo[i];
        }
    };
    public String a;
    public String b;
    public String c;
    public long d;
    public long e;

    public BluetoothAvrcpMediaInfo() {
        this.d = 0L;
        this.e = 0L;
    }

    public BluetoothAvrcpMediaInfo(Parcel parcel) {
        this.d = 0L;
        this.e = 0L;
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readLong();
        this.e = parcel.readLong();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a == null ? "" : this.a);
        parcel.writeString(this.b == null ? "" : this.b);
        parcel.writeString(this.c == null ? "" : this.c);
        parcel.writeLong(this.d);
        parcel.writeLong(this.e);
    }
}
