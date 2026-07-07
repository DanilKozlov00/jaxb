package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class iTPMSStrtCalValues {
    public static final int CAL = 0;
    public static final int NOT_SELECTED = -1;

    public static final String toString(int o) {
        if (o == -1) {
            return "NOT_SELECTED";
        }
        if (o == 0) {
            return "CAL";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & (-1)) == -1) {
            list.add("NOT_SELECTED");
            flipped = 0 | (-1);
        }
        list.add("CAL");
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
