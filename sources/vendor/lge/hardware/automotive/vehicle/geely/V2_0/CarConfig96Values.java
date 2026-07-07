package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig96Values {
    public static final int AUDIBLE_LOCKING_FEEDBACK_DISABLED = 1;
    public static final int AUDIBLE_LOCKING_FEEDBACK_ENABLED_DEFAULT_OFF = 2;
    public static final int AUDIBLE_LOCKING_FEEDBACK_ENABLED_DEFAULT_ON = 3;

    public static final String toString(int o) {
        if (o == 1) {
            return "AUDIBLE_LOCKING_FEEDBACK_DISABLED";
        }
        if (o == 2) {
            return "AUDIBLE_LOCKING_FEEDBACK_ENABLED_DEFAULT_OFF";
        }
        if (o == 3) {
            return "AUDIBLE_LOCKING_FEEDBACK_ENABLED_DEFAULT_ON";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("AUDIBLE_LOCKING_FEEDBACK_DISABLED");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("AUDIBLE_LOCKING_FEEDBACK_ENABLED_DEFAULT_OFF");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("AUDIBLE_LOCKING_FEEDBACK_ENABLED_DEFAULT_ON");
            flipped |= 3;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
