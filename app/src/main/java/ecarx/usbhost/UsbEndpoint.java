package ecarx.usbhost;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class UsbEndpoint implements Parcelable {
    public static final Parcelable.Creator<UsbEndpoint> CREATOR = new Parcelable.Creator<UsbEndpoint>() { // from class: ecarx.usbhost.UsbEndpoint.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public UsbEndpoint createFromParcel(Parcel parcel) {
            return new UsbEndpoint(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public UsbEndpoint[] newArray(int i) {
            return new UsbEndpoint[i];
        }
    };
    private final int a;
    private final int b;
    private final int c;
    private final int d;

    public UsbEndpoint(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public int a() {
        return this.a;
    }

    public int b() {
        return this.a & 15;
    }

    public int c() {
        return this.a & 128;
    }

    public int d() {
        return this.b;
    }

    public int e() {
        return this.b & 3;
    }

    public int f() {
        return this.c;
    }

    public int g() {
        return this.d;
    }

    public String toString() {
        return "UsbEndpoint[mAddress=" + this.a + ",mAttributes=" + this.b + ",mMaxPacketSize=" + this.c + ",mInterval=" + this.d + "]";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
    }
}
