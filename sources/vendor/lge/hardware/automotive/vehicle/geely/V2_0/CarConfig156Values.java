package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig156Values {
    public static final int RETRACTABLE_MIRRORS = 2;
    public static final int WITHOUT_RETRACTABLE_MIRRORS = 1;
    public static final int WITHOUT_RETRACTABLE_MIRRORS_AND_WITHOUT_ELECTRIC_DEFROSTER = 128;

    public static final String toString(int o) {
        if (o == 1) {
            return "WITHOUT_RETRACTABLE_MIRRORS";
        }
        if (o == 2) {
            return "RETRACTABLE_MIRRORS";
        }
        if (o == 128) {
            return "WITHOUT_RETRACTABLE_MIRRORS_AND_WITHOUT_ELECTRIC_DEFROSTER";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("WITHOUT_RETRACTABLE_MIRRORS");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("RETRACTABLE_MIRRORS");
            flipped |= 2;
        }
        if ((o & 128) == 128) {
            list.add("WITHOUT_RETRACTABLE_MIRRORS_AND_WITHOUT_ELECTRIC_DEFROSTER");
            flipped |= 128;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
