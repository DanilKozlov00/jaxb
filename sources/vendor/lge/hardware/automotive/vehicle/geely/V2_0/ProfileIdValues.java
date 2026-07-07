package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class ProfileIdValues {
    public static final int Prof1 = 1;
    public static final int Prof10 = 10;
    public static final int Prof11 = 11;
    public static final int Prof12 = 12;
    public static final int Prof13 = 13;
    public static final int Prof2 = 2;
    public static final int Prof3 = 3;
    public static final int Prof4 = 4;
    public static final int Prof5 = 5;
    public static final int Prof6 = 6;
    public static final int Prof7 = 7;
    public static final int Prof8 = 8;
    public static final int Prof9 = 9;
    public static final int ProfAll = 15;
    public static final int ProfUkwn = 0;
    public static final int Resd14 = 14;

    public static final String toString(int o) {
        if (o == 0) {
            return "ProfUkwn";
        }
        if (o == 1) {
            return "Prof1";
        }
        if (o == 2) {
            return "Prof2";
        }
        if (o == 3) {
            return "Prof3";
        }
        if (o == 4) {
            return "Prof4";
        }
        if (o == 5) {
            return "Prof5";
        }
        if (o == 6) {
            return "Prof6";
        }
        if (o == 7) {
            return "Prof7";
        }
        if (o == 8) {
            return "Prof8";
        }
        if (o == 9) {
            return "Prof9";
        }
        if (o == 10) {
            return "Prof10";
        }
        if (o == 11) {
            return "Prof11";
        }
        if (o == 12) {
            return "Prof12";
        }
        if (o == 13) {
            return "Prof13";
        }
        if (o == 14) {
            return "Resd14";
        }
        if (o == 15) {
            return "ProfAll";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("ProfUkwn");
        if ((o & 1) == 1) {
            list.add("Prof1");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("Prof2");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("Prof3");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("Prof4");
            flipped |= 4;
        }
        if ((o & 5) == 5) {
            list.add("Prof5");
            flipped |= 5;
        }
        if ((o & 6) == 6) {
            list.add("Prof6");
            flipped |= 6;
        }
        if ((o & 7) == 7) {
            list.add("Prof7");
            flipped |= 7;
        }
        if ((o & 8) == 8) {
            list.add("Prof8");
            flipped |= 8;
        }
        if ((o & 9) == 9) {
            list.add("Prof9");
            flipped |= 9;
        }
        if ((o & 10) == 10) {
            list.add("Prof10");
            flipped |= 10;
        }
        if ((o & 11) == 11) {
            list.add("Prof11");
            flipped |= 11;
        }
        if ((o & 12) == 12) {
            list.add("Prof12");
            flipped |= 12;
        }
        if ((o & 13) == 13) {
            list.add("Prof13");
            flipped |= 13;
        }
        if ((o & 14) == 14) {
            list.add("Resd14");
            flipped |= 14;
        }
        if ((o & 15) == 15) {
            list.add("ProfAll");
            flipped |= 15;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
