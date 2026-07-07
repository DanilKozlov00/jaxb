package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig118Values {
    public static final int LONGER_DAY_ASIA = 2;
    public static final int SHORTER_DAY_EUROPE = 1;
    public static final int WITHOUT_CONFIGURABLE_LIGHT_SENSITIVITY_THRESHOLDS = 3;

    public static final String toString(int o) {
        if (o == 1) {
            return "SHORTER_DAY_EUROPE";
        }
        if (o == 2) {
            return "LONGER_DAY_ASIA";
        }
        if (o == 3) {
            return "WITHOUT_CONFIGURABLE_LIGHT_SENSITIVITY_THRESHOLDS";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("SHORTER_DAY_EUROPE");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("LONGER_DAY_ASIA");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("WITHOUT_CONFIGURABLE_LIGHT_SENSITIVITY_THRESHOLDS");
            flipped |= 3;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
