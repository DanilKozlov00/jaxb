package ecarx.voiceservice.contact;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class ContactInfo implements Parcelable {
    public static final Parcelable.Creator<ContactInfo> CREATOR = new Parcelable.Creator<ContactInfo>() { // from class: ecarx.voiceservice.contact.ContactInfo.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ContactInfo[] newArray(int i) {
            return new ContactInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ContactInfo createFromParcel(Parcel parcel) {
            ContactInfo contactInfo = new ContactInfo();
            contactInfo.a = parcel.readString();
            contactInfo.b = parcel.readString();
            contactInfo.c = parcel.readString();
            contactInfo.d = parcel.readString();
            contactInfo.e = parcel.readString();
            contactInfo.f = parcel.readString();
            contactInfo.g = parcel.readString();
            return contactInfo;
        }
    };
    private String a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;

    public ContactInfo() {
    }

    public ContactInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        if (str != null) {
            this.a = str.replace("'", "");
        }
        if (str2 != null) {
            this.b = str2.replace("'", "");
        }
        if (str3 != null) {
            this.c = str3.replace("'", "");
        }
        if (str4 != null) {
            this.d = str4.replace("'", "");
        }
        if (str5 != null) {
            this.e = str5.replace("'", "");
        }
        if (str6 != null) {
            this.f = str6.replace("'", "");
        }
        if (str7 != null) {
            this.g = str7.replace("'", "");
        }
    }

    public void a(String str) {
        if (str != null) {
            this.a = str.replace("'", "");
        }
    }

    public void b(String str) {
        if (str != null) {
            this.b = str.replace("'", "");
        }
    }

    public void c(String str) {
        if (str != null) {
            this.c = str.replace("'", "");
        }
    }

    public void d(String str) {
        if (str != null) {
            this.d = str.replace("'", "");
        }
    }

    public void e(String str) {
        if (str != null) {
            this.e = str.replace("'", "");
        }
    }

    public void f(String str) {
        if (str != null) {
            this.f = str.replace("'", "");
        }
    }

    public void g(String str) {
        if (str != null) {
            this.g = str.replace("'", "");
        }
    }

    public String a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public String c() {
        return this.c;
    }

    public String d() {
        return this.d;
    }

    public String e() {
        return this.e;
    }

    public String f() {
        return this.f;
    }

    public String g() {
        return this.g;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
        parcel.writeString(this.g);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        if (this.a != null && !this.a.equals("")) {
            sb.append("'type':'" + this.a + "',");
        }
        if (this.b != null && !this.b.equals("")) {
            sb.append("'name':'" + this.b + "',");
        }
        if (this.c != null && !this.c.equals("")) {
            sb.append("'phoneNumber':'" + this.c + "',");
        }
        if (this.d != null && !this.d.equals("")) {
            sb.append("'headNumber':'" + this.d + "',");
        }
        if (this.e != null && !this.e.equals("")) {
            sb.append("'tailNumber':'" + this.e + "',");
        }
        if (this.f != null && !this.f.equals("")) {
            sb.append("'area':'" + this.f + "',");
        }
        if (this.g != null && !this.g.equals("")) {
            sb.append("'operator':'" + this.g + "',");
        }
        sb.deleteCharAt(sb.length() - 1);
        sb.append("},");
        return sb.toString();
    }
}
