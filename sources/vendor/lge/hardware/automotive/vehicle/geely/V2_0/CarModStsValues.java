package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarModStsValues {
    public static final int CRASH = 3;
    public static final int DYNO = 5;
    public static final int FACTORY = 2;
    public static final int NORMAL = 0;
    public static final int TRANSPORT = 1;

    public static final String toString(int o) {
        if (o == 0) {
            return "NORMAL";
        }
        if (o == 1) {
            return "TRANSPORT";
        }
        if (o == 2) {
            return "FACTORY";
        }
        if (o == 3) {
            return "CRASH";
        }
        if (o == 5) {
            return "DYNO";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("NORMAL");
        if ((o & 1) == 1) {
            list.add("TRANSPORT");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("FACTORY");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("CRASH");
            flipped |= 3;
        }
        if ((o & 5) == 5) {
            list.add("DYNO");
            flipped |= 5;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
