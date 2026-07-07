package ecarx.vehicleconfig;

import android.os.RemoteException;
import ecarx.vehicleconfig.IVehicleConfigObserver;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class VehicleConfigObserver extends IVehicleConfigObserver.Stub {
    @Override // ecarx.vehicleconfig.IVehicleConfigObserver
    public void a(HealthStatus healthStatus) throws RemoteException {
    }

    @Override // ecarx.vehicleconfig.IVehicleConfigObserver
    public void a(LampStatus lampStatus) throws RemoteException {
    }

    @Override // ecarx.vehicleconfig.IVehicleConfigObserver
    public void a(List<WarnItem> list) throws RemoteException {
    }

    @Override // ecarx.vehicleconfig.IVehicleConfigObserver
    public void b(List<WarnItem> list) throws RemoteException {
    }

    @Override // ecarx.vehicleconfig.IVehicleConfigObserver
    public void a(TPMSStatus tPMSStatus) throws RemoteException {
    }

    @Override // ecarx.vehicleconfig.IVehicleConfigObserver
    public void a(ComfortSettingStatus comfortSettingStatus) throws RemoteException {
    }

    @Override // ecarx.vehicleconfig.IVehicleConfigObserver
    public void a(DriverAssistStatus driverAssistStatus) throws RemoteException {
    }

    @Override // ecarx.vehicleconfig.IVehicleConfigObserver
    public void a(UnitSettingStatus unitSettingStatus) throws RemoteException {
    }
}
