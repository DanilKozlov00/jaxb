package vendor.lge.hardware.automotive.persistence.geely.V1_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class TableId {
    public static final byte CARCONFIG = 10;
    public static final byte PERSISTENT = 0;
    public static final byte PROFILE1 = 1;
    public static final byte PROFILE11 = 7;
    public static final byte PROFILE12 = 8;
    public static final byte PROFILE13 = 9;
    public static final byte PROFILE2 = 2;
    public static final byte PROFILE3 = 3;
    public static final byte PROFILE4 = 4;
    public static final byte PROFILE5 = 5;
    public static final byte PROFILE6 = 6;
    public static final byte TABLE_MAX = 11;

    public static final String toString(byte o) {
        if (o == 0) {
            return "PERSISTENT";
        }
        if (o == 1) {
            return "PROFILE1";
        }
        if (o == 2) {
            return "PROFILE2";
        }
        if (o == 3) {
            return "PROFILE3";
        }
        if (o == 4) {
            return "PROFILE4";
        }
        if (o == 5) {
            return "PROFILE5";
        }
        if (o == 6) {
            return "PROFILE6";
        }
        if (o == 7) {
            return "PROFILE11";
        }
        if (o == 8) {
            return "PROFILE12";
        }
        if (o == 9) {
            return "PROFILE13";
        }
        if (o == 10) {
            return "CARCONFIG";
        }
        if (o == 11) {
            return "TABLE_MAX";
        }
        return "0x" + Integer.toHexString(Byte.toUnsignedInt(o));
    }

    public static final String dumpBitfield(byte o) {
        ArrayList<String> list = new ArrayList<>();
        byte flipped = 0;
        list.add("PERSISTENT");
        if ((o & 1) == 1) {
            list.add("PROFILE1");
            flipped = (byte) (0 | 1);
        }
        if ((o & 2) == 2) {
            list.add("PROFILE2");
            flipped = (byte) (flipped | 2);
        }
        if ((o & 3) == 3) {
            list.add("PROFILE3");
            flipped = (byte) (flipped | 3);
        }
        if ((o & 4) == 4) {
            list.add("PROFILE4");
            flipped = (byte) (flipped | 4);
        }
        if ((o & 5) == 5) {
            list.add("PROFILE5");
            flipped = (byte) (flipped | 5);
        }
        if ((o & 6) == 6) {
            list.add("PROFILE6");
            flipped = (byte) (flipped | 6);
        }
        if ((o & 7) == 7) {
            list.add("PROFILE11");
            flipped = (byte) (flipped | 7);
        }
        if ((o & 8) == 8) {
            list.add("PROFILE12");
            flipped = (byte) (flipped | 8);
        }
        if ((o & 9) == 9) {
            list.add("PROFILE13");
            flipped = (byte) (flipped | 9);
        }
        if ((o & 10) == 10) {
            list.add("CARCONFIG");
            flipped = (byte) (flipped | 10);
        }
        if ((o & TABLE_MAX) == 11) {
            list.add("TABLE_MAX");
            flipped = (byte) (flipped | TABLE_MAX);
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString(Byte.toUnsignedInt((byte) ((~flipped) & o))));
        }
        return String.join(" | ", list);
    }
}
