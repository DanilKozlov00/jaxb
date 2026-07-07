package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class UsgModStsValues {
    public static final int ABANDON = 0;
    public static final int ACTIVE = 11;
    public static final int CONVENIENCE = 2;
    public static final int DRIVING = 13;
    public static final int INACTIVE = 1;

    public static final String toString(int o) {
        if (o == 0) {
            return "ABANDON";
        }
        if (o == 1) {
            return "INACTIVE";
        }
        if (o == 2) {
            return "CONVENIENCE";
        }
        if (o == 11) {
            return "ACTIVE";
        }
        if (o == 13) {
            return "DRIVING";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("ABANDON");
        if ((o & 1) == 1) {
            list.add("INACTIVE");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("CONVENIENCE");
            flipped |= 2;
        }
        if ((o & 11) == 11) {
            list.add("ACTIVE");
            flipped |= 11;
        }
        if ((o & 13) == 13) {
            list.add("DRIVING");
            flipped |= 13;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
