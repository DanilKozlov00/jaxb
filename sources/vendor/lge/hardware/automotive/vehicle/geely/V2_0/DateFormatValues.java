package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class DateFormatValues {
    public static final int DATE_DD_MM_YY = 1;
    public static final int DATE_YYYY_MM_DD = 0;

    public static final String toString(int o) {
        if (o == 0) {
            return "DATE_YYYY_MM_DD";
        }
        if (o == 1) {
            return "DATE_DD_MM_YY";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("DATE_YYYY_MM_DD");
        if ((o & 1) == 1) {
            list.add("DATE_DD_MM_YY");
            flipped = 0 | 1;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
