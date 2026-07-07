package ecarx.bluetooth;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class BluetoothManager {
    private static final String a = "BluetoothManager";
    private static final boolean b = true;
    private static final boolean c = true;
    private final BluetoothAdapter d;

    public BluetoothManager(Context context) {
        if (context.getApplicationContext() == null) {
            throw new IllegalArgumentException("context not associated with any application (using a mock context?)");
        }
        this.d = BluetoothAdapter.a();
    }

    public BluetoothAdapter a() {
        return this.d;
    }
}
