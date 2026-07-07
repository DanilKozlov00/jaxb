package ecarx.app;

import android.content.Intent;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbsTrackingWatcher {
    public abstract boolean a(String str, String str2);

    public abstract boolean b(String str, String str2);

    public boolean a(String str, String str2, String str3) throws RemoteException {
        return false;
    }

    public boolean a(String str) throws RemoteException {
        return false;
    }

    public boolean a(Intent intent, String str, String str2, String str3) throws RemoteException {
        return false;
    }

    public boolean a(String str, int i, String str2, String str3, byte[] bArr) throws RemoteException {
        return false;
    }

    public int a(String str, int i, String str2) throws RemoteException {
        return 0;
    }

    public boolean b(String str, String str2, String str3) {
        return false;
    }

    public boolean c(String str, String str2, String str3) {
        return false;
    }

    public boolean c(String str, String str2) {
        return false;
    }

    public boolean d(String str, String str2) {
        return false;
    }

    public boolean b(String str) {
        return false;
    }

    public boolean e(String str, String str2) {
        return false;
    }

    public boolean f(String str, String str2) {
        return false;
    }
}
