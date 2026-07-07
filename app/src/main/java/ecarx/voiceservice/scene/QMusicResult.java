package ecarx.voiceservice.scene;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class QMusicResult implements Parcelable {
    public static final int A = 9;
    public static final int B = 10;
    public static final Parcelable.Creator<QMusicResult> CREATOR = new Parcelable.Creator<QMusicResult>() { // from class: ecarx.voiceservice.scene.QMusicResult.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public QMusicResult[] newArray(int i2) {
            return new QMusicResult[i2];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public QMusicResult createFromParcel(Parcel parcel) {
            QMusicResult qMusicResult = new QMusicResult();
            qMusicResult.C = parcel.readInt();
            qMusicResult.E = parcel.readString();
            qMusicResult.D = parcel.readString();
            qMusicResult.F = parcel.readInt();
            qMusicResult.G = parcel.readString();
            qMusicResult.H = parcel.readString();
            qMusicResult.I = parcel.readInt();
            return qMusicResult;
        }
    };
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 2;
    public static final int d = -1;
    public static final int e = 0;
    public static final int f = 1;
    public static final int g = -1;
    public static final int h = 0;
    public static final int i = 1;
    public static final int j = 2;
    public static final int k = 3;

    @Deprecated
    public static final int l = 4;
    public static final int m = 4;
    public static final int n = 5;
    public static final int o = 6;
    public static final int p = 7;
    public static final int q = -1;
    public static final int r = 0;
    public static final int s = 1;
    public static final int t = 2;
    public static final int u = 3;
    public static final int v = 4;
    public static final int w = 5;
    public static final int x = 6;
    public static final int y = 7;
    public static final int z = 8;
    public int C = 1;
    public String D = "";
    public String E = "";
    public int F = -1;
    public String G = "";
    public String H = "";
    public int I = -1;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.C);
        parcel.writeString(this.E);
        parcel.writeString(this.D);
        parcel.writeInt(this.F);
        parcel.writeString(this.G);
        parcel.writeString(this.H);
        parcel.writeInt(this.I);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("========= QMusicResult ===== \n");
        stringBuffer.append("operation: " + this.C + "\n");
        stringBuffer.append("rawText: " + this.D + "\n");
        stringBuffer.append("song: " + this.E + "\n");
        stringBuffer.append("artist: " + this.G + "\n");
        stringBuffer.append("album: " + this.H + "\n");
        stringBuffer.append("category: " + this.I + "\n");
        stringBuffer.append("sourceType: " + this.F + "\n");
        return stringBuffer.toString();
    }
}
