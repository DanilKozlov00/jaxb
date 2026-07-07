package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig167Values {
    public static final int WITHOUT_TRIP_COMP_AND_TRIP_STAT = 1;
    public static final int WITHOUT_TRIP_COMP_AND_WITH_TRIP_STAT = 3;
    public static final int WITH_TRIP_COMP_AND_WITHOUT_TRIP_STAT = 2;
    public static final int WITH_TRIP_COMP_AND_WITH_TRIP_STAT = 4;

    public static final String toString(int o) {
        if (o == 1) {
            return "WITHOUT_TRIP_COMP_AND_TRIP_STAT";
        }
        if (o == 2) {
            return "WITH_TRIP_COMP_AND_WITHOUT_TRIP_STAT";
        }
        if (o == 3) {
            return "WITHOUT_TRIP_COMP_AND_WITH_TRIP_STAT";
        }
        if (o == 4) {
            return "WITH_TRIP_COMP_AND_WITH_TRIP_STAT";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("WITHOUT_TRIP_COMP_AND_TRIP_STAT");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("WITH_TRIP_COMP_AND_WITHOUT_TRIP_STAT");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("WITHOUT_TRIP_COMP_AND_WITH_TRIP_STAT");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("WITH_TRIP_COMP_AND_WITH_TRIP_STAT");
            flipped |= 4;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
