package ecarx.voiceservice.contact;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class ChatContactInfo implements Parcelable {
    public static final Parcelable.Creator<ChatContactInfo> CREATOR = new Parcelable.Creator<ChatContactInfo>() { // from class: ecarx.voiceservice.contact.ChatContactInfo.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChatContactInfo[] newArray(int i) {
            return new ChatContactInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChatContactInfo createFromParcel(Parcel parcel) {
            ChatContactInfo chatContactInfo = new ChatContactInfo();
            chatContactInfo.a = parcel.readString();
            chatContactInfo.b = parcel.readString();
            chatContactInfo.c = parcel.readString();
            chatContactInfo.d = parcel.readString();
            chatContactInfo.e = parcel.readInt();
            chatContactInfo.f = parcel.readString();
            return chatContactInfo;
        }
    };
    public String a;
    public String b;
    public String c;
    public String d;
    public int e;
    public String f;

    public ChatContactInfo() {
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = -1;
        this.f = "";
    }

    public ChatContactInfo(String str, String str2, String str3, String str4, int i, String str5) {
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = -1;
        this.f = "";
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.f = str5;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeInt(this.e);
        parcel.writeString(this.f);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        if (this.a != null && !this.a.equals("")) {
            sb.append("'id':'" + this.a + "',");
        }
        if (this.b != null && !this.b.equals("")) {
            sb.append("'name':'" + this.b + "',");
        }
        if (this.c != null && !this.c.equals("")) {
            sb.append("'nickName':'" + this.c + "',");
        }
        if (this.d != null && !this.d.equals("")) {
            sb.append("'sex':'" + this.d + "',");
        }
        sb.append("'age':'" + this.e + "',");
        if (this.f != null && !this.f.equals("")) {
            sb.append("'address':'" + this.f + "',");
        }
        sb.deleteCharAt(sb.length() - 1);
        sb.append("},");
        return sb.toString();
    }
}
