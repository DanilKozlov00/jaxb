package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig186Values {
    public static final int HEATED_STEERING_WHEEL = 2;
    public static final int WITHOUT_HEATED_STEERING_WHEEL = 1;

    public static final String toString(int o) {
        if (o == 1) {
            return "WITHOUT_HEATED_STEERING_WHEEL";
        }
        if (o == 2) {
            return "HEATED_STEERING_WHEEL";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("WITHOUT_HEATED_STEERING_WHEEL");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("HEATED_STEERING_WHEEL");
            flipped |= 2;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
