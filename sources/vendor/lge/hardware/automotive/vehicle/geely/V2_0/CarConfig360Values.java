package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig360Values {
    public static final int FREQUENCY_BAND_AND_STEP_FOR_AUSTRALIA = 6;
    public static final int FREQUENCY_BAND_AND_STEP_FOR_CHINA = 5;
    public static final int FREQUENCY_BAND_AND_STEP_FOR_EU = 1;
    public static final int FREQUENCY_BAND_AND_STEP_FOR_EU_WITHOUT_RDS = 2;
    public static final int FREQUENCY_BAND_AND_STEP_FOR_GULF = 7;
    public static final int FREQUENCY_BAND_AND_STEP_FOR_JAPAN = 4;
    public static final int FREQUENCY_BAND_AND_STEP_FOR_THAILAND = 8;
    public static final int FREQUENCY_BAND_AND_STEP_FOR_USA = 3;

    public static final String toString(int o) {
        if (o == 1) {
            return "FREQUENCY_BAND_AND_STEP_FOR_EU";
        }
        if (o == 2) {
            return "FREQUENCY_BAND_AND_STEP_FOR_EU_WITHOUT_RDS";
        }
        if (o == 3) {
            return "FREQUENCY_BAND_AND_STEP_FOR_USA";
        }
        if (o == 4) {
            return "FREQUENCY_BAND_AND_STEP_FOR_JAPAN";
        }
        if (o == 5) {
            return "FREQUENCY_BAND_AND_STEP_FOR_CHINA";
        }
        if (o == 6) {
            return "FREQUENCY_BAND_AND_STEP_FOR_AUSTRALIA";
        }
        if (o == 7) {
            return "FREQUENCY_BAND_AND_STEP_FOR_GULF";
        }
        if (o == 8) {
            return "FREQUENCY_BAND_AND_STEP_FOR_THAILAND";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("FREQUENCY_BAND_AND_STEP_FOR_EU");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("FREQUENCY_BAND_AND_STEP_FOR_EU_WITHOUT_RDS");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("FREQUENCY_BAND_AND_STEP_FOR_USA");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("FREQUENCY_BAND_AND_STEP_FOR_JAPAN");
            flipped |= 4;
        }
        if ((o & 5) == 5) {
            list.add("FREQUENCY_BAND_AND_STEP_FOR_CHINA");
            flipped |= 5;
        }
        if ((o & 6) == 6) {
            list.add("FREQUENCY_BAND_AND_STEP_FOR_AUSTRALIA");
            flipped |= 6;
        }
        if ((o & 7) == 7) {
            list.add("FREQUENCY_BAND_AND_STEP_FOR_GULF");
            flipped |= 7;
        }
        if ((o & 8) == 8) {
            list.add("FREQUENCY_BAND_AND_STEP_FOR_THAILAND");
            flipped |= 8;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
