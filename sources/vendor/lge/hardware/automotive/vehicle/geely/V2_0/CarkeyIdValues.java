package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarkeyIdValues {
    public static final int Key0 = 0;
    public static final int Key1 = 1;
    public static final int Key10 = 10;
    public static final int Key11 = 11;
    public static final int Key2 = 2;
    public static final int Key3 = 3;
    public static final int Key4 = 4;
    public static final int Key5 = 5;
    public static final int Key6 = 6;
    public static final int Key7 = 7;
    public static final int Key8 = 8;
    public static final int Key9 = 9;
    public static final int None = 12;

    public static final String toString(int o) {
        if (o == 0) {
            return "Key0";
        }
        if (o == 1) {
            return "Key1";
        }
        if (o == 2) {
            return "Key2";
        }
        if (o == 3) {
            return "Key3";
        }
        if (o == 4) {
            return "Key4";
        }
        if (o == 5) {
            return "Key5";
        }
        if (o == 6) {
            return "Key6";
        }
        if (o == 7) {
            return "Key7";
        }
        if (o == 8) {
            return "Key8";
        }
        if (o == 9) {
            return "Key9";
        }
        if (o == 10) {
            return "Key10";
        }
        if (o == 11) {
            return "Key11";
        }
        if (o == 12) {
            return "None";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("Key0");
        if ((o & 1) == 1) {
            list.add("Key1");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("Key2");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("Key3");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("Key4");
            flipped |= 4;
        }
        if ((o & 5) == 5) {
            list.add("Key5");
            flipped |= 5;
        }
        if ((o & 6) == 6) {
            list.add("Key6");
            flipped |= 6;
        }
        if ((o & 7) == 7) {
            list.add("Key7");
            flipped |= 7;
        }
        if ((o & 8) == 8) {
            list.add("Key8");
            flipped |= 8;
        }
        if ((o & 9) == 9) {
            list.add("Key9");
            flipped |= 9;
        }
        if ((o & 10) == 10) {
            list.add("Key10");
            flipped |= 10;
        }
        if ((o & 11) == 11) {
            list.add("Key11");
            flipped |= 11;
        }
        if ((o & 12) == 12) {
            list.add("None");
            flipped |= 12;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
