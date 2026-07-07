package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig176Values {
    public static final int AUTOMATIC_DIMMING_INNER = 2;
    public static final int AUTOMATIC_DIMMING_INNER_OUTER = 3;
    public static final int MANUAL_DIMMING = 1;

    public static final String toString(int o) {
        if (o == 1) {
            return "MANUAL_DIMMING";
        }
        if (o == 2) {
            return "AUTOMATIC_DIMMING_INNER";
        }
        if (o == 3) {
            return "AUTOMATIC_DIMMING_INNER_OUTER";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("MANUAL_DIMMING");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("AUTOMATIC_DIMMING_INNER");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("AUTOMATIC_DIMMING_INNER_OUTER");
            flipped |= 3;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
