package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class TimeIndicationValues {
    public static final int TIME_24H = 1;
    public static final int TIME_AM_PM = 0;

    public static final String toString(int o) {
        if (o == 0) {
            return "TIME_AM_PM";
        }
        if (o == 1) {
            return "TIME_24H";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("TIME_AM_PM");
        if ((o & 1) == 1) {
            list.add("TIME_24H");
            flipped = 0 | 1;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
