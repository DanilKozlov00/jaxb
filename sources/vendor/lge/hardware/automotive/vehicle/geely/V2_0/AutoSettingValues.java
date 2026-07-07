package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class AutoSettingValues {
    public static final int AUTOSETTING_HIGH = 2;
    public static final int AUTOSETTING_NORMAL = 1;
    public static final int AUTOSETTING_SILENT = 0;

    public static final String toString(int o) {
        if (o == 0) {
            return "AUTOSETTING_SILENT";
        }
        if (o == 1) {
            return "AUTOSETTING_NORMAL";
        }
        if (o == 2) {
            return "AUTOSETTING_HIGH";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("AUTOSETTING_SILENT");
        if ((o & 1) == 1) {
            list.add("AUTOSETTING_NORMAL");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("AUTOSETTING_HIGH");
            flipped |= 2;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
