package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class dTPMSWarnLevelValues {
    public static final int HardWarn = 2;
    public static final int NoWarn = 0;
    public static final int SnsrFlt = 3;
    public static final int SoftWarn = 1;

    public static final String toString(int o) {
        if (o == 0) {
            return "NoWarn";
        }
        if (o == 1) {
            return "SoftWarn";
        }
        if (o == 2) {
            return "HardWarn";
        }
        if (o == 3) {
            return "SnsrFlt";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("NoWarn");
        if ((o & 1) == 1) {
            list.add("SoftWarn");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("HardWarn");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("SnsrFlt");
            flipped |= 3;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
