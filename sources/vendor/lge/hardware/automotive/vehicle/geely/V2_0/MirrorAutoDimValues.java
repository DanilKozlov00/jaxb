package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class MirrorAutoDimValues {
    public static final int DARK = 1;
    public static final int LIGHT = 2;
    public static final int NORMAL = 0;

    public static final String toString(int o) {
        if (o == 0) {
            return "NORMAL";
        }
        if (o == 1) {
            return "DARK";
        }
        if (o == 2) {
            return "LIGHT";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("NORMAL");
        if ((o & 1) == 1) {
            list.add("DARK");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("LIGHT");
            flipped |= 2;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
