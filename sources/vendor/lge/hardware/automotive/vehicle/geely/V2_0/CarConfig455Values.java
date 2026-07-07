package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig455Values {
    public static final int EXCLUDE_MIRACAST_EXCLUDE_MIRRORLINK = 1;
    public static final int EXCLUDE_MIRACAST_INCLUDE_MIRRORLINK = 2;
    public static final int INCLUDE_MIRACAST_EXCLUDE_MIRRORLINK = 3;
    public static final int INCLUDE_MIRACAST_INCLUDE_MIRRORLINK = 4;

    public static final String toString(int o) {
        if (o == 1) {
            return "EXCLUDE_MIRACAST_EXCLUDE_MIRRORLINK";
        }
        if (o == 2) {
            return "EXCLUDE_MIRACAST_INCLUDE_MIRRORLINK";
        }
        if (o == 3) {
            return "INCLUDE_MIRACAST_EXCLUDE_MIRRORLINK";
        }
        if (o == 4) {
            return "INCLUDE_MIRACAST_INCLUDE_MIRRORLINK";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("EXCLUDE_MIRACAST_EXCLUDE_MIRRORLINK");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("EXCLUDE_MIRACAST_INCLUDE_MIRRORLINK");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("INCLUDE_MIRACAST_EXCLUDE_MIRRORLINK");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("INCLUDE_MIRACAST_INCLUDE_MIRRORLINK");
            flipped |= 4;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
