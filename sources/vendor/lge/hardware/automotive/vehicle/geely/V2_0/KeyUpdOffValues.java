package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class KeyUpdOffValues {
    public static final int False = 0;
    public static final int True = 1;

    public static final String toString(int o) {
        if (o == 0) {
            return "False";
        }
        if (o == 1) {
            return "True";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("False");
        if ((o & 1) == 1) {
            list.add("True");
            flipped = 0 | 1;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
