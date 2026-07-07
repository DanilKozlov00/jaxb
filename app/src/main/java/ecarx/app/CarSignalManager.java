package ecarx.app;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import ecarx.app.ICarSignalManager;
import ecarx.carsignal.AvmDowAndBsdStatusCallBack;
import ecarx.carsignal.IReverseScreenControl;
import ecarx.carsignal.LcdDisPlayModeChangeCallback;

/* JADX INFO: loaded from: classes.dex */
public class CarSignalManager {
    public static final int A = 5;
    public static final int B = 501;
    public static final int C = 500;
    public static final String D = "ecarx.intent.action.carsignal.SPEED";
    public static final String E = "ecarx.intent.action.carsignal.SPEED";
    public static final String F = "ecarx.intent.action.carsignal.POWER_ON";
    public static final String G = "ecarx.intent.action.carsignal.POWER_OFF";
    public static final String H = "ecarx.intent.action.carsignal.ACC_ON";
    public static final String I = "ecarx.intent.action.carsignal.ACC_OFF";
    public static final String J = "ecarx.intent.action.carsignal.BREAK_ON";
    public static final String K = "ecarx.intent.action.carsignal.BREAK_OFF";
    public static final String L = "ecarx.intent.action.carsignal.DVD_ON";
    public static final String M = "ecarx.intent.action.carsignal.DVD_OFF";
    public static final String N = "ecarx.intent.action.carsignal.CAMERA_ON";
    public static final String O = "ecarx.intent.action.carsignal.CAMERA_OFF";
    public static final String P = "ecarx.intent.action.carsignal.BSD_STATUS";
    public static final String Q = "bsd_status";
    public static final String R = "ecarx.intent.action.carsignal.ACC_WAKEUP";
    public static final String S = "ecarx.intent.action.carsignal.EXT0_WAKEUP";
    public static final String T = "ecarx.intent.action.carsignal.RTC_WAKEUP";
    public static final String U = "ecarx.intent.action.carsignal.LONG_PRESS";
    public static final String V = "ecarx.intent.action.carsignal.SHORT_PRESS";
    public static final String W = "ecarx.intent.action.carsignal.DISPLAY_OFF";
    public static final String X = "ecarx.intent.action.carsignal.DISPLAY_ON";
    public static final String Y = "ecarx.intent.action.carsignal.DAYTIME";
    public static final String Z = "ecarx.intent.action.carsignal.DARKLIGHT";
    public static final int a = 0;
    public static final String aA = "ecarx.intent.action.carsignal.IN_HIGH_TEMPER_MODE";
    public static final String aB = "ecarx.intent.action.carsignal.OUT_HIGH_TEMPER_MODE";
    public static final String aC = "ecarx.intent.action.carsignal.HIGH_TEMPER_MODE";
    public static final int aD = -1;
    public static final int aE = 0;
    public static final int aF = 1;
    public static final int aG = 2;
    public static final String aH = "high_temper_mode";
    public static final String aI = "ecarx.intent.action.carsignal.AUDIO_RESUME";
    public static final String aJ = "ecarx.intent.action.carsignal.AUDIO_STOP";
    public static final String aK = "ecarx.intent.action.carsignal.AUDIO_SAVE_STATE";
    public static final String aL = "ecarx.intent.action.carsignal.POWER_UNNORMAL";
    public static final String aM = "ecarx.intent.action.carsignal.POWER_NORMAL";
    public static final String aN = "ecarx.intent.action.CLEANUP";
    public static final String aO = "ecarx.intent.action.KEY_STATUS";
    public static final String aP = "ecarx.intent.action.CAMERA_STATUS";
    public static final String aQ = "ecarx.intent.action.carsignal.SCREENGUARD_ON";
    public static final String aR = "ecarx.intent.action.carsignal.SCREENGUARD_OFF";
    public static final String aS = "ecarx.intent.update.preshutdown";
    public static final String aT = "key_status";
    public static final int aU = 268435456;
    public static final int aV = 268435456;
    public static final int aW = 268435457;
    public static final int aX = 268435458;
    public static final int aY = 268435459;
    public static final int aZ = 0;
    public static final String aa = "ecarx.intent.action.carsignal.HEADLAMP_ON";
    public static final String ab = "ecarx.intent.action.carsignal.HEADLAMP_OFF";
    public static final String ac = "ecarx.intent.action.carsignal.NOCAMERA";
    public static final String ad = "ecarx.intent.action.carsignal.DAYTIME_FACTORYMODE";
    public static final String ae = "ecarx.intent.action.carsignal.DARKLIGHT_FACTORYMODE";
    public static final String af = "ecarx.intent.action.carsignal.SIDELIGHT_ON";
    public static final String ag = "ecarx.intent.action.carsignal.SIDELIGHT_OFF";
    public static final String ah = "ecarx.intent.action.restore.mutlimedia.bg";
    public static final String ai = "ecarx.intent.action.carsignal.BEGIN_POWER_OFF";
    public static final String aj = "ecarx.intent.action.carsignal.REQUEST_IN_REVERSE";
    public static final String ak = "ecarx.intent.action.carsignal.STANDBY_ON";
    public static final String al = "ecarx.intent.action.carsignal.STANDBY_OFF";
    public static final String am = "ecarx.intent.action.carsignal.STANDBY_RESTORE_CHANGE";
    public static final String an = "ecarx.intent.action.carsignal.AVNOFF_ON";
    public static final String ao = "ecarx.intent.action.carsignal.AVNOFF_OFF";
    public static final String ap = "ecarx.intent.action.carsignal.DISCONNECT_BT";
    public static final String aq = "ecarx.intent.action.carsignal.RESTORE_BT";
    public static final String ar = "ecarx.intent.action.carsignal.SWITCH_BT_PRIVACY_MODE";
    public static final String as = "ecarx.intent.action.carsignal.DISCONNECT_WIFI";
    public static final String at = "ecarx.intent.action.carsignal.RESTORE_WIFI";
    public static final String au = "ecarx.intent.action.carsignal.HANGUP_3G_PHONE";
    public static final String av = "ecarx.intent.action.carsignal.PRE_IN_REVERSE";
    public static final String aw = "ecarx.intent.action.carsignal.NEED_TO_MUTE";
    public static final String ax = "ecarx.intent.action.carsignal.NEED_TO_UNMUTE";
    public static final String ay = "ecarx.intent.action.carsignal.RESTORE_MUTE_STATE";
    public static final String az = "ecarx.intent.action.carsignal.OUT_OF_AVNBOOT";
    public static final int b = 1;
    public static final int bA = 268435468;
    public static final int bB = 268435469;
    public static final int bC = 0;
    public static final int bD = 1;
    public static final int bE = 268435470;
    public static final int bF = 268435471;
    public static final int bG = 268435472;
    public static final int bH = 0;
    public static final int bI = 1;
    public static final int bJ = 2;
    public static final int bK = 268435473;
    public static final int bL = 268435474;
    public static final int bM = 0;
    public static final int bN = 1;
    public static final int bO = 268435480;
    public static final int bP = 268435481;
    public static final int bQ = 268435482;
    public static final int bR = 268435483;
    public static final int bS = 268435484;
    public static final int bT = 268435485;
    public static final int bU = 268435486;
    public static final int bV = 0;
    public static final int bW = 1;
    public static final int bX = 2;
    public static final int bY = 3;
    public static final int bZ = 4;
    public static final int ba = 1;
    public static final int bb = 2;
    public static final int bc = 3;
    public static final int bd = 4;
    public static final int be = 5;
    public static final int bf = 268435460;
    public static final int bg = 268435461;
    public static final int bh = 0;
    public static final int bi = 1;
    public static final int bj = 4;
    public static final int bk = 268435462;
    public static final int bl = 268435463;
    public static final int bm = 0;
    public static final int bn = 1;
    public static final int bo = 268435464;
    public static final int bp = 268435465;
    public static final int bq = 0;
    public static final int br = 1;
    public static final int bs = 268435466;
    public static final int bt = 268435467;
    public static final int bu = 0;
    public static final int bv = 1;
    public static final int bw = 0;
    public static final int bx = 1;
    public static final int by = 0;
    public static final int bz = 1;
    public static final int c = 2;
    public static final int cA = 4;
    public static final int cB = 5;
    public static final int cC = 6;
    public static final int cD = 7;
    public static final int cE = 0;
    public static final int cF = 1;
    public static final int cG = 2;
    public static final int cH = 0;
    public static final int cI = 1;
    public static final int cJ = 2;
    public static final int cK = -1;
    public static final int cL = 0;
    public static final int cM = 1;
    public static final int cN = 2;
    public static final int cO = 4;
    public static final int cP = 8;
    public static final int cQ = 16;
    public static final int cR = 32;
    public static final int cS = 0;
    public static final int cT = 1;
    public static final int cU = 1;
    public static final int cV = 0;
    public static final int cW = 0;
    public static final int cX = 1;
    public static final int cY = 0;
    public static final int cZ = 1;
    public static final int ca = 5;
    public static final int cb = 6;
    public static final int cc = 268435487;
    public static final int cd = 268435488;
    public static final int ce = 268435489;
    public static final int cf = 0;
    public static final int cg = 1;
    public static final int ch = 2;
    public static final int ci = 268435490;
    public static final int cj = 268435491;
    public static final int ck = 0;
    public static final int cl = 1;
    public static final int cm = 2;
    public static final int cn = 3;
    public static final int co = 4;
    public static final int cp = 0;
    public static final int cq = 1;
    public static final int cr = 2;
    public static final int cs = 3;
    public static final int ct = 4;
    public static final int cu = 5;
    public static final int cv = Integer.MIN_VALUE;
    public static final int cw = 0;
    public static final int cx = 1;
    public static final int cy = 2;
    public static final int cz = 3;
    public static final int d = 3;
    public static final int dA = 3;
    public static final int dB = 4;
    public static final int dC = 0;
    public static final int dD = 1;
    public static final int dE = 2;
    public static final int dF = 3;
    public static final int dG = 1;
    public static final int dH = 2;
    public static final int dI = 0;
    public static final int dJ = 1;
    public static final int dK = 0;
    public static final int dL = 1;
    public static final int dM = 2;
    public static final int dN = 3;
    public static final int dO = 536870915;
    public static final int dP = 536870916;
    public static final int dQ = 536870917;
    public static final int dR = 536870918;
    public static final int dS = 536870919;
    public static final int dT = 1;
    public static final int dU = 0;
    public static final int dV = 536870920;
    public static final int dW = 268435492;
    public static final int dX = 268435493;
    public static final int dY = 268435494;
    public static final int dZ = 268435495;
    public static final int da = 536870912;
    public static final int db = 536870913;
    public static final int dc = 536870914;
    public static final int dd = 1;
    public static final int de = 0;
    public static final int df = 0;
    public static final int dg = 1;
    public static final int dh = 0;
    public static final int di = 1;
    public static final int dj = 2;
    public static final int dk = 3;
    public static final int dl = 0;
    public static final int dm = 1;
    public static final int dn = 2;

