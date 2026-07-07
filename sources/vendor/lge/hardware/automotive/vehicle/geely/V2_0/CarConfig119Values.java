package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig119Values {
    public static final int WITHOUT_AUXILIARY_LIGHTS = 1;
    public static final int WITH_AUXILIARY_LIGHTS = 2;

    public static final String toString(int o) {
        if (o == 1) {
            return "WITHOUT_AUXILIARY_LIGHTS";
        }
        if (o == 2) {
            return "WITH_AUXILIARY_LIGHTS";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("WITHOUT_AUXILIARY_LIGHTS");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("WITH_AUXILIARY_LIGHTS");
            flipped |= 2;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
