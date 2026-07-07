package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class AEBSettingsValues {
    public static final int AEB_HISNVTY = 2;
    public static final int AEB_LOSNVTY = 0;
    public static final int AEB_NORMSNVTY = 1;

    public static final String toString(int o) {
        if (o == 0) {
            return "AEB_LOSNVTY";
        }
        if (o == 1) {
            return "AEB_NORMSNVTY";
        }
        if (o == 2) {
            return "AEB_HISNVTY";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("AEB_LOSNVTY");
        if ((o & 1) == 1) {
            list.add("AEB_NORMSNVTY");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("AEB_HISNVTY");
            flipped |= 2;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
