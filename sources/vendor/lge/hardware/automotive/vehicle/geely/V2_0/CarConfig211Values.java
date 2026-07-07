package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig211Values {
    public static final int TRAILER_MODULE_13_POS_SOCKET_FIXED_TOWBAR = 2;
    public static final int TRAILER_MODULE_13_POS_SOCKET_SEMI_EL_RETRACTABLE_TOWBAR = 4;
    public static final int TRAILER_MODULE_4_7_POS_SOCKET_FIXED_TOWBAR = 3;
    public static final int TRAILER_MODULE_4_7_POS_SOCKET_SEMI_EL_RETRACTABLE_TOWBAR = 5;
    public static final int WITHOUT_TRAILER_MODULE = 1;

    public static final String toString(int o) {
        if (o == 1) {
            return "WITHOUT_TRAILER_MODULE";
        }
        if (o == 2) {
            return "TRAILER_MODULE_13_POS_SOCKET_FIXED_TOWBAR";
        }
        if (o == 3) {
            return "TRAILER_MODULE_4_7_POS_SOCKET_FIXED_TOWBAR";
        }
        if (o == 4) {
            return "TRAILER_MODULE_13_POS_SOCKET_SEMI_EL_RETRACTABLE_TOWBAR";
        }
        if (o == 5) {
            return "TRAILER_MODULE_4_7_POS_SOCKET_SEMI_EL_RETRACTABLE_TOWBAR";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("WITHOUT_TRAILER_MODULE");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("TRAILER_MODULE_13_POS_SOCKET_FIXED_TOWBAR");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("TRAILER_MODULE_4_7_POS_SOCKET_FIXED_TOWBAR");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("TRAILER_MODULE_13_POS_SOCKET_SEMI_EL_RETRACTABLE_TOWBAR");
            flipped |= 4;
        }
        if ((o & 5) == 5) {
            list.add("TRAILER_MODULE_4_7_POS_SOCKET_SEMI_EL_RETRACTABLE_TOWBAR");
            flipped |= 5;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
