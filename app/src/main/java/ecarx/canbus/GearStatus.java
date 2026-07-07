package ecarx.canbus;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class GearStatus implements Parcelable {
    public static final Parcelable.Creator<GearStatus> CREATOR = new Parcelable.Creator<GearStatus>() { // from class: ecarx.canbus.GearStatus.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public GearStatus[] newArray(int i2) {
            return new GearStatus[i2];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public GearStatus createFromParcel(Parcel parcel) {
            GearStatus gearStatus = new GearStatus();
            gearStatus.q = parcel.readInt();
            gearStatus.r = parcel.readInt();
            return gearStatus;
        }
    };
    public static final int a = Integer.MIN_VALUE;
    public static final int b = 0;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    public static final int f = 4;
    public static final int g = 5;
    public static final int h = 6;
    public static final int i = 7;
    public static final int j = Integer.MIN_VALUE;
    public static final int k = 0;
    public static final int l = 1;
    public static final int m = 2;
    public static final int n = 3;
    public static final int o = 4;
    public static final int p = 5;
    public int q = Integer.MIN_VALUE;
    public int r = Integer.MIN_VALUE;

    public GearStatus() {
    }

    public GearStatus(int[] iArr) {
        a(iArr);
    }

    public void a(int[] iArr) {
        this.q = iArr[0];
        this.r = iArr[1];
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.q);
        parcel.writeInt(this.r);
    }

    public String toString() {
        return "gearPosition= " + b(this.q) + " gearSelectorMode=" + a(this.r);
    }

    public static String a(int i2) {
        switch (i2) {
            case Integer.MIN_VALUE:
                return String.valueOf(i2) + " - GEAR_UNKNOWN";
            case 0:
                return String.valueOf(i2) + " - GEAR_SELECTOR_ECONOMY";
            case 1:
                return String.valueOf(i2) + " - GEAR_SELECTOR_MANUAL";
            case 2:
                return String.valueOf(i2) + " - GEAR_SELECTOR_SPORTS";
            case 3:
                return String.valueOf(i2) + " - GEAR_SELECTOR_WINTER";
            case 4:
                return String.valueOf(i2) + " - GEAR_SELECTOR_AUTOMATIC";
            case 5:
                return String.valueOf(i2) + " - GEAR_SELECTOR_ERROR";
            default:
                return "toStrGearPosition : " + String.valueOf(i2);
        }
    }

    public static String b(int i2) {
        switch (i2) {
            case Integer.MIN_VALUE:
                return String.valueOf(i2) + " - GEAR_SELECTOR_UNKNOWN";
            case 0:
                return String.valueOf(i2) + " - GEAR_NULL";
            case 1:
                return String.valueOf(i2) + " - GEAR_SHIFT_IN_PROGRESS";
            case 2:
                return String.valueOf(i2) + " - GEAR_DRIVE";
            case 3:
                return String.valueOf(i2) + " - GEAR_NEUTRAL";
            case 4:
                return String.valueOf(i2) + " - GEAR_REVERSE";
            case 5:
                return String.valueOf(i2) + " - GEAR_PARK";
            case 6:
                return String.valueOf(i2) + " - GEAR_LOW";
            case 7:
                return String.valueOf(i2) + " - GEAR_SWITCHING";
            default:
                return "toStrGearSelectorMode : " + String.valueOf(i2);
        }
    }
}
