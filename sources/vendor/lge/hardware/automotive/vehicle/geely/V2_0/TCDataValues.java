package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class TCDataValues {
    public static final int TC_KM_L = 1;
    public static final int TC_L_100KM = 0;
    public static final int TC_MPG_UK = 3;
    public static final int TC_MPG_US = 2;

    public static final String toString(int o) {
        if (o == 0) {
            return "TC_L_100KM";
        }
        if (o == 1) {
            return "TC_KM_L";
        }
        if (o == 2) {
            return "TC_MPG_US";
        }
        if (o == 3) {
            return "TC_MPG_UK";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("TC_L_100KM");
        if ((o & 1) == 1) {
            list.add("TC_KM_L");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("TC_MPG_US");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("TC_MPG_UK");
            flipped |= 3;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
