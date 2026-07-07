package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class AMBSaveColorValues {
    public static final int DELETE = 1;
    public static final int SAVE = 0;

    public static final String toString(int o) {
        if (o == 0) {
            return "SAVE";
        }
        if (o == 1) {
            return "DELETE";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("SAVE");
        if ((o & 1) == 1) {
            list.add("DELETE");
            flipped = 0 | 1;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
