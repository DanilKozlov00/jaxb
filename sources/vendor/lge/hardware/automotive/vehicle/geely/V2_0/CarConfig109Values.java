package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig109Values {
    public static final int WITHOUT_AHB = 1;
    public static final int WITH_AHB1_ON_OFF_HIGH_BEAM_IN_SMALL_VILLAGE = 3;
    public static final int WITH_AHB1_ON_OFF_LOW_BEAM_IN_VILLAGE = 2;
    public static final int WITH_AHB2_ADAPTIVE_HIGH_BEAM_IN_SMALL_VILLAGE = 5;
    public static final int WITH_AHB2_ADAPTIVE_LOW_BEAM_IN_VILLAGE = 4;

    public static final String toString(int o) {
        if (o == 1) {
            return "WITHOUT_AHB";
        }
        if (o == 2) {
            return "WITH_AHB1_ON_OFF_LOW_BEAM_IN_VILLAGE";
        }
        if (o == 3) {
            return "WITH_AHB1_ON_OFF_HIGH_BEAM_IN_SMALL_VILLAGE";
        }
        if (o == 4) {
            return "WITH_AHB2_ADAPTIVE_LOW_BEAM_IN_VILLAGE";
        }
        if (o == 5) {
            return "WITH_AHB2_ADAPTIVE_HIGH_BEAM_IN_SMALL_VILLAGE";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("WITHOUT_AHB");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("WITH_AHB1_ON_OFF_LOW_BEAM_IN_VILLAGE");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("WITH_AHB1_ON_OFF_HIGH_BEAM_IN_SMALL_VILLAGE");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("WITH_AHB2_ADAPTIVE_LOW_BEAM_IN_VILLAGE");
            flipped |= 4;
        }
        if ((o & 5) == 5) {
            list.add("WITH_AHB2_ADAPTIVE_HIGH_BEAM_IN_SMALL_VILLAGE");
            flipped |= 5;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
