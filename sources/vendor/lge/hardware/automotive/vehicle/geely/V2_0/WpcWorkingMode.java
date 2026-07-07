package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class WpcWorkingMode {
    public static final int WORKING_MODE_AUTO = 2;
    public static final int WORKING_MODE_NONE = 0;
    public static final int WORKING_MODE_OFF = 1;

    public static final String toString(int o) {
        if (o == 0) {
            return "WORKING_MODE_NONE";
        }
        if (o == 1) {
            return "WORKING_MODE_OFF";
        }
        if (o == 2) {
            return "WORKING_MODE_AUTO";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("WORKING_MODE_NONE");
        if ((o & 1) == 1) {
            list.add("WORKING_MODE_OFF");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("WORKING_MODE_AUTO");
            flipped |= 2;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
