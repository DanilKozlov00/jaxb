package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig199Values {
    public static final int AMERICAN_ENGLISH = 8;
    public static final int AMERICAN_SPANISH = 21;
    public static final int AUSTRALIEN_ENGLISH = 6;
    public static final int BRAZILIAN_PORTUGUESE = 17;
    public static final int CHINESE_TRAD_CAN = 3;
    public static final int DANISH = 4;
    public static final int DUTCH = 5;
    public static final int ENGLISH = 7;
    public static final int FINNISH = 9;
    public static final int FLEMMISH = 10;
    public static final int FRENCH = 12;
    public static final int FRENCH_CANADIAN = 11;
    public static final int GERMAN = 13;
    public static final int ITALIAN = 14;
    public static final int JAPANESE = 15;
    public static final int KOREAN_HANGUL = 16;
    public static final int NO_MICROPHONE_MOUNTED_IN_CAR = 1;
    public static final int ONE_HANDSFREE_MICROPHONE_IS_AVAILABLE = 2;
    public static final int PORTUGUESE = 18;
    public static final int RUSSIAN = 19;
    public static final int SPANISH = 20;
    public static final int SWEDISH = 22;

    public static final String toString(int o) {
        if (o == 1) {
            return "NO_MICROPHONE_MOUNTED_IN_CAR";
        }
        if (o == 2) {
            return "ONE_HANDSFREE_MICROPHONE_IS_AVAILABLE";
        }
        if (o == 3) {
            return "CHINESE_TRAD_CAN";
        }
        if (o == 4) {
            return "DANISH";
        }
        if (o == 5) {
            return "DUTCH";
        }
        if (o == 6) {
            return "AUSTRALIEN_ENGLISH";
        }
        if (o == 7) {
            return "ENGLISH";
        }
        if (o == 8) {
            return "AMERICAN_ENGLISH";
        }
        if (o == 9) {
            return "FINNISH";
        }
        if (o == 10) {
            return "FLEMMISH";
        }
        if (o == 11) {
            return "FRENCH_CANADIAN";
        }
        if (o == 12) {
            return "FRENCH";
        }
        if (o == 13) {
            return "GERMAN";
        }
        if (o == 14) {
            return "ITALIAN";
        }
        if (o == 15) {
            return "JAPANESE";
        }
        if (o == 16) {
            return "KOREAN_HANGUL";
        }
        if (o == 17) {
            return "BRAZILIAN_PORTUGUESE";
        }
        if (o == 18) {
            return "PORTUGUESE";
        }
        if (o == 19) {
            return "RUSSIAN";
        }
        if (o == 20) {
            return "SPANISH";
        }
        if (o == 21) {
            return "AMERICAN_SPANISH";
        }
        if (o == 22) {
            return "SWEDISH";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("NO_MICROPHONE_MOUNTED_IN_CAR");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("ONE_HANDSFREE_MICROPHONE_IS_AVAILABLE");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("CHINESE_TRAD_CAN");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("DANISH");
            flipped |= 4;
        }
        if ((o & 5) == 5) {
            list.add("DUTCH");
            flipped |= 5;
        }
        if ((o & 6) == 6) {
            list.add("AUSTRALIEN_ENGLISH");
            flipped |= 6;
        }
        if ((o & 7) == 7) {
            list.add("ENGLISH");
            flipped |= 7;
        }
        if ((o & 8) == 8) {
            list.add("AMERICAN_ENGLISH");
            flipped |= 8;
        }
        if ((o & 9) == 9) {
            list.add("FINNISH");
            flipped |= 9;
        }
        if ((o & 10) == 10) {
            list.add("FLEMMISH");
            flipped |= 10;
        }
        if ((o & 11) == 11) {
            list.add("FRENCH_CANADIAN");
            flipped |= 11;
        }
        if ((o & 12) == 12) {
            list.add("FRENCH");
            flipped |= 12;
        }
        if ((o & 13) == 13) {
            list.add("GERMAN");
            flipped |= 13;
        }
        if ((o & 14) == 14) {
            list.add("ITALIAN");
            flipped |= 14;
        }
        if ((o & 15) == 15) {
            list.add("JAPANESE");
            flipped |= 15;
        }
        if ((o & 16) == 16) {
            list.add("KOREAN_HANGUL");
            flipped |= 16;
        }
        if ((o & 17) == 17) {
            list.add("BRAZILIAN_PORTUGUESE");
            flipped |= 17;
        }
        if ((o & 18) == 18) {
            list.add("PORTUGUESE");
            flipped |= 18;
        }
        if ((o & 19) == 19) {
            list.add("RUSSIAN");
            flipped |= 19;
        }
        if ((o & 20) == 20) {
            list.add("SPANISH");
            flipped |= 20;
        }
        if ((o & 21) == 21) {
            list.add("AMERICAN_SPANISH");
            flipped |= 21;
        }
        if ((o & 22) == 22) {
            list.add("SWEDISH");
            flipped |= 22;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
