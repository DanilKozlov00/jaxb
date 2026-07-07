package vendor.lge.hardware.automotive.vehicle.common.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class ClockTimeFormat {
    public static final int TIME_12H_AM_PM = 2;
    public static final int TIME_24H = 1;

    public static final String toString(int o) {
        if (o == 1) {
            return "TIME_24H";
        }
        if (o == 2) {
            return "TIME_12H_AM_PM";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("TIME_24H");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("TIME_12H_AM_PM");
            flipped |= 2;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
