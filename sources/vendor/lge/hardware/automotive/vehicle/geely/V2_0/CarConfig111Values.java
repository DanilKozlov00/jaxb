package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig111Values {
    public static final int LEFT_ASYMMETRY_WITH_CONFIGURABLE_TOURIST_LIGHT = 2;
    public static final int RIGHT_ASYMMETRY_WITH_CONFIGURABLE_TOURIST_LIGHT = 3;
    public static final int WITHOUT_CONFIGURABLE_TOURIST_LIGHT = 1;

    public static final String toString(int o) {
        if (o == 1) {
            return "WITHOUT_CONFIGURABLE_TOURIST_LIGHT";
        }
        if (o == 2) {
            return "LEFT_ASYMMETRY_WITH_CONFIGURABLE_TOURIST_LIGHT";
        }
        if (o == 3) {
            return "RIGHT_ASYMMETRY_WITH_CONFIGURABLE_TOURIST_LIGHT";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("WITHOUT_CONFIGURABLE_TOURIST_LIGHT");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("LEFT_ASYMMETRY_WITH_CONFIGURABLE_TOURIST_LIGHT");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("RIGHT_ASYMMETRY_WITH_CONFIGURABLE_TOURIST_LIGHT");
            flipped |= 3;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
