package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class ManualFanValues {
    public static final int ManualFan_1 = 1;
    public static final int ManualFan_2 = 2;
    public static final int ManualFan_3 = 3;
    public static final int ManualFan_4 = 4;
    public static final int ManualFan_5 = 5;
    public static final int ManualFan_6 = 6;
    public static final int ManualFan_Max = 7;
    public static final int ManualFan_Off = 0;

    public static final String toString(int o) {
        if (o == 0) {
            return "ManualFan_Off";
        }
        if (o == 1) {
            return "ManualFan_1";
        }
        if (o == 2) {
            return "ManualFan_2";
        }
        if (o == 3) {
            return "ManualFan_3";
        }
        if (o == 4) {
            return "ManualFan_4";
        }
        if (o == 5) {
            return "ManualFan_5";
        }
        if (o == 6) {
            return "ManualFan_6";
        }
        if (o == 7) {
            return "ManualFan_Max";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("ManualFan_Off");
        if ((o & 1) == 1) {
            list.add("ManualFan_1");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("ManualFan_2");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("ManualFan_3");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("ManualFan_4");
            flipped |= 4;
        }
        if ((o & 5) == 5) {
            list.add("ManualFan_5");
            flipped |= 5;
        }
        if ((o & 6) == 6) {
            list.add("ManualFan_6");
            flipped |= 6;
        }
        if ((o & 7) == 7) {
            list.add("ManualFan_Max");
            flipped |= 7;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
