package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class MirrorsDippingValues {
    public static final int BOTH = 3;
    public static final int DRIVER = 1;
    public static final int OFF = 0;
    public static final int PASSENGER = 2;

    public static final String toString(int o) {
        if (o == 0) {
            return "OFF";
        }
        if (o == 1) {
            return "DRIVER";
        }
        if (o == 2) {
            return "PASSENGER";
        }
        if (o == 3) {
            return "BOTH";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("OFF");
        if ((o & 1) == 1) {
            list.add("DRIVER");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("PASSENGER");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("BOTH");
            flipped |= 3;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
