package ecarx.voiceservice.role;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class SpeakerRole implements Parcelable {
    public static final Parcelable.Creator<SpeakerRole> CREATOR = new Parcelable.Creator<SpeakerRole>() { // from class: ecarx.voiceservice.role.SpeakerRole.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SpeakerRole[] newArray(int i) {
            return new SpeakerRole[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SpeakerRole createFromParcel(Parcel parcel) {
            SpeakerRole speakerRole = new SpeakerRole();
            speakerRole.a = parcel.readInt();
            speakerRole.b = parcel.readString();
            return speakerRole;
        }
    };
    private int a;
    private String b;

    public SpeakerRole() {
    }

    public SpeakerRole(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeString(this.b);
    }

    public String toString() {
        return "SpeakerRole id = " + this.a + " name = " + this.b;
    }
}
