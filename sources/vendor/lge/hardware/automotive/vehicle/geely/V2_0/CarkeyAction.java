package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarkeyAction {
    public static final int Connect = 1;
    public static final int Disconnect = 2;
    public static final int Initalize = 4;
    public static final int MessageAck = 3;
    public static final int None = 0;

    public static final String toString(int o) {
        if (o == 0) {
            return "None";
        }
        if (o == 1) {
            return "Connect";
        }
        if (o == 2) {
            return "Disconnect";
        }
        if (o == 3) {
            return "MessageAck";
        }
        if (o == 4) {
            return "Initalize";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("None");
        if ((o & 1) == 1) {
            list.add("Connect");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("Disconnect");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("MessageAck");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("Initalize");
            flipped |= 4;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
