package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig91Values {
    public static final int TWO_STEP_UNLOCKING_DEFAULT_OFF = 1;
    public static final int TWO_STEP_UNLOCKING_DEFAULT_ON = 2;

    public static final String toString(int o) {
        if (o == 1) {
            return "TWO_STEP_UNLOCKING_DEFAULT_OFF";
        }
        if (o == 2) {
            return "TWO_STEP_UNLOCKING_DEFAULT_ON";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("TWO_STEP_UNLOCKING_DEFAULT_OFF");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("TWO_STEP_UNLOCKING_DEFAULT_ON");
            flipped |= 2;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
