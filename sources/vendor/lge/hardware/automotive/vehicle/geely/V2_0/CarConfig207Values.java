package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig207Values {
    public static final int ALWAYS_ALL_SPEEDS = 2;
    public static final int NEVER = 1;
    public static final int SPEED_DEPENDENT = 3;

    public static final String toString(int o) {
        if (o == 1) {
            return "NEVER";
        }
        if (o == 2) {
            return "ALWAYS_ALL_SPEEDS";
        }
        if (o == 3) {
            return "SPEED_DEPENDENT";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("NEVER");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("ALWAYS_ALL_SPEEDS");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("SPEED_DEPENDENT");
            flipped |= 3;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
