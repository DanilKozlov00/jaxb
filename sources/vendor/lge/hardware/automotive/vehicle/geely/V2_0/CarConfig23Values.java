package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig23Values {
    public static final int ADAPTIVE_CRUISE_CONTROL_LEVEL1 = 3;
    public static final int ADAPTIVE_CRUISE_CONTROL_LEVEL2 = 6;
    public static final int ADAPTIVE_CRUISE_CONTROL_LEVEL3 = 8;
    public static final int ADAPTIVE_CRUISE_CONTROL_STOP_N_GO_LEVEL1 = 4;
    public static final int ADAPTIVE_CRUISE_CONTROL_STOP_N_GO_LEVEL2 = 7;
    public static final int ADAPTIVE_CRUISE_CONTROL_STOP_N_GO_LEVEL3 = 9;
    public static final int CRUISE_CONTROL = 2;
    public static final int NOT_IN_USE = 5;
    public static final int NO_CRUISE_CONTROL = 1;

    public static final String toString(int o) {
        if (o == 1) {
            return "NO_CRUISE_CONTROL";
        }
        if (o == 2) {
            return "CRUISE_CONTROL";
        }
        if (o == 3) {
            return "ADAPTIVE_CRUISE_CONTROL_LEVEL1";
        }
        if (o == 4) {
            return "ADAPTIVE_CRUISE_CONTROL_STOP_N_GO_LEVEL1";
        }
        if (o == 5) {
            return "NOT_IN_USE";
        }
        if (o == 6) {
            return "ADAPTIVE_CRUISE_CONTROL_LEVEL2";
        }
        if (o == 7) {
            return "ADAPTIVE_CRUISE_CONTROL_STOP_N_GO_LEVEL2";
        }
        if (o == 8) {
            return "ADAPTIVE_CRUISE_CONTROL_LEVEL3";
        }
        if (o == 9) {
            return "ADAPTIVE_CRUISE_CONTROL_STOP_N_GO_LEVEL3";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("NO_CRUISE_CONTROL");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("CRUISE_CONTROL");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("ADAPTIVE_CRUISE_CONTROL_LEVEL1");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("ADAPTIVE_CRUISE_CONTROL_STOP_N_GO_LEVEL1");
            flipped |= 4;
        }
        if ((o & 5) == 5) {
            list.add("NOT_IN_USE");
            flipped |= 5;
        }
        if ((o & 6) == 6) {
            list.add("ADAPTIVE_CRUISE_CONTROL_LEVEL2");
            flipped |= 6;
        }
        if ((o & 7) == 7) {
            list.add("ADAPTIVE_CRUISE_CONTROL_STOP_N_GO_LEVEL2");
            flipped |= 7;
        }
        if ((o & 8) == 8) {
            list.add("ADAPTIVE_CRUISE_CONTROL_LEVEL3");
            flipped |= 8;
        }
        if ((o & 9) == 9) {
            list.add("ADAPTIVE_CRUISE_CONTROL_STOP_N_GO_LEVEL3");
            flipped |= 9;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
