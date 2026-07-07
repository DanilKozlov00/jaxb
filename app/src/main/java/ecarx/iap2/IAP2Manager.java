package ecarx.iap2;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.util.Log;
import com.tencent.tinker.android.dx.instruction.Opcodes;
import ecarx.app.ContextHelper;
import ecarx.content.IntentHelper;
import ecarx.iap2.IIAP2Manager;

/* JADX INFO: loaded from: classes.dex */
public class IAP2Manager {
    public static final byte A = 18;
    public static final byte B = 19;
    public static final byte C = 20;
    public static final byte D = 21;
    public static final byte E = 22;
    public static final byte F = 23;
    public static final byte G = 24;
    public static final byte H = 25;
    public static final byte I = 32;
    public static final byte J = 33;
    public static final byte K = 34;
    public static final byte L = 35;
    public static final byte M = 36;
    public static final byte N = 48;
    public static final byte O = 49;
    public static final byte P = 50;
    public static final byte Q = 51;
    public static final byte R = 52;
    public static final byte S = 53;
    public static final byte T = 54;
    public static final byte U = 55;
    public static final byte V = 56;
    public static final byte W = 57;
    public static final byte X = 58;
    public static final byte Y = 59;
    public static final byte Z = 60;
    public static final int a = Integer.MIN_VALUE;
    public static final byte aA = 10;
    public static final byte aB = 11;
    public static final byte aC = 12;
    public static final byte aD = 13;
    public static final byte aE = 14;
    public static final byte aF = 15;
    public static final byte aG = 16;
    public static final byte aH = 17;
    public static final byte aI = 18;
    public static final byte aJ = 19;
    public static final byte aK = 20;
    public static final byte aL = 127;
    public static final byte aM = 126;
    public static final byte aN = 125;
    public static final byte aO = 124;
    public static final int aP = 17;
    public static final String aQ = "socket_carplay_msg_stream";
    private static final String aT = "iAP2Manager";
    private static IAP2Manager aU = null;
    private static Object aV = new Object();
    private static Object aW = new Object();
    public static final byte aa = 61;
    public static final byte ab = 62;
    public static final byte ac = 64;
    public static final byte ad = 65;
    public static final byte ae = 66;
    public static final byte af = 67;
    public static final byte ag = 68;
    public static final byte ah = 69;
    public static final byte ai = 70;
    public static final byte aj = 71;
    public static final byte ak = 72;
    public static final byte al = 73;
    public static final byte am = 80;
    public static final byte an = 81;
    public static final byte ao = 82;
    public static final byte ap = 83;
    public static final byte aq = 84;
    public static final byte ar = 1;
    public static final byte as = 2;
    public static final byte at = 3;
    public static final byte au = 4;
    public static final byte av = 5;
    public static final byte aw = 6;
    public static final byte ax = 7;
    public static final byte ay = 8;
    public static final byte az = 9;
    public static final String b = "carplay.intent.app.restart";
    public static final String c = "pateo.ecarx.carplay.exit";
    public static final String d = "socket_carplay_video_stream";
    public static final String e = "socket_carplay_main_audio_play_stream";
    public static final String f = "socket_carplay_alternate_audio_play_stream";
    public static final String g = "socket_carplay_audio_record_stream";
    public static final String h = "pateo.ecarx.app.launcher.control_center_close";
    public static final String i = "pateo.ecarx.app.launcher.control_center_down";
    public static final String j = "ASTEROID_IPHONE_REMOVED";
    public static final String k = "ASTEROID_IPHONE_CONNECTED";
    public static final String l = "carplay_app_to_back";
    public static final String m = "carplay_app_to_front";
    public static final String n = "carplay_media_codec_decode_fail";
    public static final String o = "carplay_airplay_restart";
    public static final byte p = 1;
    public static final byte q = 2;
    public static final byte r = 3;
    public static final byte s = 4;
    public static final byte t = 5;
    public static final byte u = 6;
    public static final byte v = 7;
    public static final byte w = 8;
    public static final byte x = 9;
    public static final byte y = 16;
    public static final byte z = 17;
    private IIAP2Manager aR;
    private Context aS;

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

