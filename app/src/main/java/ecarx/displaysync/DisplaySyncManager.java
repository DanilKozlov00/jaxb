package ecarx.displaysync;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.util.Log;
import ecarx.app.ContextHelper;
import ecarx.canbus.ICANBusService;

/* JADX INFO: loaded from: classes.dex */
public class DisplaySyncManager {
    public static final int a = 0;
    public static final int b = -1;
    public static final int c = 0;
    public static final int d = 1;
    public static final int e = 0;
    public static final int f = 1;
    public static final int g = 2;
    public static final int h = 3;
    public static final int i = 4;
    public static final int j = 5;
    public static final int k = 6;
    public static final int l = 7;
    private static final String m = "DispSyncMng";
    private static Object p = new Object();
    private static DisplaySyncManager r = null;
    private Context n;
    private IDisplaySyncService o;
    private Object q = new Object();
    private SongInfo s = new SongInfo();

    public static DisplaySyncManager a(Context context) {
        DisplaySyncManager displaySyncManager;
        synchronized (p) {
            if (r == null) {
                r = new DisplaySyncManager(context);
            }
            displaySyncManager = r.o == null ? null : r;
        }
        return displaySyncManager;
    }

    public int a(int i2, int i3, int i4) {
        IDisplaySyncService iDisplaySyncServiceB = b();
        if (iDisplaySyncServiceB != null) {
            try {
                return iDisplaySyncServiceB.a(i2, i3, i4);
            } catch (RemoteException e2) {
                Log.e(m, "Dead object in DisplaySync, resetService", e2);
                a();
            }
        }
        return -1;
    }

    public int a(int i2, int i3, String str) {
        IDisplaySyncService iDisplaySyncServiceB = b();
        if (iDisplaySyncServiceB != null) {
            try {
                return iDisplaySyncServiceB.a(i2, i3, str);
            } catch (RemoteException e2) {
                Log.e(m, "Dead object in DisplaySync, resetService", e2);
                a();
            }
        }
        return -1;
    }

    public int a(NaviInfo naviInfo) {
        IDisplaySyncService iDisplaySyncServiceB = b();
        if (iDisplaySyncServiceB != null) {
            try {
                return iDisplaySyncServiceB.a(naviInfo);
            } catch (RemoteException e2) {
                Log.e(m, "Dead object in DisplaySync, resetService", e2);
                a();
            }
        }
        return -1;
    }

    public int a(SongInfo songInfo) {
        IDisplaySyncService iDisplaySyncServiceB = b();
        if (iDisplaySyncServiceB != null) {
            try {
                return iDisplaySyncServiceB.a(songInfo);
            } catch (RemoteException e2) {
                Log.e(m, "Dead object in DisplaySync, resetService", e2);
                a();
            }
        }
        return -1;
    }

    public int a(int i2, int i3) {
        IDisplaySyncService iDisplaySyncServiceB = b();
        if (iDisplaySyncServiceB != null) {
            try {
                return iDisplaySyncServiceB.a(i2, i3);
            } catch (RemoteException e2) {
                Log.e(m, "Dead object in DisplaySync, resetService", e2);
                a();
            }
        }
        return -1;
    }

    private DisplaySyncManager(Context context) {
        this.n = context;
        a();
    }

    private static void a(String str) {
        Log.d(m, str);
    }

    private static void b(String str) {
        Log.i(m, str);
    }

    private static void c(String str) {
        Log.w(m, str);
    }

    private static void d(String str) {
        Log.e(m, str);
    }

    private IDisplaySyncService a() {
        IDisplaySyncService iDisplaySyncServiceB;
        synchronized (this.q) {
            this.o = null;
            iDisplaySyncServiceB = b();
        }
        return iDisplaySyncServiceB;
    }

    private IDisplaySyncService b() {
        IDisplaySyncService iDisplaySyncService;
        synchronized (this.q) {
            if (this.o != null) {
                iDisplaySyncService = this.o;
            } else {
                IBinder service = ServiceManager.getService(ContextHelper.g);
                if (service == null) {
                    Intent intent = new Intent();
                    intent.setAction("android.intent.action.START_CANBUS_SERVICE");
                    intent.addCategory("android.intent.category.CANBUS");
                    this.n.startService(intent);
                } else {
                    try {
                        this.o = ICANBusService.Stub.a(service).E();
                    } catch (RemoteException e2) {
                        this.o = null;
                        e2.printStackTrace();
                    }
                }
                iDisplaySyncService = this.o;
            }
        }
        return iDisplaySyncService;
    }

    private DisplaySyncManager() {
    }
}
