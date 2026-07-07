package ecarx.canbus;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import ecarx.bcmconfig.IBCMConfigService;
import ecarx.canbus.ICANBusServiceCallbackInternal;
import ecarx.displaysync.IDisplaySyncService;
import ecarx.vehicleconfig.IVehicleConfigService;

/* JADX INFO: loaded from: classes.dex */
public interface ICANBusService extends IInterface {
    TripInfo A() throws RemoteException;

    WindowStatus B() throws RemoteException;

    int C() throws RemoteException;

    int D() throws RemoteException;

    IDisplaySyncService E() throws RemoteException;

    int F() throws RemoteException;

    boolean G() throws RemoteException;

    boolean H() throws RemoteException;

    boolean I() throws RemoteException;

    boolean J() throws RemoteException;

    long a() throws RemoteException;

    void a(int i, String str) throws RemoteException;

    boolean a(int i, int i2) throws RemoteException;

    boolean a(ICANBusServiceCallbackInternal iCANBusServiceCallbackInternal) throws RemoteException;

    DoorStatus b() throws RemoteException;

    boolean b(ICANBusServiceCallbackInternal iCANBusServiceCallbackInternal) throws RemoteException;

    LightStatus c() throws RemoteException;

    GearStatus d() throws RemoteException;

    WheelSpeed e() throws RemoteException;

    FuelLevel f() throws RemoteException;

    WheelCount g() throws RemoteException;

    int h() throws RemoteException;

    BrakePadStatus i() throws RemoteException;

    int j() throws RemoteException;

    int k() throws RemoteException;

    int l() throws RemoteException;

    int m() throws RemoteException;

    int n() throws RemoteException;

    BatteryState o() throws RemoteException;

    Seatbelt p() throws RemoteException;

    int q() throws RemoteException;

    VehicleIO r() throws RemoteException;

    long s() throws RemoteException;

    int t() throws RemoteException;

    int u() throws RemoteException;

    int v() throws RemoteException;

    IBCMConfigService w() throws RemoteException;

    IVehicleConfigService x() throws RemoteException;

    long y() throws RemoteException;

    TripInfo z() throws RemoteException;

    public static abstract class Stub extends Binder implements ICANBusService {
        static final int A = 27;
        static final int B = 28;
        static final int C = 29;
        static final int D = 30;
        static final int E = 31;
        static final int F = 32;
        static final int G = 33;
        static final int H = 34;
        static final int I = 35;
        static final int J = 36;
        static final int K = 37;
        static final int L = 38;
        static final int M = 39;
        static final int N = 40;
        private static final String O = "ecarx.canbus.ICANBusService";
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
        static final int y = 25;
        static final int z = 26;

        public Stub() {
            attachInterface(this, O);
        }

