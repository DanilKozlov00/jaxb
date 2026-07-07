package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class SpeechRoofControlValues {
    public static final int ROOFCTRL_CLOSE_SUNCURT = 4;
    public static final int ROOFCTRL_CLOSE_SUNROOF = 1;
    public static final int ROOFCTRL_HALF_OPEN_SUNROOF = 2;
    public static final int ROOFCTRL_IDLE = 0;
    public static final int ROOFCTRL_OPEN_SUNCURT = 5;
    public static final int ROOFCTRL_OPEN_SUNROOF = 3;
    public static final int ROOFCTRL_STOP = 7;
    public static final int ROOFCTRL_TILT_OPEN = 6;

    public static final String toString(int o) {
        if (o == 0) {
            return "ROOFCTRL_IDLE";
        }
        if (o == 1) {
            return "ROOFCTRL_CLOSE_SUNROOF";
        }
        if (o == 2) {
            return "ROOFCTRL_HALF_OPEN_SUNROOF";
        }
        if (o == 3) {
            return "ROOFCTRL_OPEN_SUNROOF";
        }
        if (o == 4) {
            return "ROOFCTRL_CLOSE_SUNCURT";
        }
        if (o == 5) {
            return "ROOFCTRL_OPEN_SUNCURT";
        }
        if (o == 6) {
            return "ROOFCTRL_TILT_OPEN";
        }
        if (o == 7) {
            return "ROOFCTRL_STOP";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("ROOFCTRL_IDLE");
        if ((o & 1) == 1) {
            list.add("ROOFCTRL_CLOSE_SUNROOF");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("ROOFCTRL_HALF_OPEN_SUNROOF");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("ROOFCTRL_OPEN_SUNROOF");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("ROOFCTRL_CLOSE_SUNCURT");
            flipped |= 4;
        }
        if ((o & 5) == 5) {
            list.add("ROOFCTRL_OPEN_SUNCURT");
            flipped |= 5;
        }
        if ((o & 6) == 6) {
            list.add("ROOFCTRL_TILT_OPEN");
            flipped |= 6;
        }
        if ((o & 7) == 7) {
            list.add("ROOFCTRL_STOP");
            flipped |= 7;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
