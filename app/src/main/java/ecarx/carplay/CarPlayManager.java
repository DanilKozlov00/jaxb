package ecarx.carplay;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.util.Log;
import com.tencent.tinker.android.dx.instruction.Opcodes;
import ecarx.app.ContextHelper;
import ecarx.carplay.ICarPlayManager;
import ecarx.content.IntentHelper;

/* JADX INFO: loaded from: classes.dex */
public class CarPlayManager {
    public static final byte A = 21;
    public static final byte B = 22;
    public static final byte C = 23;
    public static final byte D = 24;
    public static final byte E = 25;
    public static final byte F = 32;
    public static final byte G = 33;
    public static final byte H = 34;
    public static final byte I = 35;
    public static final byte J = 36;
    public static final byte K = 37;
    public static final byte L = 48;
    public static final byte M = 49;
    public static final byte N = 50;
    public static final byte O = 51;
    public static final byte P = 52;
    public static final byte Q = 53;
    public static final byte R = 54;
    public static final byte S = 55;
    public static final byte T = 56;
    public static final byte U = 57;
    public static final byte V = 58;
    public static final byte W = 59;
    public static final byte X = 60;
    public static final byte Y = 61;
    public static final byte Z = 62;
    public static final int a = Integer.MIN_VALUE;
    public static final byte aA = 12;
    public static final byte aB = 13;
    public static final byte aC = 14;
    public static final byte aD = 15;
    public static final byte aE = 16;
    public static final byte aF = 17;
    public static final byte aG = 18;
    public static final byte aH = 19;
    public static final byte aI = 20;
    public static final byte aJ = 127;
    public static final byte aK = 126;
    public static final byte aL = 125;
    public static final byte aM = 124;
    public static final int aN = 17;
    public static final String aO = "socket_carplay_msg_stream";
    private static final String aR = "CarPlayManager";
    private static volatile CarPlayManager aS = null;
    private static Object aT = new Object();
    public static final byte aa = 64;
    public static final byte ab = 65;
    public static final byte ac = 66;
    public static final byte ad = 67;
    public static final byte ae = 68;
    public static final byte af = 69;
    public static final byte ag = 70;
    public static final byte ah = 71;
    public static final byte ai = 72;
    public static final byte aj = 73;
    public static final byte ak = 80;
    public static final byte al = 81;
    public static final byte am = 82;
    public static final byte an = 83;
    public static final byte ao = 84;
    public static final byte ap = 1;
    public static final byte aq = 2;
    public static final byte ar = 3;
    public static final byte as = 4;
    public static final byte at = 5;
    public static final byte au = 6;
    public static final byte av = 7;
    public static final byte aw = 8;
    public static final byte ax = 9;
    public static final byte ay = 10;
    public static final byte az = 11;
    public static final String b = "carplay.intent.app.restart";
    public static final String c = "com.ecarx.carplay.exit";
    public static final String d = "socket_carplay_audio_record_stream";
    public static final String e = "com.ecarx.app.launcher.control_center_close";
    public static final String f = "com.ecarx.app.launcher.control_center_down";
    public static final String g = "ECARX_IPHONE_REMOVED";
    public static final String h = "ECARX_IPHONE_CONNECTED";
    public static final String i = "carplay_app_to_back";
    public static final String j = "carplay_app_to_front";
    public static final String k = "carplay_media_codec_decode_fail";
    public static final String l = "carplay_airplay_restart";
    public static final byte m = 1;
    public static final byte n = 2;
    public static final byte o = 3;
    public static final byte p = 4;
    public static final byte q = 5;
    public static final byte r = 6;
    public static final byte s = 7;
    public static final byte t = 8;
    public static final byte u = 9;
    public static final byte v = 16;
    public static final byte w = 17;
    public static final byte x = 18;
    public static final byte y = 19;
    public static final byte z = 20;
    private ICarPlayManager aP;
    private Context aQ;

