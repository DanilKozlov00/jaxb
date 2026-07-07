package ecarx.usbhost;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class UsbDevice implements Parcelable {
    public static final Parcelable.Creator<UsbDevice> CREATOR = new Parcelable.Creator<UsbDevice>() { // from class: ecarx.usbhost.UsbDevice.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public UsbDevice createFromParcel(Parcel parcel) {
            return new UsbDevice(parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readParcelableArray(UsbInterface.class.getClassLoader()));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public UsbDevice[] newArray(int i) {
            return new UsbDevice[i];
        }
    };
    private static final String a = "UsbDevice";
    private final String b;
    private final int c;
    private final int d;
    private final int e;
    private final int f;
    private final int g;
    private final Parcelable[] h;

    private static native int native_get_device_id(String str);

    private static native String native_get_device_name(int i);

    public UsbDevice(String str, int i, int i2, int i3, int i4, int i5, Parcelable[] parcelableArr) {
        this.b = str;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = parcelableArr;
    }

    public String a() {
        return this.b;
    }

    public int b() {
        return a(this.b);
    }

    public int c() {
        return this.c;
    }

    public int d() {
        return this.d;
    }

    public int e() {
        return this.e;
    }

    public int f() {
        return this.f;
    }

    public int g() {
        return this.g;
    }

    public int h() {
        return this.h.length;
    }

    public UsbInterface a(int i) {
        return (UsbInterface) this.h[i];
    }

    public boolean equals(Object obj) {
        if (obj instanceof UsbDevice) {
            return ((UsbDevice) obj).b.equals(this.b);
        }
        if (obj instanceof String) {
            return ((String) obj).equals(this.b);
        }
        return false;
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    public String toString() {
        return "UsbDevice[mName=" + this.b + ",mVendorId=" + this.c + ",mProductId=" + this.d + ",mClass=" + this.e + ",mSubclass=" + this.f + ",mProtocol=" + this.g + ",mInterfaces=" + Arrays.toString(this.h) + "]";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
        parcel.writeInt(this.g);
        parcel.writeParcelableArray(this.h, 0);
    }

    public static int a(String str) {
        return native_get_device_id(str);
    }

    public static String b(int i) {
        return native_get_device_name(i);
    }
}
