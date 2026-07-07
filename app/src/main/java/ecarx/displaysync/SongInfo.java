package ecarx.displaysync;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class SongInfo implements Parcelable {
    public static final Parcelable.Creator<SongInfo> CREATOR = new Parcelable.Creator<SongInfo>() { // from class: ecarx.displaysync.SongInfo.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SongInfo[] newArray(int i2) {
            return new SongInfo[i2];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SongInfo createFromParcel(Parcel parcel) {
            SongInfo songInfo = new SongInfo();
            songInfo.o = parcel.readInt();
            songInfo.p = parcel.readInt();
            songInfo.q = parcel.readInt();
            songInfo.r = parcel.readInt();
            return songInfo;
        }
    };
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 2;
    public static final int d = 3;
    public static final int e = 0;
    public static final int f = 1;
    public static final int g = 2;
    public static final int h = 3;
    public static final int i = 4;
    public static final int j = 0;
    public static final int k = 1;
    public static final int l = 2;
    public static final int m = 3;
    public static final int n = 4;
    public int o;
    public int p;
    public int q;
    public int r;

    public SongInfo() {
        this.o = 0;
        this.p = 0;
    }

    public SongInfo(int i2, int i3, int i4, int i5) {
        this.o = 0;
        this.p = 0;
        this.o = i2;
        this.p = i3;
        this.q = i4;
        this.r = i5;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.o);
        parcel.writeInt(this.p);
        parcel.writeInt(this.q);
        parcel.writeInt(this.r);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Song Info :===============\n");
        stringBuffer.append("mPlayType: " + this.o + "\n");
        stringBuffer.append("mFileType:" + this.p + "\n");
        stringBuffer.append("mTotalTime: " + this.q + "\n");
        stringBuffer.append("mCurrentTime:" + this.r + "\n");
        return stringBuffer.toString();
    }
}
