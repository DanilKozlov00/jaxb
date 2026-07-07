package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig452Values {
    public static final int NO_DRIVE_MODE_KNOB_SWITCH = 1;
    public static final int WITH_DRIVE_MODE_KNOB_SWITCH_REGULATOR = 2;

    public static final String toString(int o) {
        if (o == 1) {
            return "NO_DRIVE_MODE_KNOB_SWITCH";
        }
        if (o == 2) {
            return "WITH_DRIVE_MODE_KNOB_SWITCH_REGULATOR";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("NO_DRIVE_MODE_KNOB_SWITCH");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("WITH_DRIVE_MODE_KNOB_SWITCH_REGULATOR");
            flipped |= 2;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
