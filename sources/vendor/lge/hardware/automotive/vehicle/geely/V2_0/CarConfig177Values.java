package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig177Values {
    public static final int HTACH = 3;
    public static final int NO_ROOF_HATCH_PANORAMA_ROOF = 1;
    public static final int OPENABLE_PANORAMA_ROOF = 2;
    public static final int PANORAMA_ROOF_ELECTROCHROMIC_FIXED = 4;
    public static final int PANORAMA_ROOF_FIXED = 5;

    public static final String toString(int o) {
        if (o == 1) {
            return "NO_ROOF_HATCH_PANORAMA_ROOF";
        }
        if (o == 2) {
            return "OPENABLE_PANORAMA_ROOF";
        }
        if (o == 3) {
            return "HTACH";
        }
        if (o == 4) {
            return "PANORAMA_ROOF_ELECTROCHROMIC_FIXED";
        }
        if (o == 5) {
            return "PANORAMA_ROOF_FIXED";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("NO_ROOF_HATCH_PANORAMA_ROOF");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("OPENABLE_PANORAMA_ROOF");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("HTACH");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("PANORAMA_ROOF_ELECTROCHROMIC_FIXED");
            flipped |= 4;
        }
        if ((o & 5) == 5) {
            list.add("PANORAMA_ROOF_FIXED");
            flipped |= 5;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
