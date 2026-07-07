package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig483Values {
    public static final int WITHOUT_DIGITAL_VIDEO_RECORDER = 1;
    public static final int WITH_DIGITAL_VIDEO_RECORDER = 2;

    public static final String toString(int o) {
        if (o == 1) {
            return "WITHOUT_DIGITAL_VIDEO_RECORDER";
        }
        if (o == 2) {
            return "WITH_DIGITAL_VIDEO_RECORDER";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("WITHOUT_DIGITAL_VIDEO_RECORDER");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("WITH_DIGITAL_VIDEO_RECORDER");
            flipped |= 2;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
