package ecarx.airconditioner;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import ecarx.airconditioner.IAirConditionerObserver;

/* JADX INFO: loaded from: classes.dex */
public interface IAirConditionerService extends IInterface {
    int a(int i) throws RemoteException;

    int a(int i, int i2) throws RemoteException;

    AirConditionerStatus a() throws RemoteException;

    boolean a(IAirConditionerObserver iAirConditionerObserver) throws RemoteException;

    int b() throws RemoteException;

    int b(int i) throws RemoteException;

    boolean b(IAirConditionerObserver iAirConditionerObserver) throws RemoteException;

    int c(int i) throws RemoteException;

    int d(int i) throws RemoteException;

    int e(int i) throws RemoteException;

    int f(int i) throws RemoteException;

    int g(int i) throws RemoteException;

    int h(int i) throws RemoteException;

    int i(int i) throws RemoteException;

    int j(int i) throws RemoteException;

    int k(int i) throws RemoteException;

    int l(int i) throws RemoteException;

    int m(int i) throws RemoteException;

    int n(int i) throws RemoteException;

    int o(int i) throws RemoteException;

    int p(int i) throws RemoteException;

    public static abstract class Stub extends Binder implements IAirConditionerService {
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
        private static final String v = "ecarx.airconditioner.IAirConditionerService";

        public Stub() {
            attachInterface(this, v);
        }

        public static IAirConditionerService a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(v);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IAirConditionerService)) {
                return (IAirConditionerService) iInterfaceQueryLocalInterface;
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
                    parcel.enforceInterface(v);
                    AirConditionerStatus airConditionerStatusA = a();
                    parcel2.writeNoException();
                    if (airConditionerStatusA != null) {
                        parcel2.writeInt(1);
                        airConditionerStatusA.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 2:
                    parcel.enforceInterface(v);
                    boolean zA = a(IAirConditionerObserver.Stub.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zA ? 1 : 0);
                    return true;
                case 3:
                    parcel.enforceInterface(v);
                    boolean zB = b(IAirConditionerObserver.Stub.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zB ? 1 : 0);
                    return true;
                case 4:
                    parcel.enforceInterface(v);
                    int iA = a(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iA);
                    return true;
                case 5:
                    parcel.enforceInterface(v);
                    int iA2 = a(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iA2);
                    return true;
                case 6:
                    parcel.enforceInterface(v);
                    int iB = b(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iB);
                    return true;
                case 7:
                    parcel.enforceInterface(v);
                    int iC = c(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iC);
                    return true;
                case 8:
                    parcel.enforceInterface(v);
                    int iD = d(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iD);
                    return true;
                case 9:
                    parcel.enforceInterface(v);
                    int iE = e(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iE);
                    return true;
                case 10:
                    parcel.enforceInterface(v);
                    int iF = f(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iF);
                    return true;
                case 11:
                    parcel.enforceInterface(v);
                    int iG = g(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iG);
                    return true;
                case 12:
                    parcel.enforceInterface(v);
                    int iH = h(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iH);
                    return true;
                case 13:
                    parcel.enforceInterface(v);
                    int i4 = i(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(i4);
                    return true;
                case 14:
                    parcel.enforceInterface(v);
                    int iJ = j(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iJ);
                    return true;
                case 15:
                    parcel.enforceInterface(v);
                    int iK = k(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iK);
                    return true;
                case 16:
                    parcel.enforceInterface(v);
                    int iL = l(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iL);
                    return true;
                case 17:
                    parcel.enforceInterface(v);
                    int iM = m(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iM);
                    return true;
                case 18:
                    parcel.enforceInterface(v);
                    int iN = n(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iN);
                    return true;
                case 19:
                    parcel.enforceInterface(v);
                    int iO = o(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iO);
                    return true;
                case 20:
                    parcel.enforceInterface(v);
                    int iP = p(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iP);
                    return true;
                case 21:
                    parcel.enforceInterface(v);
                    int iB2 = b();
                    parcel2.writeNoException();
                    parcel2.writeInt(iB2);
                    return true;
                case 1598968902:
                    parcel2.writeString(v);
                    return true;
                default:
                    return super.onTransact(i2, parcel, parcel2, i3);
            }
        }

        private static class Proxy implements IAirConditionerService {
            private IBinder a;

            Proxy(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            public String c() {
                return Stub.v;
            }

            @Override // ecarx.airconditioner.IAirConditionerService
            public AirConditionerStatus a() throws RemoteException {
                AirConditionerStatus airConditionerStatusCreateFromParcel;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.v);
                    this.a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        airConditionerStatusCreateFromParcel = AirConditionerStatus.CREATOR.createFromParcel(parcelObtain2);
                    } else {
                        airConditionerStatusCreateFromParcel = null;
                    }
                    return airConditionerStatusCreateFromParcel;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.airconditioner.IAirConditionerService
            public boolean a(IAirConditionerObserver iAirConditionerObserver) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.v);
                    parcelObtain.writeStrongBinder(iAirConditionerObserver != null ? iAirConditionerObserver.asBinder() : null);
                    this.a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.airconditioner.IAirConditionerService
            public boolean b(IAirConditionerObserver iAirConditionerObserver) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.v);
                    parcelObtain.writeStrongBinder(iAirConditionerObserver != null ? iAirConditionerObserver.asBinder() : null);
                    this.a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.airconditioner.IAirConditionerService
            public int a(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.v);
                    parcelObtain.writeInt(i);
                    this.a.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.airconditioner.IAirConditionerService
            public int a(int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.v);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.a.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.airconditioner.IAirConditionerService
            public int b(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.v);
                    parcelObtain.writeInt(i);
                    this.a.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.airconditioner.IAirConditionerService
            public int c(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.v);
                    parcelObtain.writeInt(i);
                    this.a.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.airconditioner.IAirConditionerService
            public int d(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.v);
                    parcelObtain.writeInt(i);
                    this.a.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.airconditioner.IAirConditionerService
            public int e(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.v);
                    parcelObtain.writeInt(i);
                    this.a.transact(9, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.airconditioner.IAirConditionerService
            public int f(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.v);
                    parcelObtain.writeInt(i);
                    this.a.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.airconditioner.IAirConditionerService
            public int g(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.v);
                    parcelObtain.writeInt(i);
                    this.a.transact(11, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.airconditioner.IAirConditionerService
            public int h(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.v);
                    parcelObtain.writeInt(i);
                    this.a.transact(12, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.airconditioner.IAirConditionerService
            public int i(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.v);
                    parcelObtain.writeInt(i);
                    this.a.transact(13, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.airconditioner.IAirConditionerService
            public int j(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.v);
                    parcelObtain.writeInt(i);
                    this.a.transact(14, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.airconditioner.IAirConditionerService
            public int k(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.v);
                    parcelObtain.writeInt(i);
                    this.a.transact(15, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.airconditioner.IAirConditionerService
            public int l(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.v);
                    parcelObtain.writeInt(i);
                    this.a.transact(16, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.airconditioner.IAirConditionerService
            public int m(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.v);
                    parcelObtain.writeInt(i);
                    this.a.transact(17, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.airconditioner.IAirConditionerService
            public int n(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.v);
                    parcelObtain.writeInt(i);
                    this.a.transact(18, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.airconditioner.IAirConditionerService
            public int o(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.v);
                    parcelObtain.writeInt(i);
                    this.a.transact(19, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.airconditioner.IAirConditionerService
            public int p(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.v);
                    parcelObtain.writeInt(i);
                    this.a.transact(20, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.airconditioner.IAirConditionerService
            public int b() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.v);
                    this.a.transact(21, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
