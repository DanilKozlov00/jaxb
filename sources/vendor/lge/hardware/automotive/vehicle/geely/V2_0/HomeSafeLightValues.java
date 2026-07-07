package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class HomeSafeLightValues {
    public static final int HOMESAFE_30SEC = 1;
    public static final int HOMESAFE_60SEC = 2;
    public static final int HOMESAFE_90SEC = 3;
    public static final int HOMESAFE_OFF = 0;

    public static final String toString(int o) {
        if (o == 0) {
            return "HOMESAFE_OFF";
        }
        if (o == 1) {
            return "HOMESAFE_30SEC";
        }
        if (o == 2) {
            return "HOMESAFE_60SEC";
        }
        if (o == 3) {
            return "HOMESAFE_90SEC";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("HOMESAFE_OFF");
        if ((o & 1) == 1) {
            list.add("HOMESAFE_30SEC");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("HOMESAFE_60SEC");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("HOMESAFE_90SEC");
            flipped |= 3;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
