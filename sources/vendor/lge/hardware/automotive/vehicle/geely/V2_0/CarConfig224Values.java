package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig224Values {
    public static final int WITHOUT_DEVICE_MIRRORING = 1;
    public static final int WITH_DEVICE_MIRRORING_AA = 3;
    public static final int WITH_DEVICE_MIRRORING_AA_AND_BCL = 7;
    public static final int WITH_DEVICE_MIRRORING_ACP = 2;
    public static final int WITH_DEVICE_MIRRORING_ACP_AND_AA = 4;
    public static final int WITH_DEVICE_MIRRORING_ACP_AND_AA_AND_BCL = 8;
    public static final int WITH_DEVICE_MIRRORING_ACP_AND_BCL = 6;
    public static final int WITH_DEVICE_MIRRORING_BCL = 5;

    public static final String toString(int o) {
        if (o == 1) {
            return "WITHOUT_DEVICE_MIRRORING";
        }
        if (o == 2) {
            return "WITH_DEVICE_MIRRORING_ACP";
        }
        if (o == 3) {
            return "WITH_DEVICE_MIRRORING_AA";
        }
        if (o == 4) {
            return "WITH_DEVICE_MIRRORING_ACP_AND_AA";
        }
        if (o == 5) {
            return "WITH_DEVICE_MIRRORING_BCL";
        }
        if (o == 6) {
            return "WITH_DEVICE_MIRRORING_ACP_AND_BCL";
        }
        if (o == 7) {
            return "WITH_DEVICE_MIRRORING_AA_AND_BCL";
        }
        if (o == 8) {
            return "WITH_DEVICE_MIRRORING_ACP_AND_AA_AND_BCL";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("WITHOUT_DEVICE_MIRRORING");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("WITH_DEVICE_MIRRORING_ACP");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("WITH_DEVICE_MIRRORING_AA");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("WITH_DEVICE_MIRRORING_ACP_AND_AA");
            flipped |= 4;
        }
        if ((o & 5) == 5) {
            list.add("WITH_DEVICE_MIRRORING_BCL");
            flipped |= 5;
        }
        if ((o & 6) == 6) {
            list.add("WITH_DEVICE_MIRRORING_ACP_AND_BCL");
            flipped |= 6;
        }
        if ((o & 7) == 7) {
            list.add("WITH_DEVICE_MIRRORING_AA_AND_BCL");
            flipped |= 7;
        }
        if ((o & 8) == 8) {
            list.add("WITH_DEVICE_MIRRORING_ACP_AND_AA_AND_BCL");
            flipped |= 8;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
