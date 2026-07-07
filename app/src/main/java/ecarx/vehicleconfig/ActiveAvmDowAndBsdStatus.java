package ecarx.vehicleconfig;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class ActiveAvmDowAndBsdStatus implements Parcelable {
    public static final Parcelable.Creator<ActiveAvmDowAndBsdStatus> CREATOR = new Parcelable.Creator<ActiveAvmDowAndBsdStatus>() { // from class: ecarx.vehicleconfig.ActiveAvmDowAndBsdStatus.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ActiveAvmDowAndBsdStatus[] newArray(int i) {
            return new ActiveAvmDowAndBsdStatus[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ActiveAvmDowAndBsdStatus createFromParcel(Parcel parcel) {
            ActiveAvmDowAndBsdStatus activeAvmDowAndBsdStatus = new ActiveAvmDowAndBsdStatus();
            activeAvmDowAndBsdStatus.e = parcel.readInt();
            activeAvmDowAndBsdStatus.f = parcel.readInt();
            activeAvmDowAndBsdStatus.g = parcel.readInt();
            activeAvmDowAndBsdStatus.h = parcel.readInt();
            return activeAvmDowAndBsdStatus;
        }
    };
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 450;
    public static final int d = 451;
    public int e;
    public int f;
    public int g;
    public int h;

    public ActiveAvmDowAndBsdStatus() {
        this.e = 0;
        this.f = 0;
        this.g = 1;
        this.h = 1;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Door Lock Setting :===============\n");
        stringBuffer.append("mAvmDowEnable: " + this.e + "\n");
        stringBuffer.append("mDOWEnableStatus:" + this.f + "\n");
        stringBuffer.append("mAvmBsdEnable: " + this.g + "\n");
        stringBuffer.append("mAvmBsdEnableStatus:" + this.h + "\n");
        return stringBuffer.toString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
        parcel.writeInt(this.g);
        parcel.writeInt(this.h);
    }

    protected ActiveAvmDowAndBsdStatus(Parcel parcel) {
        this.e = 0;
        this.f = 0;
        this.g = 1;
        this.h = 1;
        this.e = parcel.readInt();
        this.f = parcel.readInt();
        this.g = parcel.readInt();
        this.h = parcel.readInt();
    }
}
