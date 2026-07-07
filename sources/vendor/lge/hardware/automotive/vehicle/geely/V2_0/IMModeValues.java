package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class IMModeValues {
    public static final int IM_OFF = 0;
    public static final int IM_ON = 1;
    public static final int IM_PARTIAL = 2;

    public static final String toString(int o) {
        if (o == 0) {
            return "IM_OFF";
        }
        if (o == 1) {
            return "IM_ON";
        }
        if (o == 2) {
            return "IM_PARTIAL";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("IM_OFF");
        if ((o & 1) == 1) {
            list.add("IM_ON");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("IM_PARTIAL");
            flipped |= 2;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
