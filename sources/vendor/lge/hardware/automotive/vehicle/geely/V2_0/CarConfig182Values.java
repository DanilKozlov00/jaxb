package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig182Values {
    public static final int AFTERRUN_PARKING_CLIMATE = 2;
    public static final int FULL_PARKING_CLIMATE = 4;
    public static final int HEATING_PARKING_CLIMATE = 3;
    public static final int NO_PARKING_CLIMATE = 1;

    public static final String toString(int o) {
        if (o == 1) {
            return "NO_PARKING_CLIMATE";
        }
        if (o == 2) {
            return "AFTERRUN_PARKING_CLIMATE";
        }
        if (o == 3) {
            return "HEATING_PARKING_CLIMATE";
        }
        if (o == 4) {
            return "FULL_PARKING_CLIMATE";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("NO_PARKING_CLIMATE");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("AFTERRUN_PARKING_CLIMATE");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("HEATING_PARKING_CLIMATE");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("FULL_PARKING_CLIMATE");
            flipped |= 4;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
