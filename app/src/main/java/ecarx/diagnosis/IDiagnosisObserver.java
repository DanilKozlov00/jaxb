package ecarx.diagnosis;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public interface IDiagnosisObserver extends IInterface {
    void a(int i) throws RemoteException;

    void b(int i) throws RemoteException;

    void c(int i) throws RemoteException;

    void d(int i) throws RemoteException;

    void e(int i) throws RemoteException;

    void f(int i) throws RemoteException;

    void g(int i) throws RemoteException;

    void h(int i) throws RemoteException;

    void i(int i) throws RemoteException;

    void j(int i) throws RemoteException;

    void k(int i) throws RemoteException;

    void l(int i) throws RemoteException;

    void m(int i) throws RemoteException;

    void n(int i) throws RemoteException;

    void o(int i) throws RemoteException;

    void p(int i) throws RemoteException;

    void q(int i) throws RemoteException;

    void r(int i) throws RemoteException;

    void s(int i) throws RemoteException;

    void t(int i) throws RemoteException;

    void u(int i) throws RemoteException;

    void v(int i) throws RemoteException;

    public static abstract class Stub extends Binder implements IDiagnosisObserver {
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
        private static final String w = "ecarx.diagnosis.IDiagnosisObserver";

        public Stub() {
            attachInterface(this, w);
        }

        public static IDiagnosisObserver a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(w);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IDiagnosisObserver)) {
                return (IDiagnosisObserver) iInterfaceQueryLocalInterface;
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
                    parcel.enforceInterface(w);
                    a(parcel.readInt());
                    return true;
                case 2:
                    parcel.enforceInterface(w);
                    b(parcel.readInt());
                    return true;
                case 3:
                    parcel.enforceInterface(w);
                    c(parcel.readInt());
                    return true;
                case 4:
                    parcel.enforceInterface(w);
                    d(parcel.readInt());
                    return true;
                case 5:
                    parcel.enforceInterface(w);
                    e(parcel.readInt());
                    return true;
                case 6:
                    parcel.enforceInterface(w);
                    f(parcel.readInt());
                    return true;
                case 7:
                    parcel.enforceInterface(w);
                    g(parcel.readInt());
                    return true;
                case 8:
                    parcel.enforceInterface(w);
                    h(parcel.readInt());
                    return true;
                case 9:
                    parcel.enforceInterface(w);
                    i(parcel.readInt());
                    return true;
                case 10:
                    parcel.enforceInterface(w);
                    j(parcel.readInt());
                    return true;
                case 11:
                    parcel.enforceInterface(w);
                    k(parcel.readInt());
                    return true;
                case 12:
                    parcel.enforceInterface(w);
                    l(parcel.readInt());
                    return true;
                case 13:
                    parcel.enforceInterface(w);
                    m(parcel.readInt());
                    return true;
                case 14:
                    parcel.enforceInterface(w);
                    n(parcel.readInt());
                    return true;
                case 15:
                    parcel.enforceInterface(w);
                    o(parcel.readInt());
                    return true;
                case 16:
                    parcel.enforceInterface(w);
                    p(parcel.readInt());
                    return true;
                case 17:
                    parcel.enforceInterface(w);
                    q(parcel.readInt());
                    return true;
                case 18:
                    parcel.enforceInterface(w);
                    r(parcel.readInt());
                    return true;
                case 19:
                    parcel.enforceInterface(w);
                    s(parcel.readInt());
                    return true;
                case 20:
                    parcel.enforceInterface(w);
                    t(parcel.readInt());
                    return true;
                case 21:
                    parcel.enforceInterface(w);
                    u(parcel.readInt());
                    return true;
                case 22:
                    parcel.enforceInterface(w);
                    v(parcel.readInt());
                    return true;
                case 1598968902:
                    parcel2.writeString(w);
                    return true;
                default:
                    return super.onTransact(i2, parcel, parcel2, i3);
            }
        }

        private static class Proxy implements IDiagnosisObserver {
            private IBinder a;

            Proxy(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            public String a() {
                return Stub.w;
            }

            @Override // ecarx.diagnosis.IDiagnosisObserver
            public void a(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.w);
                    parcelObtain.writeInt(i);
                    this.a.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.diagnosis.IDiagnosisObserver
            public void b(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.w);
                    parcelObtain.writeInt(i);
                    this.a.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.diagnosis.IDiagnosisObserver
            public void c(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.w);
                    parcelObtain.writeInt(i);
                    this.a.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.diagnosis.IDiagnosisObserver
            public void d(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.w);
                    parcelObtain.writeInt(i);
                    this.a.transact(4, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.diagnosis.IDiagnosisObserver
            public void e(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.w);
                    parcelObtain.writeInt(i);
                    this.a.transact(5, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.diagnosis.IDiagnosisObserver
            public void f(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.w);
                    parcelObtain.writeInt(i);
                    this.a.transact(6, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.diagnosis.IDiagnosisObserver
            public void g(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.w);
                    parcelObtain.writeInt(i);
                    this.a.transact(7, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.diagnosis.IDiagnosisObserver
            public void h(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.w);
                    parcelObtain.writeInt(i);
                    this.a.transact(8, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.diagnosis.IDiagnosisObserver
            public void i(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.w);
                    parcelObtain.writeInt(i);
                    this.a.transact(9, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.diagnosis.IDiagnosisObserver
            public void j(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.w);
                    parcelObtain.writeInt(i);
                    this.a.transact(10, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.diagnosis.IDiagnosisObserver
            public void k(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.w);
                    parcelObtain.writeInt(i);
                    this.a.transact(11, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.diagnosis.IDiagnosisObserver
            public void l(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.w);
                    parcelObtain.writeInt(i);
                    this.a.transact(12, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.diagnosis.IDiagnosisObserver
            public void m(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.w);
                    parcelObtain.writeInt(i);
                    this.a.transact(13, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.diagnosis.IDiagnosisObserver
            public void n(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.w);
                    parcelObtain.writeInt(i);
                    this.a.transact(14, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.diagnosis.IDiagnosisObserver
            public void o(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.w);
                    parcelObtain.writeInt(i);
                    this.a.transact(15, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.diagnosis.IDiagnosisObserver
            public void p(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.w);
                    parcelObtain.writeInt(i);
                    this.a.transact(16, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.diagnosis.IDiagnosisObserver
            public void q(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.w);
                    parcelObtain.writeInt(i);
                    this.a.transact(17, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.diagnosis.IDiagnosisObserver
            public void r(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.w);
                    parcelObtain.writeInt(i);
                    this.a.transact(18, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.diagnosis.IDiagnosisObserver
            public void s(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.w);
                    parcelObtain.writeInt(i);
                    this.a.transact(19, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.diagnosis.IDiagnosisObserver
            public void t(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.w);
                    parcelObtain.writeInt(i);
                    this.a.transact(20, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.diagnosis.IDiagnosisObserver
            public void u(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.w);
                    parcelObtain.writeInt(i);
                    this.a.transact(21, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.diagnosis.IDiagnosisObserver
            public void v(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.w);
                    parcelObtain.writeInt(i);
                    this.a.transact(22, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }
    }
}