    /* JADX INFO: renamed from: do, reason: not valid java name */
    public static final int f3do = 3;
    public static final int dp = 4;
    public static final int dq = 5;
    public static final int dr = 6;
    public static final int ds = 7;
    public static final int dt = 13;
    public static final int du = 14;
    public static final int dv = 0;
    public static final int dw = 1;
    public static final int dx = 1;
    public static final int dy = 0;
    public static final int dz = 2;
    public static final int e = 4;
    public static final int eA = 268435504;
    public static final int eB = 268435505;
    public static final int eC = 268435506;
    public static final int eD = 1;
    public static final int eE = 2;
    public static final int eF = 3;
    public static final int eG = 4;
    private static final String eJ = "CarSignalManager";
    private static CarSignalManager eK = null;
    private static Object eL = new Object();
    public static final int ea = 268435496;
    public static final int eb = 268435497;
    public static final int ec = 268435498;
    public static final int ed = 268435499;
    public static final int ee = 268435500;
    public static final int ef = 268435501;
    public static final int eg = 268435502;
    public static final int eh = 0;
    public static final int ei = 1;
    public static final int ej = 2;
    public static final int ek = 3;
    public static final int el = 4;
    public static final int em = 5;
    public static final int en = 6;
    public static final int eo = 7;
    public static final int ep = 8;
    public static final int eq = 9;
    public static final int er = 10;
    public static final int es = 11;
    public static final int et = 12;
    public static final int eu = 13;
    public static final int ev = 14;
    public static final int ew = 15;
    public static final int ex = 16;
    public static final int ey = 17;
    public static final int ez = 268435503;
    public static final int f = 0;
    public static final int g = 1;
    public static final int h = 2;
    public static final int i = 4;
    public static final int j = 5;
    public static final int k = 7;
    public static final int l = 1;
    public static final int m = 2;
    public static final int n = 3;
    public static final int o = 17;
    public static final int p = 18;
    public static final int q = 19;
    public static final int r = 20;
    public static final int s = 21;
    public static final int t = 22;
    public static final int u = 23;
    public static final int v = 24;
    public static final int w = 1;
    public static final int x = 2;
    public static final int y = 3;
    public static final int z = 4;
    private ICarSignalManager eH;
    private Context eI;

