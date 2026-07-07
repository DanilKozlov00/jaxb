package ecarx.vehicleconfig;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class WarnItem implements Parcelable {
    public static final Parcelable.Creator<WarnItem> CREATOR = new Parcelable.Creator<WarnItem>() { // from class: ecarx.vehicleconfig.WarnItem.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WarnItem[] newArray(int i) {
            return new WarnItem[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WarnItem createFromParcel(Parcel parcel) {
            WarnItem warnItem = new WarnItem();
            warnItem.d = parcel.readInt();
            warnItem.e = parcel.readInt();
            warnItem.f = parcel.readInt();
            warnItem.g = parcel.readInt();
            return warnItem;
        }
    };
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 1;
    public int d;
    public int e;
    public int f;
    public int g;

    public WarnItem() {
        this.d = Integer.MIN_VALUE;
        this.e = Integer.MIN_VALUE;
        this.f = Integer.MIN_VALUE;
        this.g = 1;
    }

    public WarnItem(int i, int i2, int i3) {
        this.d = Integer.MIN_VALUE;
        this.e = Integer.MIN_VALUE;
        this.f = Integer.MIN_VALUE;
        this.g = 1;
        this.d = i;
        this.e = i2;
        this.f = i3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
        parcel.writeInt(this.g);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof WarnItem)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        WarnItem warnItem = (WarnItem) obj;
        return this.f == warnItem.f && this.d == warnItem.d && this.e == warnItem.e;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Warning Information :===============\n");
        stringBuffer.append("mMainCategory: " + this.d + "\n");
        stringBuffer.append("mSubCategory: " + this.e + "\n");
        stringBuffer.append("mId:" + this.f + "\n");
        stringBuffer.append("mStatus:" + this.g + "\n");
        return stringBuffer.toString();
    }
}
