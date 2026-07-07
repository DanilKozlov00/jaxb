package ecarx.canbus;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class WindowStatus implements Parcelable {
    public static final Parcelable.Creator<WindowStatus> CREATOR = new Parcelable.Creator<WindowStatus>() { // from class: ecarx.canbus.WindowStatus.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WindowStatus[] newArray(int i) {
            return new WindowStatus[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WindowStatus createFromParcel(Parcel parcel) {
            WindowStatus windowStatus = new WindowStatus();
            windowStatus.c = parcel.readInt();
            windowStatus.d = parcel.readInt();
            windowStatus.e = parcel.readInt();
            windowStatus.f = parcel.readInt();
            windowStatus.g = parcel.readInt();
            return windowStatus;
        }
    };
    public static final int a = 0;
    public static final int b = 1;
    private static final String h = "WindowStatus";
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;

    public WindowStatus() {
    }

    public WindowStatus(int i) {
        a(i);
    }

    public void a(int i) {
        a("setStatus " + i);
        this.c = i & 3;
        this.d = (i >> 2) & 3;
        this.e = (i >> 4) & 3;
        this.f = (i >> 6) & 3;
        this.g = (i >> 8) & 3;
        a("setStatus int " + toString());
    }

    private static void a(String str) {
        Log.d(h, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
        parcel.writeInt(this.g);
    }

    public String toString() {
        return "mFLWindow=" + this.c + ",mFRWindow=" + this.d + ",mRLWindow=" + this.e + ",mRRWindow=" + this.f + ",mSRWindow=" + this.g;
    }
}
