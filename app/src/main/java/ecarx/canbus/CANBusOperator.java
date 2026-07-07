package ecarx.canbus;

import ecarx.canbus.ICANBusOperator;
import ecarx.os.DeviceOperator;

/* JADX INFO: loaded from: classes.dex */
public abstract class CANBusOperator extends ICANBusOperator.Stub {
    private DeviceOperator f;

    public CANBusOperator(int i, int i2) {
        this.f = new DeviceOperator(i, i2);
        this.f.open();
    }

    @Override // ecarx.canbus.ICANBusOperator
    public int a(int i, int[] iArr) {
        return this.f.control(i, iArr);
    }

    @Override // ecarx.canbus.ICANBusOperator
    public int a(int i, byte[] bArr) {
        return this.f.control(i, bArr);
    }

    @Override // ecarx.canbus.ICANBusOperator
    public String a(int i) {
        return this.f.control(i);
    }

    @Override // ecarx.canbus.ICANBusOperator
    public int a() {
        return this.f.close();
    }
}
