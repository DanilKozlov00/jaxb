package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class AutoLightValues {
    public static final int AUTOLIGHT_EARLIER = 2;
    public static final int AUTOLIGHT_LATER = 0;
    public static final int AUTOLIGHT_NORMAL = 1;

    public static final String toString(int o) {
        if (o == 0) {
            return "AUTOLIGHT_LATER";
        }
        if (o == 1) {
            return "AUTOLIGHT_NORMAL";
        }
        if (o == 2) {
            return "AUTOLIGHT_EARLIER";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("AUTOLIGHT_LATER");
        if ((o & 1) == 1) {
            list.add("AUTOLIGHT_NORMAL");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("AUTOLIGHT_EARLIER");
            flipped |= 2;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
