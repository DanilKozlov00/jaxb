package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class MultiKeyValues {
    public static final int Found = 1;
    public static final int None = 0;

    public static final String toString(int o) {
        if (o == 0) {
            return "None";
        }
        if (o == 1) {
            return "Found";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("None");
        if ((o & 1) == 1) {
            list.add("Found");
            flipped = 0 | 1;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
