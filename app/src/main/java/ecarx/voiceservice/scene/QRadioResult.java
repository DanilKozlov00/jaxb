package ecarx.voiceservice.scene;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class QRadioResult implements Parcelable {
    public static final Parcelable.Creator<QRadioResult> CREATOR = new Parcelable.Creator<QRadioResult>() { // from class: ecarx.voiceservice.scene.QRadioResult.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public QRadioResult[] newArray(int i) {
            return new QRadioResult[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public QRadioResult createFromParcel(Parcel parcel) {
            QRadioResult qRadioResult = new QRadioResult();
            qRadioResult.d = parcel.readString();
            qRadioResult.e = parcel.readString();
            qRadioResult.f = parcel.readString();
            qRadioResult.g = parcel.readInt();
            qRadioResult.h = parcel.readString();
            qRadioResult.i = parcel.readString();
            return qRadioResult;
        }
    };
    public static final int a = -1;
    public static final int b = 0;
    public static final int c = 1;
    public String d = "";
    public String e = "";
    public String f = "";
    public int g = -1;
    public String h = "";
    public String i = "";

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
        parcel.writeInt(this.g);
        parcel.writeString(this.h);
        parcel.writeString(this.i);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("========= QRadioResult ===== \n");
        stringBuffer.append("rawText: " + this.d + "\n");
        stringBuffer.append("name: " + this.e + "\n");
        stringBuffer.append("freq: " + this.f + "\n");
        stringBuffer.append("bandType: " + this.g + "\n");
        stringBuffer.append("category: " + this.h + "\n");
        stringBuffer.append("location: " + this.i + "\n");
        return stringBuffer.toString();
    }
}
