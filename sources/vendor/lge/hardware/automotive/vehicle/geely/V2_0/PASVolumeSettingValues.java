package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class PASVolumeSettingValues {
    public static final int PAS_VOLUMESETTING_HIGH = 2;
    public static final int PAS_VOLUMESETTING_LOW = 0;
    public static final int PAS_VOLUMESETTING_MID = 1;

    public static final String toString(int o) {
        if (o == 0) {
            return "PAS_VOLUMESETTING_LOW";
        }
        if (o == 1) {
            return "PAS_VOLUMESETTING_MID";
        }
        if (o == 2) {
            return "PAS_VOLUMESETTING_HIGH";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("PAS_VOLUMESETTING_LOW");
        if ((o & 1) == 1) {
            list.add("PAS_VOLUMESETTING_MID");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("PAS_VOLUMESETTING_HIGH");
            flipped |= 2;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
