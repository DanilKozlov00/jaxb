package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CarConfig44Values {
    public static final int STOPINSPEED_0_KM_PER_H = 2;
    public static final int STOPINSPEED_120_KM_PER_H = 122;
    public static final int STOPINSPEED_130_KM_PER_H = 132;
    public static final int STOPINSPEED_15_KM_PER_H = 17;
    public static final int STOPINSPEED_30_KM_PER_H = 32;
    public static final int STOPINSPEED_4_KM_PER_H = 6;
    public static final int STOPINSPEED_7_KM_PER_H = 9;
    public static final int WITHOUT_STOPINSPEED = 1;

    public static final String toString(int o) {
        if (o == 1) {
            return "WITHOUT_STOPINSPEED";
        }
        if (o == 2) {
            return "STOPINSPEED_0_KM_PER_H";
        }
        if (o == 6) {
            return "STOPINSPEED_4_KM_PER_H";
        }
        if (o == 9) {
            return "STOPINSPEED_7_KM_PER_H";
        }
        if (o == 17) {
            return "STOPINSPEED_15_KM_PER_H";
        }
        if (o == 32) {
            return "STOPINSPEED_30_KM_PER_H";
        }
        if (o == 122) {
            return "STOPINSPEED_120_KM_PER_H";
        }
        if (o == 132) {
            return "STOPINSPEED_130_KM_PER_H";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        if ((o & 1) == 1) {
            list.add("WITHOUT_STOPINSPEED");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("STOPINSPEED_0_KM_PER_H");
            flipped |= 2;
        }
        if ((o & 6) == 6) {
            list.add("STOPINSPEED_4_KM_PER_H");
            flipped |= 6;
        }
        if ((o & 9) == 9) {
            list.add("STOPINSPEED_7_KM_PER_H");
            flipped |= 9;
        }
        if ((o & 17) == 17) {
            list.add("STOPINSPEED_15_KM_PER_H");
            flipped |= 17;
        }
        if ((o & 32) == 32) {
            list.add("STOPINSPEED_30_KM_PER_H");
            flipped |= 32;
        }
        if ((o & STOPINSPEED_120_KM_PER_H) == 122) {
            list.add("STOPINSPEED_120_KM_PER_H");
            flipped |= STOPINSPEED_120_KM_PER_H;
        }
        if ((o & 132) == 132) {
            list.add("STOPINSPEED_130_KM_PER_H");
            flipped |= 132;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
