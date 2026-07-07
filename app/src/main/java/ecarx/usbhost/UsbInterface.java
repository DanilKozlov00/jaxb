package ecarx.usbhost;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class UsbInterface implements Parcelable {
    public static final Parcelable.Creator<UsbInterface> CREATOR = new Parcelable.Creator<UsbInterface>() { // from class: ecarx.usbhost.UsbInterface.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public UsbInterface createFromParcel(Parcel parcel) {
            return new UsbInterface(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readParcelableArray(UsbEndpoint.class.getClassLoader()));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public UsbInterface[] newArray(int i) {
            return new UsbInterface[i];
        }
    };
    private final int a;
    private final int b;
    private final int c;
    private final int d;
    private final Parcelable[] e;

    public UsbInterface(int i, int i2, int i3, int i4, Parcelable[] parcelableArr) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = parcelableArr;
    }

    public int a() {
        return this.a;
    }

    public int b() {
        return this.b;
    }

    public int c() {
        return this.c;
    }

    public int d() {
        return this.d;
    }

    public int e() {
        return this.e.length;
    }

    public UsbEndpoint a(int i) {
        return (UsbEndpoint) this.e[i];
    }

    public String toString() {
        return "UsbInterface[mId=" + this.a + ",mClass=" + this.b + ",mSubclass=" + this.c + ",mProtocol=" + this.d + ",mEndpoints=" + this.e + "]";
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
        parcel.writeParcelableArray(this.e, 0);
    }
}
