package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class SAPCbParkInTypeValues {
    public static final int SAP_CB_PARKINTYPE_PERP = 0;
    public static final int SAP_CB_PARKINTYPE_RARA = 1;

    public static final String toString(int o) {
        if (o == 0) {
            return "SAP_CB_PARKINTYPE_PERP";
        }
        if (o == 1) {
            return "SAP_CB_PARKINTYPE_RARA";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("SAP_CB_PARKINTYPE_PERP");
        if ((o & 1) == 1) {
            list.add("SAP_CB_PARKINTYPE_RARA");
            flipped = 0 | 1;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
