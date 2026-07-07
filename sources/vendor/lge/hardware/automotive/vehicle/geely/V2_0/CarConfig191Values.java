package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig191Values {
    public static final int WITHOUT_TELEMATIC_MODULE = 1;
    public static final int WITH_TELEMATIC_MODULE = 2;
    public static final int WITH_TELEMATIC_MODULE_BRAZIL = 3;
    public static final int WITH_TELEMATIC_MODULE_CHINA = 5;
    public static final int WITH_TELEMATIC_MODULE_LOW_LTE = 6;
    public static final int WITH_TELEMATIC_MODULE_ONLY_ECALL_VOLVO_EMERGENCY_CALL = 8;
    public static final int WITH_TELEMATIC_MODULE_RUSSIA = 7;
    public static final int WITH_TELEMATIC_MODULE_USA_CDN = 4;

    public static final String toString(int o) {
        if (o == 1) {
            return "WITHOUT_TELEMATIC_MODULE";
        }
        if (o == 2) {
            return "WITH_TELEMATIC_MODULE";
        }
        if (o == 3) {
            return "WITH_TELEMATIC_MODULE_BRAZIL";
        }
        if (o == 4) {
            return "WITH_TELEMATIC_MODULE_USA_CDN";
        }
        if (o == 5) {
            return "WITH_TELEMATIC_MODULE_CHINA";
        }
        if (o == 6) {
            return "WITH_TELEMATIC_MODULE_LOW_LTE";
        }
        if (o == 7) {
            return "WITH_TELEMATIC_MODULE_RUSSIA";
        }
        if (o == 8) {
            return "WITH_TELEMATIC_MODULE_ONLY_ECALL_VOLVO_EMERGENCY_CALL";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("WITHOUT_TELEMATIC_MODULE");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("WITH_TELEMATIC_MODULE");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("WITH_TELEMATIC_MODULE_BRAZIL");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("WITH_TELEMATIC_MODULE_USA_CDN");
            flipped |= 4;
        }
        if ((o & 5) == 5) {
            list.add("WITH_TELEMATIC_MODULE_CHINA");
            flipped |= 5;
        }
        if ((o & 6) == 6) {
            list.add("WITH_TELEMATIC_MODULE_LOW_LTE");
            flipped |= 6;
        }
        if ((o & 7) == 7) {
            list.add("WITH_TELEMATIC_MODULE_RUSSIA");
            flipped |= 7;
        }
        if ((o & 8) == 8) {
            list.add("WITH_TELEMATIC_MODULE_ONLY_ECALL_VOLVO_EMERGENCY_CALL");
            flipped |= 8;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
