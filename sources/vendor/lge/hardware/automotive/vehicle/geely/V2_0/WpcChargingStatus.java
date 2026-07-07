package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class WpcChargingStatus {
    public static final int CHARGING_STATUS_CHARGING = 2;
    public static final int CHARGING_STATUS_ERROR = 5;
    public static final int CHARGING_STATUS_FULLY_CHARGED = 3;
    public static final int CHARGING_STATUS_NONE = 0;
    public static final int CHARGING_STATUS_NO_DEVICE = 1;
    public static final int CHARGING_STATUS_OVERHEAT_OR_FOD = 4;

    public static final String toString(int o) {
        if (o == 0) {
            return "CHARGING_STATUS_NONE";
        }
        if (o == 1) {
            return "CHARGING_STATUS_NO_DEVICE";
        }
        if (o == 2) {
            return "CHARGING_STATUS_CHARGING";
        }
        if (o == 3) {
            return "CHARGING_STATUS_FULLY_CHARGED";
        }
        if (o == 4) {
            return "CHARGING_STATUS_OVERHEAT_OR_FOD";
        }
        if (o == 5) {
            return "CHARGING_STATUS_ERROR";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("CHARGING_STATUS_NONE");
        if ((o & 1) == 1) {
            list.add("CHARGING_STATUS_NO_DEVICE");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("CHARGING_STATUS_CHARGING");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("CHARGING_STATUS_FULLY_CHARGED");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("CHARGING_STATUS_OVERHEAT_OR_FOD");
            flipped |= 4;
        }
        if ((o & 5) == 5) {
            list.add("CHARGING_STATUS_ERROR");
            flipped |= 5;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
