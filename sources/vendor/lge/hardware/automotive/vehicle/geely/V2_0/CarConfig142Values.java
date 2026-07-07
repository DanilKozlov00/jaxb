package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig142Values {
    public static final int PARKING_ASSISTANCE_FRONT_AND_REAR = 3;
    public static final int PARKING_ASSISTANCE_FULL_AUTOMATIC_PARKING = 5;
    public static final int PARKING_ASSISTANCE_REAR = 2;
    public static final int PARKING_ASSISTANCE_SAP_PLUS = 6;
    public static final int PARKING_ASSISTANCE_SEMI_AUTOMATIC_PARKING = 4;
    public static final int WITHOUT_PARKING_ASSISTANCE = 1;

    public static final String toString(int o) {
        if (o == 1) {
            return "WITHOUT_PARKING_ASSISTANCE";
        }
        if (o == 2) {
            return "PARKING_ASSISTANCE_REAR";
        }
        if (o == 3) {
            return "PARKING_ASSISTANCE_FRONT_AND_REAR";
        }
        if (o == 4) {
            return "PARKING_ASSISTANCE_SEMI_AUTOMATIC_PARKING";
        }
        if (o == 5) {
            return "PARKING_ASSISTANCE_FULL_AUTOMATIC_PARKING";
        }
        if (o == 6) {
            return "PARKING_ASSISTANCE_SAP_PLUS";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("WITHOUT_PARKING_ASSISTANCE");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("PARKING_ASSISTANCE_REAR");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("PARKING_ASSISTANCE_FRONT_AND_REAR");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("PARKING_ASSISTANCE_SEMI_AUTOMATIC_PARKING");
            flipped |= 4;
        }
        if ((o & 5) == 5) {
            list.add("PARKING_ASSISTANCE_FULL_AUTOMATIC_PARKING");
            flipped |= 5;
        }
        if ((o & 6) == 6) {
            list.add("PARKING_ASSISTANCE_SAP_PLUS");
            flipped |= 6;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