    public static final boolean a(int i2) {
        switch (i2) {
            case 2:
            case 3:
            case 4:
            case 5:
                return true;
            default:
                return false;
        }
    }

    public static final String b(int i2) {
        String strValueOf = String.valueOf(i2);
        switch (i2) {
            case 0:
                return strValueOf + " - CAR_KEY_STATUS_NULL";
            case 1:
                return strValueOf + " - CAR_KEY_STATUS_OFF";
            case 2:
                return strValueOf + " - CAR_KEY_STATUS_ACC";
            case 3:
                return strValueOf + " - CAR_KEY_STATUS_CRANK";
            case 4:
                return strValueOf + " - CAR_KEY_STATUS_RUN";
            case 5:
                return strValueOf + " - CAR_KEY_STATUS_REMOVE";
            default:
                return strValueOf + " - unknown";
        }
    }

    public static String c(int i2) {
        switch (i2) {
            case 0:
                return "ACCEPT_ALL";
            case 1:
                return "ACCEPT_NOTHING";
            case 2:
                return "ACCEPT_ONLY_MUTE";
            case 4:
                return "ACCEPT_ONLY_POWER";
            case 8:
                return "ACCEPT_MUTE_AND_PHONE";
            case 16:
                return "ACCEPT_POWER_AND_PHONE";
            case 32:
                return "ACCEPT_ONLY_VOLUME_UP_DOWN";
            default:
                return "printKeyMode - " + i2;
        }
    }

