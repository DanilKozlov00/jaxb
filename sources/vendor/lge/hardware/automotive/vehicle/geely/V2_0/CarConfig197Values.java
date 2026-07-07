package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig197Values {
    public static final int AMERICAN_ENGLISH = 10;
    public static final int AMERICAN_SPANISH = 27;
    public static final int ARABIC = 1;
    public static final int AUSTRALIEN_ENGLISH = 8;
    public static final int BRAZILIAN_PORTUGUESE = 23;
    public static final int BULGARIAN = 31;
    public static final int CANADIAN_FRENCH = 13;
    public static final int CHINESE_SIMP_MAN = 2;
    public static final int CHINESE_TRAD_CAN = 3;
    public static final int CHINESE_TRAD_MAN = 4;
    public static final int CZECH = 5;
    public static final int DANISH = 6;
    public static final int DUTCH = 7;
    public static final int ENGLISH = 9;
    public static final int ESTONIAN = 32;
    public static final int FINNISH = 11;
    public static final int FLEMMISH = 12;
    public static final int FRENCH = 14;
    public static final int GERMAN = 15;
    public static final int GREEK = 16;
    public static final int HUNGARIAN = 17;
    public static final int ITALIAN = 18;
    public static final int JAPANESE = 19;
    public static final int KOREAN_HANGUL = 20;
    public static final int LATVIAN = 33;
    public static final int LITHUANIAN = 34;
    public static final int NORWEGIAN = 21;
    public static final int POLISH = 22;
    public static final int PORTUGUESE = 24;
    public static final int ROMANIAN = 35;
    public static final int RUSSIAN = 25;
    public static final int SLOVAK = 36;
    public static final int SLOVENE = 37;
    public static final int SPANISH = 26;
    public static final int SWEDISH = 28;
    public static final int THAI = 29;
    public static final int TURKISH = 30;

    public static final String toString(int o) {
        if (o == 1) {
            return "ARABIC";
        }
        if (o == 2) {
            return "CHINESE_SIMP_MAN";
        }
        if (o == 3) {
            return "CHINESE_TRAD_CAN";
        }
        if (o == 4) {
            return "CHINESE_TRAD_MAN";
        }
        if (o == 5) {
            return "CZECH";
        }
        if (o == 6) {
            return "DANISH";
        }
        if (o == 7) {
            return "DUTCH";
        }
        if (o == 8) {
            return "AUSTRALIEN_ENGLISH";
        }
        if (o == 9) {
            return "ENGLISH";
        }
        if (o == 10) {
            return "AMERICAN_ENGLISH";
        }
        if (o == 11) {
            return "FINNISH";
        }
        if (o == 12) {
            return "FLEMMISH";
        }
        if (o == 13) {
            return "CANADIAN_FRENCH";
        }
        if (o == 14) {
            return "FRENCH";
        }
        if (o == 15) {
            return "GERMAN";
        }
        if (o == 16) {
            return "GREEK";
        }
        if (o == 17) {
            return "HUNGARIAN";
        }
        if (o == 18) {
            return "ITALIAN";
        }
        if (o == 19) {
            return "JAPANESE";
        }
        if (o == 20) {
            return "KOREAN_HANGUL";
        }
        if (o == 21) {
            return "NORWEGIAN";
        }
        if (o == 22) {
            return "POLISH";
        }
        if (o == 23) {
            return "BRAZILIAN_PORTUGUESE";
        }
        if (o == 24) {
            return "PORTUGUESE";
        }
        if (o == 25) {
            return "RUSSIAN";
        }
        if (o == 26) {
            return "SPANISH";
        }
        if (o == 27) {
            return "AMERICAN_SPANISH";
        }
        if (o == 28) {
            return "SWEDISH";
        }
        if (o == 29) {
            return "THAI";
        }
        if (o == 30) {
            return "TURKISH";
        }
        if (o == 31) {
            return "BULGARIAN";
        }
        if (o == 32) {
            return "ESTONIAN";
        }
        if (o == 33) {
            return "LATVIAN";
        }
        if (o == 34) {
            return "LITHUANIAN";
        }
        if (o == 35) {
            return "ROMANIAN";
        }
        if (o == 36) {
            return "SLOVAK";
        }
        if (o == 37) {
            return "SLOVENE";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("ARABIC");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("CHINESE_SIMP_MAN");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("CHINESE_TRAD_CAN");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("CHINESE_TRAD_MAN");
            flipped |= 4;
        }
        if ((o & 5) == 5) {
            list.add("CZECH");
            flipped |= 5;
        }
        if ((o & 6) == 6) {
            list.add("DANISH");
            flipped |= 6;
        }
        if ((o & 7) == 7) {
            list.add("DUTCH");
            flipped |= 7;
        }
        if ((o & 8) == 8) {
            list.add("AUSTRALIEN_ENGLISH");
            flipped |= 8;
        }
        if ((o & 9) == 9) {
            list.add("ENGLISH");
            flipped |= 9;
        }
        if ((o & 10) == 10) {
            list.add("AMERICAN_ENGLISH");
            flipped |= 10;
        }
        if ((o & 11) == 11) {
            list.add("FINNISH");
            flipped |= 11;
        }
        if ((o & 12) == 12) {
            list.add("FLEMMISH");
            flipped |= 12;
        }
        if ((o & 13) == 13) {
            list.add("CANADIAN_FRENCH");
            flipped |= 13;
        }
        if ((o & 14) == 14) {
            list.add("FRENCH");
            flipped |= 14;
        }
        if ((o & 15) == 15) {
            list.add("GERMAN");
            flipped |= 15;
        }
        if ((o & 16) == 16) {
            list.add("GREEK");
            flipped |= 16;
        }
        if ((o & 17) == 17) {
            list.add("HUNGARIAN");
            flipped |= 17;
        }
        if ((o & 18) == 18) {
            list.add("ITALIAN");
            flipped |= 18;
        }
        if ((o & 19) == 19) {
            list.add("JAPANESE");
            flipped |= 19;
        }
        if ((o & 20) == 20) {
            list.add("KOREAN_HANGUL");
            flipped |= 20;
        }
        if ((o & 21) == 21) {
            list.add("NORWEGIAN");
            flipped |= 21;
        }
        if ((o & 22) == 22) {
            list.add("POLISH");
            flipped |= 22;
        }
        if ((o & 23) == 23) {
            list.add("BRAZILIAN_PORTUGUESE");
            flipped |= 23;
        }
        if ((o & 24) == 24) {
            list.add("PORTUGUESE");
            flipped |= 24;
        }
        if ((o & 25) == 25) {
            list.add("RUSSIAN");
            flipped |= 25;
        }
        if ((o & 26) == 26) {
            list.add("SPANISH");
            flipped |= 26;
        }
        if ((o & 27) == 27) {
            list.add("AMERICAN_SPANISH");
            flipped |= 27;
        }
        if ((o & 28) == 28) {
            list.add("SWEDISH");
            flipped |= 28;
        }
        if ((o & 29) == 29) {
            list.add("THAI");
            flipped |= 29;
        }
        if ((o & 30) == 30) {
            list.add("TURKISH");
            flipped |= 30;
        }
        if ((o & 31) == 31) {
            list.add("BULGARIAN");
            flipped |= 31;
        }
        if ((o & 32) == 32) {
            list.add("ESTONIAN");
            flipped |= 32;
        }
        if ((o & 33) == 33) {
            list.add("LATVIAN");
            flipped |= 33;
        }
        if ((o & 34) == 34) {
            list.add("LITHUANIAN");
            flipped |= 34;
        }
        if ((o & 35) == 35) {
            list.add("ROMANIAN");
            flipped |= 35;
        }
        if ((o & 36) == 36) {
            list.add("SLOVAK");
            flipped |= 36;
        }
        if ((o & 37) == 37) {
            list.add("SLOVENE");
            flipped |= 37;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
