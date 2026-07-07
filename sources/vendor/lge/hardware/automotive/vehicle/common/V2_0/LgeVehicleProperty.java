package vendor.lge.hardware.automotive.vehicle.common.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class LgeVehicleProperty {
    public static final int CLOCK_DATA_OPTION = 557863946;
    public static final int CLOCK_GET_ADJUSTMENT = 557863944;
    public static final int CLOCK_GET_DATE = 557929472;
    public static final int CLOCK_GET_DATE_FORMAT = 557863942;
    public static final int CLOCK_GET_SELECT_COUNTRY = 557863947;
    public static final int CLOCK_GET_TIME = 557929474;
    public static final int CLOCK_GET_TIME_FORMAT = 557863940;
    public static final int CLOCK_SET_ADJUSTMENT = 557863945;
    public static final int CLOCK_SET_DATE = 557929473;
    public static final int CLOCK_SET_DATE_FORMAT = 557863943;
    public static final int CLOCK_SET_SELECT_COUNTRY = 557863948;
    public static final int CLOCK_SET_TIME = 557929475;
    public static final int CLOCK_SET_TIME_FORMAT = 557863941;
    public static final int FACTORY_COMMAND_REQUEST = 561011200;
    public static final int FACTORY_COMMAND_RESULT = 561011201;
    public static final int INVALID = 0;

    public static final String toString(int o) {
        if (o == 0) {
            return "INVALID";
        }
        if (o == 557929472) {
            return "CLOCK_GET_DATE";
        }
        if (o == 557929473) {
            return "CLOCK_SET_DATE";
        }
        if (o == 557929474) {
            return "CLOCK_GET_TIME";
        }
        if (o == 557929475) {
            return "CLOCK_SET_TIME";
        }
        if (o == 557863940) {
            return "CLOCK_GET_TIME_FORMAT";
        }
        if (o == 557863941) {
            return "CLOCK_SET_TIME_FORMAT";
        }
        if (o == 557863942) {
            return "CLOCK_GET_DATE_FORMAT";
        }
        if (o == 557863943) {
            return "CLOCK_SET_DATE_FORMAT";
        }
        if (o == 557863944) {
            return "CLOCK_GET_ADJUSTMENT";
        }
        if (o == 557863945) {
            return "CLOCK_SET_ADJUSTMENT";
        }
        if (o == 557863946) {
            return "CLOCK_DATA_OPTION";
        }
        if (o == 557863947) {
            return "CLOCK_GET_SELECT_COUNTRY";
        }
        if (o == 557863948) {
            return "CLOCK_SET_SELECT_COUNTRY";
        }
        if (o == 561011200) {
            return "FACTORY_COMMAND_REQUEST";
        }
        if (o == 561011201) {
            return "FACTORY_COMMAND_RESULT";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("INVALID");
        if ((o & CLOCK_GET_DATE) == 557929472) {
            list.add("CLOCK_GET_DATE");
            flipped = 0 | CLOCK_GET_DATE;
        }
        if ((o & CLOCK_SET_DATE) == 557929473) {
            list.add("CLOCK_SET_DATE");
            flipped |= CLOCK_SET_DATE;
        }
        if ((o & CLOCK_GET_TIME) == 557929474) {
            list.add("CLOCK_GET_TIME");
            flipped |= CLOCK_GET_TIME;
        }
        if ((o & CLOCK_SET_TIME) == 557929475) {
            list.add("CLOCK_SET_TIME");
            flipped |= CLOCK_SET_TIME;
        }
        if ((o & CLOCK_GET_TIME_FORMAT) == 557863940) {
            list.add("CLOCK_GET_TIME_FORMAT");
            flipped |= CLOCK_GET_TIME_FORMAT;
        }
        if ((o & CLOCK_SET_TIME_FORMAT) == 557863941) {
            list.add("CLOCK_SET_TIME_FORMAT");
            flipped |= CLOCK_SET_TIME_FORMAT;
        }
        if ((o & CLOCK_GET_DATE_FORMAT) == 557863942) {
            list.add("CLOCK_GET_DATE_FORMAT");
            flipped |= CLOCK_GET_DATE_FORMAT;
        }
        if ((o & CLOCK_SET_DATE_FORMAT) == 557863943) {
            list.add("CLOCK_SET_DATE_FORMAT");
            flipped |= CLOCK_SET_DATE_FORMAT;
        }
        if ((o & CLOCK_GET_ADJUSTMENT) == 557863944) {
            list.add("CLOCK_GET_ADJUSTMENT");
            flipped |= CLOCK_GET_ADJUSTMENT;
        }
        if ((o & CLOCK_SET_ADJUSTMENT) == 557863945) {
            list.add("CLOCK_SET_ADJUSTMENT");
            flipped |= CLOCK_SET_ADJUSTMENT;
        }
        if ((o & CLOCK_DATA_OPTION) == 557863946) {
            list.add("CLOCK_DATA_OPTION");
            flipped |= CLOCK_DATA_OPTION;
        }
        if ((o & CLOCK_GET_SELECT_COUNTRY) == 557863947) {
            list.add("CLOCK_GET_SELECT_COUNTRY");
            flipped |= CLOCK_GET_SELECT_COUNTRY;
        }
        if ((o & CLOCK_SET_SELECT_COUNTRY) == 557863948) {
            list.add("CLOCK_SET_SELECT_COUNTRY");
            flipped |= CLOCK_SET_SELECT_COUNTRY;
        }
        if ((o & FACTORY_COMMAND_REQUEST) == 561011200) {
            list.add("FACTORY_COMMAND_REQUEST");
            flipped |= FACTORY_COMMAND_REQUEST;
        }
        if ((o & FACTORY_COMMAND_RESULT) == 561011201) {
            list.add("FACTORY_COMMAND_RESULT");
            flipped |= FACTORY_COMMAND_RESULT;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
