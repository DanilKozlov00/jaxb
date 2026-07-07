package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig449Values {
    public static final int CSD_10 = 2;
    public static final int CSD_7 = 1;

    public static final String toString(int o) {
        if (o == 1) {
            return "CSD_7";
        }
        if (o == 2) {
            return "CSD_10";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("CSD_7");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("CSD_10");
            flipped |= 2;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
