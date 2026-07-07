package ecarx.app;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.SystemProperties;
import android.text.TextUtils;
import android.util.Log;
import com.ecarx.uploadlog.UploadService;
import ecarx.content.IntentHelper;
import ecarx.tbox.ITBoxService;
import ecarx.tbox.TBoxObserver;

/* JADX INFO: loaded from: classes.dex */
public class TBoxManager {
    public static final int A = 1;
    public static final int B = 2;
    public static final int C = 3;
    public static final int D = 4;
    public static final int E = 5;
    public static final int F = 6;
    public static final int G = 7;
    public static final int H = 0;
    public static final int I = 1;
    public static final int J = 2;
    public static final int K = 3;
    public static final int L = 0;
    public static final int M = 1;
    public static final int N = 2;
    public static final int O = 3;
    public static final int P = 4;
    public static final int Q = 1;
    public static final int R = 0;
    public static final int S = 99;
    public static final int T = 0;
    public static final int U = 31;
    public static final String V = "00000";
    public static final String W = "46000";
    public static final String X = "46001";
    public static final String Y = "46002";
    public static final String Z = "46003";
    public static final int a = Integer.MIN_VALUE;
    public static final int aA = 1;
    public static final int aB = -1;
    public static final int aC = 0;
    public static final int aD = 1;
    public static final int aE = 2;
    public static final int aF = 3;
    public static final int aG = 0;
    public static final int aH = 1;
    public static final int aI = 0;
    public static final int aJ = 1;
    public static final int aK = 2;
    public static final int aL = 3;
    private static final String aO = "TBoxManager";
    private static volatile TBoxManager aR = null;
    private static ITBoxSvrInitial aS = null;
    private static BroadcastReceiver aT = new BroadcastReceiver() { // from class: ecarx.app.TBoxManager.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (IntentHelper.Q.equals(intent.getAction())) {
                TBoxManager unused = TBoxManager.aR = TBoxManager.a(context);
                Log.d(TBoxManager.class.getSimpleName(), "Platform ecarx tbox service is ready . Check sTBoxManager is null : " + (TBoxManager.aR == null));
                if (TBoxManager.aS != null) {
                    TBoxManager.aS.a(TBoxManager.aR);
                }
            }
        }
    };
    public static final String aa = "ecarx.intent.action.TBOX_NETWORK_STATUS";
    public static final String ab = "ecarx.extra.TBOX.NETWORK_TYPE";
    public static final String ac = "ecarx.extra.TBOX.NETWORK_CONN_AREA";
    public static final String ad = "ecarx.extra.TBOX.NETWORK_OPER";
    public static final String ae = "ecarx.extra.TBOX.NETWORK_IP";
    public static final int af = Integer.MIN_VALUE;
    public static final int ag = 0;
    public static final int ah = 1;
    public static final int ai = Integer.MIN_VALUE;
    public static final int aj = 0;
    public static final int ak = 1;
    public static final int al = Integer.MIN_VALUE;
    public static final int am = 0;
    public static final int an = 1;
    public static final int ao = 0;
    public static final int ap = 1;
    public static final int aq = 2;
    public static final int ar = 0;
    public static final int as = 1;
    public static final int at = 0;
    public static final int au = 1;
    public static final int av = 0;
    public static final int aw = 1;
    public static final int ax = 0;
    public static final int ay = 1;
    public static final int az = 0;
    public static final String b = "N/A";
    public static final String c = "ecarx.intent.action.TBOX_CONNECTION_STATE";
    public static final String d = "ecarx.extra.TBOX_CONNECTION_STATE";
    public static final String e = "ecarx.intent.action.TBOX_EVENT_XCALL_STATE";
    public static final String f = "ecarx.extra.TBOX_XCALL_TYPE";
    public static final String g = "ecarx.extra.TBOX_XCALL_STATE";
    public static final String h = "ecarx.intent.action.TBOX_SIGNAL_CHANGED";
    public static final String i = "ecarx.extra.SIGNAL.CSQ";
    public static final String j = "ecarx.extra.SIGNAL.dBm";
    public static final String k = "ecarx.intent.action.TBOX_RXTX_CHANGED";
    public static final String l = "ecarx.extra.rx.value";
    public static final String m = "ecarx.extra.tx.value";
    public static final String n = "ecarx.intent.action.TBOX_SIM_CHANGED";
    public static final String o = "ecarx.extra.sim.value";
    public static final String p = "ecarx.extra.net.value";
    public static final int q = Integer.MIN_VALUE;
    public static final int r = 0;
    public static final int s = 1;
    public static final int t = 1;
    public static final int u = 2;
    public static final int v = 3;
    public static final int w = 0;
    public static final int x = 1;
    public static final int y = Integer.MIN_VALUE;
    public static final int z = 0;
    private IBinder aM = null;
    private ITBoxService aN;
    private Context aP;
    private boolean aQ;

    public interface ITBoxSvrInitial {
        void a(TBoxManager tBoxManager);
    }

    public static String a(int i2) {
        switch (i2) {
            case Integer.MIN_VALUE:
                return i2 + " CALL_TYPE_UNKNOWN";
            case 0:
                return i2 + " CALL_TYPE_NONE";
            case 1:
                return i2 + " CALL_TYPE_FACTORY";
            case 2:
                return i2 + " CALL_TYPE_B_I_CALL";
            case 3:
                return i2 + " CALL_TYPE_ECALL";
            default:
                return "callTypeToString - " + i2;
        }
    }

    public static boolean b(int i2) {
        switch (i2) {
            case 0:
            default:
                return false;
            case 1:
            case 2:
            case 3:
                return true;
        }
    }

    public static boolean c(int i2) {
        switch (i2) {
            case 0:
            case 1:
            case 2:
            default:
                return false;
            case 3:
                return true;
        }
    }

    public static boolean d(int i2) {
        switch (i2) {
            case 0:
            case 1:
            case 3:
            default:
                return false;
            case 2:
                return true;
        }
    }

    public static String e(int i2) {
        String str = i2 + " TBOX_CALL_STATUS_UNKNOWN";
        switch (i2) {
            case Integer.MIN_VALUE:
                return i2 + " TBOX_CALL_STATUS_UNKNOWN";
            case 0:
                return i2 + " TBOX_CALL_STATUS_CALL_START";
            case 1:
                return i2 + " TBOX_CALL_STATUS_INCOMING_CALL";
            case 2:
                return i2 + " TBOX_CALL_STATUS_CALL_FAILED_RECONNECTING";
            case 3:
                return i2 + " TBOX_CALL_STATUS_CALL_FAILED";
            case 4:
                return i2 + " TBOX_CALL_STATUS_CALL_CONNECTING";
            case 5:
                return i2 + " TBOX_CALL_STATUS_CALL_CONNECTED";
            case 6:
                return i2 + " TBOX_CALL_STATUS_CALL_DATA_SENDING";
            case 7:
                return i2 + " TBOX_CALL_STATUS_CALL_ENDED";
            default:
                return str;
        }
    }

    public static final int f(int i2) {
        switch (i2) {
            case 0:
                return 3;
            case 1:
                return 1;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return 2;
            case 7:
            default:
                return 0;
        }
    }

    public static boolean g(int i2) {
        return i2 >= 2 && i2 <= 4;
    }

    public static String h(int i2) {
        switch (i2) {
            case 0:
                return i2 + " NETWORK_TYPE_NONE";
            case 1:
                return i2 + " NETWORK_TYPE_CONNECTING";
            case 2:
                return i2 + " NETWORK_TYPE_2G_CONNECTED";
            case 3:
                return i2 + " NETWORK_TYPE_3G_CONNECTED";
            case 4:
                return i2 + " NETWORK_TYPE_4G_CONNECTED";
            default:
                return "networkTypeToString - " + i2;
        }
    }

    public static String i(int i2) {
        switch (i2) {
            case Integer.MIN_VALUE:
                return i2 + " UNKNOWN_VALUE";
            case 0:
                return i2 + " CONNECT_AREA_TYPE_NEAR";
            case 1:
                return i2 + " CONNECT_AREA_TYPE_CURRENT";
            default:
                return "connectAreaToString - " + i2;
        }
    }

    public static int j(int i2) {
        if (i2 < 0 || i2 > 31) {
            return Integer.MIN_VALUE;
        }
        return 113 - (i2 * 2);
    }

    public static String k(int i2) {
        switch (i2) {
            case Integer.MIN_VALUE:
                return i2 + " CALLBACK_MODE_UNKNOWN";
            case 0:
                return i2 + " CALLBACK_MODE_NORMAL";
            case 1:
                return i2 + " CALLBACK_MODE_ACTIVE";
            default:
                return "callbackModeToString - " + i2;
        }
    }

    public static String l(int i2) {
        switch (i2) {
            case Integer.MIN_VALUE:
                return i2 + " HU_MUTE_STATUS_NONE";
            case 0:
                return i2 + " HU_MUTE_STATUS_ON";
            case 1:
                return i2 + " HU_MUTE_STATUS_OFF";
            default:
                return "muteToString - " + i2;
        }
    }

    public static String m(int i2) {
        switch (i2) {
            case 0:
                return i2 + " POS_STATE_LAST_KNOWN_POSITION";
            case 1:
                return i2 + " POS_STATE_CURRENT_POSITION";
            case 2:
                return i2 + " POS_STATE_INVALID_POSITION";
            default:
                return "posStateToString - " + i2;
        }
    }

    public static String n(int i2) {
        switch (i2) {
            case Integer.MIN_VALUE:
                return i2 + " UNKNOWN_VALUE";
            case 0:
                return i2 + " TBOX_UPGRADE_STATE_NORMAL";
            case 1:
                return i2 + " TBOX_UPGRADE_STATE_UPGRADING";
            default:
                return "upgradeStateToString - " + i2;
        }
    }

    public static boolean o(int i2) {
        return i2 == 0 || i2 == 1;
    }

    public static String p(int i2) {
        switch (i2) {
            case Integer.MIN_VALUE:
                return i2 + " UNKNOWN_VALUE";
            case 0:
                return i2 + " SIM_STATUS_CARD_UNAVAILABLE";
            case 1:
                return i2 + " SIM_STATUS_CARD_AVAILABLE";
            default:
                return "simStatusToString - " + i2;
        }
    }

    public static String q(int i2) {
        switch (i2) {
            case Integer.MIN_VALUE:
                return i2 + " UNKNOWN_VALUE";
            case 0:
                return i2 + " NETWORK_STATUS_UNAVAILABLE";
            case 1:
                return i2 + " NETWORK_STATUS_AVAILABLE";
            default:
                return "networkStatusToString - " + i2;
        }
    }

    public static boolean r(int i2) {
        return i2 == 0 || i2 == 1;
    }

    public static String s(int i2) {
        switch (i2) {
            case 0:
                return i2 + " FOTA_PACKAGE_SEND_SUCC";
            case 1:
                return i2 + " FOTA_PACKAGE_SEND_FAIL";
            default:
                return "checkFOTAStateToString - " + i2;
        }
    }

    public static boolean t(int i2) {
        return i2 == 1 || i2 == 0;
    }

    public static String u(int i2) {
        switch (i2) {
            case -1:
                return i2 + " TBOX_FOTA_UPDATE_INITIAL";
            case 0:
                return i2 + " TBOX_FOTA_UPDATE_BEGIN";
            case 1:
                return i2 + " TBOX_FOTA_UPDATE_UPDATING";
            case 2:
                return i2 + " TBOX_FOTA_UPDATE_SUCCESS";
            case 3:
                return i2 + " TBOX_FOTA_UPDATE_FAIL";
            default:
                return "UpgradeFOTAStateToString - " + i2;
        }
    }

    public static boolean v(int i2) {
        return i2 == 0 || 1 == i2;
    }

    public static boolean w(int i2) {
        return i2 == 0 || i2 == 1;
    }

    public static TBoxManager a(Context context) {
        if (aR == null) {
            synchronized (TBoxManager.class) {
                if (aR == null) {
                    try {
                        aR = new TBoxManager(context);
                    } catch (RuntimeException e2) {
                        aR = null;
                    }
                }
            }
        }
        return aR;
    }

    public static TBoxManager a(Context context, ITBoxSvrInitial iTBoxSvrInitial) {
        if (aR == null) {
            aR = a(context);
            if (aR == null) {
                aS = iTBoxSvrInitial;
                context.registerReceiver(aT, new IntentFilter(IntentHelper.Q));
            }
        }
        return aR;
    }

    public static void b(Context context) {
        try {
            if (aR != null) {
                aS = null;
                context.unregisterReceiver(aT);
            }
        } catch (Exception e2) {
        }
    }

    private TBoxManager(Context context) {
        this.aQ = false;
        if (SystemProperties.get("ro.kernel.qemu").equals(UploadService.a)) {
            this.aQ = true;
            return;
        }
        this.aP = context;
        if (!V()) {
            throw new RuntimeException("TBox service not available!");
        }
        Log.d(aO, "new TBoxManager");
    }

    public boolean a() {
        if (this.aQ) {
            return false;
        }
        W();
        try {
            return this.aN.a();
        } catch (RemoteException e2) {
            e2.printStackTrace();
            Log.e(aO, "TBoxService isTBoxConnected died, relaunch!");
            V();
            return false;
        }
    }

    public int b() {
        if (this.aQ) {
            return -1;
        }
        W();
        try {
            return this.aN.E();
        } catch (RemoteException e2) {
            e2.printStackTrace();
            Log.e(aO, "TBoxService isTBoxConnected died, relaunch!");
            V();
            return -1;
        }
    }

    public boolean c() {
        if (this.aQ) {
            return false;
        }
        W();
        try {
            return this.aN.b();
        } catch (RemoteException e2) {
            e2.printStackTrace();
            Log.e(aO, "TBoxService isTBoxUSBConnected died, relaunch!");
            V();
            return false;
        }
    }

    public boolean d() {
        if (this.aQ) {
            return false;
        }
        W();
        try {
            return this.aN.c();
        } catch (RemoteException e2) {
            e2.printStackTrace();
            Log.e(aO, "TBoxService isTBoxConnected died, relaunch!");
            V();
            return false;
        }
    }

    public boolean e() {
        return x(2);
    }

    public boolean f() {
        return x(2);
    }

    public boolean g() {
        return x(3);
    }

    public boolean x(int i2) {
        if (this.aQ) {
            return false;
        }
        W();
        try {
            return this.aN.a(i2);
        } catch (RemoteException e2) {
            e2.printStackTrace();
            Log.e(aO, "TBoxService requestStopCall died, relaunch!");
            V();
            return false;
        }
    }

    public boolean h() {
        return z(2);
    }

    public boolean i() {
        return z(2);
    }

    public boolean j() {
        return z(3);
    }

    private boolean z(int i2) {
        if (this.aQ) {
            return false;
        }
        W();
        try {
            return this.aN.b(i2);
        } catch (RemoteException e2) {
            e2.printStackTrace();
            Log.e(aO, "TBoxService requestStartCall died, relaunch!");
            V();
            return false;
        }
    }

    public boolean k() {
        if (this.aQ) {
            return false;
        }
        W();
        try {
            return this.aN.d();
        } catch (RemoteException e2) {
            e2.printStackTrace();
            Log.e(aO, "TBoxService requestTBoxCallStatus died, relaunch!");
            V();
            return false;
        }
    }

    public boolean l() {
        if (this.aQ) {
            return false;
        }
        W();
        try {
            return this.aN.B();
        } catch (RemoteException e2) {
            e2.printStackTrace();
            Log.e(aO, "TBoxService requestSIMStatus died, relaunch!");
            V();
            return false;
        }
    }

    public int m() {
        if (this.aQ) {
            return Integer.MIN_VALUE;
        }
        W();
        try {
            return this.aN.e();
        } catch (RemoteException e2) {
            e2.printStackTrace();
            Log.e(aO, "TBoxService getXCallType died, relaunch!");
            V();
            return Integer.MIN_VALUE;
        }
    }

    public int n() {
        if (this.aQ) {
            return Integer.MIN_VALUE;
        }
        W();
        try {
            return this.aN.f();
        } catch (RemoteException e2) {
            e2.printStackTrace();
            Log.e(aO, "TBoxService getXCallState died, relaunch!");
            V();
            return Integer.MIN_VALUE;
        }
    }

    public boolean o() {
        if (this.aQ) {
            return false;
        }
        W();
        try {
            return this.aN.g();
        } catch (RemoteException e2) {
            e2.printStackTrace();
            Log.e(aO, "TBoxService isCallbackMode died, relaunch!");
            V();
            return false;
        }
    }

    public int p() {
        if (this.aQ) {
            return 0;
        }
        W();
        try {
            return this.aN.i();
        } catch (RemoteException e2) {
            e2.printStackTrace();
            Log.e(aO, "TBoxService getTBoxNetworkType died, relaunch!");
            V();
            return 0;
        }
    }

    public int q() {
        if (this.aQ) {
            return Integer.MIN_VALUE;
        }
        W();
        try {
            return this.aN.j();
        } catch (RemoteException e2) {
            e2.printStackTrace();
            Log.e(aO, "TBoxService getTBoxNetworkArea died, relaunch!");
            V();
            return Integer.MIN_VALUE;
        }
    }

    public String r() {
        if (this.aQ) {
            return V;
        }
        W();
        try {
            return this.aN.k();
        } catch (RemoteException e2) {
            e2.printStackTrace();
            Log.e(aO, "TBoxService getNetWorkOperator died, relaunch!");
            V();
            return V;
        }
    }

    public String s() {
        if (this.aQ) {
            return b;
        }
        W();
        try {
            return this.aN.l();
        } catch (RemoteException e2) {
            e2.printStackTrace();
            Log.e(aO, "TBoxService getIPAddress died, relaunch!");
            V();
            return b;
        }
    }

    public int t() {
        if (this.aQ) {
            return Integer.MIN_VALUE;
        }
        W();
        try {
            return this.aN.m();
        } catch (RemoteException e2) {
            e2.printStackTrace();
            Log.e(aO, "TBoxService getTBoxSignalCSQ died, relaunch!");
            V();
            return Integer.MIN_VALUE;
        }
    }

    public long u() {
        if (this.aQ) {
            return 0L;
        }
        W();
        try {
            return this.aN.n();
        } catch (RemoteException e2) {
            e2.printStackTrace();
            Log.e(aO, "TBoxService getTxBytesCount died, relaunch!");
            V();
            return 0L;
        }
    }

    public long v() {
        if (this.aQ) {
            return 0L;
        }
        W();
        try {
            return this.aN.o();
        } catch (RemoteException e2) {
            e2.printStackTrace();
            Log.e(aO, "TBoxService getRxBytesCount died, relaunch!");
            V();
            return 0L;
        }
    }

    public boolean w() {
        if (this.aQ) {
            return false;
        }
        W();
        try {
            return this.aN.p();
        } catch (RemoteException e2) {
            e2.printStackTrace();
            Log.e(aO, "TBoxService isUpgradeMode died, relaunch!");
            V();
            return false;
        }
    }

    public boolean x() {
        if (this.aQ) {
            return false;
        }
        W();
        try {
            return this.aN.h();
        } catch (RemoteException e2) {
            e2.printStackTrace();
            Log.e(aO, "TBoxService isMuteStatus died, relaunch!");
            V();
            return false;
        }
    }

    public boolean y() {
        if (this.aQ) {
            return false;
        }
        W();
        try {
            return this.aN.q();
        } catch (RemoteException e2) {
            e2.printStackTrace();
            Log.e(aO, "TBoxService rebootTBox died, relaunch!");
            V();
            return false;
        }
    }

    public boolean z() {
        if (this.aQ) {
            return false;
        }
        W();
        try {
            return this.aN.C();
        } catch (RemoteException e2) {
            e2.printStackTrace();
            Log.e(aO, "TBoxService isSIMCardReady died, relaunch!");
            V();
            return false;
        }
    }

    public boolean A() {
        if (this.aQ) {
            return false;
        }
        W();
        try {
            return this.aN.D();
        } catch (RemoteException e2) {
            e2.printStackTrace();
            Log.e(aO, "TBoxService isNetworkAvailable died, relaunch!");
            V();
            return false;
        }
    }

    public boolean B() {
        if (this.aQ) {
            return false;
        }
        W();
        try {
            return this.aN.r();
        } catch (RemoteException e2) {
            e2.printStackTrace();
            Log.e(aO, "TBoxService requestTBoxVersion died, relaunch!");
            V();
            return false;
        }
    }

    public String C() {
        if (this.aQ) {
            return b;
        }
        W();
        try {
            return this.aN.u();
        } catch (RemoteException e2) {
            e2.printStackTrace();
            Log.e(aO, "TBoxService getTBoxMCUVersion died, relaunch!");
            V();
            return b;
        }
    }

    public String D() {
        if (this.aQ) {
            return b;
        }
        W();
        try {
            return this.aN.v();
        } catch (RemoteException e2) {
            e2.printStackTrace();
            Log.e(aO, "TBoxService getTBoxMPUVersion died, relaunch!");
            V();
            return b;
        }
    }

    public String E() {
        if (this.aQ) {
            return b;
        }
        W();
        try {
            return this.aN.w();
        } catch (RemoteException e2) {
            e2.printStackTrace();
            Log.e(aO, "TBoxService getTBoxHWVersion died, relaunch!");
            V();
            return b;
        }
    }

    public String F() {
        if (this.aQ) {
            return "";
        }
        W();
        try {
            return this.aN.s();
        } catch (RemoteException e2) {
            Log.e(aO, "TBoxService getTBoxIMSI died, relaunch!");
            V();
            return b;
        }
    }

    public String G() {
        if (this.aQ) {
            return "";
        }
        W();
        try {
            return this.aN.t();
        } catch (RemoteException e2) {
            Log.e(aO, "TBoxService getTBoxIMEI died, relaunch!");
            V();
            return b;
        }
    }

    public String H() {
        if (this.aQ) {
            return "";
        }
        W();
        try {
            return this.aN.x();
        } catch (RemoteException e2) {
            Log.e(aO, "TBoxService getCCID died, relaunch!");
            V();
            return b;
        }
    }

    public String I() {
        if (this.aQ) {
            return "";
        }
        W();
        try {
            return this.aN.y();
        } catch (RemoteException e2) {
            Log.e(aO, "TBoxService getTBoxMSISDN died, relaunch!");
            V();
            return b;
        }
    }

    public String J() {
        if (this.aQ) {
            return "";
        }
        W();
        try {
            return this.aN.z();
        } catch (RemoteException e2) {
            Log.e(aO, "TBoxService getTBoxID died, relaunch!");
            V();
            return b;
        }
    }

    public String K() {
        if (this.aQ) {
            return "";
        }
        W();
        try {
            return this.aN.A();
        } catch (RemoteException e2) {
            Log.e(aO, "TBoxService getTBoxSupplierID died, relaunch!");
            V();
            return b;
        }
    }

    public boolean y(int i2) {
        return false;
    }

    public boolean a(String str) {
        if (this.aQ || TextUtils.isEmpty(str)) {
            return false;
        }
        W();
        try {
            return this.aN.a(str);
        } catch (RemoteException e2) {
            Log.e(aO, "TBoxService requestFOTAUpdate died, relaunch!");
            V();
            return false;
        }
    }

    public boolean L() {
        if (this.aQ) {
            return false;
        }
        W();
        try {
            return this.aN.F();
        } catch (RemoteException e2) {
            Log.e(aO, "TBoxService isInUserStartCallBusiness died, relaunch!");
            V();
            return false;
        }
    }

    public boolean M() {
        if (this.aQ) {
            return false;
        }
        W();
        try {
            return this.aN.H();
        } catch (RemoteException e2) {
            Log.e(aO, "TBoxService inSVTMode died, relaunch!");
            V();
            return false;
        }
    }

    public boolean N() {
        if (this.aQ) {
            return false;
        }
        W();
        try {
            return this.aN.g();
        } catch (RemoteException e2) {
            Log.e(aO, "TBoxService callbackMode died, relaunch!");
            V();
            return false;
        }
    }

    public boolean b(String str) {
        if (this.aQ) {
            return false;
        }
        W();
        try {
            return this.aN.b(str);
        } catch (RemoteException e2) {
            Log.e(aO, "TBoxService startFactoryCall died, relaunch!");
            V();
            return false;
        }
    }

    public boolean O() {
        if (this.aQ) {
            return false;
        }
        W();
        try {
            return this.aN.I();
        } catch (RemoteException e2) {
            Log.e(aO, "TBoxService hangupFactoryCall died, relaunch!");
            V();
            return false;
        }
    }

    public String P() {
        if (this.aQ) {
            return b;
        }
        W();
        try {
            return this.aN.J();
        } catch (RemoteException e2) {
            Log.e(aO, "TBoxService inSVTMode died, relaunch!");
            V();
            return b;
        }
    }

    public int Q() {
        if (this.aQ) {
            return Integer.MIN_VALUE;
        }
        W();
        try {
            return this.aN.K();
        } catch (RemoteException e2) {
            Log.e(aO, "TBoxService getTBoxCurrentVersionCode died, relaunch!");
            V();
            return Integer.MIN_VALUE;
        }
    }

    public String R() {
        if (this.aQ) {
            return b;
        }
        W();
        try {
            return this.aN.L();
        } catch (RemoteException e2) {
            Log.e(aO, "TBoxService getTBoxBaseVersion died, relaunch!");
            V();
            return b;
        }
    }

    public int S() {
        if (this.aQ) {
            return Integer.MIN_VALUE;
        }
        W();
        try {
            return this.aN.M();
        } catch (RemoteException e2) {
            Log.e(aO, "TBoxService getTBoxBaseVersionCode died, relaunch!");
            V();
            return Integer.MIN_VALUE;
        }
    }

    public void a(int i2, int i3) {
        if (!this.aQ) {
            W();
            try {
                this.aN.a(i2, i3);
            } catch (RemoteException e2) {
                Log.e(aO, "TBoxService setCallBusinessTimeout died, relaunch!");
                V();
            }
        }
    }

    public boolean a(TBoxObserver tBoxObserver) {
        if (this.aQ) {
            return false;
        }
        W();
        try {
            return this.aN.a(tBoxObserver);
        } catch (RemoteException e2) {
            e2.printStackTrace();
            Log.e(aO, "TBoxService died, relaunch!");
            V();
            return false;
        }
    }

    public boolean b(TBoxObserver tBoxObserver) {
        if (this.aQ) {
            return false;
        }
        W();
        try {
            return this.aN.b(tBoxObserver);
        } catch (RemoteException e2) {
            e2.printStackTrace();
            Log.e(aO, "TBoxService died, relaunch!");
            V();
            return false;
        }
    }

    private boolean V() {
        this.aM = ServiceManager.getService(ContextHelper.f);
        if (this.aM == null) {
            if (this.aP == null) {
                return false;
            }
            Intent intent = new Intent();
            intent.setAction("android.intent.action.START_TBOX_SERVICE");
            intent.addCategory("android.intent.category.TBOX");
            this.aP.startService(intent);
            return false;
        }
        this.aN = ITBoxService.Stub.a(this.aM);
        return true;
    }

    private boolean W() {
        if (this.aM != null && this.aM.isBinderAlive() && this.aM.pingBinder()) {
            return true;
        }
        e("service died? retrive service! mServiceBinder " + this.aM);
        if (this.aM != null) {
            e("mServiceBinder.isBinderAlive()" + this.aM.isBinderAlive() + ", mServiceBinder.pingBinder() " + this.aM.pingBinder());
        }
        return V();
    }

    private static void c(String str) {
        Log.d(aO, str);
    }

    private static void d(String str) {
        Log.v(aO, str);
    }

    private static void e(String str) {
        Log.w(aO, str);
    }
}
