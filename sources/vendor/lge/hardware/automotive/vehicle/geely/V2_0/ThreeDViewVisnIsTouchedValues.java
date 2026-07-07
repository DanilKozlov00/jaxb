package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class ThreeDViewVisnIsTouchedValues {
    public static final int NO_INTERACTION = 0;
    public static final int USER_INTERACTION = 1;

    public static final String toString(int o) {
        if (o == 0) {
            return "NO_INTERACTION";
        }
        if (o == 1) {
            return "USER_INTERACTION";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("NO_INTERACTION");
        if ((o & 1) == 1) {
            list.add("USER_INTERACTION");
            flipped = 0 | 1;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
