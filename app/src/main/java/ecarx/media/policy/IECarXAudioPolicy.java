package ecarx.media.policy;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import ecarx.media.policy.IECarXAudioPolicyNotifier;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface IECarXAudioPolicy extends IInterface {
    int a(int i) throws RemoteException;

    int a(int i, int i2) throws RemoteException;

    int a(int i, int i2, int i3) throws RemoteException;

    int a(int i, String str) throws RemoteException;

    int a(int i, String str, int i2, IECarXAudioPolicyNotifier iECarXAudioPolicyNotifier, IBinder iBinder) throws RemoteException;

    int a(String str) throws RemoteException;

    int a(String str, String str2, int i) throws RemoteException;

    int b(int i) throws RemoteException;

    int b(int i, int i2) throws RemoteException;

    int c(int i, int i2) throws RemoteException;

    List<ECarXAudioInfo> c(int i) throws RemoteException;

    int d(int i) throws RemoteException;

    int e(int i) throws RemoteException;

    int f(int i) throws RemoteException;

    int g(int i) throws RemoteException;

    public static abstract class Stub extends Binder implements IECarXAudioPolicy {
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
        private static final String p = "ecarx.media.policy.IECarXAudioPolicy";

        public Stub() {
            attachInterface(this, p);
        }

        public static IECarXAudioPolicy a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(p);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IECarXAudioPolicy)) {
                return (IECarXAudioPolicy) iInterfaceQueryLocalInterface;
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
                    parcel.enforceInterface(p);
                    int iA = a(parcel.readInt(), parcel.readString(), parcel.readInt(), IECarXAudioPolicyNotifier.Stub.a(parcel.readStrongBinder()), parcel.readStrongBinder());
                    parcel2.writeNoException();
                    parcel2.writeInt(iA);
                    return true;
                case 2:
                    parcel.enforceInterface(p);
                    int iA2 = a(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iA2);
                    return true;
                case 3:
                    parcel.enforceInterface(p);
                    int iA3 = a(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iA3);
                    return true;
                case 4:
                    parcel.enforceInterface(p);
                    int iB = b(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iB);
                    return true;
                case 5:
                    parcel.enforceInterface(p);
                    int iA4 = a(parcel.readInt(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iA4);
                    return true;
                case 6:
                    parcel.enforceInterface(p);
                    List<ECarXAudioInfo> listC = c(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeTypedList(listC);
                    return true;
                case 7:
                    parcel.enforceInterface(p);
                    int iA5 = a(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(iA5);
                    return true;
                case 8:
                    parcel.enforceInterface(p);
                    int iD = d(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iD);
                    return true;
                case 9:
                    parcel.enforceInterface(p);
                    int iE = e(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iE);
                    return true;
                case 10:
                    parcel.enforceInterface(p);
                    int iF = f(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iF);
                    return true;
                case 11:
                    parcel.enforceInterface(p);
                    int iG = g(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iG);
                    return true;
                case 12:
                    parcel.enforceInterface(p);
                    int iB2 = b(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iB2);
                    return true;
                case 13:
                    parcel.enforceInterface(p);
                    int iC = c(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iC);
                    return true;
                case 14:
                    parcel.enforceInterface(p);
                    int iA6 = a(parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(iA6);
                    return true;
                case 15:
                    parcel.enforceInterface(p);
                    int iA7 = a(parcel.readString(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iA7);
                    return true;
                case 1598968902:
                    parcel2.writeString(p);
                    return true;
                default:
                    return super.onTransact(i2, parcel, parcel2, i3);
            }
        }

        private static class Proxy implements IECarXAudioPolicy {
            private IBinder a;

            Proxy(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            public String a() {
                return Stub.p;
            }

            @Override // ecarx.media.policy.IECarXAudioPolicy
            public int a(int i, String str, int i2, IECarXAudioPolicyNotifier iECarXAudioPolicyNotifier, IBinder iBinder) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.p);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeStrongBinder(iECarXAudioPolicyNotifier != null ? iECarXAudioPolicyNotifier.asBinder() : null);
                    parcelObtain.writeStrongBinder(iBinder);
                    this.a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.media.policy.IECarXAudioPolicy
            public int a(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.p);
                    parcelObtain.writeInt(i);
                    this.a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.media.policy.IECarXAudioPolicy
            public int a(int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.p);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.media.policy.IECarXAudioPolicy
            public int b(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.p);
                    parcelObtain.writeInt(i);
                    this.a.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.media.policy.IECarXAudioPolicy
            public int a(int i, int i2, int i3) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.p);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    this.a.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.media.policy.IECarXAudioPolicy
            public List<ECarXAudioInfo> c(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.p);
                    parcelObtain.writeInt(i);
                    this.a.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(ECarXAudioInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.media.policy.IECarXAudioPolicy
            public int a(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.p);
                    parcelObtain.writeString(str);
                    this.a.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.media.policy.IECarXAudioPolicy
            public int d(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.p);
                    parcelObtain.writeInt(i);
                    this.a.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.media.policy.IECarXAudioPolicy
            public int e(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.p);
                    parcelObtain.writeInt(i);
                    this.a.transact(9, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.media.policy.IECarXAudioPolicy
            public int f(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.p);
                    parcelObtain.writeInt(i);
                    this.a.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.media.policy.IECarXAudioPolicy
            public int g(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.p);
                    parcelObtain.writeInt(i);
                    this.a.transact(11, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.media.policy.IECarXAudioPolicy
            public int b(int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.p);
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

            @Override // ecarx.media.policy.IECarXAudioPolicy
            public int c(int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.p);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.a.transact(13, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.media.policy.IECarXAudioPolicy
            public int a(int i, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.p);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    this.a.transact(14, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.media.policy.IECarXAudioPolicy
            public int a(String str, String str2, int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.p);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeInt(i);
                    this.a.transact(15, parcelObtain, parcelObtain2, 0);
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
