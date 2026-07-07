package ecarx.vehicleconfig;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class TPMSStatus implements Parcelable {
    public static final Parcelable.Creator<TPMSStatus> CREATOR = new Parcelable.Creator<TPMSStatus>() { // from class: ecarx.vehicleconfig.TPMSStatus.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TPMSStatus[] newArray(int i) {
            return new TPMSStatus[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TPMSStatus createFromParcel(Parcel parcel) {
            TPMSStatus tPMSStatus = new TPMSStatus();
            tPMSStatus.c = parcel.readInt();
            tPMSStatus.e = parcel.readInt();
            tPMSStatus.g = parcel.readInt();
            tPMSStatus.i = parcel.readInt();
            tPMSStatus.k = parcel.readFloat();
            tPMSStatus.n = parcel.readFloat();
            tPMSStatus.q = parcel.readFloat();
            tPMSStatus.t = parcel.readFloat();
            tPMSStatus.d = (tPMSStatus.c * 1.8f) + 32.0f;
            tPMSStatus.f = (tPMSStatus.e * 1.8f) + 32.0f;
            tPMSStatus.h = (tPMSStatus.g * 1.8f) + 32.0f;
            tPMSStatus.j = (tPMSStatus.i * 1.8f) + 32.0f;
            tPMSStatus.l = tPMSStatus.k * 0.01f;
            tPMSStatus.m = tPMSStatus.k * 6.895f;
            tPMSStatus.o = tPMSStatus.n * 0.01f;
            tPMSStatus.p = tPMSStatus.n * 6.895f;
            tPMSStatus.r = tPMSStatus.q * 0.01f;
            tPMSStatus.s = tPMSStatus.q * 6.895f;
            tPMSStatus.u = tPMSStatus.t * 0.01f;
            tPMSStatus.v = tPMSStatus.t * 6.895f;
            return tPMSStatus;
        }
    };
    public static final int a = 195;
    public static final float b = 701.25f;
    public int c = Integer.MIN_VALUE;
    public float d = Float.MIN_VALUE;
    public int e = Integer.MIN_VALUE;
    public float f = Float.MIN_VALUE;
    public int g = Integer.MIN_VALUE;
    public float h = Float.MIN_VALUE;
    public int i = Integer.MIN_VALUE;
    public float j = Float.MIN_VALUE;
    public float k = Float.MIN_VALUE;
    public float l = Float.MIN_VALUE;
    public float m = Float.MIN_VALUE;
    public float n = Float.MIN_VALUE;
    public float o = Float.MIN_VALUE;
    public float p = Float.MIN_VALUE;
    public float q = Float.MIN_VALUE;
    public float r = Float.MIN_VALUE;
    public float s = Float.MIN_VALUE;
    public float t = Float.MIN_VALUE;
    public float u = Float.MIN_VALUE;
    public float v = Float.MIN_VALUE;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.c);
        parcel.writeInt(this.e);
        parcel.writeInt(this.g);
        parcel.writeInt(this.i);
        parcel.writeFloat(this.k);
        parcel.writeFloat(this.n);
        parcel.writeFloat(this.q);
        parcel.writeFloat(this.t);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("TPMS Status:===============\n");
        stringBuffer.append("TempFL: " + this.c + "\n");
        stringBuffer.append("TempFR:" + this.e + "\n");
        stringBuffer.append("TempRL: " + this.g + "\n");
        stringBuffer.append("TempRR:" + this.i + "\n");
        stringBuffer.append("PressFL:" + this.k + "\n");
        stringBuffer.append("PressFR:" + this.n + "\n");
        stringBuffer.append("PressRL:" + this.q + "\n");
        stringBuffer.append("PressRR:" + this.t + "\n");
        return stringBuffer.toString();
    }
}
