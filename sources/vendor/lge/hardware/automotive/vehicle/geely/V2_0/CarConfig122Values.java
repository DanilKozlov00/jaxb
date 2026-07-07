package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig122Values {
    public static final int HEATED_FRONTSCREEN = 2;
    public static final int NO_HEATED_FRONTSCREEN = 1;

    public static final String toString(int o) {
        if (o == 1) {
            return "NO_HEATED_FRONTSCREEN";
        }
        if (o == 2) {
            return "HEATED_FRONTSCREEN";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("NO_HEATED_FRONTSCREEN");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("HEATED_FRONTSCREEN");
            flipped |= 2;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
