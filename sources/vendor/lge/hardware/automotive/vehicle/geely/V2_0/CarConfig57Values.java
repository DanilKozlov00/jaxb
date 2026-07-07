package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig57Values {
    public static final int WITHOUT_DRIVE_MODE_SWITCH = 1;
    public static final int WITH_DRIVE_MODE_SWITCH = 2;

    public static final String toString(int o) {
        if (o == 1) {
            return "WITHOUT_DRIVE_MODE_SWITCH";
        }
        if (o == 2) {
            return "WITH_DRIVE_MODE_SWITCH";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("WITHOUT_DRIVE_MODE_SWITCH");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("WITH_DRIVE_MODE_SWITCH");
            flipped |= 2;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
