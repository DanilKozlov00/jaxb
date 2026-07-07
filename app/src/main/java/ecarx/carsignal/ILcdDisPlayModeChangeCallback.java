package ecarx.carsignal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public interface ILcdDisPlayModeChangeCallback extends IInterface {
    void a(int i) throws RemoteException;

    public static abstract class Stub extends Binder implements ILcdDisPlayModeChangeCallback {
        static final int a = 1;
        private static final String b = "ecarx.carsignal.ILcdDisPlayModeChangeCallback";

        public Stub() {
            attachInterface(this, b);
        }

        public static ILcdDisPlayModeChangeCallback a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(b);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof ILcdDisPlayModeChangeCallback)) {
                return (ILcdDisPlayModeChangeCallback) iInterfaceQueryLocalInterface;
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
                    parcel.enforceInterface(b);
                    a(parcel.readInt());
                    return true;
                case 1598968902:
                    parcel2.writeString(b);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        private static class Proxy implements ILcdDisPlayModeChangeCallback {
            private IBinder a;

            Proxy(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            public String a() {
                return Stub.b;
            }

            @Override // ecarx.carsignal.ILcdDisPlayModeChangeCallback
            public void a(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.b);
                    parcelObtain.writeInt(i);
                    this.a.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }
    }
}
