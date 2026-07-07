package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class AmbLightLevelValues {
    public static final int AMB_LEV_FULL = 0;
    public static final int AMB_LEV_REDUCED = 1;

    public static final String toString(int o) {
        if (o == 0) {
            return "AMB_LEV_FULL";
        }
        if (o == 1) {
            return "AMB_LEV_REDUCED";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("AMB_LEV_FULL");
        if ((o & 1) == 1) {
            list.add("AMB_LEV_REDUCED");
            flipped = 0 | 1;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
