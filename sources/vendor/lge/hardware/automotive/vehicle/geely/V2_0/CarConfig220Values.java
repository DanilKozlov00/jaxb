package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig220Values {
    public static final int LANGUAGE_REGION_FOR_CHINA = 10;
    public static final int LANGUAGE_REGION_FOR_EUROPE = 2;
    public static final int LANGUAGE_REGION_FOR_INDIA = 13;
    public static final int LANGUAGE_REGION_FOR_ISRAEL = 14;
    public static final int LANGUAGE_REGION_FOR_JAPAN = 12;
    public static final int LANGUAGE_REGION_FOR_KOREA = 9;
    public static final int LANGUAGE_REGION_FOR_MIDDLE_EAST_AFRICA = 5;
    public static final int LANGUAGE_REGION_FOR_NORTH_AMERICA = 3;
    public static final int LANGUAGE_REGION_FOR_PACIFIC = 7;
    public static final int LANGUAGE_REGION_FOR_RUSSIA = 8;
    public static final int LANGUAGE_REGION_FOR_SOUTH_AMERICA = 4;
    public static final int LANGUAGE_REGION_FOR_SOUTH_EAST_ASIA = 6;
    public static final int LANGUAGE_REGION_FOR_TAIWAN = 11;
    public static final int LANGUAGE_REGION_FOR_TURKEY = 15;
    public static final int LANGUAGE_REGION_FOR_WORLD = 1;

    public static final String toString(int o) {
        if (o == 1) {
            return "LANGUAGE_REGION_FOR_WORLD";
        }
        if (o == 2) {
            return "LANGUAGE_REGION_FOR_EUROPE";
        }
        if (o == 3) {
            return "LANGUAGE_REGION_FOR_NORTH_AMERICA";
        }
        if (o == 4) {
            return "LANGUAGE_REGION_FOR_SOUTH_AMERICA";
        }
        if (o == 5) {
            return "LANGUAGE_REGION_FOR_MIDDLE_EAST_AFRICA";
        }
        if (o == 6) {
            return "LANGUAGE_REGION_FOR_SOUTH_EAST_ASIA";
        }
        if (o == 7) {
            return "LANGUAGE_REGION_FOR_PACIFIC";
        }
        if (o == 8) {
            return "LANGUAGE_REGION_FOR_RUSSIA";
        }
        if (o == 9) {
            return "LANGUAGE_REGION_FOR_KOREA";
        }
        if (o == 10) {
            return "LANGUAGE_REGION_FOR_CHINA";
        }
        if (o == 11) {
            return "LANGUAGE_REGION_FOR_TAIWAN";
        }
        if (o == 12) {
            return "LANGUAGE_REGION_FOR_JAPAN";
        }
        if (o == 13) {
            return "LANGUAGE_REGION_FOR_INDIA";
        }
        if (o == 14) {
            return "LANGUAGE_REGION_FOR_ISRAEL";
        }
        if (o == 15) {
            return "LANGUAGE_REGION_FOR_TURKEY";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("LANGUAGE_REGION_FOR_WORLD");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("LANGUAGE_REGION_FOR_EUROPE");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("LANGUAGE_REGION_FOR_NORTH_AMERICA");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("LANGUAGE_REGION_FOR_SOUTH_AMERICA");
            flipped |= 4;
        }
        if ((o & 5) == 5) {
            list.add("LANGUAGE_REGION_FOR_MIDDLE_EAST_AFRICA");
            flipped |= 5;
        }
        if ((o & 6) == 6) {
            list.add("LANGUAGE_REGION_FOR_SOUTH_EAST_ASIA");
            flipped |= 6;
        }
        if ((o & 7) == 7) {
            list.add("LANGUAGE_REGION_FOR_PACIFIC");
            flipped |= 7;
        }
        if ((o & 8) == 8) {
            list.add("LANGUAGE_REGION_FOR_RUSSIA");
            flipped |= 8;
        }
        if ((o & 9) == 9) {
            list.add("LANGUAGE_REGION_FOR_KOREA");
            flipped |= 9;
        }
        if ((o & 10) == 10) {
            list.add("LANGUAGE_REGION_FOR_CHINA");
            flipped |= 10;
        }
        if ((o & 11) == 11) {
            list.add("LANGUAGE_REGION_FOR_TAIWAN");
            flipped |= 11;
        }
        if ((o & 12) == 12) {
            list.add("LANGUAGE_REGION_FOR_JAPAN");
            flipped |= 12;
        }
        if ((o & 13) == 13) {
            list.add("LANGUAGE_REGION_FOR_INDIA");
            flipped |= 13;
        }
        if ((o & 14) == 14) {
            list.add("LANGUAGE_REGION_FOR_ISRAEL");
            flipped |= 14;
        }
        if ((o & 15) == 15) {
            list.add("LANGUAGE_REGION_FOR_TURKEY");
            flipped |= 15;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
