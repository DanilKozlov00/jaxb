package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class ActiveHighBeamValues {
    public static final int ACTHIGHBEAM_FAST = 2;
    public static final int ACTHIGHBEAM_NORMAL = 1;
    public static final int ACTHIGHBEAM_SLOW = 0;

    public static final String toString(int o) {
        if (o == 0) {
            return "ACTHIGHBEAM_SLOW";
        }
        if (o == 1) {
            return "ACTHIGHBEAM_NORMAL";
        }
        if (o == 2) {
            return "ACTHIGHBEAM_FAST";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("ACTHIGHBEAM_SLOW");
        if ((o & 1) == 1) {
            list.add("ACTHIGHBEAM_NORMAL");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("ACTHIGHBEAM_FAST");
            flipped |= 2;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
