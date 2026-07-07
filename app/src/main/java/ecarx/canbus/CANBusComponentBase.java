package ecarx.canbus;

import android.os.RemoteException;
import ecarx.canbus.ICANBusComponent;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public abstract class CANBusComponentBase extends ICANBusComponent.Stub {
    @Override // ecarx.canbus.ICANBusComponent
    public boolean a(int i) throws RemoteException {
        return false;
    }

    @Override // android.os.Binder
    protected void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
