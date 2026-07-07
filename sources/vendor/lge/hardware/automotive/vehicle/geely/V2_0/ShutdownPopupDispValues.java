package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class ShutdownPopupDispValues {
    public static final int SP_OFF = 0;
    public static final int SP_ON = 1;

    public static final String toString(int o) {
        if (o == 0) {
            return "SP_OFF";
        }
        if (o == 1) {
            return "SP_ON";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("SP_OFF");
        if ((o & 1) == 1) {
            list.add("SP_ON");
            flipped = 0 | 1;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
