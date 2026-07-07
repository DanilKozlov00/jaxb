package ecarx.vehicleconfig;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public final class HealthStatus implements Parcelable {
    public static final Parcelable.Creator<HealthStatus> CREATOR = new Parcelable.Creator<HealthStatus>() { // from class: ecarx.vehicleconfig.HealthStatus.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public HealthStatus[] newArray(int i) {
            return new HealthStatus[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public HealthStatus createFromParcel(Parcel parcel) {
            HealthStatus healthStatus = new HealthStatus();
            healthStatus.b = parcel.readInt();
            healthStatus.a = parcel.readInt();
            healthStatus.e = parcel.readLong();
            healthStatus.f = parcel.readLong();
            healthStatus.c = parcel.readLong();
            healthStatus.d = parcel.readLong();
            return healthStatus;
        }
    };
    public int b = Integer.MIN_VALUE;
    public int a = Integer.MIN_VALUE;
    public long c = Long.MIN_VALUE;
    public long e = Long.MIN_VALUE;
    public long d = Long.MIN_VALUE;
    public long f = Long.MIN_VALUE;

    public Calendar a() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(this.c);
        return calendar;
    }

    public Calendar b() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(this.d);
        return calendar;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.b);
        parcel.writeInt(this.a);
        parcel.writeLong(this.e);
        parcel.writeLong(this.f);
        parcel.writeLong(this.c);
        parcel.writeLong(this.d);
    }

    public String toString() {
        return "RemainODO=" + this.b + ",RemainTime=" + this.a;
    }
}
