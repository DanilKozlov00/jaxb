package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class SteeringValues {
    public static final int HIGH = 1;
    public static final int LOW = 3;
    public static final int MEDIUM = 2;

    public static final String toString(int o) {
        if (o == 1) {
            return "HIGH";
        }
        if (o == 2) {
            return "MEDIUM";
        }
        if (o == 3) {
            return "LOW";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("HIGH");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("MEDIUM");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("LOW");
            flipped |= 3;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
