package ecarx.voiceservice.scene;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class QChatResult implements Parcelable {
    public static final Parcelable.Creator<QChatResult> CREATOR = new Parcelable.Creator<QChatResult>() { // from class: ecarx.voiceservice.scene.QChatResult.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public QChatResult[] newArray(int i) {
            return new QChatResult[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public QChatResult createFromParcel(Parcel parcel) {
            QChatResult qChatResult = new QChatResult();
            qChatResult.h = parcel.readString();
            qChatResult.i = parcel.readString();
            qChatResult.j = parcel.readString();
            qChatResult.k = parcel.readString();
            qChatResult.l = parcel.readInt();
            qChatResult.m = parcel.readString();
            qChatResult.n = parcel.readString();
            qChatResult.o = parcel.readString();
            parcel.readByteArray(qChatResult.p);
            return qChatResult;
        }
    };
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = -1;
    public static final int d = 0;
    public static final int e = 1;
    public static final int f = 2;
    public static final int g = 3;
    public String h = "";
    public String i = "";
    public String j = "";
    public String k = "";
    public int l = -1;
    public String m = "";
    public String n = "";
    public String o = "";
    public byte[] p = new byte[128];

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.h);
        parcel.writeString(this.i);
        parcel.writeString(this.j);
        parcel.writeString(this.k);
        parcel.writeInt(this.l);
        parcel.writeString(this.m);
        parcel.writeString(this.n);
        parcel.writeString(this.o);
        parcel.writeByteArray(this.p);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("========= QChatResult ===== \n");
        stringBuffer.append("id: " + this.h + "\n");
        stringBuffer.append("name: " + this.i + "\n");
        stringBuffer.append("originalname: " + this.j + "\n");
        stringBuffer.append("sex: " + this.k + "\n");
        stringBuffer.append("age: " + this.l + "\n");
        stringBuffer.append("address: " + this.m + "\n");
        stringBuffer.append("rawText: " + this.n + "\n");
        stringBuffer.append("context: " + this.o + "\n");
        return stringBuffer.toString();
    }
}
