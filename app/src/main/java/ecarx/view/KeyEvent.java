package ecarx.view;

import android.os.RemoteException;
import android.os.ServiceManager;
import android.util.Log;
import android.view.IKeyEventListener;
import android.view.IWindowManager;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class KeyEvent {
    public static final int A = 244;
    public static final int B = 245;
    public static final int C = 246;
    public static final int D = 247;
    public static final int E = 248;
    public static final int F = 251;
    public static final int G = 252;
    public static final int H = 253;
    public static final int I = 254;
    public static final int J = 255;
    public static final int K = 256;
    public static final int L = 257;
    public static final int M = 258;
    public static final int N = 259;
    public static final int O = 260;
    public static final int P = 262;
    public static final int Q = 263;
    public static final int R = 264;
    public static final int S = 265;
    public static final int T = 266;
    public static final int U = 267;
    public static final int V = 268;
    public static final int W = 269;
    public static final int X = 270;
    public static final int Y = 271;
    public static final int Z = 19;
    public static final int a = 223;
    public static final int aa = 20;
    public static final int ab = 21;
    public static final int ac = 22;
    public static final int ad = 23;
    public static final int ae = 234;
    public static final int af = 235;
    public static final int ag = 236;
    public static final int ah = 237;
    public static final int ai = 238;
    public static final int aj = 239;
    public static final int ak = 261;
    private static final String al = "ECarXKeyEvent";
    private static Map<ECarXKeyCallbacks, ECarXKeyEventListener> am = null;
    public static final int b = 224;
    public static final int c = 226;
    public static final int d = 225;
    public static final int e = 249;
    public static final int f = 250;
    public static final int g = 261;
    public static final int h = 229;
    public static final int i = 244;
    public static final int j = 245;
    public static final int k = 246;
    public static final int l = 223;
    public static final int m = 224;
    public static final int n = 225;
    public static final int o = 226;
    public static final int p = 227;
    public static final int q = 228;
    public static final int r = 229;
    public static final int s = 230;
    public static final int t = 231;
    public static final int u = 232;
    public static final int v = 233;
    public static final int w = 240;
    public static final int x = 241;
    public static final int y = 242;
    public static final int z = 243;

    public interface ECarXKeyCallbacks {
        void a(int i, boolean z);
    }

    public void a(ECarXKeyCallbacks eCarXKeyCallbacks) {
        if (eCarXKeyCallbacks == null) {
            Log.e(al, " setKeyEventCallback null, return!");
            return;
        }
        Log.d(al, "setKeyEventCallback:" + eCarXKeyCallbacks);
        if (am == null) {
            am = new HashMap();
        }
        ECarXKeyEventListener eCarXKeyEventListener = am.get(eCarXKeyCallbacks);
        Log.d(al, " get Listener from hashMap: " + eCarXKeyEventListener);
        if (eCarXKeyEventListener == null) {
            eCarXKeyEventListener = new ECarXKeyEventListener(eCarXKeyCallbacks);
        }
        IWindowManager iWindowManagerAsInterface = IWindowManager.Stub.asInterface(ServiceManager.checkService("window"));
        if (iWindowManagerAsInterface != null && eCarXKeyEventListener != null) {
            try {
                if (!am.containsKey(eCarXKeyCallbacks)) {
                    am.put(eCarXKeyCallbacks, eCarXKeyEventListener);
                }
                Log.d(al, "setKeyEventListener listener:" + eCarXKeyEventListener);
                iWindowManagerAsInterface.setKeyEventListener(eCarXKeyEventListener);
            } catch (RemoteException e2) {
                Log.w(al, " setKeyEventListener RemoteException:", e2);
            }
        }
    }

    public void b(ECarXKeyCallbacks eCarXKeyCallbacks) {
        if (eCarXKeyCallbacks == null || am == null) {
            Log.e(al, " unsetKeyEventCallback null, return!");
            return;
        }
        Log.d(al, "unsetKeyEventCallback:" + eCarXKeyCallbacks);
        ECarXKeyEventListener eCarXKeyEventListener = am.get(eCarXKeyCallbacks);
        Log.d(al, "unsetKeyEventCallback get listener :" + eCarXKeyEventListener);
        IWindowManager iWindowManagerAsInterface = IWindowManager.Stub.asInterface(ServiceManager.checkService("window"));
        if (iWindowManagerAsInterface != null && eCarXKeyEventListener != null) {
            try {
                Log.d(al, "unsetKeyEventCallback");
                iWindowManagerAsInterface.unsetKeyEventListener(eCarXKeyEventListener);
                am.remove(eCarXKeyCallbacks);
            } catch (RemoteException e2) {
                Log.w(al, " unsetKeyEventListener RemoteException:", e2);
            }
        }
    }

    class ECarXKeyEventListener extends IKeyEventListener.Stub {
        private ECarXKeyCallbacks b;

        public ECarXKeyEventListener(ECarXKeyCallbacks eCarXKeyCallbacks) {
            this.b = eCarXKeyCallbacks;
        }

        public void a(int i, boolean z) {
            Log.d(KeyEvent.al, "notifyKeyEvent keyCode:" + i);
            this.b.a(i, z);
        }
    }
}
