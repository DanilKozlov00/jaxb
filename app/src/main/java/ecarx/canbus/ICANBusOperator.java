package ecarx.canbus;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public interface ICANBusOperator extends IInterface {
    int a() throws RemoteException;

    int a(int i, byte[] bArr) throws RemoteException;

    int a(int i, int[] iArr) throws RemoteException;

    String a(int i) throws RemoteException;

    int b() throws RemoteException;

    public static abstract class Stub extends Binder implements ICANBusOperator {
        static final int a = 1;
        static final int b = 2;
        static final int c = 3;
        static final int d = 4;
        static final int e = 5;
        private static final String f = "ecarx.canbus.ICANBusOperator";

        public Stub() {
            attachInterface(this, f);
        }

        public static ICANBusOperator a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof ICANBusOperator)) {
                return (ICANBusOperator) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            switch (i) {
                case 1:
                    parcel.enforceInterface(f);
                    int i3 = parcel.readInt();
                    int[] iArrCreateIntArray = parcel.createIntArray();
                    int iA = a(i3, iArrCreateIntArray);
                    parcel2.writeNoException();
                    parcel2.writeInt(iA);
                    parcel2.writeIntArray(iArrCreateIntArray);
                    return true;
                case 2:
                    parcel.enforceInterface(f);
                    int i4 = parcel.readInt();
                    byte[] bArrCreateByteArray = parcel.createByteArray();
                    int iA2 = a(i4, bArrCreateByteArray);
                    parcel2.writeNoException();
                    parcel2.writeInt(iA2);
                    parcel2.writeByteArray(bArrCreateByteArray);
                    return true;
                case 3:
                    parcel.enforceInterface(f);
                    String strA = a(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeString(strA);
                    return true;
                case 4:
                    parcel.enforceInterface(f);
                    int iB = b();
                    parcel2.writeNoException();
                    parcel2.writeInt(iB);
                    return true;
                case 5:
                    parcel.enforceInterface(f);
                    int iA3 = a();
                    parcel2.writeNoException();
                    parcel2.writeInt(iA3);
                    return true;
                case 1598968902:
                    parcel2.writeString(f);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        private static class Proxy implements ICANBusOperator {
            private IBinder a;

            Proxy(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            public String c() {
                return Stub.f;
            }

            @Override // ecarx.canbus.ICANBusOperator
            public int a(int i, int[] iArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.f);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeIntArray(iArr);
                    this.a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    int i2 = parcelObtain2.readInt();
                    parcelObtain2.readIntArray(iArr);
                    return i2;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusOperator
            public int a(int i, byte[] bArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.f);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeByteArray(bArr);
                    this.a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    int i2 = parcelObtain2.readInt();
                    parcelObtain2.readByteArray(bArr);
                    return i2;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusOperator
            public String a(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.f);
                    parcelObtain.writeInt(i);
                    this.a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusOperator
            public int b() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.f);
                    this.a.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusOperator
            public int a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.f);
                    this.a.transact(5, parcelObtain, parcelObtain2, 0);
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