    public static String a(byte b2) {
        switch (b2) {
            case 1:
                return "MSG_CARPLAY_TO_APP_VIDEO_START";
            case 2:
                return "MSG_CARPLAY_TO_APP_VIDEO_STOP";
            case 3:
                return "MSG_CARPLAY_TO_APP_AUDIO_PLAY_START";
            case 4:
                return "MSG_CARPLAY_TO_APP_AUDIO_PLAY_STOP";
            case 5:
                return "MSG_CARPLAY_TO_APP_AUDIO_RECORD_START";
            case 6:
                return "MSG_CARPLAY_TO_APP_AUDIO_RECORD_STOP";
            case 7:
                return "MSG_CARPLAY_TO_APP_CARPLAY_CONNECT";
            case 8:
                return "MSG_CARPLAY_TO_APP_CARPLAY_DISCONNECT";
            case 9:
                return "MSG_CARPLAY_TO_APP_CARPLAY_NOTSUPPORT";
            case 10:
                return "MSG_CARPLAY_TO_APP_CARPLAY_PHONE_IN";
            case 11:
                return "MSG_CARPLAY_TO_APP_CARPLAY_SPEAKING_IN";
            case 12:
                return "MSG_CARPLAY_TO_APP_CARPLAY_TURN_BY_TURN_IN";
            case 13:
                return "MSG_CARPLAY_TO_APP_CARPLAY_PHONE_OUT";
            case 14:
                return "MSG_CARPLAY_TO_APP_CARPLAY_SPEAKING_OUT";
            case 15:
                return "MSG_CARPLAY_TO_APP_CARPLAY_TURN_BY_TURN_OUT";
            case 16:
                return "MSG_CARPLAY_TO_APP_CARPLAY_RECONNECT";
            case 17:
                return "MSG_CARPLAY_TO_APP_CARPLAY_CONNECT_ERROR";
            case 18:
                return "MSG_CARPLAY_TO_APP_CARPLAY_CONNECT_FINISH";
            case 19:
                return "MSG_CARPLAY_TO_APP_APPLICATION_BACK";
            case 20:
                return "MSG_CARPLAY_TO_APP_MODE_CHANGE";
            case 72:
                return "MSG_CARPLAY_TO_APP_REQUEST_MODE_CHANGE";
            case 84:
                return "MSG_CARPLAY_TO_APP_RAMPVOLUME";
            case 125:
                return "MSG_CARPLAY_UI_CARPLAY_DECODE_ERROR";
            case Opcodes.NOT_LONG /* 126 */:
                return "MSG_CARPLAY_UI_CARPLAY_CONNECT_TIMEOUT";
            case Opcodes.NEG_FLOAT /* 127 */:
                return "MSG_CARPLAY_UI_CARPLAY_NOT_SUPPORT";
            default:
                return "UnKnown Msg";
        }
    }

    public static CarPlayManager a(Context context) {
        if (aS == null) {
            synchronized (CarPlayManager.class) {
                if (aS == null) {
                    try {
                        aS = new CarPlayManager(context);
                    } catch (RuntimeException e2) {
                    } catch (Exception e3) {
                        Log.e(aR, "Create CarPlayManager error : " + e3.getMessage());
                    }
                }
            }
        }
        return aS;
    }

    private CarPlayManager(Context context) {
        this.aQ = context;
        if (this.aQ == null) {
            throw new IllegalArgumentException("CarPlayManager context is null!");
        }
        if (k() == null) {
            throw new RuntimeException("CarPlay service not available!");
        }
        Log.d(aR, "new CarPlayManager");
    }

    public boolean a() {
        ICarPlayManager iCarPlayManagerK = k();
        if (iCarPlayManagerK != null) {
            try {
                return iCarPlayManagerK.a();
            } catch (RemoteException e2) {
                Log.e(aR, "CarPlayManager died, relaunch!");
                j();
            }
        }
        return false;
    }

    public boolean b() {
        ICarPlayManager iCarPlayManagerK = k();
        if (iCarPlayManagerK != null) {
            try {
                return iCarPlayManagerK.b();
            } catch (RemoteException e2) {
                Log.e(aR, "CarPlayManager died, relaunch!");
                j();
            }
        }
        return false;
    }

    public boolean c() {
        ICarPlayManager iCarPlayManagerK = k();
        if (iCarPlayManagerK != null) {
            try {
                return iCarPlayManagerK.c();
            } catch (RemoteException e2) {
                Log.e(aR, "CarPlayManager died, relaunch!");
                j();
            }
        }
        return false;
    }

    public boolean d() {
        ICarPlayManager iCarPlayManagerK = k();
        if (iCarPlayManagerK != null) {
            try {
                return iCarPlayManagerK.d();
            } catch (RemoteException e2) {
                Log.e(aR, "CarPlayManager died, relaunch!");
                j();
            }
        }
        return false;
    }

    public boolean e() {
        ICarPlayManager iCarPlayManagerK = k();
        if (iCarPlayManagerK != null) {
            try {
                return iCarPlayManagerK.e();
            } catch (RemoteException e2) {
                Log.e(aR, "CarPlayManager died, relaunch!");
                j();
            }
        }
        return false;
    }

    public boolean f() {
        ICarPlayManager iCarPlayManagerK = k();
        if (iCarPlayManagerK != null) {
            try {
                return iCarPlayManagerK.h();
            } catch (RemoteException e2) {
                Log.e(aR, "CarPlayManager died, relaunch!");
                j();
            }
        }
        return false;
    }

