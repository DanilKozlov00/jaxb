package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig184Values {
    public static final int DRIVER_AND_PASSENGER_MEMORY_SEATS = 4;
    public static final int DRIVER_MEMORY_SEAT_AND_MECHANICAL_PASSENGER_SEAT = 2;
    public static final int DRIVER_MEMORY_SEAT_AND_PASSENGER_SEAT_WITHOUT_MEMORY = 3;
    public static final int NO_MEMORY_SEATS = 1;

    public static final String toString(int o) {
        if (o == 1) {
            return "NO_MEMORY_SEATS";
        }
        if (o == 2) {
            return "DRIVER_MEMORY_SEAT_AND_MECHANICAL_PASSENGER_SEAT";
        }
        if (o == 3) {
            return "DRIVER_MEMORY_SEAT_AND_PASSENGER_SEAT_WITHOUT_MEMORY";
        }
        if (o == 4) {
            return "DRIVER_AND_PASSENGER_MEMORY_SEATS";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("NO_MEMORY_SEATS");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("DRIVER_MEMORY_SEAT_AND_MECHANICAL_PASSENGER_SEAT");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("DRIVER_MEMORY_SEAT_AND_PASSENGER_SEAT_WITHOUT_MEMORY");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("DRIVER_AND_PASSENGER_MEMORY_SEATS");
            flipped |= 4;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
