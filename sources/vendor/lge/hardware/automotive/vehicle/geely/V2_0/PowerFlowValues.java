package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class PowerFlowValues {
    public static final int BOOST = 2;
    public static final int EAWD = 3;
    public static final int ELECTRIC_DRIVE = 6;
    public static final int ENGINE_OFF_REGEN_BRAKE = 10;
    public static final int ENGINE_ONLY = 4;
    public static final int ENGINE_ONLY_AND_CHARGE = 5;
    public static final int ENGINE_ON_REGEN_BRAKE = 11;
    public static final int ENGINE_ON_REGEN_BRAKE_CHARGE = 12;
    public static final int MAIN_CHARGING = 1;
    public static final int NOT_READY = 0;
    public static final int STANDSTILL_ENGINE_OFF = 7;
    public static final int STANDSTILL_ENGINE_ON = 8;
    public static final int STANDSTILL_ENGINE_ON_CHARGE = 9;

    public static final String toString(int o) {
        if (o == 0) {
            return "NOT_READY";
        }
        if (o == 1) {
            return "MAIN_CHARGING";
        }
        if (o == 2) {
            return "BOOST";
        }
        if (o == 3) {
            return "EAWD";
        }
        if (o == 4) {
            return "ENGINE_ONLY";
        }
        if (o == 5) {
            return "ENGINE_ONLY_AND_CHARGE";
        }
        if (o == 6) {
            return "ELECTRIC_DRIVE";
        }
        if (o == 7) {
            return "STANDSTILL_ENGINE_OFF";
        }
        if (o == 8) {
            return "STANDSTILL_ENGINE_ON";
        }
        if (o == 9) {
            return "STANDSTILL_ENGINE_ON_CHARGE";
        }
        if (o == 10) {
            return "ENGINE_OFF_REGEN_BRAKE";
        }
        if (o == 11) {
            return "ENGINE_ON_REGEN_BRAKE";
        }
        if (o == 12) {
            return "ENGINE_ON_REGEN_BRAKE_CHARGE";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("NOT_READY");
        if ((o & 1) == 1) {
            list.add("MAIN_CHARGING");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("BOOST");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("EAWD");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("ENGINE_ONLY");
            flipped |= 4;
        }
        if ((o & 5) == 5) {
            list.add("ENGINE_ONLY_AND_CHARGE");
            flipped |= 5;
        }
        if ((o & 6) == 6) {
            list.add("ELECTRIC_DRIVE");
            flipped |= 6;
        }
        if ((o & 7) == 7) {
            list.add("STANDSTILL_ENGINE_OFF");
            flipped |= 7;
        }
        if ((o & 8) == 8) {
            list.add("STANDSTILL_ENGINE_ON");
            flipped |= 8;
        }
        if ((o & 9) == 9) {
            list.add("STANDSTILL_ENGINE_ON_CHARGE");
            flipped |= 9;
        }
        if ((o & 10) == 10) {
            list.add("ENGINE_OFF_REGEN_BRAKE");
            flipped |= 10;
        }
        if ((o & 11) == 11) {
            list.add("ENGINE_ON_REGEN_BRAKE");
            flipped |= 11;
        }
        if ((o & 12) == 12) {
            list.add("ENGINE_ON_REGEN_BRAKE_CHARGE");
            flipped |= 12;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
