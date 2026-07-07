package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig463Values {
    public static final int MIRRORS_WITHOUT_MEMORY = 1;
    public static final int MIRRORS_WITH_MEMORY = 2;

    public static final String toString(int o) {
        if (o == 1) {
            return "MIRRORS_WITHOUT_MEMORY";
        }
        if (o == 2) {
            return "MIRRORS_WITH_MEMORY";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("MIRRORS_WITHOUT_MEMORY");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("MIRRORS_WITH_MEMORY");
            flipped |= 2;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
