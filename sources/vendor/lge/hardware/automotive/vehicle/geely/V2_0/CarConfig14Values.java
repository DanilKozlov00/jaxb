package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig14Values {
    public static final int RMS_ACTIVATED = 2;
    public static final int RMS_DISACTIVATED = 1;

    public static final String toString(int o) {
        if (o == 1) {
            return "RMS_DISACTIVATED";
        }
        if (o == 2) {
            return "RMS_ACTIVATED";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("RMS_DISACTIVATED");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("RMS_ACTIVATED");
            flipped |= 2;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
