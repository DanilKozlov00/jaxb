package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig10Values {
    public static final int AUTOMATIC_GEARBOX = 2;
    public static final int MANUAL_GEARBOX = 1;

    public static final String toString(int o) {
        if (o == 1) {
            return "MANUAL_GEARBOX";
        }
        if (o == 2) {
            return "AUTOMATIC_GEARBOX";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("MANUAL_GEARBOX");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("AUTOMATIC_GEARBOX");
            flipped |= 2;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
