package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig8Values {
    public static final int LEFT_HAND_DRIVE = 1;
    public static final int RIGHT_HAND_DRIVE = 2;

    public static final String toString(int o) {
        if (o == 1) {
            return "LEFT_HAND_DRIVE";
        }
        if (o == 2) {
            return "RIGHT_HAND_DRIVE";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("LEFT_HAND_DRIVE");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("RIGHT_HAND_DRIVE");
            flipped |= 2;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
