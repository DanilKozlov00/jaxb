package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class PACCb3DFixedPosnValues {
    public static final int PAC_CB_3DFIXEDPOSN_FRONTCENTER = 0;
    public static final int PAC_CB_3DFIXEDPOSN_FRONTLEFT = 2;
    public static final int PAC_CB_3DFIXEDPOSN_FRONTRIGHT = 1;
    public static final int PAC_CB_3DFIXEDPOSN_LEFT = 3;
    public static final int PAC_CB_3DFIXEDPOSN_REARCENTER = 5;
    public static final int PAC_CB_3DFIXEDPOSN_REARLEFT = 6;
    public static final int PAC_CB_3DFIXEDPOSN_REARRIGHT = 7;
    public static final int PAC_CB_3DFIXEDPOSN_RIGHT = 4;

    public static final String toString(int o) {
        if (o == 0) {
            return "PAC_CB_3DFIXEDPOSN_FRONTCENTER";
        }
        if (o == 1) {
            return "PAC_CB_3DFIXEDPOSN_FRONTRIGHT";
        }
        if (o == 2) {
            return "PAC_CB_3DFIXEDPOSN_FRONTLEFT";
        }
        if (o == 3) {
            return "PAC_CB_3DFIXEDPOSN_LEFT";
        }
        if (o == 4) {
            return "PAC_CB_3DFIXEDPOSN_RIGHT";
        }
        if (o == 5) {
            return "PAC_CB_3DFIXEDPOSN_REARCENTER";
        }
        if (o == 6) {
            return "PAC_CB_3DFIXEDPOSN_REARLEFT";
        }
        if (o == 7) {
            return "PAC_CB_3DFIXEDPOSN_REARRIGHT";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("PAC_CB_3DFIXEDPOSN_FRONTCENTER");
        if ((o & 1) == 1) {
            list.add("PAC_CB_3DFIXEDPOSN_FRONTRIGHT");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("PAC_CB_3DFIXEDPOSN_FRONTLEFT");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("PAC_CB_3DFIXEDPOSN_LEFT");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("PAC_CB_3DFIXEDPOSN_RIGHT");
            flipped |= 4;
        }
        if ((o & 5) == 5) {
            list.add("PAC_CB_3DFIXEDPOSN_REARCENTER");
            flipped |= 5;
        }
        if ((o & 6) == 6) {
            list.add("PAC_CB_3DFIXEDPOSN_REARLEFT");
            flipped |= 6;
        }
        if ((o & 7) == 7) {
            list.add("PAC_CB_3DFIXEDPOSN_REARRIGHT");
            flipped |= 7;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
