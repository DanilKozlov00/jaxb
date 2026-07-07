package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig454Values {
    public static final int EXCLUDE_AM_FUNCTION = 1;
    public static final int INCLUDE_AM_FUNCTION = 2;

    public static final String toString(int o) {
        if (o == 1) {
            return "EXCLUDE_AM_FUNCTION";
        }
        if (o == 2) {
            return "INCLUDE_AM_FUNCTION";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("EXCLUDE_AM_FUNCTION");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("INCLUDE_AM_FUNCTION");
            flipped |= 2;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
