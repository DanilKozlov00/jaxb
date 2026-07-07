package ecarx.bluetooth;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class BluetoothCallLog implements Parcelable {
    public static final Parcelable.Creator<BluetoothCallLog> CREATOR = new Parcelable.Creator<BluetoothCallLog>() { // from class: ecarx.bluetooth.BluetoothCallLog.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BluetoothCallLog createFromParcel(Parcel parcel) {
            return new BluetoothCallLog(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BluetoothCallLog[] newArray(int i) {
            return new BluetoothCallLog[i];
        }
    };
    public static final int a = 1;
    public static final int b = 2;
    public static final int c = 3;
    public static final int d = 4;
    public int e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;

    public BluetoothCallLog() {
    }

    public BluetoothCallLog(Parcel parcel) {
        this.e = parcel.readInt();
        this.f = parcel.readString();
        this.g = parcel.readString();
        this.h = parcel.readString();
        this.i = parcel.readString();
        this.j = parcel.readString();
    }

    public void a(BluetoothCallLog bluetoothCallLog) {
        this.e = bluetoothCallLog.e;
        this.f = bluetoothCallLog.f;
        this.g = bluetoothCallLog.g;
        this.h = bluetoothCallLog.h;
        this.i = bluetoothCallLog.i;
        this.j = bluetoothCallLog.j;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.e);
        parcel.writeString(this.f == null ? "" : this.f);
        parcel.writeString(this.g == null ? "" : this.g);
        parcel.writeString(this.h == null ? "" : this.h);
        parcel.writeString(this.i == null ? "" : this.i);
        parcel.writeString(this.j == null ? "" : this.j);
    }
}
