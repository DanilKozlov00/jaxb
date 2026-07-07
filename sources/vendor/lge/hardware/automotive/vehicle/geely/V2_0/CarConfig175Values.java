package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig175Values {
    public static final int ELECTRONIC_CLIMATE_CONTROL_2_ZONE = 1;
    public static final int ELECTRONIC_CLIMATE_CONTROL_4_ZONE = 2;
    public static final int HVAC_SMALL_1_ZONE = 3;
    public static final int HVAC_SMALL_2_ZONE = 4;
    public static final int HVAC_SMALL_3_ZONE = 5;
    public static final int MANUAL_AC = 6;

    public static final String toString(int o) {
        if (o == 1) {
            return "ELECTRONIC_CLIMATE_CONTROL_2_ZONE";
        }
        if (o == 2) {
            return "ELECTRONIC_CLIMATE_CONTROL_4_ZONE";
        }
        if (o == 3) {
            return "HVAC_SMALL_1_ZONE";
        }
        if (o == 4) {
            return "HVAC_SMALL_2_ZONE";
        }
        if (o == 5) {
            return "HVAC_SMALL_3_ZONE";
        }
        if (o == 6) {
            return "MANUAL_AC";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("ELECTRONIC_CLIMATE_CONTROL_2_ZONE");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("ELECTRONIC_CLIMATE_CONTROL_4_ZONE");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("HVAC_SMALL_1_ZONE");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("HVAC_SMALL_2_ZONE");
            flipped |= 4;
        }
        if ((o & 5) == 5) {
            list.add("HVAC_SMALL_3_ZONE");
            flipped |= 5;
        }
        if ((o & 6) == 6) {
            list.add("MANUAL_AC");
            flipped |= 6;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
