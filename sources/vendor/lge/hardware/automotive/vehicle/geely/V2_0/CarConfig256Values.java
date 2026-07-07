package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig256Values {
    public static final int WITHOUT_BENDING_LIGHT = 1;
    public static final int WITH_BENDING_LIGHT = 2;
    public static final int WITH_BENDING_LIGHT_IN_HIGH_AND_LOW_BEAM = 3;

    public static final String toString(int o) {
        if (o == 1) {
            return "WITHOUT_BENDING_LIGHT";
        }
        if (o == 2) {
            return "WITH_BENDING_LIGHT";
        }
        if (o == 3) {
            return "WITH_BENDING_LIGHT_IN_HIGH_AND_LOW_BEAM";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("WITHOUT_BENDING_LIGHT");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("WITH_BENDING_LIGHT");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("WITH_BENDING_LIGHT_IN_HIGH_AND_LOW_BEAM");
            flipped |= 3;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
