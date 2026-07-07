package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class SpeechTailControlValues {
    public static final int TAILCTRL_CLOSE = 1;
    public static final int TAILCTRL_IDLE = 0;
    public static final int TAILCTRL_OPEN = 2;
    public static final int TAILCTRL_STOP = 3;

    public static final String toString(int o) {
        if (o == 0) {
            return "TAILCTRL_IDLE";
        }
        if (o == 1) {
            return "TAILCTRL_CLOSE";
        }
        if (o == 2) {
            return "TAILCTRL_OPEN";
        }
        if (o == 3) {
            return "TAILCTRL_STOP";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("TAILCTRL_IDLE");
        if ((o & 1) == 1) {
            list.add("TAILCTRL_CLOSE");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("TAILCTRL_OPEN");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("TAILCTRL_STOP");
            flipped |= 3;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
