package ecarx.bluetooth;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface BluetoothProfile {
    public static final String X = "ecarx.bluetooth.profile.extra.STATE";
    public static final String Y = "ecarx.bluetooth.profile.extra.PREVIOUS_STATE";
    public static final int Z = 0;
    public static final int aa = 1;
    public static final int ab = 2;
    public static final int ac = 3;
    public static final int ad = 1;
    public static final int ae = 2;
    public static final int af = 257;
    public static final int ag = 3;
    public static final int ah = 4;
    public static final int ai = 5;
    public static final int aj = 6;
    public static final int ak = 7;
    public static final int al = 8;
    public static final int am = 9;
    public static final int an = 1000;
    public static final int ao = 100;
    public static final int ap = 0;
    public static final int aq = -1;

    public interface ServiceListener {
        void a(int i, BluetoothProfile bluetoothProfile);

        void c(int i);
    }

    List<BluetoothDevice> a(int[] iArr);

    List<BluetoothDevice> b();

    int c(BluetoothDevice bluetoothDevice);
}
