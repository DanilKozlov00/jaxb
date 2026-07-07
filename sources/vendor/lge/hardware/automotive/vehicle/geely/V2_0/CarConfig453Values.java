package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig453Values {
    public static final int GNSS_RECEIVER_IN_IHU = 2;
    public static final int GNSS_RECEIVER_IN_IHU_AND_TEM2 = 4;
    public static final int GNSS_RECEIVER_IN_TEM2 = 3;
    public static final int WITHOUT_GNSS_RECEIVER = 1;

    public static final String toString(int o) {
        if (o == 1) {
            return "WITHOUT_GNSS_RECEIVER";
        }
        if (o == 2) {
            return "GNSS_RECEIVER_IN_IHU";
        }
        if (o == 3) {
            return "GNSS_RECEIVER_IN_TEM2";
        }
        if (o == 4) {
            return "GNSS_RECEIVER_IN_IHU_AND_TEM2";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("WITHOUT_GNSS_RECEIVER");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("GNSS_RECEIVER_IN_IHU");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("GNSS_RECEIVER_IN_TEM2");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("GNSS_RECEIVER_IN_IHU_AND_TEM2");
            flipped |= 4;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
