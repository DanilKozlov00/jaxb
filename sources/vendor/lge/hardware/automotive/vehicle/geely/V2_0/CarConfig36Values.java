package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig36Values {
    public static final int ADJUSTABLE_SPEED_LIMITER = 2;
    public static final int ASL_AND_AVSL = 3;
    public static final int AVSL = 4;
    public static final int WITHOUT_ADJUSTABLE_SPEED_LIMITER = 1;

    public static final String toString(int o) {
        if (o == 1) {
            return "WITHOUT_ADJUSTABLE_SPEED_LIMITER";
        }
        if (o == 2) {
            return "ADJUSTABLE_SPEED_LIMITER";
        }
        if (o == 3) {
            return "ASL_AND_AVSL";
        }
        if (o == 4) {
            return "AVSL";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("WITHOUT_ADJUSTABLE_SPEED_LIMITER");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("ADJUSTABLE_SPEED_LIMITER");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("ASL_AND_AVSL");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("AVSL");
            flipped |= 4;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
