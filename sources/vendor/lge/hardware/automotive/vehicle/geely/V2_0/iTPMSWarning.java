package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class iTPMSWarning {
    public static final int CMNWARN = 1;
    public static final int NOWARN = 0;
    public static final int SYSFAILR = 7;
    public static final int SYSUNAVI = 6;
    public static final int WARNFL = 2;
    public static final int WARNFR = 3;
    public static final int WARNRL = 4;
    public static final int WARNRR = 5;

    public static final String toString(int o) {
        if (o == 0) {
            return "NOWARN";
        }
        if (o == 1) {
            return "CMNWARN";
        }
        if (o == 2) {
            return "WARNFL";
        }
        if (o == 3) {
            return "WARNFR";
        }
        if (o == 4) {
            return "WARNRL";
        }
        if (o == 5) {
            return "WARNRR";
        }
        if (o == 6) {
            return "SYSUNAVI";
        }
        if (o == 7) {
            return "SYSFAILR";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("NOWARN");
        if ((o & 1) == 1) {
            list.add("CMNWARN");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("WARNFL");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("WARNFR");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("WARNRL");
            flipped |= 4;
        }
        if ((o & 5) == 5) {
            list.add("WARNRR");
            flipped |= 5;
        }
        if ((o & 6) == 6) {
            list.add("SYSUNAVI");
            flipped |= 6;
        }
        if ((o & 7) == 7) {
            list.add("SYSFAILR");
            flipped |= 7;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