    public static IAP2Manager a(Context context) {
        IAP2Manager iAP2Manager;
        synchronized (aV) {
            if (aU == null) {
                try {
                    aU = new IAP2Manager(context);
                } catch (RuntimeException e2) {
                } catch (Exception e3) {
                    Log.e(aT, "Create IAP2Manager error : " + e3.getMessage());
                }
                iAP2Manager = aU;
            } else {
                iAP2Manager = aU;
            }
        }
        return iAP2Manager;
    }

    private IAP2Manager(Context context) {
        this.aS = context;
        if (this.aS == null) {
            throw new IllegalArgumentException("IAP2Manager context is null!");
        }
        if (e() == null) {
            throw new RuntimeException("iAP2Service not available!");
        }
        Log.d(aT, "new IAP2Manager");
    }

    public boolean a() {
        IIAP2Manager iIAP2ManagerE = e();
        if (iIAP2ManagerE != null) {
            try {
                return iIAP2ManagerE.c();
            } catch (RemoteException e2) {
                Log.e(aT, "IAP2Manager died, relaunch!");
                d();
            }
        }
        return false;
    }

    public boolean b() {
        IIAP2Manager iIAP2ManagerE = e();
        if (iIAP2ManagerE != null) {
            try {
                return iIAP2ManagerE.a();
            } catch (RemoteException e2) {
                Log.e(aT, "IAP2Manager died, relaunch!");
                d();
            }
        }
        return false;
    }

    public boolean c() {
        IIAP2Manager iIAP2ManagerE = e();
        if (iIAP2ManagerE != null) {
            try {
                Log.e(aT, "isIAP2DeviceConnected");
                return iIAP2ManagerE.b();
            } catch (RemoteException e2) {
                Log.e(aT, "IAP2Manager died, relaunch!");
                d();
            }
        }
        return false;
    }

    public boolean b(byte b2) {
        IIAP2Manager iIAP2ManagerE = e();
        if (iIAP2ManagerE != null) {
            try {
                return iIAP2ManagerE.a(b2);
            } catch (RemoteException e2) {
                Log.e(aT, "IAP2Manager died, relaunch!");
                d();
            }
        }
        return false;
    }

    public boolean a(IIAP2ClientJavaCallback iIAP2ClientJavaCallback) {
        IIAP2Manager iIAP2ManagerE = e();
        if (iIAP2ManagerE != null) {
            try {
                return iIAP2ManagerE.a(iIAP2ClientJavaCallback);
            } catch (RemoteException e2) {
                Log.e(aT, "IAP2Manager died, relaunch!");
                d();
            }
        }
        return false;
    }

    public boolean b(IIAP2ClientJavaCallback iIAP2ClientJavaCallback) {
        IIAP2Manager iIAP2ManagerE = e();
        if (iIAP2ManagerE != null) {
            try {
                return iIAP2ManagerE.b(iIAP2ClientJavaCallback);
            } catch (RemoteException e2) {
                Log.e(aT, "IAP2Manager died, relaunch!");
                d();
            }
        }
        return false;
    }

    private IIAP2Manager d() {
        IIAP2Manager iIAP2ManagerE;
        synchronized (aW) {
            this.aR = null;
            iIAP2ManagerE = e();
        }
        return iIAP2ManagerE;
    }

    private IIAP2Manager e() {
        IIAP2Manager iIAP2Manager;
        synchronized (aW) {
            if (this.aR != null) {
                iIAP2Manager = this.aR;
            } else {
                IBinder service = ServiceManager.getService(ContextHelper.p);
                if (service == null) {
                    Intent intent = new Intent();
                    intent.setAction(IntentHelper.bH);
                    intent.addCategory(IntentHelper.bI);
                    this.aS.startService(intent);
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
                        IBinder service2 = ServiceManager.getService(ContextHelper.p);
                        if (service2 == null) {
                            i2++;
                        } else {
                            this.aR = IIAP2Manager.Stub.a(service2);
                            break;
                        }
                    }
                } else {
                    this.aR = IIAP2Manager.Stub.a(service);
                }
                iIAP2Manager = this.aR;
            }
        }
        return iIAP2Manager;
    }
}
