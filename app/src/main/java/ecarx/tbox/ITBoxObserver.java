package ecarx.tbox;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public interface ITBoxObserver extends IInterface {
    void a(double d, double d2, double d3, boolean z, float f, int i, float f2, int i2) throws RemoteException;

    void a(int i) throws RemoteException;

    void a(int i, int i2) throws RemoteException;

    void a(int i, int i2, int i3) throws RemoteException;

    void a(int i, int i2, String str, String str2) throws RemoteException;

    void a(long j, long j2) throws RemoteException;

    void a(String str, int i, String str2, int i2) throws RemoteException;

    void a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) throws RemoteException;

    void a(boolean z) throws RemoteException;

    void b(int i, int i2) throws RemoteException;

    void b(boolean z) throws RemoteException;

    void c(int i, int i2) throws RemoteException;

    void c(boolean z) throws RemoteException;

    void d(boolean z) throws RemoteException;

    void e(boolean z) throws RemoteException;

    public static abstract class Stub extends Binder implements ITBoxObserver {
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
        private static final String p = "ecarx.tbox.ITBoxObserver";

        public Stub() {
            attachInterface(this, p);
        }

        public static ITBoxObserver a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(p);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof ITBoxObserver)) {
                return (ITBoxObserver) iInterfaceQueryLocalInterface;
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
                    a(parcel.readInt() != 0);
                    return true;
                case 2:
                    parcel.enforceInterface(p);
                    b(parcel.readInt() != 0);
                    return true;
                case 3:
                    parcel.enforceInterface(p);
                    c(parcel.readInt() != 0);
                    return true;
                case 4:
                    parcel.enforceInterface(p);
                    a(parcel.readInt(), parcel.readInt());
                    return true;
                case 5:
                    parcel.enforceInterface(p);
                    a(parcel.readInt(), parcel.readInt(), parcel.readInt());
                    return true;
                case 6:
                    parcel.enforceInterface(p);
                    a(parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString());
                    return true;
                case 7:
                    parcel.enforceInterface(p);
                    a(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
                    return true;
                case 8:
                    parcel.enforceInterface(p);
                    a(parcel.readLong(), parcel.readLong());
                    return true;
                case 9:
                    parcel.enforceInterface(p);
                    b(parcel.readInt(), parcel.readInt());
                    return true;
                case 10:
                    parcel.enforceInterface(p);
                    d(parcel.readInt() != 0);
                    return true;
                case 11:
                    parcel.enforceInterface(p);
                    e(parcel.readInt() != 0);
                    return true;
                case 12:
                    parcel.enforceInterface(p);
                    a(parcel.readDouble(), parcel.readDouble(), parcel.readDouble(), parcel.readInt() != 0, parcel.readFloat(), parcel.readInt(), parcel.readFloat(), parcel.readInt());
                    return true;
                case 13:
                    parcel.enforceInterface(p);
                    a(parcel.readInt());
                    return true;
                case 14:
                    parcel.enforceInterface(p);
                    a(parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readInt());
                    return true;
                case 15:
                    parcel.enforceInterface(p);
                    c(parcel.readInt(), parcel.readInt());
                    return true;
                case 1598968902:
                    parcel2.writeString(p);
                    return true;
                default:
                    return super.onTransact(i2, parcel, parcel2, i3);
            }
        }

        private static class Proxy implements ITBoxObserver {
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

            @Override // ecarx.tbox.ITBoxObserver
            public void a(boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.p);
                    parcelObtain.writeInt(z ? 1 : 0);
                    this.a.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.tbox.ITBoxObserver
            public void b(boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.p);
                    parcelObtain.writeInt(z ? 1 : 0);
                    this.a.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.tbox.ITBoxObserver
            public void c(boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.p);
                    parcelObtain.writeInt(z ? 1 : 0);
                    this.a.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.tbox.ITBoxObserver
            public void a(int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.p);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.a.transact(4, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.tbox.ITBoxObserver
            public void a(int i, int i2, int i3) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.p);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    this.a.transact(5, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.tbox.ITBoxObserver
            public void a(int i, int i2, String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.p);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.a.transact(6, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.tbox.ITBoxObserver
            public void a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.p);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeString(str4);
                    parcelObtain.writeString(str5);
                    parcelObtain.writeString(str6);
                    parcelObtain.writeString(str7);
                    parcelObtain.writeString(str8);
                    parcelObtain.writeString(str9);
                    this.a.transact(7, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.tbox.ITBoxObserver
            public void a(long j, long j2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.p);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeLong(j2);
                    this.a.transact(8, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.tbox.ITBoxObserver
            public void b(int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.p);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.a.transact(9, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.tbox.ITBoxObserver
            public void d(boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.p);
                    parcelObtain.writeInt(z ? 1 : 0);
                    this.a.transact(10, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.tbox.ITBoxObserver
            public void e(boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.p);
                    parcelObtain.writeInt(z ? 1 : 0);
                    this.a.transact(11, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.tbox.ITBoxObserver
            public void a(double d, double d2, double d3, boolean z, float f, int i, float f2, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.p);
                    parcelObtain.writeDouble(d);
                    parcelObtain.writeDouble(d2);
                    parcelObtain.writeDouble(d3);
                    parcelObtain.writeInt(z ? 1 : 0);
                    parcelObtain.writeFloat(f);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeFloat(f2);
                    parcelObtain.writeInt(i2);
                    this.a.transact(12, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.tbox.ITBoxObserver
            public void a(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.p);
                    parcelObtain.writeInt(i);
                    this.a.transact(13, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.tbox.ITBoxObserver
            public void a(String str, int i, String str2, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.p);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeInt(i2);
                    this.a.transact(14, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.tbox.ITBoxObserver
            public void c(int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.p);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.a.transact(15, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }
    }
}
