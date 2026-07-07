package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig150Values {
    public static final int LANE_DEPARTURE_WARNING = 5;
    public static final int LANE_KEEPING_AID = 2;
    public static final int WITHOUR_LANE_KEEPING_AID_LANE_DEPARTURE_WARINING = 1;

    public static final String toString(int o) {
        if (o == 1) {
            return "WITHOUR_LANE_KEEPING_AID_LANE_DEPARTURE_WARINING";
        }
        if (o == 2) {
            return "LANE_KEEPING_AID";
        }
        if (o == 5) {
            return "LANE_DEPARTURE_WARNING";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("WITHOUR_LANE_KEEPING_AID_LANE_DEPARTURE_WARINING");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("LANE_KEEPING_AID");
            flipped |= 2;
        }
        if ((o & 5) == 5) {
            list.add("LANE_DEPARTURE_WARNING");
            flipped |= 5;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
