package android.net;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public interface INetworkManagementEventObserver extends IInterface {
    void a(String str) throws RemoteException;

    void a(String str, String str2) throws RemoteException;

    void a(String str, String str2, int i, int i2) throws RemoteException;

    void a(String str, boolean z) throws RemoteException;

    void b(String str) throws RemoteException;

    void b(String str, String str2, int i, int i2) throws RemoteException;

    void b(String str, boolean z) throws RemoteException;

    void c(String str, boolean z) throws RemoteException;

    public static abstract class Stub extends Binder implements INetworkManagementEventObserver {
        public Stub() {
            throw new RuntimeException("Stub!");
        }

        public static INetworkManagementEventObserver a(IBinder iBinder) {
            throw new RuntimeException("Stub!");
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            throw new RuntimeException("Stub!");
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            throw new RuntimeException("Stub!");
        }
    }
}
