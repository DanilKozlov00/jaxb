package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class LKAModeValues {
    public static final int INTV = 1;
    public static final int WARN = 2;
    public static final int WARNANDINTV = 0;

    public static final String toString(int o) {
        if (o == 0) {
            return "WARNANDINTV";
        }
        if (o == 1) {
            return "INTV";
        }
        if (o == 2) {
            return "WARN";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("WARNANDINTV");
        if ((o & 1) == 1) {
            list.add("INTV");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("WARN");
            flipped |= 2;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
