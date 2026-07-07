package ecarx.diagnosis;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class DiagnosisStatus implements Parcelable {
    public static final Parcelable.Creator<DiagnosisStatus> CREATOR = new Parcelable.Creator<DiagnosisStatus>() { // from class: ecarx.diagnosis.DiagnosisStatus.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DiagnosisStatus[] newArray(int i) {
            return new DiagnosisStatus[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DiagnosisStatus createFromParcel(Parcel parcel) {
            DiagnosisStatus diagnosisStatus = new DiagnosisStatus();
            diagnosisStatus.a = parcel.readInt();
            diagnosisStatus.b = parcel.readInt();
            diagnosisStatus.c = parcel.readInt();
            diagnosisStatus.d = parcel.readInt();
            diagnosisStatus.e = parcel.readInt();
            diagnosisStatus.f = parcel.readInt();
            diagnosisStatus.g = parcel.readInt();
            diagnosisStatus.i = parcel.readInt();
            diagnosisStatus.j = parcel.readInt();
            diagnosisStatus.k = parcel.readInt();
            diagnosisStatus.l = parcel.readInt();
            diagnosisStatus.m = parcel.readInt();
            diagnosisStatus.n = parcel.readInt();
            diagnosisStatus.o = parcel.readInt();
            diagnosisStatus.p = parcel.readInt();
            diagnosisStatus.q = parcel.readInt();
            diagnosisStatus.r = parcel.readInt();
            diagnosisStatus.s = parcel.readInt();
            diagnosisStatus.t = parcel.readInt();
            diagnosisStatus.u = parcel.readInt();
            diagnosisStatus.v = parcel.readInt();
            diagnosisStatus.w = parcel.readInt();
            diagnosisStatus.x = parcel.readInt();
            diagnosisStatus.h = parcel.readInt();
            return diagnosisStatus;
        }
    };
    public int a = -1;
    public int b = -1;
    public int c = -1;
    public int d = -1;
    public int e = -1;
    public int f = -1;
    public int g = -1;
    public int h = -1;
    public int i = -1;
    public int j = -1;
    public int k = -1;
    public int l = -1;
    public int m = -1;
    public int n = -1;
    public int o = -1;
    public int p = -1;
    public int q = -1;
    public int r = 65535;
    public int s = 65535;
    public int t = -1;
    public int u = -1;
    public int v = -1;
    public int w = -1;
    public int x = -1;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
        parcel.writeInt(this.g);
        parcel.writeInt(this.i);
        parcel.writeInt(this.j);
        parcel.writeInt(this.k);
        parcel.writeInt(this.l);
        parcel.writeInt(this.m);
        parcel.writeInt(this.n);
        parcel.writeInt(this.o);
        parcel.writeInt(this.p);
        parcel.writeInt(this.q);
        parcel.writeInt(this.r);
        parcel.writeInt(this.s);
        parcel.writeInt(this.t);
        parcel.writeInt(this.u);
        parcel.writeInt(this.v);
        parcel.writeInt(this.w);
        parcel.writeInt(this.x);
        parcel.writeInt(this.h);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("----------------------------------------------\n");
        stringBuffer.append("turnAntennaState: " + this.a + "\n");
        stringBuffer.append("mainGpsAntennaState: " + this.b + "\n");
        stringBuffer.append("tboxGpsAntennaState: " + this.c + "\n");
        stringBuffer.append("canbusState: " + this.d + "\n");
        stringBuffer.append("tboxSpeakerState: " + this.e + "\n");
        stringBuffer.append("tboxMicState: " + this.f + "\n");
        stringBuffer.append("tbox3GAntennaState: " + this.g + "\n");
        stringBuffer.append("mainSpeakerState: " + this.h + "\n");
        stringBuffer.append("mainSpeakerLFState: " + this.i + "\n");
        stringBuffer.append("mainSpeakerLRState: " + this.j + "\n");
        stringBuffer.append("mainSpeakerRFState: " + this.k + "\n");
        stringBuffer.append("mainSpeakerRRState: " + this.l + "\n");
        stringBuffer.append("linbusState: " + this.m + "\n");
        stringBuffer.append("mcuInternalWatchdog: " + this.n + "\n");
        stringBuffer.append("mainDABAntennaState: " + this.o + "\n");
        stringBuffer.append("mainMic1State: " + this.p + "\n");
        stringBuffer.append("mainMic2State: " + this.q + "\n");
        stringBuffer.append("lcdTemperature: " + this.r + "\n");
        stringBuffer.append("mainBoardTemperature: " + this.s + "\n");
        stringBuffer.append("mpuUsbState: " + this.t + "\n");
        stringBuffer.append("mpuUsb1State: " + this.u + "\n");
        stringBuffer.append("mpuUsb2State: " + this.v + "\n");
        stringBuffer.append("mpuUsb3State: " + this.w + "\n");
        stringBuffer.append("mpuUsb4State: " + this.x + "\n");
        return stringBuffer.toString();
    }
}
