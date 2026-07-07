package ecarx.bluetooth;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public interface IBluetoothAvrcpEventListener extends IInterface {
    void a(int i, BluetoothAvrcpMediaInfo bluetoothAvrcpMediaInfo, long j) throws RemoteException;

    public static abstract class Stub extends Binder implements IBluetoothAvrcpEventListener {
        private static final String a = "ecarx.bluetooth.IBluetoothAvrcpEventListener";
        static final int b = 1;

        public Stub() {
            attachInterface(this, a);
        }

        public static IBluetoothAvrcpEventListener a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(a);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IBluetoothAvrcpEventListener)) {
                return (IBluetoothAvrcpEventListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            BluetoothAvrcpMediaInfo bluetoothAvrcpMediaInfoCreateFromParcel;
            switch (i) {
                case 1:
                    parcel.enforceInterface(a);
                    int i3 = parcel.readInt();
                    if (parcel.readInt() != 0) {
                        bluetoothAvrcpMediaInfoCreateFromParcel = BluetoothAvrcpMediaInfo.CREATOR.createFromParcel(parcel);
                    } else {
                        bluetoothAvrcpMediaInfoCreateFromParcel = null;
                    }
                    a(i3, bluetoothAvrcpMediaInfoCreateFromParcel, parcel.readLong());
                    parcel2.writeNoException();
                    return true;
                case 1598968902:
                    parcel2.writeString(a);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        private static class Proxy implements IBluetoothAvrcpEventListener {
            private IBinder a;

            Proxy(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            public String a() {
                return Stub.a;
            }

            @Override // ecarx.bluetooth.IBluetoothAvrcpEventListener
            public void a(int i, BluetoothAvrcpMediaInfo bluetoothAvrcpMediaInfo, long j) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.a);
                    parcelObtain.writeInt(i);
                    if (bluetoothAvrcpMediaInfo != null) {
                        parcelObtain.writeInt(1);
                        bluetoothAvrcpMediaInfo.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeLong(j);
                    this.a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
