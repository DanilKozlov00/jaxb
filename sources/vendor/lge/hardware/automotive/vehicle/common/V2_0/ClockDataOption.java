package vendor.lge.hardware.automotive.vehicle.common.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class ClockDataOption {
    public static final int NONE = 0;
    public static final int SET_DATE = 1;
    public static final int SET_DATE_TIME = 3;
    public static final int SET_TIME = 2;

    public static final String toString(int o) {
        if (o == 0) {
            return "NONE";
        }
        if (o == 1) {
            return "SET_DATE";
        }
        if (o == 2) {
            return "SET_TIME";
        }
        if (o == 3) {
            return "SET_DATE_TIME";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("NONE");
        if ((o & 1) == 1) {
            list.add("SET_DATE");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("SET_TIME");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("SET_DATE_TIME");
            flipped |= 3;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
