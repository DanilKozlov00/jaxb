package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig1Values {
    public static final int CC11 = 131;
    public static final int CH11 = 130;
    public static final int CS11 = 129;
    public static final int CS12 = 132;
    public static final int CX11 = 128;
    public static final int DCY11 = 133;
    public static final int HRE1 = 224;
    public static final int L431 = 12;
    public static final int L541 = 1;
    public static final int PS14 = 14;
    public static final int V316 = 7;
    public static final int V320 = 8;
    public static final int V323 = 9;
    public static final int V331 = 15;
    public static final int V426 = 5;
    public static final int V431 = 10;
    public static final int V432 = 11;
    public static final int V433 = 13;
    public static final int V526 = 4;
    public static final int V541 = 6;
    public static final int V542 = 2;
    public static final int V543 = 3;

    public static final String toString(int o) {
        if (o == 1) {
            return "L541";
        }
        if (o == 2) {
            return "V542";
        }
        if (o == 3) {
            return "V543";
        }
        if (o == 4) {
            return "V526";
        }
        if (o == 5) {
            return "V426";
        }
        if (o == 6) {
            return "V541";
        }
        if (o == 7) {
            return "V316";
        }
        if (o == 8) {
            return "V320";
        }
        if (o == 9) {
            return "V323";
        }
        if (o == 10) {
            return "V431";
        }
        if (o == 11) {
            return "V432";
        }
        if (o == 12) {
            return "L431";
        }
        if (o == 13) {
            return "V433";
        }
        if (o == 14) {
            return "PS14";
        }
        if (o == 15) {
            return "V331";
        }
        if (o == 128) {
            return "CX11";
        }
        if (o == 129) {
            return "CS11";
        }
        if (o == 130) {
            return "CH11";
        }
        if (o == 131) {
            return "CC11";
        }
        if (o == 132) {
            return "CS12";
        }
        if (o == 133) {
            return "DCY11";
        }
        if (o == 224) {
            return "HRE1";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("L541");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("V542");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("V543");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("V526");
            flipped |= 4;
        }
        if ((o & 5) == 5) {
            list.add("V426");
            flipped |= 5;
        }
        if ((o & 6) == 6) {
            list.add("V541");
            flipped |= 6;
        }
        if ((o & 7) == 7) {
            list.add("V316");
            flipped |= 7;
        }
        if ((o & 8) == 8) {
            list.add("V320");
            flipped |= 8;
        }
        if ((o & 9) == 9) {
            list.add("V323");
            flipped |= 9;
        }
        if ((o & 10) == 10) {
            list.add("V431");
            flipped |= 10;
        }
        if ((o & 11) == 11) {
            list.add("V432");
            flipped |= 11;
        }
        if ((o & 12) == 12) {
            list.add("L431");
            flipped |= 12;
        }
        if ((o & 13) == 13) {
            list.add("V433");
            flipped |= 13;
        }
        if ((o & 14) == 14) {
            list.add("PS14");
            flipped |= 14;
        }
        if ((o & 15) == 15) {
            list.add("V331");
            flipped |= 15;
        }
        if ((o & 128) == 128) {
            list.add("CX11");
            flipped |= 128;
        }
        if ((o & 129) == 129) {
            list.add("CS11");
            flipped |= 129;
        }
        if ((o & 130) == 130) {
            list.add("CH11");
            flipped |= 130;
        }
        if ((o & CC11) == 131) {
            list.add("CC11");
            flipped |= CC11;
        }
        if ((o & 132) == 132) {
            list.add("CS12");
            flipped |= 132;
        }
        if ((o & DCY11) == 133) {
            list.add("DCY11");
            flipped |= DCY11;
        }
        if ((o & 224) == 224) {
            list.add("HRE1");
            flipped |= 224;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
