package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class PACCbViewSelectionValues {
    public static final int PAC_CB_VIEWSELECTION_2DVIEW = 5;
    public static final int PAC_CB_VIEWSELECTION_3DVIEW = 4;
    public static final int PAC_CB_VIEWSELECTION_DOUBLESIDE = 3;
    public static final int PAC_CB_VIEWSELECTION_FRONT = 0;
    public static final int PAC_CB_VIEWSELECTION_REAR = 2;
    public static final int PAC_CB_VIEWSELECTION_TOPPLANAR = 1;

    public static final String toString(int o) {
        if (o == 0) {
            return "PAC_CB_VIEWSELECTION_FRONT";
        }
        if (o == 1) {
            return "PAC_CB_VIEWSELECTION_TOPPLANAR";
        }
        if (o == 2) {
            return "PAC_CB_VIEWSELECTION_REAR";
        }
        if (o == 3) {
            return "PAC_CB_VIEWSELECTION_DOUBLESIDE";
        }
        if (o == 4) {
            return "PAC_CB_VIEWSELECTION_3DVIEW";
        }
        if (o == 5) {
            return "PAC_CB_VIEWSELECTION_2DVIEW";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("PAC_CB_VIEWSELECTION_FRONT");
        if ((o & 1) == 1) {
            list.add("PAC_CB_VIEWSELECTION_TOPPLANAR");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("PAC_CB_VIEWSELECTION_REAR");
            flipped |= 2;
        }
        if ((o & 3) == 3) {
            list.add("PAC_CB_VIEWSELECTION_DOUBLESIDE");
            flipped |= 3;
        }
        if ((o & 4) == 4) {
            list.add("PAC_CB_VIEWSELECTION_3DVIEW");
            flipped |= 4;
        }
        if ((o & 5) == 5) {
            list.add("PAC_CB_VIEWSELECTION_2DVIEW");
            flipped |= 5;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