    public boolean g() {
        ICarPlayManager iCarPlayManagerK = k();
        if (iCarPlayManagerK != null) {
            try {
                return iCarPlayManagerK.f();
            } catch (RemoteException e2) {
                Log.e(aR, "CarPlayManager died, relaunch!");
                j();
            }
        }
        return false;
    }

    public boolean h() {
        ICarPlayManager iCarPlayManagerK = k();
        if (iCarPlayManagerK != null) {
            try {
                return iCarPlayManagerK.g();
            } catch (RemoteException e2) {
                Log.e(aR, "CarPlayManager died, relaunch!");
                j();
            }
        }
        return false;
    }

    public boolean a(boolean z2) {
        ICarPlayManager iCarPlayManagerK = k();
        if (iCarPlayManagerK != null) {
            try {
                return iCarPlayManagerK.a(z2);
            } catch (RemoteException e2) {
                Log.e(aR, "CarPlayManager died, relaunch!");
                j();
            }
        }
        return false;
    }

    public boolean b(boolean z2) {
        ICarPlayManager iCarPlayManagerK = k();
        if (iCarPlayManagerK != null) {
            try {
                return iCarPlayManagerK.b(z2);
            } catch (RemoteException e2) {
                Log.e(aR, "CarPlayManager died, relaunch!");
                j();
            }
        }
        return false;
    }

    public boolean i() {
        ICarPlayManager iCarPlayManagerK = k();
        if (iCarPlayManagerK != null) {
            try {
                return iCarPlayManagerK.i();
            } catch (RemoteException e2) {
                Log.e(aR, "CarPlayManager died, relaunch!");
                j();
            }
        }
        return false;
    }

    public boolean c(boolean z2) {
        ICarPlayManager iCarPlayManagerK = k();
        if (iCarPlayManagerK != null) {
            try {
                return iCarPlayManagerK.c(z2);
            } catch (RemoteException e2) {
                Log.e(aR, "CarPlayManager died, relaunch!");
                j();
            }
        }
        return false;
    }

    public boolean b(byte b2) {
        ICarPlayManager iCarPlayManagerK = k();
        if (iCarPlayManagerK != null) {
            try {
                return iCarPlayManagerK.a(b2);
            } catch (RemoteException e2) {
                Log.e(aR, "CarPlayManager died, relaunch!");
                j();
            }
        }
        return false;
    }

    public boolean a(ICarPlayClientJavaCallback iCarPlayClientJavaCallback) {
        ICarPlayManager iCarPlayManagerK = k();
        if (iCarPlayManagerK != null) {
            try {
                return iCarPlayManagerK.a(iCarPlayClientJavaCallback);
            } catch (RemoteException e2) {
                Log.e(aR, "CarPlayManager died, relaunch!");
                j();
            }
        }
        return false;
    }

    public boolean b(ICarPlayClientJavaCallback iCarPlayClientJavaCallback) {
        ICarPlayManager iCarPlayManagerK = k();
        if (iCarPlayManagerK != null) {
            try {
                return iCarPlayManagerK.b(iCarPlayClientJavaCallback);
            } catch (RemoteException e2) {
                Log.e(aR, "CarPlayManager died, relaunch!");
                j();
            }
        }
        return false;
    }

    private ICarPlayManager j() {
        ICarPlayManager iCarPlayManagerK;
        synchronized (aT) {
            this.aP = null;
            iCarPlayManagerK = k();
        }
        return iCarPlayManagerK;
    }

    private ICarPlayManager k() {
        ICarPlayManager iCarPlayManager;
        synchronized (aT) {
            if (this.aP != null) {
                iCarPlayManager = this.aP;
            } else {
                IBinder service = ServiceManager.getService(ContextHelper.o);
                if (service == null) {
                    Intent intent = new Intent();
                    intent.setAction(IntentHelper.bD);
                    intent.addCategory(IntentHelper.bE);
                    this.aQ.startService(intent);
                    int i2 = 0;
                    while (true) {
                        if (i2 >= 10) {
                            break;
                        }
                        try {
                            Thread.sleep(200L);
                        } catch (InterruptedException e2) {
                            e2.printStackTrace();
                        }
                        IBinder service2 = ServiceManager.getService(ContextHelper.o);
                        if (service2 == null) {
                            i2++;
                        } else {
                            this.aP = ICarPlayManager.Stub.a(service2);
                            break;
                        }
                    }
                } else {
                    this.aP = ICarPlayManager.Stub.a(service);
                }
                iCarPlayManager = this.aP;
            }
        }
        return iCarPlayManager;
    }
}
