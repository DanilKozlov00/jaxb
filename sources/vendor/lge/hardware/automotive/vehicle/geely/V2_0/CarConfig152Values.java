package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig152Values {
    public static final int BLIND_SPOT_INFORMATION_SYSTEM_WITH_CTA = 2;
    public static final int BLIS_SYSTEM_WITH_AUDIO_AND_CTA_FOR_GEELY = 4;
    public static final int WITHOUT_BLIND_SPOT_INFORMATION_SYSTEM = 1;
    public static final int WITHOUT_BLIND_SPOT_INFORMATION_SYSTEM_SENSORS_FITTED = 3;

    public static final String toString(int o) {
        if (o == 1) {
            return "WITHOUT_BLIND_SPOT_INFORMATION_SYSTEM";
        }
        if (o == 2) {
            return "BLIND_SPOT_INFORMATION_SYSTEM_WITH_CTA";
        }
        if (o == 3) {
            return "WITHOUT_BLIND_SPOT_INFORMATION_SYSTEM_SENSORS_FITTED";
        }
        if (o == 4) {
            return "BLIS_SYSTEM_WITH_AUDIO_AND_CTA_FOR_GEELY";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("WITHOUT_BLIND_SPOT_INFORMATION_SYSTEM");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("BLIND_SPOT_INFORMATION_SYSTEM_WITH_CTA");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("WITHOUT_BLIND_SPOT_INFORMATION_SYSTEM_SENSORS_FITTED");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("BLIS_SYSTEM_WITH_AUDIO_AND_CTA_FOR_GEELY");
            flipped |= 4;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
