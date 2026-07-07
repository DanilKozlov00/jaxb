package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class RCTAVolumeSettingValues {
    public static final int RCTA_VOLUMESETTING_HIGH = 3;
    public static final int RCTA_VOLUMESETTING_LOW = 1;
    public static final int RCTA_VOLUMESETTING_MID = 2;
    public static final int RCTA_VOLUMESETTING_OFF = 0;

    public static final String toString(int o) {
        if (o == 0) {
            return "RCTA_VOLUMESETTING_OFF";
        }
        if (o == 1) {
            return "RCTA_VOLUMESETTING_LOW";
        }
        if (o == 2) {
            return "RCTA_VOLUMESETTING_MID";
        }
        if (o == 3) {
            return "RCTA_VOLUMESETTING_HIGH";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("RCTA_VOLUMESETTING_OFF");
        if ((o & 1) == 1) {
            list.add("RCTA_VOLUMESETTING_LOW");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("RCTA_VOLUMESETTING_MID");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("RCTA_VOLUMESETTING_HIGH");
            flipped |= 3;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
