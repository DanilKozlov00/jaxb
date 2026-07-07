package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class TemperatureValues {
    public static final int TEMPERATURE_CELSIUS = 0;
    public static final int TEMPERATURE_FAHRENHEIT = 1;

    public static final String toString(int o) {
        if (o == 0) {
            return "TEMPERATURE_CELSIUS";
        }
        if (o == 1) {
            return "TEMPERATURE_FAHRENHEIT";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("TEMPERATURE_CELSIUS");
        if ((o & 1) == 1) {
            list.add("TEMPERATURE_FAHRENHEIT");
            flipped = 0 | 1;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
