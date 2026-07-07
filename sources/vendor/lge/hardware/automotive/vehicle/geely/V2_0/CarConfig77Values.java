package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig77Values {
    public static final int WITHOUT_ASSISTANCE_SERVICES = 1;
    public static final int WITH_ASSISTANCE_SERVICES = 2;
    public static final int WITH_ASSISTANCE_SERVICES_ECALL_EU = 128;
    public static final int WITH_ASSISTANCE_SERVICES_ERA_GLONASS_RUSSIA = 129;

    public static final String toString(int o) {
        if (o == 1) {
            return "WITHOUT_ASSISTANCE_SERVICES";
        }
        if (o == 2) {
            return "WITH_ASSISTANCE_SERVICES";
        }
        if (o == 128) {
            return "WITH_ASSISTANCE_SERVICES_ECALL_EU";
        }
        if (o == 129) {
            return "WITH_ASSISTANCE_SERVICES_ERA_GLONASS_RUSSIA";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("WITHOUT_ASSISTANCE_SERVICES");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("WITH_ASSISTANCE_SERVICES");
            flipped |= 2;
        }
        if ((o & 128) == 128) {
            list.add("WITH_ASSISTANCE_SERVICES_ECALL_EU");
            flipped |= 128;
        }
        if ((o & 129) == 129) {
            list.add("WITH_ASSISTANCE_SERVICES_ERA_GLONASS_RUSSIA");
            flipped |= 129;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
