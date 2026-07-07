package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig450Values {
    public static final int WITHOUT_NFC_AND_WITHOUT_WPC = 1;
    public static final int WITH_NFC_AND_WITH_WPC = 4;
    public static final int WITH_ONLY_NFC = 2;
    public static final int WITH_ONLY_WPC = 3;

    public static final String toString(int o) {
        if (o == 1) {
            return "WITHOUT_NFC_AND_WITHOUT_WPC";
        }
        if (o == 2) {
            return "WITH_ONLY_NFC";
        }
        if (o == 3) {
            return "WITH_ONLY_WPC";
        }
        if (o == 4) {
            return "WITH_NFC_AND_WITH_WPC";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("WITHOUT_NFC_AND_WITHOUT_WPC");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("WITH_ONLY_NFC");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("WITH_ONLY_WPC");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("WITH_NFC_AND_WITH_WPC");
            flipped |= 4;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
