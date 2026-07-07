package ecarx.network;

import android.content.Context;
import android.os.INetworkManagementService;
import android.os.ServiceManager;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class NetworkManagement {
    public static final String a = "android.net.conn.CONNECTIVITY_CHANGE_IMMEDIATE";
    private static final String b = "NetworkManagement";
    private INetworkManagementService c = INetworkManagementService.Stub.asInterface(ServiceManager.getService("network_management"));
    private Context d;

    public NetworkManagement(Context context) {
        this.d = context;
    }

    public String[] a() {
        try {
            if (this.c != null) {
                return this.c.listInterfaces();
            }
        } catch (Exception e) {
            Log.d(b, " listInterfaces exception :" + e.getMessage());
        }
        return null;
    }

    public boolean a(NetworkManagementEventObserver networkManagementEventObserver) {
        try {
            if (this.c == null) {
                return false;
            }
            Log.d(b, " registerObserver :" + networkManagementEventObserver);
            this.c.registerObserver(networkManagementEventObserver);
            return true;
        } catch (Exception e) {
            Log.d(b, " registerObserver exception :" + e.getMessage());
            return false;
        }
    }

    public boolean b(NetworkManagementEventObserver networkManagementEventObserver) {
        try {
            if (this.c == null) {
                return false;
            }
            Log.d(b, " unregisterObserver :" + networkManagementEventObserver);
            this.c.unregisterObserver(networkManagementEventObserver);
            return true;
        } catch (Exception e) {
            Log.d(b, " unregisterObserver exception :" + e.getMessage());
            return false;
        }
    }
}
