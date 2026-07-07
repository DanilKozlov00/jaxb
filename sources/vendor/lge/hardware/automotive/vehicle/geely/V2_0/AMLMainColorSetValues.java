package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class AMLMainColorSetValues {
    public static final int DRIVEMODE = 1;
    public static final int SETCOLOR = 2;
    public static final int THEMES = 0;

    public static final String toString(int o) {
        if (o == 0) {
            return "THEMES";
        }
        if (o == 1) {
            return "DRIVEMODE";
        }
        if (o == 2) {
            return "SETCOLOR";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("THEMES");
        if ((o & 1) == 1) {
            list.add("DRIVEMODE");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("SETCOLOR");
            flipped |= 2;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
