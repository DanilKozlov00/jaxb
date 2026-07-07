package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class DayModeValues {
    public static final int DAYMODE_AUTO = 2;
    public static final int DAYMODE_BRIGHT = 1;
    public static final int DAYMODE_DARK = 0;

    public static final String toString(int o) {
        if (o == 0) {
            return "DAYMODE_DARK";
        }
        if (o == 1) {
            return "DAYMODE_BRIGHT";
        }
        if (o == 2) {
            return "DAYMODE_AUTO";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("DAYMODE_DARK");
        if ((o & 1) == 1) {
            list.add("DAYMODE_BRIGHT");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("DAYMODE_AUTO");
            flipped |= 2;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
