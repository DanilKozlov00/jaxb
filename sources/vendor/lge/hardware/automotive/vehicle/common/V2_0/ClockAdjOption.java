package vendor.lge.hardware.automotive.vehicle.common.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class ClockAdjOption {
    public static final int AUTO_GPS = 2;
    public static final int AUTO_NAVI = 4;
    public static final int MANUALLY_GPS = 1;
    public static final int MANUALLY_NAVI = 3;

    public static final String toString(int o) {
        if (o == 1) {
            return "MANUALLY_GPS";
        }
        if (o == 2) {
            return "AUTO_GPS";
        }
        if (o == 3) {
            return "MANUALLY_NAVI";
        }
        if (o == 4) {
            return "AUTO_NAVI";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("MANUALLY_GPS");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("AUTO_GPS");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("MANUALLY_NAVI");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("AUTO_NAVI");
            flipped |= 4;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
