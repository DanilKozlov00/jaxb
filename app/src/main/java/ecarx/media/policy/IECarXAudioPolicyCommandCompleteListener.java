package ecarx.media.policy;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public interface IECarXAudioPolicyCommandCompleteListener extends IInterface {
    void a(int i, int i2) throws RemoteException;

    public static abstract class Stub extends Binder implements IECarXAudioPolicyCommandCompleteListener {
        static final int a = 1;
        private static final String b = "ecarx.media.policy.IECarXAudioPolicyCommandCompleteListener";

        public Stub() {
            attachInterface(this, b);
        }

        public static IECarXAudioPolicyCommandCompleteListener a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(b);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IECarXAudioPolicyCommandCompleteListener)) {
                return (IECarXAudioPolicyCommandCompleteListener) iInterfaceQueryLocalInterface;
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
                    a(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 1598968902:
                    parcel2.writeString(b);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        private static class Proxy implements IECarXAudioPolicyCommandCompleteListener {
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

            @Override // ecarx.media.policy.IECarXAudioPolicyCommandCompleteListener
            public void a(int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.b);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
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
