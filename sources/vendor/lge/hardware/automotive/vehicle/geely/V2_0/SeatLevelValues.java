package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class SeatLevelValues {
    public static final int SEAT_LEVEL_LVL1 = 1;
    public static final int SEAT_LEVEL_LVL2 = 2;
    public static final int SEAT_LEVEL_LVL3 = 3;
    public static final int SEAT_LEVEL_OFF = 0;

    public static final String toString(int o) {
        if (o == 0) {
            return "SEAT_LEVEL_OFF";
        }
        if (o == 1) {
            return "SEAT_LEVEL_LVL1";
        }
        if (o == 2) {
            return "SEAT_LEVEL_LVL2";
        }
        if (o == 3) {
            return "SEAT_LEVEL_LVL3";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("SEAT_LEVEL_OFF");
        if ((o & 1) == 1) {
            list.add("SEAT_LEVEL_LVL1");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("SEAT_LEVEL_LVL2");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("SEAT_LEVEL_LVL3");
            flipped |= 3;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
