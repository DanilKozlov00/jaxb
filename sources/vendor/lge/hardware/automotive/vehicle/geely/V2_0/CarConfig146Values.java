package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig146Values {
    public static final int WITHOUT_COLLISION_MITIGATION_SUPPORT_FRONT = 1;
    public static final int WITH_COLLISION_MITIGATION_SUPPORT_FRONT_ARGUS = 4;
    public static final int WITH_COLLISION_MITIGATION_SUPPORT_FRONT_VER1 = 2;
    public static final int WITH_COLLISION_MITIGATION_SUPPORT_FRONT_VER2 = 3;

    public static final String toString(int o) {
        if (o == 1) {
            return "WITHOUT_COLLISION_MITIGATION_SUPPORT_FRONT";
        }
        if (o == 2) {
            return "WITH_COLLISION_MITIGATION_SUPPORT_FRONT_VER1";
        }
        if (o == 3) {
            return "WITH_COLLISION_MITIGATION_SUPPORT_FRONT_VER2";
        }
        if (o == 4) {
            return "WITH_COLLISION_MITIGATION_SUPPORT_FRONT_ARGUS";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("WITHOUT_COLLISION_MITIGATION_SUPPORT_FRONT");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("WITH_COLLISION_MITIGATION_SUPPORT_FRONT_VER1");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("WITH_COLLISION_MITIGATION_SUPPORT_FRONT_VER2");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("WITH_COLLISION_MITIGATION_SUPPORT_FRONT_ARGUS");
            flipped |= 4;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
