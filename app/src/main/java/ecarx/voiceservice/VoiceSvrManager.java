package ecarx.voiceservice;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Binder;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import ecarx.content.IntentHelper;
import ecarx.voiceservice.contact.ContactInfo;
import ecarx.voiceservice.role.SpeakerRole;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class VoiceSvrManager extends ManagerBase {
    public static final int A = 3;
    public static final int B = 4;
    public static final int C = 5;
    public static final int D = -1;
    public static final int E = 0;
    public static final int F = 1;
    public static final int G = 0;
    public static final int H = 1;
    public static final int I = 2;
    public static final int J = 1;
    public static final int K = 2;
    public static final int L = 0;
    public static final int M = 1;
    public static final int N = 2;
    public static final int O = 0;
    public static final int P = 1;
    public static final int Q = 2;
    public static final int R = 0;
    public static final int S = 1;
    public static final int T = 2;
    public static final int U = 3;
    public static final int V = 4;
    public static final int W = 5;
    public static final int X = 6;
    public static final int Y = 0;
    public static final int Z = 1;
    public static final int aa = 2;
    public static final int ab = 3;
    public static final int ac = 0;
    public static final int ad = 1;
    public static final int ae = 2;
    public static final String af = "ecarx.voicerecognition.media";
    public static final String ag = "app_type";
    public static final String ah = "music";
    public static final String ai = "radio";
    public static final String aj = "action_type";
    public static final String ak = "launch";
    public static final String al = "exit";
    public static final String am = "source_type";
    public static final String an = "local";
    public static final String ao = "online";
    public static final String ap = "bluetooth";
    public static final String aq = "usb";
    public static final String ar = "ecarx.voicerecognition.exit";
    public static final String as = "ecarx.voicerecognition.control.music";
    public static final String at = "ecarx.voicerecognition.control.radio";
    public static final String au = "resultBean";
    private static final String av = "VoiceSvrManager";
    private static volatile VoiceSvrManager aw = null;
    private static IVoiceSvrInitial ax = null;
    private static BroadcastReceiver ay = new BroadcastReceiver() { // from class: ecarx.voiceservice.VoiceSvrManager.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (IntentHelper.W.equals(intent.getAction())) {
                VoiceSvrManager unused = VoiceSvrManager.aw = VoiceSvrManager.a(context);
                Log.d(VoiceSvrManager.class.getSimpleName(), "Platform ecarx voice service is ready . Check sVoiceSvrManager is null : " + (VoiceSvrManager.aw == null));
                if (VoiceSvrManager.ax != null) {
                    VoiceSvrManager.ax.a(VoiceSvrManager.aw);
                }
            }
        }
    };
    public static final String f = "ecarx.voice.speaker.change";
    public static final int g = 3;
    public static final int h = 4;
    public static final int i = 7;
    public static final int j = 8;
    public static final int k = 9;
    public static final int l = 11;
    public static final int m = 12;
    public static final int n = 14;
    public static final int o = 15;
    public static final int p = 22;
    public static final int q = 23;
    public static final int r = 24;
    public static final int s = 25;
    public static final int t = 50110;
    public static final int u = 50002;
    public static final int v = 50130;
    public static final int w = 9;
    public static final int x = 0;
    public static final int y = 1;
    public static final int z = 2;
    private final IBinder az;

    public interface IVoiceSvrInitial {
        void a(VoiceSvrManager voiceSvrManager);
    }

    public static boolean a(int i2) {
        switch (i2) {
            case 3:
            case 4:
            case 7:
            case 8:
            case 9:
            case 11:
            case 12:
            case 14:
            case 15:
            case 22:
            case 23:
            case 24:
            case 25:
            case u /* 50002 */:
            case t /* 50110 */:
            case v /* 50130 */:
                return true;
            default:
                return false;
        }
    }

    public static String b(int i2) {
        switch (i2) {
            case 0:
                return "MIC_REQ_TYPE - RECORD";
            case 1:
                return "MIC_REQ_TYPE - CALL";
            case 2:
                return "MIC_REQ_TYPE - SYSTEM";
            default:
                return "MIC_REQ_TYPE - ";
        }
    }

    public static VoiceSvrManager a(Context context) {
        if (aw == null) {
            synchronized (VoiceSvrManager.class) {
                if (aw == null) {
                    try {
                        aw = new VoiceSvrManager(context);
                    } catch (Exception e) {
                        aw = null;
                    }
                }
            }
        }
        return aw;
    }

    public static VoiceSvrManager a(Context context, IVoiceSvrInitial iVoiceSvrInitial) {
        if (aw == null) {
            aw = a(context);
            if (aw == null) {
                ax = iVoiceSvrInitial;
                context.registerReceiver(ay, new IntentFilter(IntentHelper.W));
            }
        }
        return aw;
    }

    public static void b(Context context) {
        try {
            if (aw != null) {
                ax = null;
                context.unregisterReceiver(ay);
            }
        } catch (Exception e) {
        }
    }

    private VoiceSvrManager(Context context) {
        super(context);
        this.az = new Binder();
    }

    public boolean c() {
        return b() != null;
    }

    public boolean d() {
        IVoiceService iVoiceServiceB = b();
        if (iVoiceServiceB != null) {
            try {
                return iVoiceServiceB.a();
            } catch (RemoteException e) {
                b("Dead object in isConnected, resetService" + e.getMessage());
                a();
            }
        }
        return false;
    }

    public boolean c(int i2) {
        IVoiceService iVoiceServiceB = b();
        if (iVoiceServiceB != null) {
            try {
                return iVoiceServiceB.b(i2, this.a.getOpPackageName(), this.az);
            } catch (RemoteException e) {
                b("Dead object in requestMic, resetService" + e.getMessage());
                a();
            }
        }
        return false;
    }

    public boolean d(int i2) {
        IVoiceService iVoiceServiceB = b();
        if (iVoiceServiceB != null) {
            try {
                return iVoiceServiceB.c(i2, this.a.getOpPackageName(), this.az);
            } catch (RemoteException e) {
                b("Dead object in releaseMic, resetService" + e.getMessage());
                a();
            }
        }
        return false;
    }

    @Deprecated
    public boolean a(int i2, String str) {
        IVoiceService iVoiceServiceB = b();
        if (iVoiceServiceB != null) {
            try {
                return iVoiceServiceB.a(i2, this.a.getOpPackageName(), this.az);
            } catch (RemoteException e) {
                b("Dead object in requestMicRequest, resetService" + e.getMessage());
                a();
            }
        }
        return false;
    }

    public void e() {
        IVoiceService iVoiceServiceB = b();
        if (iVoiceServiceB != null) {
            try {
                iVoiceServiceB.b();
            } catch (RemoteException e) {
                b("Dead object in dismissVuiView, resetService" + e.getMessage());
                a();
            }
        }
    }

    public List<SpeakerRole> f() {
        IVoiceService iVoiceServiceB = b();
        if (iVoiceServiceB != null) {
            try {
                return iVoiceServiceB.c();
            } catch (RemoteException e) {
                b("Dead object in getAllSpeakerRoles, resetService" + e.getMessage());
                a();
            }
        }
        return null;
    }

    public boolean e(int i2) {
        IVoiceService iVoiceServiceB = b();
        if (iVoiceServiceB != null) {
            try {
                return iVoiceServiceB.a(i2);
            } catch (RemoteException e) {
                b("Dead object in setSpeakerID, resetService" + e.getMessage());
                a();
            }
        }
        return false;
    }

    public int g() {
        IVoiceService iVoiceServiceB = b();
        if (iVoiceServiceB != null) {
            try {
                return iVoiceServiceB.d();
            } catch (RemoteException e) {
                b("Dead object in getSpeakerID, resetService" + e.getMessage());
                a();
            }
        }
        return -1;
    }

    public boolean h() {
        IVoiceService iVoiceServiceB = b();
        if (iVoiceServiceB != null) {
            try {
                return iVoiceServiceB.e();
            } catch (RemoteException e) {
                b("Dead object in resetWakeUpSource, resetService" + e.getMessage());
                a();
            }
        }
        return false;
    }

    public boolean a(IVoiceObserver iVoiceObserver) {
        IVoiceService iVoiceServiceB = b();
        if (iVoiceServiceB != null) {
            try {
                return iVoiceServiceB.a(iVoiceObserver);
            } catch (RemoteException e) {
                b("Dead object in attachtVoiceObserver, resetService" + e.getMessage());
                a();
            }
        }
        return false;
    }

    public boolean b(IVoiceObserver iVoiceObserver) {
        IVoiceService iVoiceServiceB = b();
        if (iVoiceServiceB != null) {
            try {
                return iVoiceServiceB.b(iVoiceObserver);
            } catch (RemoteException e) {
                b("Dead object in attachVoiceObserver, resetService" + e.getMessage());
                a();
            }
        }
        return false;
    }

    public boolean a(int i2, MusicIntentObserver musicIntentObserver) {
        IVoiceService iVoiceServiceB = b();
        if (iVoiceServiceB != null) {
            try {
                return iVoiceServiceB.a(i2, musicIntentObserver);
            } catch (RemoteException e) {
                b("Dead object in declareMusicCtrlCapability, resetService" + e.getMessage());
                a();
            }
        }
        return false;
    }

    public boolean a(MusicIntentObserver musicIntentObserver) {
        IVoiceService iVoiceServiceB = b();
        if (iVoiceServiceB != null) {
            try {
                return iVoiceServiceB.a(musicIntentObserver);
            } catch (RemoteException e) {
                b("Dead object in cancelMusicCtrlCapabilityDeclaration, resetService" + e.getMessage());
                a();
            }
        }
        return false;
    }

    public boolean a(RadioIntentObserver radioIntentObserver) {
        IVoiceService iVoiceServiceB = b();
        if (iVoiceServiceB != null) {
            try {
                return iVoiceServiceB.a(radioIntentObserver);
            } catch (RemoteException e) {
                b("Dead object in declareRadioCtrlCapability, resetService" + e.getMessage());
                a();
            }
        }
        return false;
    }

    public boolean b(RadioIntentObserver radioIntentObserver) {
        IVoiceService iVoiceServiceB = b();
        if (iVoiceServiceB != null) {
            try {
                return iVoiceServiceB.b(radioIntentObserver);
            } catch (RemoteException e) {
                b("Dead object in cancelRadioCtrlCapabilityDeclaration, resetService" + e.getMessage());
                a();
            }
        }
        return false;
    }

    public boolean a(ChatObserver chatObserver) {
        IVoiceService iVoiceServiceB = b();
        if (iVoiceServiceB != null) {
            try {
                return iVoiceServiceB.a(chatObserver);
            } catch (RemoteException e) {
                b("Dead object in declareChatCtrlCapability, resetService" + e.getMessage());
                a();
            }
        }
        return false;
    }

    public boolean b(ChatObserver chatObserver) {
        IVoiceService iVoiceServiceB = b();
        if (iVoiceServiceB != null) {
            try {
                return iVoiceServiceB.b(chatObserver);
            } catch (RemoteException e) {
                b("Dead object in cancelChatCtrlCapabilityDeclaration, resetService" + e.getMessage());
                a();
            }
        }
        return false;
    }

    public boolean b(int i2, String str) {
        IVoiceService iVoiceServiceB = b();
        if (iVoiceServiceB != null) {
            try {
                return iVoiceServiceB.a(i2, str);
            } catch (RemoteException e) {
                b("Dead object in notifyLoginChange, resetService" + e.getMessage());
                a();
            }
        }
        return false;
    }

    public boolean a(String str) {
        IVoiceService iVoiceServiceB = b();
        if (iVoiceServiceB != null) {
            try {
                return iVoiceServiceB.a(str);
            } catch (RemoteException e) {
                b("Dead object in notifyContactChange, resetService" + e.getMessage());
                a();
            }
        }
        return false;
    }

    public boolean a(ISttObserver iSttObserver) {
        IVoiceService iVoiceServiceB = b();
        int callingPid = Binder.getCallingPid();
        if (iVoiceServiceB != null) {
            try {
                return iVoiceServiceB.a(callingPid, iSttObserver);
            } catch (RemoteException e) {
                b("Dead object in attachSttObserver, resetService" + e.getMessage());
                a();
            }
        }
        return false;
    }

    public boolean b(ISttObserver iSttObserver) {
        IVoiceService iVoiceServiceB = b();
        int callingPid = Binder.getCallingPid();
        if (iVoiceServiceB != null) {
            try {
                return iVoiceServiceB.b(callingPid, iSttObserver);
            } catch (RemoteException e) {
                b("Dead object in detachSttObserver, resetService" + e.getMessage());
                a();
            }
        }
        return false;
    }

    public boolean i() {
        IVoiceService iVoiceServiceB = b();
        int callingPid = Binder.getCallingPid();
        if (iVoiceServiceB != null) {
            try {
                return iVoiceServiceB.b(callingPid);
            } catch (RemoteException e) {
                b("Dead object in startStt, resetService" + e.getMessage());
                a();
            }
        }
        return false;
    }

    public boolean j() {
        IVoiceService iVoiceServiceB = b();
        int callingPid = Binder.getCallingPid();
        if (iVoiceServiceB != null) {
            try {
                return iVoiceServiceB.c(callingPid);
            } catch (RemoteException e) {
                b("Dead object in stopStt, resetService" + e.getMessage());
                a();
            }
        }
        return false;
    }

    public boolean k() {
        IVoiceService iVoiceServiceB = b();
        int callingPid = Binder.getCallingPid();
        if (iVoiceServiceB != null) {
            try {
                return iVoiceServiceB.d(callingPid);
            } catch (RemoteException e) {
                b("Dead object in cancelStt, resetService" + e.getMessage());
                a();
            }
        }
        return false;
    }

    public void l() {
        IVoiceService iVoiceServiceB = b();
        if (iVoiceServiceB != null) {
            try {
                iVoiceServiceB.f();
            } catch (RemoteException e) {
                b("Dead object in launchVRRemote, resetService" + e.getMessage());
                a();
            }
        }
    }

    public boolean a(List<ContactInfo> list) {
        IVoiceService iVoiceServiceB = b();
        if (iVoiceServiceB != null) {
            try {
                return iVoiceServiceB.a(list);
            } catch (RemoteException e) {
                b("Dead object in setContactData, resetService" + e.getMessage());
                a();
            }
        }
        return false;
    }

    public boolean a(int i2, List<ContactInfo> list) {
        IVoiceService iVoiceServiceB = b();
        if (iVoiceServiceB == null) {
            return false;
        }
        try {
            return iVoiceServiceB.a(0, i2, list);
        } catch (RemoteException e) {
            b("Dead object in setBTContactDataBatch, resetService" + e.getMessage());
            a();
            return false;
        }
    }

    public List<ContactInfo> m() {
        IVoiceService iVoiceServiceB = b();
        if (iVoiceServiceB != null) {
            try {
                return iVoiceServiceB.e(0);
            } catch (RemoteException e) {
                b("Dead object in getBTContactData, resetService" + e.getMessage());
                a();
            }
        }
        return null;
    }

    public boolean n() {
        IVoiceService iVoiceServiceB = b();
        if (iVoiceServiceB == null) {
            return false;
        }
        try {
            return iVoiceServiceB.f(0);
        } catch (RemoteException e) {
            b("Dead object in cleanBTContactData, resetService" + e.getMessage());
            a();
            return false;
        }
    }

    public boolean b(int i2, List<ContactInfo> list) {
        IVoiceService iVoiceServiceB = b();
        if (iVoiceServiceB != null) {
            try {
                return iVoiceServiceB.a(1, i2, list);
            } catch (RemoteException e) {
                b("Dead object in setSBContactDataBatch, resetService" + e.getMessage());
                a();
            }
        }
        return false;
    }

    public List<ContactInfo> o() {
        IVoiceService iVoiceServiceB = b();
        if (iVoiceServiceB != null) {
            try {
                return iVoiceServiceB.e(1);
            } catch (RemoteException e) {
                b("Dead object in getSBContactData, resetService" + e.getMessage());
                a();
            }
        }
        return null;
    }

    public boolean p() {
        IVoiceService iVoiceServiceB = b();
        if (iVoiceServiceB != null) {
            try {
                return iVoiceServiceB.f(1);
            } catch (RemoteException e) {
                b("Dead object in cleanSBContactData, resetService" + e.getMessage());
                a();
            }
        }
        return false;
    }

    public boolean q() {
        IVoiceService iVoiceServiceB = b();
        if (iVoiceServiceB != null) {
            try {
                return iVoiceServiceB.g();
            } catch (RemoteException e) {
                b("Dead object in getRecordingStatus, resetService" + e.getMessage());
                a();
            }
        }
        return false;
    }

    public boolean a(String str, int i2) {
        IVoiceService iVoiceServiceB = b();
        if (iVoiceServiceB != null) {
            try {
                return iVoiceServiceB.a(str, i2);
            } catch (RemoteException e) {
                b("Dead object in startDOW, resetService" + e.getMessage());
                a();
            }
        }
        return false;
    }

    public boolean r() {
        IVoiceService iVoiceServiceB = b();
        if (iVoiceServiceB != null) {
            try {
                return iVoiceServiceB.h();
            } catch (RemoteException e) {
                b("Dead object in pauseDOW, resetService" + e.getMessage());
                a();
            }
        }
        return false;
    }

    public boolean s() {
        IVoiceService iVoiceServiceB = b();
        if (iVoiceServiceB != null) {
            try {
                return iVoiceServiceB.i();
            } catch (RemoteException e) {
                b("Dead object in resumeDOW, resetService" + e.getMessage());
                a();
            }
        }
        return false;
    }

    public boolean t() {
        IVoiceService iVoiceServiceB = b();
        if (iVoiceServiceB != null) {
            try {
                return iVoiceServiceB.j();
            } catch (RemoteException e) {
                b("Dead object in stopDOW, resetService" + e.getMessage());
                a();
            }
        }
        return false;
    }

    public static void b(String str) {
        Log.e(av, str);
    }

    public static void c(String str) {
        Log.w(av, str);
    }
}
