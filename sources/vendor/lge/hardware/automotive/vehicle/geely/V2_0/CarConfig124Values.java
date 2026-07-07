package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig124Values {
    public static final int NO_REAR_WINDOW_WIPER = 1;
    public static final int REAR_WINDOW_WIPER_WITH_WASHER = 2;

    public static final String toString(int o) {
        if (o == 1) {
            return "NO_REAR_WINDOW_WIPER";
        }
        if (o == 2) {
            return "REAR_WINDOW_WIPER_WITH_WASHER";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("NO_REAR_WINDOW_WIPER");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("REAR_WINDOW_WIPER_WITH_WASHER");
            flipped |= 2;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
