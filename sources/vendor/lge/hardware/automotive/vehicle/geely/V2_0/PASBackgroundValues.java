package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class PASBackgroundValues {
    public static final int PAS_BACKGROUND_BLACK = 1;
    public static final int PAS_BACKGROUND_TOPVIEW = 0;

    public static final String toString(int o) {
        if (o == 0) {
            return "PAS_BACKGROUND_TOPVIEW";
        }
        if (o == 1) {
            return "PAS_BACKGROUND_BLACK";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("PAS_BACKGROUND_TOPVIEW");
        if ((o & 1) == 1) {
            list.add("PAS_BACKGROUND_BLACK");
            flipped = 0 | 1;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
