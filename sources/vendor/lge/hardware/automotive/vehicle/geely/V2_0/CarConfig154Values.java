package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig154Values {
    public static final int FRONT_PARKING_CAMERA_ACCESSORY = 4;
    public static final int PARKING_CAMERA_360 = 3;
    public static final int PARKING_CAMERA_360_ALWAYS_ACTIVATED_DURING_REVERSE = 6;
    public static final int PARKING_CAMERA_360_GEN2 = 11;
    public static final int PARKING_CAMERA_360_GEN2_ALWAYS_ACTIVATED_DURING = 12;
    public static final int PARKING_CAMERA_360_JAPAN = 10;
    public static final int PARKING_CAMERA_PREPARATION_FRONT_AND_REAR = 7;
    public static final int REAR_PARKING_CAMERA = 2;
    public static final int REAR_PARKING_CAMERA_ALWAYS_ACTIVATED_DURING_REVERSE = 5;
    public static final int REAR_PARKING_CAMERA_GEN2 = 8;
    public static final int REAR_PARKING_CAMERA_GEN2_ALWAYS_ACTIVATED_DURING_REVERSE = 9;
    public static final int WITHOUT_PARKING_CAMERA = 1;

    public static final String toString(int o) {
        if (o == 1) {
            return "WITHOUT_PARKING_CAMERA";
        }
        if (o == 2) {
            return "REAR_PARKING_CAMERA";
        }
        if (o == 3) {
            return "PARKING_CAMERA_360";
        }
        if (o == 4) {
            return "FRONT_PARKING_CAMERA_ACCESSORY";
        }
        if (o == 5) {
            return "REAR_PARKING_CAMERA_ALWAYS_ACTIVATED_DURING_REVERSE";
        }
        if (o == 6) {
            return "PARKING_CAMERA_360_ALWAYS_ACTIVATED_DURING_REVERSE";
        }
        if (o == 7) {
            return "PARKING_CAMERA_PREPARATION_FRONT_AND_REAR";
        }
        if (o == 8) {
            return "REAR_PARKING_CAMERA_GEN2";
        }
        if (o == 9) {
            return "REAR_PARKING_CAMERA_GEN2_ALWAYS_ACTIVATED_DURING_REVERSE";
        }
        if (o == 10) {
            return "PARKING_CAMERA_360_JAPAN";
        }
        if (o == 11) {
            return "PARKING_CAMERA_360_GEN2";
        }
        if (o == 12) {
            return "PARKING_CAMERA_360_GEN2_ALWAYS_ACTIVATED_DURING";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("WITHOUT_PARKING_CAMERA");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("REAR_PARKING_CAMERA");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("PARKING_CAMERA_360");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("FRONT_PARKING_CAMERA_ACCESSORY");
            flipped |= 4;
        }
        if ((o & 5) == 5) {
            list.add("REAR_PARKING_CAMERA_ALWAYS_ACTIVATED_DURING_REVERSE");
            flipped |= 5;
        }
        if ((o & 6) == 6) {
            list.add("PARKING_CAMERA_360_ALWAYS_ACTIVATED_DURING_REVERSE");
            flipped |= 6;
        }
        if ((o & 7) == 7) {
            list.add("PARKING_CAMERA_PREPARATION_FRONT_AND_REAR");
            flipped |= 7;
        }
        if ((o & 8) == 8) {
            list.add("REAR_PARKING_CAMERA_GEN2");
            flipped |= 8;
        }
        if ((o & 9) == 9) {
            list.add("REAR_PARKING_CAMERA_GEN2_ALWAYS_ACTIVATED_DURING_REVERSE");
            flipped |= 9;
        }
        if ((o & 10) == 10) {
            list.add("PARKING_CAMERA_360_JAPAN");
            flipped |= 10;
        }
        if ((o & 11) == 11) {
            list.add("PARKING_CAMERA_360_GEN2");
            flipped |= 11;
        }
        if ((o & 12) == 12) {
            list.add("PARKING_CAMERA_360_GEN2_ALWAYS_ACTIVATED_DURING");
            flipped |= 12;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
