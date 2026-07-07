package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class DrivenDistanceValues {
    public static final int DRV_DIS_KM_H = 0;
    public static final int DRV_DIS_MPH = 1;

    public static final String toString(int o) {
        if (o == 0) {
            return "DRV_DIS_KM_H";
        }
        if (o == 1) {
            return "DRV_DIS_MPH";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("DRV_DIS_KM_H");
        if ((o & 1) == 1) {
            list.add("DRV_DIS_MPH");
            flipped = 0 | 1;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
