package ecarx.displaysync;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class NaviInfo implements Parcelable {
    public static final Parcelable.Creator<NaviInfo> CREATOR = new Parcelable.Creator<NaviInfo>() { // from class: ecarx.displaysync.NaviInfo.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public NaviInfo[] newArray(int i) {
            return new NaviInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public NaviInfo createFromParcel(Parcel parcel) {
            NaviInfo naviInfo = new NaviInfo();
            naviInfo.d = parcel.readInt();
            naviInfo.e = parcel.readInt();
            naviInfo.f = parcel.readInt();
            naviInfo.c = parcel.readInt();
            return naviInfo;
        }
    };
    public static final int a = 1;
    public static final int b = 0;
    public int c;
    public int d;
    public int e;
    public int f;

    public NaviInfo() {
    }

    public NaviInfo(int i, int i2, int i3, int i4) {
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.c = i4;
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
        parcel.writeInt(this.c);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Navi Information :===============\n");
        stringBuffer.append("mTotalExit: " + this.d + "\n");
        stringBuffer.append("mExitPos: " + this.e + "\n");
        stringBuffer.append("mGPSDir:" + this.f + "\n");
        stringBuffer.append("mNaviStatus:" + this.c + "\n");
        return stringBuffer.toString();
    }
}