    public static String d(int i2) {
        String strValueOf = String.valueOf(i2);
        switch (i2) {
            case 0:
                return strValueOf + " - CAMERA_TYPE_NONE";
            case 1:
                return strValueOf + " - CAMERA_TYPE_360";
            case 2:
                return strValueOf + " - CAMERA_TYPE_NORMAL";
            case 3:
                return strValueOf + " - CAMERA_TYPE_DVR";
            case 4:
                return strValueOf + " - CAMERA_TYPE_AUTOCHECK";
            default:
                return strValueOf + " - unknown ";
        }
    }

    public static String e(int i2) {
        switch (i2) {
            case 0:
                return "SCREEN_ENABLE_TOUCH";
            case 1:
                return "SCREEN_DISABLE_TOUCH";
            default:
                return "printScreenTouch - " + i2;
        }
    }

    public static String f(int i2) {
        switch (i2) {
            case 0:
                return "SCREEN_LIGHT_STATE_ON";
            case 1:
                return "SCREEN_LIGHT_STATE_OFF";
            default:
                return "printScreenLight - " + i2;
        }
    }

    public static String g(int i2) {
        switch (i2) {
            case 0:
                return "CS_UNMUTE_STATE";
            case 1:
                return "CS_MUTE_STATE";
            default:
                return "printCarSignalMute - " + i2;
        }
    }

