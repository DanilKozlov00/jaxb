package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class AMLBriStatSetValues {
    public static final int HIGH = 3;
    public static final int LOW = 2;
    public static final int OFF = 1;
    public static final int UNUSED = 0;

    public static final String toString(int o) {
        if (o == 0) {
            return "UNUSED";
        }
        if (o == 1) {
            return "OFF";
        }
        if (o == 2) {
            return "LOW";
        }
        if (o == 3) {
            return "HIGH";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("UNUSED");
        if ((o & 1) == 1) {
            list.add("OFF");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("LOW");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("HIGH");
            flipped |= 3;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
