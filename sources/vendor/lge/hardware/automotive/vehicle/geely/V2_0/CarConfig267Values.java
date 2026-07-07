package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig267Values {
    public static final int INDIRECT_TPMS_BASIC_ALGORITHM = 2;
    public static final int INDIRECT_TPMS_CHINA_ALGORITHM = 5;
    public static final int INDIRECT_TPMS_EU_ALGORITHM = 4;
    public static final int INDIRECT_TPMS_US_ALGORITHM = 3;
    public static final int WITHOUT_INDIRECT_TYRE_PRESSURE_MONITORING_SYSTEM = 1;

    public static final String toString(int o) {
        if (o == 1) {
            return "WITHOUT_INDIRECT_TYRE_PRESSURE_MONITORING_SYSTEM";
        }
        if (o == 2) {
            return "INDIRECT_TPMS_BASIC_ALGORITHM";
        }
        if (o == 3) {
            return "INDIRECT_TPMS_US_ALGORITHM";
        }
        if (o == 4) {
            return "INDIRECT_TPMS_EU_ALGORITHM";
        }
        if (o == 5) {
            return "INDIRECT_TPMS_CHINA_ALGORITHM";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("WITHOUT_INDIRECT_TYRE_PRESSURE_MONITORING_SYSTEM");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("INDIRECT_TPMS_BASIC_ALGORITHM");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("INDIRECT_TPMS_US_ALGORITHM");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("INDIRECT_TPMS_EU_ALGORITHM");
            flipped |= 4;
        }
        if ((o & 5) == 5) {
            list.add("INDIRECT_TPMS_CHINA_ALGORITHM");
            flipped |= 5;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
