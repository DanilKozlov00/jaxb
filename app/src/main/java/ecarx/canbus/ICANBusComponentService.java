package ecarx.canbus;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import ecarx.canbus.ICANBusComponent;
import ecarx.canbus.ICANBusOperator;

/* JADX INFO: loaded from: classes.dex */
public interface ICANBusComponentService extends IInterface {
    ICANBusOperator a(int i) throws RemoteException;

    ICANBusOperator a(ICANBusComponent iCANBusComponent, int i) throws RemoteException;

    public static abstract class Stub extends Binder implements ICANBusComponentService {
        static final int a = 1;
        static final int b = 2;
        private static final String c = "ecarx.canbus.ICANBusComponentService";

        public Stub() {
            attachInterface(this, c);
        }

        public static ICANBusComponentService a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(c);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof ICANBusComponentService)) {
                return (ICANBusComponentService) iInterfaceQueryLocalInterface;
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
                    parcel.enforceInterface(c);
                    ICANBusOperator iCANBusOperatorA = a(ICANBusComponent.Stub.a(parcel.readStrongBinder()), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(iCANBusOperatorA != null ? iCANBusOperatorA.asBinder() : null);
                    return true;
                case 2:
                    parcel.enforceInterface(c);
                    ICANBusOperator iCANBusOperatorA2 = a(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(iCANBusOperatorA2 != null ? iCANBusOperatorA2.asBinder() : null);
                    return true;
                case 1598968902:
                    parcel2.writeString(c);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        private static class Proxy implements ICANBusComponentService {
            private IBinder a;

            Proxy(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            public String a() {
                return Stub.c;
            }

            @Override // ecarx.canbus.ICANBusComponentService
            public ICANBusOperator a(ICANBusComponent iCANBusComponent, int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.c);
                    parcelObtain.writeStrongBinder(iCANBusComponent != null ? iCANBusComponent.asBinder() : null);
                    parcelObtain.writeInt(i);
                    this.a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return ICANBusOperator.Stub.a(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.canbus.ICANBusComponentService
            public ICANBusOperator a(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.c);
                    parcelObtain.writeInt(i);
                    this.a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return ICANBusOperator.Stub.a(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