        public static ICANBusService a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(O);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof ICANBusService)) {
                return (ICANBusService) iInterfaceQueryLocalInterface;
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
                    parcel.enforceInterface(O);
                    long jA = a();
                    parcel2.writeNoException();
                    parcel2.writeLong(jA);
                    return true;
                case 2:
                    parcel.enforceInterface(O);
                    DoorStatus doorStatusB = b();
                    parcel2.writeNoException();
                    if (doorStatusB != null) {
                        parcel2.writeInt(1);
                        doorStatusB.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 3:
                    parcel.enforceInterface(O);
                    LightStatus lightStatusC = c();
                    parcel2.writeNoException();
                    if (lightStatusC != null) {
                        parcel2.writeInt(1);
                        lightStatusC.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 4:
                    parcel.enforceInterface(O);
                    GearStatus gearStatusD = d();
                    parcel2.writeNoException();
                    if (gearStatusD != null) {
                        parcel2.writeInt(1);
                        gearStatusD.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 5:
                    parcel.enforceInterface(O);
                    WheelSpeed wheelSpeedE = e();
                    parcel2.writeNoException();
                    if (wheelSpeedE != null) {
                        parcel2.writeInt(1);
                        wheelSpeedE.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 6:
                    parcel.enforceInterface(O);
                    FuelLevel fuelLevelF = f();
                    parcel2.writeNoException();
                    if (fuelLevelF != null) {
                        parcel2.writeInt(1);
                        fuelLevelF.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 7:
                    parcel.enforceInterface(O);
                    WheelCount wheelCountG = g();
                    parcel2.writeNoException();
                    if (wheelCountG != null) {
                        parcel2.writeInt(1);
                        wheelCountG.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 8:
                    parcel.enforceInterface(O);
                    int iH = h();
                    parcel2.writeNoException();
                    parcel2.writeInt(iH);
                    return true;
                case 9:
                    parcel.enforceInterface(O);
                    BrakePadStatus brakePadStatusI = i();
                    parcel2.writeNoException();
                    if (brakePadStatusI != null) {
                        parcel2.writeInt(1);
                        brakePadStatusI.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 10:
                    parcel.enforceInterface(O);
                    int iJ = j();
                    parcel2.writeNoException();
                    parcel2.writeInt(iJ);
                    return true;
                case 11:
                    parcel.enforceInterface(O);
                    int iK = k();
                    parcel2.writeNoException();
                    parcel2.writeInt(iK);
                    return true;
                case 12:
                    parcel.enforceInterface(O);
                    int iL = l();
                    parcel2.writeNoException();
                    parcel2.writeInt(iL);
                    return true;
                case 13:
                    parcel.enforceInterface(O);
                    int iM = m();
                    parcel2.writeNoException();
                    parcel2.writeInt(iM);
                    return true;
                case 14:
                    parcel.enforceInterface(O);
                    int iN = n();
                    parcel2.writeNoException();
                    parcel2.writeInt(iN);
                    return true;
                case 15:
                    parcel.enforceInterface(O);
                    BatteryState batteryStateO = o();
                    parcel2.writeNoException();
                    if (batteryStateO != null) {
                        parcel2.writeInt(1);
                        batteryStateO.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 16:
                    parcel.enforceInterface(O);
                    Seatbelt seatbeltP = p();
                    parcel2.writeNoException();
                    if (seatbeltP != null) {
                        parcel2.writeInt(1);
                        seatbeltP.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 17:
                    parcel.enforceInterface(O);
                    int iQ = q();
                    parcel2.writeNoException();
                    parcel2.writeInt(iQ);
                    return true;
                case 18:
                    parcel.enforceInterface(O);
                    VehicleIO vehicleIOR = r();
                    parcel2.writeNoException();
                    if (vehicleIOR != null) {
                        parcel2.writeInt(1);
                        vehicleIOR.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 19:
                    parcel.enforceInterface(O);
                    long jS = s();
                    parcel2.writeNoException();
                    parcel2.writeLong(jS);
                    return true;
                case 20:
                    parcel.enforceInterface(O);
                    int iT = t();
                    parcel2.writeNoException();
                    parcel2.writeInt(iT);
                    return true;
                case 21:
                    parcel.enforceInterface(O);
                    int iU = u();
                    parcel2.writeNoException();
                    parcel2.writeInt(iU);
                    return true;
                case 22:
                    parcel.enforceInterface(O);
                    int iV = v();
                    parcel2.writeNoException();
                    parcel2.writeInt(iV);
                    return true;
                case 23:
                    parcel.enforceInterface(O);
                    a(parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 24:
                    parcel.enforceInterface(O);
                    boolean zA = a(ICANBusServiceCallbackInternal.Stub.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zA ? 1 : 0);
                    return true;
                case 25:
                    parcel.enforceInterface(O);
                    boolean zB = b(ICANBusServiceCallbackInternal.Stub.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zB ? 1 : 0);
                    return true;
                case 26:
                    parcel.enforceInterface(O);
                    IBCMConfigService iBCMConfigServiceW = w();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(iBCMConfigServiceW != null ? iBCMConfigServiceW.asBinder() : null);
                    return true;
                case 27:
                    parcel.enforceInterface(O);
                    IVehicleConfigService iVehicleConfigServiceX = x();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(iVehicleConfigServiceX != null ? iVehicleConfigServiceX.asBinder() : null);
                    return true;
                case 28:
                    parcel.enforceInterface(O);
                    long jY = y();
                    parcel2.writeNoException();
                    parcel2.writeLong(jY);
                    return true;
                case 29:
                    parcel.enforceInterface(O);
                    TripInfo tripInfoZ = z();
                    parcel2.writeNoException();
                    if (tripInfoZ != null) {
                        parcel2.writeInt(1);
                        tripInfoZ.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 30:
                    parcel.enforceInterface(O);
                    TripInfo tripInfoA = A();
                    parcel2.writeNoException();
                    if (tripInfoA != null) {
                        parcel2.writeInt(1);
                        tripInfoA.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 31:
                    parcel.enforceInterface(O);
                    WindowStatus windowStatusB = B();
                    parcel2.writeNoException();
                    if (windowStatusB != null) {
                        parcel2.writeInt(1);
                        windowStatusB.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 32:
                    parcel.enforceInterface(O);
                    int iC = C();
                    parcel2.writeNoException();
                    parcel2.writeInt(iC);
                    return true;
                case 33:
                    parcel.enforceInterface(O);
                    int iD = D();
                    parcel2.writeNoException();
                    parcel2.writeInt(iD);
                    return true;
                case 34:
                    parcel.enforceInterface(O);
                    IDisplaySyncService iDisplaySyncServiceE = E();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(iDisplaySyncServiceE != null ? iDisplaySyncServiceE.asBinder() : null);
                    return true;
                case 35:
                    parcel.enforceInterface(O);
                    int iF = F();
                    parcel2.writeNoException();
                    parcel2.writeInt(iF);
                    return true;
                case 36:
                    parcel.enforceInterface(O);
                    boolean zG = G();
                    parcel2.writeNoException();
                    parcel2.writeInt(zG ? 1 : 0);
                    return true;
                case 37:
                    parcel.enforceInterface(O);
                    boolean zH = H();
                    parcel2.writeNoException();
                    parcel2.writeInt(zH ? 1 : 0);
                    return true;
                case 38:
                    parcel.enforceInterface(O);
                    boolean zI = I();
                    parcel2.writeNoException();
                    parcel2.writeInt(zI ? 1 : 0);
                    return true;
                case 39:
                    parcel.enforceInterface(O);
                    boolean zJ = J();
                    parcel2.writeNoException();
                    parcel2.writeInt(zJ ? 1 : 0);
                    return true;
                case 40:
                    parcel.enforceInterface(O);
                    boolean zA2 = a(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(zA2 ? 1 : 0);
                    return true;
                case 1598968902:
                    parcel2.writeString(O);
                    return true;
                default:
                    return super.onTransact(i2, parcel, parcel2, i3);
            }
        }

        private static class Proxy implements ICANBusService {
            private IBinder a;

            Proxy(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            public String K() {
                return Stub.O;
            }

            @Override // ecarx.canbus.ICANBusService
            public long a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.O);
                    this.a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readLong();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusService
            public DoorStatus b() throws RemoteException {
                DoorStatus doorStatusCreateFromParcel;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.O);
                    this.a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        doorStatusCreateFromParcel = DoorStatus.CREATOR.createFromParcel(parcelObtain2);
                    } else {
                        doorStatusCreateFromParcel = null;
                    }
                    return doorStatusCreateFromParcel;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusService
            public LightStatus c() throws RemoteException {
                LightStatus lightStatusCreateFromParcel;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.O);
                    this.a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        lightStatusCreateFromParcel = LightStatus.CREATOR.createFromParcel(parcelObtain2);
                    } else {
                        lightStatusCreateFromParcel = null;
                    }
                    return lightStatusCreateFromParcel;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusService
            public GearStatus d() throws RemoteException {
                GearStatus gearStatusCreateFromParcel;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.O);
                    this.a.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        gearStatusCreateFromParcel = GearStatus.CREATOR.createFromParcel(parcelObtain2);
                    } else {
                        gearStatusCreateFromParcel = null;
                    }
                    return gearStatusCreateFromParcel;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusService
            public WheelSpeed e() throws RemoteException {
                WheelSpeed wheelSpeedCreateFromParcel;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.O);
                    this.a.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        wheelSpeedCreateFromParcel = WheelSpeed.CREATOR.createFromParcel(parcelObtain2);
                    } else {
                        wheelSpeedCreateFromParcel = null;
                    }
                    return wheelSpeedCreateFromParcel;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusService
            public FuelLevel f() throws RemoteException {
                FuelLevel fuelLevelCreateFromParcel;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.O);
                    this.a.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        fuelLevelCreateFromParcel = FuelLevel.CREATOR.createFromParcel(parcelObtain2);
                    } else {
                        fuelLevelCreateFromParcel = null;
                    }
                    return fuelLevelCreateFromParcel;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusService
            public WheelCount g() throws RemoteException {
                WheelCount wheelCountCreateFromParcel;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.O);
                    this.a.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        wheelCountCreateFromParcel = WheelCount.CREATOR.createFromParcel(parcelObtain2);
                    } else {
                        wheelCountCreateFromParcel = null;
                    }
                    return wheelCountCreateFromParcel;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusService
            public int h() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.O);
                    this.a.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusService
            public BrakePadStatus i() throws RemoteException {
                BrakePadStatus brakePadStatusCreateFromParcel;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.O);
                    this.a.transact(9, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        brakePadStatusCreateFromParcel = BrakePadStatus.CREATOR.createFromParcel(parcelObtain2);
                    } else {
                        brakePadStatusCreateFromParcel = null;
                    }
                    return brakePadStatusCreateFromParcel;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusService
            public int j() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.O);
                    this.a.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusService
            public int k() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.O);
                    this.a.transact(11, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusService
            public int l() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.O);
                    this.a.transact(12, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusService
            public int m() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.O);
                    this.a.transact(13, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusService
            public int n() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.O);
                    this.a.transact(14, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusService
            public BatteryState o() throws RemoteException {
                BatteryState batteryStateCreateFromParcel;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.O);
                    this.a.transact(15, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        batteryStateCreateFromParcel = BatteryState.CREATOR.createFromParcel(parcelObtain2);
                    } else {
                        batteryStateCreateFromParcel = null;
                    }
                    return batteryStateCreateFromParcel;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusService
            public Seatbelt p() throws RemoteException {
                Seatbelt seatbeltCreateFromParcel;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.O);
                    this.a.transact(16, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        seatbeltCreateFromParcel = Seatbelt.CREATOR.createFromParcel(parcelObtain2);
                    } else {
                        seatbeltCreateFromParcel = null;
                    }
                    return seatbeltCreateFromParcel;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusService
            public int q() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.O);
                    this.a.transact(17, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusService
            public VehicleIO r() throws RemoteException {
                VehicleIO vehicleIOCreateFromParcel;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.O);
                    this.a.transact(18, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        vehicleIOCreateFromParcel = VehicleIO.CREATOR.createFromParcel(parcelObtain2);
                    } else {
                        vehicleIOCreateFromParcel = null;
                    }
                    return vehicleIOCreateFromParcel;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusService
            public long s() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.O);
                    this.a.transact(19, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readLong();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusService
            public int t() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.O);
                    this.a.transact(20, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusService
            public int u() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.O);
                    this.a.transact(21, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusService
            public int v() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.O);
                    this.a.transact(22, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusService
            public void a(int i, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.O);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    this.a.transact(23, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusService
            public boolean a(ICANBusServiceCallbackInternal iCANBusServiceCallbackInternal) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.O);
                    parcelObtain.writeStrongBinder(iCANBusServiceCallbackInternal != null ? iCANBusServiceCallbackInternal.asBinder() : null);
                    this.a.transact(24, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusService
            public boolean b(ICANBusServiceCallbackInternal iCANBusServiceCallbackInternal) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.O);
                    parcelObtain.writeStrongBinder(iCANBusServiceCallbackInternal != null ? iCANBusServiceCallbackInternal.asBinder() : null);
                    this.a.transact(25, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusService
            public IBCMConfigService w() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.O);
                    this.a.transact(26, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return IBCMConfigService.Stub.a(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusService
            public IVehicleConfigService x() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.O);
                    this.a.transact(27, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return IVehicleConfigService.Stub.a(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusService
            public long y() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.O);
                    this.a.transact(28, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readLong();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusService
            public TripInfo z() throws RemoteException {
                TripInfo tripInfoCreateFromParcel;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.O);
                    this.a.transact(29, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        tripInfoCreateFromParcel = TripInfo.CREATOR.createFromParcel(parcelObtain2);
                    } else {
                        tripInfoCreateFromParcel = null;
                    }
                    return tripInfoCreateFromParcel;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusService
            public TripInfo A() throws RemoteException {
                TripInfo tripInfoCreateFromParcel;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.O);
                    this.a.transact(30, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        tripInfoCreateFromParcel = TripInfo.CREATOR.createFromParcel(parcelObtain2);
                    } else {
                        tripInfoCreateFromParcel = null;
                    }
                    return tripInfoCreateFromParcel;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusService
            public WindowStatus B() throws RemoteException {
                WindowStatus windowStatusCreateFromParcel;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.O);
                    this.a.transact(31, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        windowStatusCreateFromParcel = WindowStatus.CREATOR.createFromParcel(parcelObtain2);
                    } else {
                        windowStatusCreateFromParcel = null;
                    }
                    return windowStatusCreateFromParcel;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusService
            public int C() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.O);
                    this.a.transact(32, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusService
            public int D() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.O);
                    this.a.transact(33, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusService
            public IDisplaySyncService E() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.O);
                    this.a.transact(34, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return IDisplaySyncService.Stub.a(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusService
            public int F() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.O);
                    this.a.transact(35, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusService
            public boolean G() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.O);
                    this.a.transact(36, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusService
            public boolean H() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.O);
                    this.a.transact(37, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusService
            public boolean I() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.O);
                    this.a.transact(38, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusService
            public boolean J() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.O);
                    this.a.transact(39, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusService
            public boolean a(int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.O);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.a.transact(40, parcelObtain, parcelObtain2, 0);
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
