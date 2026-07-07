package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig13Values {
    public static final int BATTERY_ELECTRIC_VEHICLE = 4;
    public static final int COMBUSTION_EGINE_ONLY = 1;
    public static final int HYBRID_VEHICLE = 2;
    public static final int PLUGIN_HYBRID_VEHICLE = 3;

    public static final String toString(int o) {
        if (o == 1) {
            return "COMBUSTION_EGINE_ONLY";
        }
        if (o == 2) {
            return "HYBRID_VEHICLE";
        }
        if (o == 3) {
            return "PLUGIN_HYBRID_VEHICLE";
        }
        if (o == 4) {
            return "BATTERY_ELECTRIC_VEHICLE";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("COMBUSTION_EGINE_ONLY");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("HYBRID_VEHICLE");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("PLUGIN_HYBRID_VEHICLE");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("BATTERY_ELECTRIC_VEHICLE");
            flipped |= 4;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
