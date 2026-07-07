package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig94Values {
    public static final int PASSIVE_ENTRY_PERSONAL_CAR_COMMUNICATOR_INCL_REMOTE_TAG = 2;
    public static final int WITHOUT_KEYLESS_ENTRY = 1;

    public static final String toString(int o) {
        if (o == 1) {
            return "WITHOUT_KEYLESS_ENTRY";
        }
        if (o == 2) {
            return "PASSIVE_ENTRY_PERSONAL_CAR_COMMUNICATOR_INCL_REMOTE_TAG";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("WITHOUT_KEYLESS_ENTRY");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("PASSIVE_ENTRY_PERSONAL_CAR_COMMUNICATOR_INCL_REMOTE_TAG");
            flipped |= 2;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
