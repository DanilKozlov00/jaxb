package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class AmbLightIntValues {
    public static final int AMB_INT_HIGH = 2;
    public static final int AMB_INT_LOW = 1;
    public static final int AMB_INT_OFF = 0;

    public static final String toString(int o) {
        if (o == 0) {
            return "AMB_INT_OFF";
        }
        if (o == 1) {
            return "AMB_INT_LOW";
        }
        if (o == 2) {
            return "AMB_INT_HIGH";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("AMB_INT_OFF");
        if ((o & 1) == 1) {
            list.add("AMB_INT_LOW");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("AMB_INT_HIGH");
            flipped |= 2;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
