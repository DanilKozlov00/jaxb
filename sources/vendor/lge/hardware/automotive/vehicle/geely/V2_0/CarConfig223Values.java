package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig223Values {
    public static final int WITHOUT_CONNECTED_NAVIGATION_ENABLED_WITHOUT_INTERNET_MAP_SUPPORT = 1;
    public static final int WITHOUT_CONNECTED_NAVIGATION_ENABLED_WITH_INTERNET_MAP_SUPPORT = 2;
    public static final int WITH_CONNECTED_NAVIGATION_ENABLED_WITHOUT_INTERNET_MAP_SUPPORT = 3;
    public static final int WITH_CONNECTED_NAVIGATION_ENABLED_WITH_INTERNET_MAP_SUPPORT = 4;

    public static final String toString(int o) {
        if (o == 1) {
            return "WITHOUT_CONNECTED_NAVIGATION_ENABLED_WITHOUT_INTERNET_MAP_SUPPORT";
        }
        if (o == 2) {
            return "WITHOUT_CONNECTED_NAVIGATION_ENABLED_WITH_INTERNET_MAP_SUPPORT";
        }
        if (o == 3) {
            return "WITH_CONNECTED_NAVIGATION_ENABLED_WITHOUT_INTERNET_MAP_SUPPORT";
        }
        if (o == 4) {
            return "WITH_CONNECTED_NAVIGATION_ENABLED_WITH_INTERNET_MAP_SUPPORT";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("WITHOUT_CONNECTED_NAVIGATION_ENABLED_WITHOUT_INTERNET_MAP_SUPPORT");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("WITHOUT_CONNECTED_NAVIGATION_ENABLED_WITH_INTERNET_MAP_SUPPORT");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("WITH_CONNECTED_NAVIGATION_ENABLED_WITHOUT_INTERNET_MAP_SUPPORT");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("WITH_CONNECTED_NAVIGATION_ENABLED_WITH_INTERNET_MAP_SUPPORT");
            flipped |= 4;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