    public static String h(int i2) {
        switch (i2) {
            case 0:
                return "CS_MIC_RELEASE";
            case 1:
                return "CS_MIC_HOLE";
            default:
                return "printMicState - " + i2;
        }
    }

    public static final String i(int i2) {
        switch (i2) {
            case 0:
                return "reverseToString - REVERSE_AUDIO_OFF";
            case 1:
                return "reverseToString - REVERSE_NORMAL";
            case 2:
                return "reverseToString - REVERSE_PARALLEL";
            case 3:
                return "reverseToString - REVERSE_VERTICAL";
            case 4:
                return "reverseToString - REVERSE_STATIC";
            case 5:
                return "reverseToString - CAMERA_SET";
            case 6:
                return "reverseToString - CAMERA_CALI_AUTO";
            case 7:
                return "reverseToString - CAMERA_CALI_MANUAL";
            default:
                return "reverseToString - " + String.valueOf(i2);
        }
    }

    public static final String j(int i2) {
        String strValueOf = String.valueOf(i2);
        switch (i2) {
            case 0:
                return strValueOf + " - WAKEUP_NULL";
            case 1:
                return strValueOf + " - WAKEUP_ACC";
            case 2:
                return strValueOf + " - WAKEUP_SHORT_POWER";
            case 3:
                return strValueOf + " - WAKEUP_RTC";
            case 4:
                return strValueOf + " - WAKEUP_PHONE";
            case 5:
                return strValueOf + " - WAKEUP_POWER_VOLTAGE";
            case 6:
                return strValueOf + " - WAKEUP_CANBUS";
            case 7:
                return strValueOf + " - WAKEUP_LINBUS";
            case 8:
                return strValueOf + " - WAKEUP_HARD_RESET";
            case 9:
                return strValueOf + " - WAKEUP_MCU_WDG";
            case 10:
                return strValueOf + " - WAKEUP_MPU_DEATH";
            case 11:
                return strValueOf + " - WAKEUP_MPU_REBOOT";
            case 12:
                return strValueOf + " - WAKEUP_ILLUMINATION";
            case 13:
                return strValueOf + " - WAKEUP_SOS_BUTTON";
            case 14:
                return strValueOf + " - WAKEUP_MPU_WDG";
            case 15:
                return strValueOf + " - WAKEUP_POWER_FAILE";
            case 16:
                return strValueOf + " - WAKEUP_INTERRUPT";
            case 17:
                return strValueOf + " - WAKEUP_GSENSOR";
            default:
                return strValueOf + " - unknown";
        }
    }

    public static String k(int i2) {
        switch (i2) {
            case 1:
                return "FULL_SYS_UPDATE ";
            case 2:
                return "INCREMENTAL_SYS_UPDATE";
            case 3:
                return "MCU_UPDATE";
            case 4:
                return "TBOX_UPDATE";
            default:
                return "printUpdateTypeState - " + i2;
        }
    }

