package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig107Values {
    public static final int DDRL_IN_ALL_POSITIONS = 5;
    public static final int DDRL_IN_POS_0_USER_CONFIGURABLE = 3;
    public static final int DDRL_IN_POS_AUTO_USER_CONFIGURABLE = 4;
    public static final int DDRL_NOT_TOGETHER_WITH_POSITION_LIGHT = 1;
    public static final int DRL_WITH_NO_REAR_POSITION_LIGHT = 128;
    public static final int DRL_WITH_SML_NO_REAR_POSITION_LIGHT = 129;
    public static final int WITHOUT_DDRL = 2;
    public static final int WITHOUT_DDRL_WITH_POSITION_LIGHT_AFTER_MARKET = 6;

    public static final String toString(int o) {
        if (o == 1) {
            return "DDRL_NOT_TOGETHER_WITH_POSITION_LIGHT";
        }
        if (o == 2) {
            return "WITHOUT_DDRL";
        }
        if (o == 3) {
            return "DDRL_IN_POS_0_USER_CONFIGURABLE";
        }
        if (o == 4) {
            return "DDRL_IN_POS_AUTO_USER_CONFIGURABLE";
        }
        if (o == 5) {
            return "DDRL_IN_ALL_POSITIONS";
        }
        if (o == 6) {
            return "WITHOUT_DDRL_WITH_POSITION_LIGHT_AFTER_MARKET";
        }
        if (o == 128) {
            return "DRL_WITH_NO_REAR_POSITION_LIGHT";
        }
        if (o == 129) {
            return "DRL_WITH_SML_NO_REAR_POSITION_LIGHT";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("DDRL_NOT_TOGETHER_WITH_POSITION_LIGHT");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("WITHOUT_DDRL");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("DDRL_IN_POS_0_USER_CONFIGURABLE");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("DDRL_IN_POS_AUTO_USER_CONFIGURABLE");
            flipped |= 4;
        }
        if ((o & 5) == 5) {
            list.add("DDRL_IN_ALL_POSITIONS");
            flipped |= 5;
        }
        if ((o & 6) == 6) {
            list.add("WITHOUT_DDRL_WITH_POSITION_LIGHT_AFTER_MARKET");
            flipped |= 6;
        }
        if ((o & 128) == 128) {
            list.add("DRL_WITH_NO_REAR_POSITION_LIGHT");
            flipped |= 128;
        }
        if ((o & 129) == 129) {
            list.add("DRL_WITH_SML_NO_REAR_POSITION_LIGHT");
            flipped |= 129;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
