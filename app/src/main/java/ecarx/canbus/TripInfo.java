package ecarx.canbus;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class TripInfo implements Parcelable {
    public static final Parcelable.Creator<TripInfo> CREATOR = new Parcelable.Creator<TripInfo>() { // from class: ecarx.canbus.TripInfo.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TripInfo[] newArray(int i) {
            return new TripInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TripInfo createFromParcel(Parcel parcel) {
            TripInfo tripInfo = new TripInfo();
            tripInfo.a = parcel.readInt();
            tripInfo.b = parcel.readInt();
            tripInfo.c = parcel.readInt();
            return tripInfo;
        }
    };
    private static final String d = "TripInfo";
    public int a;
    public int b;
    public int c;

    public TripInfo() {
    }

    public TripInfo(int[] iArr) {
        a(iArr);
    }

    public void a(int[] iArr) {
        a("setStatus " + iArr);
        this.a = iArr[0] / iArr[1];
        this.b = iArr[2] / iArr[3];
        this.c = iArr[4] / iArr[5];
        a("setStatus int " + toString());
    }

    private static void a(String str) {
        Log.d(d, str);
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
    }

    public String toString() {
        return "mAvergeSpeed=" + this.a + ",mCurrentODO=" + this.b + ",mAverageFuelCons=" + this.c;
    }
}