    protected ICarSignalManager a() {
        ICarSignalManager iCarSignalManager;
        synchronized (eL) {
            if (this.eH != null) {
                iCarSignalManager = this.eH;
            } else {
                IBinder service = ServiceManager.getService(ContextHelper.e);
                if (service == null) {
                    Intent intent = new Intent();
                    intent.setAction("android.intent.action.START_CARSIGNAL_SERVICE");
                    intent.addCategory("android.intent.category.CARSIGNAL");
                    this.eI.startService(intent);
                    int i2 = 0;
                    while (true) {
                        if (i2 >= 10) {
                            break;
                        }
                        try {
                            Thread.sleep(100L);
                        } catch (InterruptedException e2) {
                            e2.printStackTrace();
                        }
                        IBinder service2 = ServiceManager.getService(ContextHelper.e);
                        if (service2 == null) {
                            i2++;
                        } else {
                            this.eH = ICarSignalManager.Stub.a(service2);
                            break;
                        }
                    }
                } else {
                    this.eH = ICarSignalManager.Stub.a(service);
                }
                iCarSignalManager = this.eH;
            }
        }
        return iCarSignalManager;
    }

    protected ICarSignalManager b() {
        ICarSignalManager iCarSignalManagerA;
        synchronized (eL) {
            this.eH = null;
            iCarSignalManagerA = a();
        }
        return iCarSignalManagerA;
    }

    public static CarSignalManager a(Context context) {
        if (eK == null) {
            synchronized (CarSignalManager.class) {
                if (eK == null) {
                    try {
                        eK = new CarSignalManager(context);
                    } catch (RuntimeException e2) {
                    } catch (Exception e3) {
                        Log.e(eJ, "Create CarSignalManager error : " + e3.getMessage());
                    }
                }
            }
        }
        return eK;
    }

    public CarSignalManager(Context context) {
        this.eI = context;
        if (this.eI == null) {
            throw new IllegalArgumentException("CarSignalManager context is null!");
        }
        if (a() == null) {
            throw new RuntimeException("Car Signal service not available!");
        }
        Log.d(eJ, "new CarSignalManager");
    }

    public CarSignalManager(ICarSignalManager iCarSignalManager) {
        this.eH = iCarSignalManager;
    }

