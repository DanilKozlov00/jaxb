package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig183Values {
    public static final int INTERIOR_LIGHT_BASE_VERSION = 1;
    public static final int INTERIOR_LIGHT_BASE_VERSION_NOT_FOR_VOLVO = 17;
    public static final int INTERIOR_LIGHT_HIGH_VERSION = 2;
    public static final int INTERIOR_LIGHT_HIGH_VERSION_NOT_FOR_VOLVO = 19;
    public static final int INTERIOR_LIGHT_MID_VERSION = 3;
    public static final int INTERIOR_LIGHT_MID_VERSION_NOT_FOR_VOLVO = 18;

    public static final String toString(int o) {
        if (o == 1) {
            return "INTERIOR_LIGHT_BASE_VERSION";
        }
        if (o == 2) {
            return "INTERIOR_LIGHT_HIGH_VERSION";
        }
        if (o == 3) {
            return "INTERIOR_LIGHT_MID_VERSION";
        }
        if (o == 17) {
            return "INTERIOR_LIGHT_BASE_VERSION_NOT_FOR_VOLVO";
        }
        if (o == 18) {
            return "INTERIOR_LIGHT_MID_VERSION_NOT_FOR_VOLVO";
        }
        if (o == 19) {
            return "INTERIOR_LIGHT_HIGH_VERSION_NOT_FOR_VOLVO";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("INTERIOR_LIGHT_BASE_VERSION");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("INTERIOR_LIGHT_HIGH_VERSION");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("INTERIOR_LIGHT_MID_VERSION");
            flipped |= 3;
        }
        if ((o & 17) == 17) {
            list.add("INTERIOR_LIGHT_BASE_VERSION_NOT_FOR_VOLVO");
            flipped |= 17;
        }
        if ((o & 18) == 18) {
            list.add("INTERIOR_LIGHT_MID_VERSION_NOT_FOR_VOLVO");
            flipped |= 18;
        }
        if ((o & 19) == 19) {
            list.add("INTERIOR_LIGHT_HIGH_VERSION_NOT_FOR_VOLVO");
            flipped |= 19;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
