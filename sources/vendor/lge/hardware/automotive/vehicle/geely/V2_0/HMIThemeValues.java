package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class HMIThemeValues {
    public static final int THEME_CLEAR = 1;
    public static final int THEME_HYPER = 4;
    public static final int THEME_INTER = 3;
    public static final int THEME_LOUDER = 2;

    public static final String toString(int o) {
        if (o == 1) {
            return "THEME_CLEAR";
        }
        if (o == 2) {
            return "THEME_LOUDER";
        }
        if (o == 3) {
            return "THEME_INTER";
        }
        if (o == 4) {
            return "THEME_HYPER";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("THEME_CLEAR");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("THEME_LOUDER");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("THEME_INTER");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("THEME_HYPER");
            flipped |= 4;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
