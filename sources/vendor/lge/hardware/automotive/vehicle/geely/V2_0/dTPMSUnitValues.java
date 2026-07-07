package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class dTPMSUnitValues {
    public static final int Bar = 2;
    public static final int PSI = 1;
    public static final int kPa = 0;

    public static final String toString(int o) {
        if (o == 0) {
            return "kPa";
        }
        if (o == 1) {
            return "PSI";
        }
        if (o == 2) {
            return "Bar";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("kPa");
        if ((o & 1) == 1) {
            list.add("PSI");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("Bar");
            flipped |= 2;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
