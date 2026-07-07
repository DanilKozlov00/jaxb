package ecarx.vehicleconfig;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import ecarx.vehicleconfig.IVehicleConfigObserver;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface IVehicleConfigService extends IInterface {
    int a(int i, int i2) throws RemoteException;

    HealthStatus a() throws RemoteException;

    boolean a(IVehicleConfigObserver iVehicleConfigObserver) throws RemoteException;

    int b(int i, int i2) throws RemoteException;

    List<WarnItem> b() throws RemoteException;

    boolean b(IVehicleConfigObserver iVehicleConfigObserver) throws RemoteException;

    int c(int i, int i2) throws RemoteException;

    List<WarnItem> c() throws RemoteException;

    int d(int i, int i2) throws RemoteException;

    TPMSStatus d() throws RemoteException;

    int e(int i, int i2) throws RemoteException;

    LampStatus e() throws RemoteException;

    int f(int i, int i2) throws RemoteException;

    ComfortSettingStatus f() throws RemoteException;

    int g(int i, int i2) throws RemoteException;

    DriverAssistStatus g() throws RemoteException;

    int h(int i, int i2) throws RemoteException;

    UnitSettingStatus h() throws RemoteException;

    ActiveSafetyConfig i() throws RemoteException;

    DoorAndLockStatus j() throws RemoteException;

    ActiveAvmDowAndBsdStatus k() throws RemoteException;

    DispinfoSettingStatus l() throws RemoteException;

    VehicleFunctionConfig m() throws RemoteException;

    int n() throws RemoteException;

    public static abstract class Stub extends Binder implements IVehicleConfigService {
        static final int a = 1;
        static final int b = 2;
        static final int c = 3;
        static final int d = 4;
        static final int e = 5;
        static final int f = 6;
        static final int g = 7;
        static final int h = 8;
        static final int i = 9;
        static final int j = 10;
        static final int k = 11;
        static final int l = 12;
        static final int m = 13;
        static final int n = 14;
        static final int o = 15;
        static final int p = 16;
        static final int q = 17;
        static final int r = 18;
        static final int s = 19;
        static final int t = 20;
        static final int u = 21;
        static final int v = 22;
        static final int w = 23;
        static final int x = 24;
        private static final String y = "ecarx.vehicleconfig.IVehicleConfigService";

        public Stub() {
            attachInterface(this, y);
        }

        public static IVehicleConfigService a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(y);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IVehicleConfigService)) {
                return (IVehicleConfigService) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
            switch (i2) {
                case 1:
                    parcel.enforceInterface(y);
                    HealthStatus healthStatusA = a();
                    parcel2.writeNoException();
                    if (healthStatusA != null) {
                        parcel2.writeInt(1);
                        healthStatusA.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 2:
                    parcel.enforceInterface(y);
                    List<WarnItem> listB = b();
                    parcel2.writeNoException();
                    parcel2.writeTypedList(listB);
                    return true;
                case 3:
                    parcel.enforceInterface(y);
                    List<WarnItem> listC = c();
                    parcel2.writeNoException();
                    parcel2.writeTypedList(listC);
                    return true;
                case 4:
                    parcel.enforceInterface(y);
                    TPMSStatus tPMSStatusD = d();
                    parcel2.writeNoException();
                    if (tPMSStatusD != null) {
                        parcel2.writeInt(1);
                        tPMSStatusD.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 5:
                    parcel.enforceInterface(y);
                    LampStatus lampStatusE = e();
                    parcel2.writeNoException();
                    if (lampStatusE != null) {
                        parcel2.writeInt(1);
                        lampStatusE.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 6:
                    parcel.enforceInterface(y);
                    int iA = a(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iA);
                    return true;
                case 7:
                    parcel.enforceInterface(y);
                    ComfortSettingStatus comfortSettingStatusF = f();
                    parcel2.writeNoException();
                    if (comfortSettingStatusF != null) {
                        parcel2.writeInt(1);
                        comfortSettingStatusF.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 8:
                    parcel.enforceInterface(y);
                    int iB = b(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iB);
                    return true;
                case 9:
                    parcel.enforceInterface(y);
                    DriverAssistStatus driverAssistStatusG = g();
                    parcel2.writeNoException();
                    if (driverAssistStatusG != null) {
                        parcel2.writeInt(1);
                        driverAssistStatusG.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 10:
                    parcel.enforceInterface(y);
                    int iC = c(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iC);
                    return true;
                case 11:
                    parcel.enforceInterface(y);
                    UnitSettingStatus unitSettingStatusH = h();
                    parcel2.writeNoException();
                    if (unitSettingStatusH != null) {
                        parcel2.writeInt(1);
                        unitSettingStatusH.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 12:
                    parcel.enforceInterface(y);
                    int iD = d(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iD);
                    return true;
                case 13:
                    parcel.enforceInterface(y);
                    ActiveSafetyConfig activeSafetyConfigI = i();
                    parcel2.writeNoException();
                    if (activeSafetyConfigI != null) {
                        parcel2.writeInt(1);
                        activeSafetyConfigI.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 14:
                    parcel.enforceInterface(y);
                    int iE = e(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iE);
                    return true;
                case 15:
                    parcel.enforceInterface(y);
                    DoorAndLockStatus doorAndLockStatusJ = j();
                    parcel2.writeNoException();
                    if (doorAndLockStatusJ != null) {
                        parcel2.writeInt(1);
                        doorAndLockStatusJ.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 16:
                    parcel.enforceInterface(y);
                    int iF = f(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iF);
                    return true;
                case 17:
                    parcel.enforceInterface(y);
                    ActiveAvmDowAndBsdStatus activeAvmDowAndBsdStatusK = k();
                    parcel2.writeNoException();
                    if (activeAvmDowAndBsdStatusK != null) {
                        parcel2.writeInt(1);
                        activeAvmDowAndBsdStatusK.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 18:
                    parcel.enforceInterface(y);
                    int iG = g(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iG);
                    return true;
                case 19:
                    parcel.enforceInterface(y);
                    DispinfoSettingStatus dispinfoSettingStatusL = l();
                    parcel2.writeNoException();
                    if (dispinfoSettingStatusL != null) {
                        parcel2.writeInt(1);
                        dispinfoSettingStatusL.a(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 20:
                    parcel.enforceInterface(y);
                    int iH = h(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iH);
                    return true;
                case 21:
                    parcel.enforceInterface(y);
                    VehicleFunctionConfig vehicleFunctionConfigM = m();
                    parcel2.writeNoException();
                    if (vehicleFunctionConfigM != null) {
                        parcel2.writeInt(1);
                        vehicleFunctionConfigM.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 22:
                    parcel.enforceInterface(y);
                    int iN = n();
                    parcel2.writeNoException();
                    parcel2.writeInt(iN);
                    return true;
                case 23:
                    parcel.enforceInterface(y);
                    boolean zA = a(IVehicleConfigObserver.Stub.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zA ? 1 : 0);
                    return true;
                case 24:
                    parcel.enforceInterface(y);
                    boolean zB = b(IVehicleConfigObserver.Stub.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zB ? 1 : 0);
                    return true;
                case 1598968902:
                    parcel2.writeString(y);
                    return true;
                default:
                    return super.onTransact(i2, parcel, parcel2, i3);
            }
        }

        private static class Proxy implements IVehicleConfigService {
            private IBinder a;

            Proxy(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            public String o() {
                return Stub.y;
            }

            @Override // ecarx.vehicleconfig.IVehicleConfigService
            public HealthStatus a() throws RemoteException {
                HealthStatus healthStatusCreateFromParcel;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.y);
                    this.a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        healthStatusCreateFromParcel = HealthStatus.CREATOR.createFromParcel(parcelObtain2);
                    } else {
                        healthStatusCreateFromParcel = null;
                    }
                    return healthStatusCreateFromParcel;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.vehicleconfig.IVehicleConfigService
            public List<WarnItem> b() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.y);
                    this.a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(WarnItem.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.vehicleconfig.IVehicleConfigService
            public List<WarnItem> c() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.y);
                    this.a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(WarnItem.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.vehicleconfig.IVehicleConfigService
            public TPMSStatus d() throws RemoteException {
                TPMSStatus tPMSStatusCreateFromParcel;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.y);
                    this.a.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        tPMSStatusCreateFromParcel = TPMSStatus.CREATOR.createFromParcel(parcelObtain2);
                    } else {
                        tPMSStatusCreateFromParcel = null;
                    }
                    return tPMSStatusCreateFromParcel;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.vehicleconfig.IVehicleConfigService
            public LampStatus e() throws RemoteException {
                LampStatus lampStatusCreateFromParcel;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.y);
                    this.a.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        lampStatusCreateFromParcel = LampStatus.CREATOR.createFromParcel(parcelObtain2);
                    } else {
                        lampStatusCreateFromParcel = null;
                    }
                    return lampStatusCreateFromParcel;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.vehicleconfig.IVehicleConfigService
            public int a(int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.y);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.a.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.vehicleconfig.IVehicleConfigService
            public ComfortSettingStatus f() throws RemoteException {
                ComfortSettingStatus comfortSettingStatusCreateFromParcel;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.y);
                    this.a.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        comfortSettingStatusCreateFromParcel = ComfortSettingStatus.CREATOR.createFromParcel(parcelObtain2);
                    } else {
                        comfortSettingStatusCreateFromParcel = null;
                    }
                    return comfortSettingStatusCreateFromParcel;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.vehicleconfig.IVehicleConfigService
            public int b(int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.y);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.a.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.vehicleconfig.IVehicleConfigService
            public DriverAssistStatus g() throws RemoteException {
                DriverAssistStatus driverAssistStatusCreateFromParcel;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.y);
                    this.a.transact(9, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        driverAssistStatusCreateFromParcel = DriverAssistStatus.CREATOR.createFromParcel(parcelObtain2);
                    } else {
                        driverAssistStatusCreateFromParcel = null;
                    }
                    return driverAssistStatusCreateFromParcel;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.vehicleconfig.IVehicleConfigService
            public int c(int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.y);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.a.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.vehicleconfig.IVehicleConfigService
            public UnitSettingStatus h() throws RemoteException {
                UnitSettingStatus unitSettingStatusCreateFromParcel;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.y);
                    this.a.transact(11, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        unitSettingStatusCreateFromParcel = UnitSettingStatus.CREATOR.createFromParcel(parcelObtain2);
                    } else {
                        unitSettingStatusCreateFromParcel = null;
                    }
                    return unitSettingStatusCreateFromParcel;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.vehicleconfig.IVehicleConfigService
            public int d(int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.y);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.a.transact(12, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.vehicleconfig.IVehicleConfigService
            public ActiveSafetyConfig i() throws RemoteException {
                ActiveSafetyConfig activeSafetyConfigCreateFromParcel;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.y);
                    this.a.transact(13, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        activeSafetyConfigCreateFromParcel = ActiveSafetyConfig.CREATOR.createFromParcel(parcelObtain2);
                    } else {
                        activeSafetyConfigCreateFromParcel = null;
                    }
                    return activeSafetyConfigCreateFromParcel;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.vehicleconfig.IVehicleConfigService
            public int e(int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.y);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.a.transact(14, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.vehicleconfig.IVehicleConfigService
            public DoorAndLockStatus j() throws RemoteException {
                DoorAndLockStatus doorAndLockStatusCreateFromParcel;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.y);
                    this.a.transact(15, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        doorAndLockStatusCreateFromParcel = DoorAndLockStatus.CREATOR.createFromParcel(parcelObtain2);
                    } else {
                        doorAndLockStatusCreateFromParcel = null;
                    }
                    return doorAndLockStatusCreateFromParcel;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.vehicleconfig.IVehicleConfigService
            public int f(int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.y);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.a.transact(16, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.vehicleconfig.IVehicleConfigService
            public ActiveAvmDowAndBsdStatus k() throws RemoteException {
                ActiveAvmDowAndBsdStatus activeAvmDowAndBsdStatusCreateFromParcel;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.y);
                    this.a.transact(17, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        activeAvmDowAndBsdStatusCreateFromParcel = ActiveAvmDowAndBsdStatus.CREATOR.createFromParcel(parcelObtain2);
                    } else {
                        activeAvmDowAndBsdStatusCreateFromParcel = null;
                    }
                    return activeAvmDowAndBsdStatusCreateFromParcel;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.vehicleconfig.IVehicleConfigService
            public int g(int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.y);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.a.transact(18, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.vehicleconfig.IVehicleConfigService
            public DispinfoSettingStatus l() throws RemoteException {
                DispinfoSettingStatus dispinfoSettingStatusCreateFromParcel;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.y);
                    this.a.transact(19, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        dispinfoSettingStatusCreateFromParcel = DispinfoSettingStatus.aI.createFromParcel(parcelObtain2);
                    } else {
                        dispinfoSettingStatusCreateFromParcel = null;
                    }
                    return dispinfoSettingStatusCreateFromParcel;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.vehicleconfig.IVehicleConfigService
            public int h(int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.y);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.a.transact(20, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.vehicleconfig.IVehicleConfigService
            public VehicleFunctionConfig m() throws RemoteException {
                VehicleFunctionConfig vehicleFunctionConfigCreateFromParcel;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.y);
                    this.a.transact(21, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        vehicleFunctionConfigCreateFromParcel = VehicleFunctionConfig.CREATOR.createFromParcel(parcelObtain2);
                    } else {
                        vehicleFunctionConfigCreateFromParcel = null;
                    }
                    return vehicleFunctionConfigCreateFromParcel;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.vehicleconfig.IVehicleConfigService
            public int n() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.y);
                    this.a.transact(22, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.vehicleconfig.IVehicleConfigService
            public boolean a(IVehicleConfigObserver iVehicleConfigObserver) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.y);
                    parcelObtain.writeStrongBinder(iVehicleConfigObserver != null ? iVehicleConfigObserver.asBinder() : null);
                    this.a.transact(23, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.vehicleconfig.IVehicleConfigService
            public boolean b(IVehicleConfigObserver iVehicleConfigObserver) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.y);
                    parcelObtain.writeStrongBinder(iVehicleConfigObserver != null ? iVehicleConfigObserver.asBinder() : null);
                    this.a.transact(24, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
