package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig198Values {
    public static final int NO_SPEECH = 1;
    public static final int SPEECH = 2;

    public static final String toString(int o) {
        if (o == 1) {
            return "NO_SPEECH";
        }
        if (o == 2) {
            return "SPEECH";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("NO_SPEECH");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("SPEECH");
            flipped |= 2;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
