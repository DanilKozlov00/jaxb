package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class SAPParkTypeValues {
    public static final int SAP_PARKTYPE_PARKIN = 1;
    public static final int SAP_PARKTYPE_PARKOUT = 0;

    public static final String toString(int o) {
        if (o == 0) {
            return "SAP_PARKTYPE_PARKOUT";
        }
        if (o == 1) {
            return "SAP_PARKTYPE_PARKIN";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("SAP_PARKTYPE_PARKOUT");
        if ((o & 1) == 1) {
            list.add("SAP_PARKTYPE_PARKIN");
            flipped = 0 | 1;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
