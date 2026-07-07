package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class DrvModReqType {
    public static final int DRVMOD1 = 1;
    public static final int DRVMOD10 = 10;
    public static final int DRVMOD11 = 11;
    public static final int DRVMOD12 = 12;
    public static final int DRVMOD13 = 13;
    public static final int DRVMOD14 = 14;
    public static final int DRVMOD2 = 2;
    public static final int DRVMOD3 = 3;
    public static final int DRVMOD4 = 4;
    public static final int DRVMOD5 = 5;
    public static final int DRVMOD6 = 6;
    public static final int DRVMOD7 = 7;
    public static final int DRVMOD8 = 8;
    public static final int DRVMOD9 = 9;
    public static final int ERROR = 15;
    public static final int UNDEFINED = 0;

    public static final String toString(int o) {
        if (o == 0) {
            return "UNDEFINED";
        }
        if (o == 1) {
            return "DRVMOD1";
        }
        if (o == 2) {
            return "DRVMOD2";
        }
        if (o == 3) {
            return "DRVMOD3";
        }
        if (o == 4) {
            return "DRVMOD4";
        }
        if (o == 5) {
            return "DRVMOD5";
        }
        if (o == 6) {
            return "DRVMOD6";
        }
        if (o == 7) {
            return "DRVMOD7";
        }
        if (o == 8) {
            return "DRVMOD8";
        }
        if (o == 9) {
            return "DRVMOD9";
        }
        if (o == 10) {
            return "DRVMOD10";
        }
        if (o == 11) {
            return "DRVMOD11";
        }
        if (o == 12) {
            return "DRVMOD12";
        }
        if (o == 13) {
            return "DRVMOD13";
        }
        if (o == 14) {
            return "DRVMOD14";
        }
        if (o == 15) {
            return "ERROR";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("UNDEFINED");
        if ((o & 1) == 1) {
            list.add("DRVMOD1");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("DRVMOD2");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("DRVMOD3");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("DRVMOD4");
            flipped |= 4;
        }
        if ((o & 5) == 5) {
            list.add("DRVMOD5");
            flipped |= 5;
        }
        if ((o & 6) == 6) {
            list.add("DRVMOD6");
            flipped |= 6;
        }
        if ((o & 7) == 7) {
            list.add("DRVMOD7");
            flipped |= 7;
        }
        if ((o & 8) == 8) {
            list.add("DRVMOD8");
            flipped |= 8;
        }
        if ((o & 9) == 9) {
            list.add("DRVMOD9");
            flipped |= 9;
        }
        if ((o & 10) == 10) {
            list.add("DRVMOD10");
            flipped |= 10;
        }
        if ((o & 11) == 11) {
            list.add("DRVMOD11");
            flipped |= 11;
        }
        if ((o & 12) == 12) {
            list.add("DRVMOD12");
            flipped |= 12;
        }
        if ((o & 13) == 13) {
            list.add("DRVMOD13");
            flipped |= 13;
        }
        if ((o & 14) == 14) {
            list.add("DRVMOD14");
            flipped |= 14;
        }
        if ((o & 15) == 15) {
            list.add("ERROR");
            flipped |= 15;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
