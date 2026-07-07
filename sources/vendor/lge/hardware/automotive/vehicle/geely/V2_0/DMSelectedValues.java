package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class DMSelectedValues {
    public static final int DM_SEL_COMFORT = 2;
    public static final int DM_SEL_COMFORT_HEV = 10;
    public static final int DM_SEL_DYNAMIC = 3;
    public static final int DM_SEL_ECO = 1;
    public static final int DM_SEL_ECO_HEV_PHEV = 9;
    public static final int DM_SEL_HDC = 5;
    public static final int DM_SEL_HYBRID = 7;
    public static final int DM_SEL_POWER = 8;
    public static final int DM_SEL_PURE = 6;
    public static final int DM_SEL_XC = 4;

    public static final String toString(int o) {
        if (o == 1) {
            return "DM_SEL_ECO";
        }
        if (o == 2) {
            return "DM_SEL_COMFORT";
        }
        if (o == 3) {
            return "DM_SEL_DYNAMIC";
        }
        if (o == 4) {
            return "DM_SEL_XC";
        }
        if (o == 5) {
            return "DM_SEL_HDC";
        }
        if (o == 6) {
            return "DM_SEL_PURE";
        }
        if (o == 7) {
            return "DM_SEL_HYBRID";
        }
        if (o == 8) {
            return "DM_SEL_POWER";
        }
        if (o == 9) {
            return "DM_SEL_ECO_HEV_PHEV";
        }
        if (o == 10) {
            return "DM_SEL_COMFORT_HEV";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("DM_SEL_ECO");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("DM_SEL_COMFORT");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("DM_SEL_DYNAMIC");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("DM_SEL_XC");
            flipped |= 4;
        }
        if ((o & 5) == 5) {
            list.add("DM_SEL_HDC");
            flipped |= 5;
        }
        if ((o & 6) == 6) {
            list.add("DM_SEL_PURE");
            flipped |= 6;
        }
        if ((o & 7) == 7) {
            list.add("DM_SEL_HYBRID");
            flipped |= 7;
        }
        if ((o & 8) == 8) {
            list.add("DM_SEL_POWER");
            flipped |= 8;
        }
        if ((o & 9) == 9) {
            list.add("DM_SEL_ECO_HEV_PHEV");
            flipped |= 9;
        }
        if ((o & 10) == 10) {
            list.add("DM_SEL_COMFORT_HEV");
            flipped |= 10;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
