package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig179Values {
    public static final int VENTILATED_SEATS = 2;
    public static final int VENTILATED_SEAT_DRIVER_SEAT = 3;
    public static final int WITHOUT_VENTILATED_SEATS = 1;

    public static final String toString(int o) {
        if (o == 1) {
            return "WITHOUT_VENTILATED_SEATS";
        }
        if (o == 2) {
            return "VENTILATED_SEATS";
        }
        if (o == 3) {
            return "VENTILATED_SEAT_DRIVER_SEAT";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("WITHOUT_VENTILATED_SEATS");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("VENTILATED_SEATS");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("VENTILATED_SEAT_DRIVER_SEAT");
            flipped |= 3;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