    public float c() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.b();
            } catch (RemoteException e2) {
                Log.e(eJ, "getVehicleSpeed CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return 0.0f;
    }

    public float d() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.a();
            } catch (RemoteException e2) {
                Log.e(eJ, "getVehicleSpeed CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return 0.0f;
    }

    public int e() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.j();
            } catch (RemoteException e2) {
                Log.e(eJ, "getGearPos CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return 0;
    }

    public int f() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.n();
            } catch (RemoteException e2) {
                Log.e(eJ, "getAutoLightState CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return 0;
    }

    public int g() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.k();
            } catch (RemoteException e2) {
                Log.e(eJ, "getAvmDowState CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return -1;
    }

    public int h() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.l();
            } catch (RemoteException e2) {
                Log.e(eJ, "getAvmBsdState CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return -1;
    }

    public int i() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.m();
            } catch (RemoteException e2) {
                Log.e(eJ, "getVehicleTypeForNL3A CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return -1;
    }

    public int j() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.t();
            } catch (RemoteException e2) {
                Log.e(eJ, "getAutoLightState CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return 0;
    }

    public int k() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.c();
            } catch (RemoteException e2) {
                Log.e(eJ, "getAVNStatus CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return -1;
    }

    public int l() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.d();
            } catch (RemoteException e2) {
                Log.e(eJ, "getCarVideoStreamMod CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return -1;
    }

    public int m() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.d();
            } catch (RemoteException e2) {
                Log.e(eJ, "getCarVideoStreamMode CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return -1;
    }

    public int n() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.e();
            } catch (RemoteException e2) {
                Log.e(eJ, "getCarKeyStatus CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return -1;
    }

    public int o() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.f();
            } catch (RemoteException e2) {
                Log.e(eJ, "getScreenLightStatus CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return -1;
    }

    public int p() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.g();
            } catch (RemoteException e2) {
                Log.e(eJ, "getHeadLampStatus CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return -1;
    }

    public int q() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.h();
            } catch (RemoteException e2) {
                Log.e(eJ, "getSideLightStatus CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return -1;
    }

    public int r() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.i();
            } catch (RemoteException e2) {
                Log.e(eJ, "getReverseState CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return -1;
    }

    public boolean s() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.p();
            } catch (RemoteException e2) {
                Log.e(eJ, "inStateOfNeedToMute CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return false;
    }

    public boolean t() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.q();
            } catch (RemoteException e2) {
                Log.e(eJ, "CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return false;
    }

    public boolean u() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.s();
            } catch (RemoteException e2) {
                Log.e(eJ, "OutOfAvnBootState CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return true;
    }

    public boolean v() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.r();
            } catch (RemoteException e2) {
                Log.e(eJ, "canOffHookPhone CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return true;
    }

    public boolean a(MotionEvent motionEvent) {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.a(motionEvent);
            } catch (RemoteException e2) {
                Log.e(eJ, "dispatchTouchEvent CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return false;
    }

    public void a(KeyEvent keyEvent) {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                iCarSignalManagerA.b(keyEvent);
            } catch (RemoteException e2) {
                Log.e(eJ, "injectKeyEvent CarSignalManagerService died, relaunch!");
                b();
            }
        }
    }

    public void b(KeyEvent keyEvent) {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                iCarSignalManagerA.a(keyEvent);
            } catch (RemoteException e2) {
                Log.e(eJ, "NotifyForDispatchKeyEvent CarSignalManagerService died, relaunch!");
                b();
            }
        }
    }

    public boolean a(IReverseScreenControl iReverseScreenControl) {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.a(iReverseScreenControl);
            } catch (RemoteException e2) {
                Log.e(eJ, "registerCallback CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return false;
    }

    public boolean b(IReverseScreenControl iReverseScreenControl) {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.b(iReverseScreenControl);
            } catch (RemoteException e2) {
                Log.e(eJ, "unregisterCallback CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return false;
    }

    public boolean a(LcdDisPlayModeChangeCallback lcdDisPlayModeChangeCallback) {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.a(lcdDisPlayModeChangeCallback);
            } catch (RemoteException e2) {
                Log.e(eJ, "registerCallback CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return false;
    }

    public boolean b(LcdDisPlayModeChangeCallback lcdDisPlayModeChangeCallback) {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.b(lcdDisPlayModeChangeCallback);
            } catch (RemoteException e2) {
                Log.e(eJ, "unregisterCallback CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return false;
    }

    public void a(boolean z2) {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                iCarSignalManagerA.a(z2);
            } catch (RemoteException e2) {
                Log.e(eJ, "setECarXKeyguardStatus CarSignalManagerService died, relaunch!");
                b();
            }
        }
    }

    public void l(int i2) {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                iCarSignalManagerA.f(i2);
            } catch (RemoteException e2) {
                Log.e(eJ, "CarSignalManagerService died, relaunch!");
                b();
            }
        }
    }

    public int w() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.v();
            } catch (RemoteException e2) {
                Log.e(eJ, "getKeyBoardBackLightValue CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return -1;
    }

    public boolean x() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.w();
            } catch (RemoteException e2) {
                Log.e(eJ, "isWakeUpByExceptionReset CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return false;
    }

    public void y() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                iCarSignalManagerA.x();
            } catch (RemoteException e2) {
                Log.e(eJ, "OnHomeKeyLongClick CarSignalManagerService died, relaunch!");
                b();
            }
        }
    }

    public void z() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                iCarSignalManagerA.y();
            } catch (RemoteException e2) {
                Log.e(eJ, "OnBeforeShowAirConditionerEvent CarSignalManagerService died, relaunch!");
                b();
            }
        }
    }

    public void A() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                iCarSignalManagerA.z();
            } catch (RemoteException e2) {
                Log.e(eJ, "OnAfterShowAirConditionerEvent CarSignalManagerService died, relaunch!");
                b();
            }
        }
    }

    public void B() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                iCarSignalManagerA.B();
            } catch (RemoteException e2) {
                Log.e(eJ, "AfterStateManagerRestore CarSignalManagerService died, relaunch!");
                b();
            }
        }
    }

    public boolean C() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.C();
            } catch (RemoteException e2) {
                Log.e(eJ, "InMainBoardHighTempMode CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return false;
    }

    public int D() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.D();
            } catch (RemoteException e2) {
                Log.e(eJ, "CurrentMBHighTempLevel CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return -1;
    }

    public boolean E() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.E();
            } catch (RemoteException e2) {
                Log.e(eJ, "CurrStateInScreenOffState CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return false;
    }

    public boolean F() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.F();
            } catch (RemoteException e2) {
                Log.e(eJ, "getStandbyStateRestoreMode CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return false;
    }

    public int G() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.G();
            } catch (RemoteException e2) {
                Log.e(eJ, "getLCDBoardLightVaule CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return -1;
    }

    public int H() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.G();
            } catch (RemoteException e2) {
                Log.e(eJ, "getLCDBoardLightValue CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return -1;
    }

    public void m(int i2) {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                iCarSignalManagerA.g(i2);
            } catch (RemoteException e2) {
                Log.e(eJ, "setLCDBoardLightValue CarSignalManagerService died, relaunch!");
                b();
            }
        }
    }

    public void I() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                iCarSignalManagerA.H();
            } catch (Exception e2) {
                Log.e(eJ, "CallSync CarSignalManagerService died, relaunch!");
                b();
            }
        }
    }

    public boolean J() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.I();
            } catch (Exception e2) {
                Log.e(eJ, "enterFastSleepMode CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return false;
    }

    public void b(boolean z2) {
        Log.e(eJ, "not support SetFactoryMode....");
    }

    public boolean K() {
        Log.e(eJ, "not support GetFactoryMode....");
        return false;
    }

    public boolean c(boolean z2) {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.b(z2);
            } catch (RemoteException e2) {
                Log.e(eJ, "Dead object in requestAutoUpdateBeforeShutdown(), resetService" + e2.getMessage());
                b();
            }
        }
        return false;
    }

    public boolean n(int i2) {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.h(i2);
            } catch (RemoteException e2) {
                Log.e(eJ, "Dead object in preventShutdownForUpdate(), resetService" + e2.getMessage());
                b();
            }
        }
        return false;
    }

    public boolean o(int i2) {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.i(i2);
            } catch (RemoteException e2) {
                Log.e(eJ, "Dead object in allowShutdownAfterUpdate(), resetService" + e2.getMessage());
                b();
            }
        }
        return false;
    }

    public boolean d(boolean z2) {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.c(z2);
            } catch (RemoteException e2) {
                Log.e(eJ, "Dead object in controlEnterToUpgradeCheckingMode(), resetService" + e2.getMessage());
                b();
            }
        }
        return false;
    }

    public boolean L() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.K();
            } catch (RemoteException e2) {
                Log.e(eJ, "Dead object in enterToUpgradeModeImmediately(), resetService" + e2.getMessage());
                b();
            }
        }
        return false;
    }

    public boolean M() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.J();
            } catch (RemoteException e2) {
                Log.e(eJ, "Dead object in isInEnterToUpgradeCheckingMode(), resetService" + e2.getMessage());
                b();
            }
        }
        return false;
    }

    public int N() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.L();
            } catch (RemoteException e2) {
                Log.e(eJ, "Dead object in getIHUUpgradeMode(), resetService" + e2.getMessage());
                b();
            }
        }
        return 1;
    }

    public boolean a(AvmDowAndBsdStatusCallBack avmDowAndBsdStatusCallBack) {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.a(avmDowAndBsdStatusCallBack);
            } catch (RemoteException e2) {
                Log.e(eJ, "registerAvmDowCallback CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return false;
    }

    public boolean O() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.u();
            } catch (RemoteException e2) {
                Log.e(eJ, "unregisterAvmDowCallback CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return false;
    }
}
