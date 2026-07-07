package vendor.lge.hardware.automotive.telematics.geely.iplm.V1_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class IplmError {
    public static final int INVALID_ARGUMENT = 7;
    public static final int INVALID_PRIO = 2;
    public static final int INVALID_RESGROUP = 1;
    public static final int IPACTIVITY_SUCCESS = 0;
    public static final int IPLM_MAX = 100;
    public static final int SERVICE_NOT_INITIALIZED = 3;
    public static final int TIMEOUT_ERROR = 5;
    public static final int UNLOCKED_GROUP = 4;
    public static final int WRONG_HANDLE = 6;

    public static final String toString(int o) {
        if (o == 0) {
            return "IPACTIVITY_SUCCESS";
        }
        if (o == 1) {
            return "INVALID_RESGROUP";
        }
        if (o == 2) {
            return "INVALID_PRIO";
        }
        if (o == 3) {
            return "SERVICE_NOT_INITIALIZED";
        }
        if (o == 4) {
            return "UNLOCKED_GROUP";
        }
        if (o == 5) {
            return "TIMEOUT_ERROR";
        }
        if (o == 6) {
            return "WRONG_HANDLE";
        }
        if (o == 7) {
            return "INVALID_ARGUMENT";
        }
        if (o == 100) {
            return "IPLM_MAX";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("IPACTIVITY_SUCCESS");
        if ((o & 1) == 1) {
            list.add("INVALID_RESGROUP");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("INVALID_PRIO");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("SERVICE_NOT_INITIALIZED");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("UNLOCKED_GROUP");
            flipped |= 4;
        }
        if ((o & 5) == 5) {
            list.add("TIMEOUT_ERROR");
            flipped |= 5;
        }
        if ((o & 6) == 6) {
            list.add("WRONG_HANDLE");
            flipped |= 6;
        }
        if ((o & 7) == 7) {
            list.add("INVALID_ARGUMENT");
            flipped |= 7;
        }
        if ((o & 100) == 100) {
            list.add("IPLM_MAX");
            flipped |= 100;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
