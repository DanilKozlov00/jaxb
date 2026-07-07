package ecarx.app;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import ecarx.diagnosis.DiagnosisStatus;
import ecarx.diagnosis.IDiagnosisObserver;
import ecarx.diagnosis.IDiagnosisService;

/* JADX INFO: loaded from: classes.dex */
public class HWDiagnosisManager {
    public static final int A = 4;
    public static final int B = 8;
    public static final int C = 0;
    public static final int D = 1;
    public static final int E = 0;
    public static final int F = 1;
    public static final int G = 0;
    public static final int H = 1;
    public static final int I = 2;
    public static final int J = 0;
    public static final int K = 1;
    public static final int L = 2;
    public static final int M = 0;
    public static final int N = 1;
    public static final int O = 2;
    public static final int P = 0;
    public static final int Q = 1;
    public static final int R = 65535;
    public static final int S = -40;
    public static final int T = 125;
    private static final String U = HWDiagnosisManager.class.getName();
    private static Object X = new Object();
    private static HWDiagnosisManager Y = null;
    public static final String a = "ecarx.diagnosis.lcd.temperature.change";
    public static final String b = "ecarx.diagnosis.mainboard.temperature.change";
    public static final String c = "temperature_value";
    public static final int d = -1;
    public static final int e = 0;
    public static final int f = 1;
    public static final int g = 2;
    public static final int h = 0;
    public static final int i = 1;
    public static final int j = 2;
    public static final int k = 0;
    public static final int l = 1;
    public static final int m = 2;
    public static final int n = 0;
    public static final int o = 1;
    public static final int p = 0;
    public static final int q = 1;
    public static final int r = 0;
    public static final int s = 1;
    public static final int t = 2;
    public static final int u = 0;
    public static final int v = 1;
    public static final int w = 2;
    public static final int x = 0;
    public static final int y = 1;
    public static final int z = 2;
    private Context V;
    private IDiagnosisService W;

    public static HWDiagnosisManager a(Context context) {
        HWDiagnosisManager hWDiagnosisManager;
        synchronized (X) {
            if (Y == null) {
                Y = new HWDiagnosisManager(context);
            }
            hWDiagnosisManager = Y;
        }
        return hWDiagnosisManager;
    }

    private HWDiagnosisManager(Context context) {
        this.V = context;
        if (d() != null) {
            Log.d(U, "new DiagnosisManager");
        } else {
            Log.e(U, "Error for create DiagnosisManager");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0039, code lost:
    
        r4.W = ecarx.diagnosis.IDiagnosisService.Stub.a(r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private ecarx.diagnosis.IDiagnosisService d() {
        /*
            r4 = this;
            ecarx.diagnosis.IDiagnosisService r0 = r4.W
            if (r0 == 0) goto L7
            ecarx.diagnosis.IDiagnosisService r0 = r4.W
        L6:
            return r0
        L7:
            java.lang.String r0 = "ecarx_diagnosis_service"
            android.os.IBinder r0 = android.os.ServiceManager.getService(r0)
            if (r0 != 0) goto L4c
            android.content.Intent r0 = new android.content.Intent     // Catch: java.lang.Exception -> L47
            r0.<init>()     // Catch: java.lang.Exception -> L47
            java.lang.String r1 = "android.intent.action.START_ECARX_DIAGNOSIS_SERVICE"
            r0.setAction(r1)     // Catch: java.lang.Exception -> L47
            java.lang.String r1 = "android.intent.category.DIAGNOSIS"
            r0.addCategory(r1)     // Catch: java.lang.Exception -> L47
            android.content.Context r1 = r4.V     // Catch: java.lang.Exception -> L47
            r1.startService(r0)     // Catch: java.lang.Exception -> L47
            r0 = 0
        L27:
            r1 = 10
            if (r0 >= r1) goto L3f
            r2 = 100
            java.lang.Thread.sleep(r2)     // Catch: java.lang.InterruptedException -> L42 java.lang.Exception -> L47
        L30:
            java.lang.String r1 = "ecarx_diagnosis_service"
            android.os.IBinder r1 = android.os.ServiceManager.getService(r1)     // Catch: java.lang.Exception -> L47
            if (r1 == 0) goto L49
            ecarx.diagnosis.IDiagnosisService r0 = ecarx.diagnosis.IDiagnosisService.Stub.a(r1)     // Catch: java.lang.Exception -> L47
            r4.W = r0     // Catch: java.lang.Exception -> L47
        L3f:
            ecarx.diagnosis.IDiagnosisService r0 = r4.W
            goto L6
        L42:
            r1 = move-exception
            r1.printStackTrace()     // Catch: java.lang.Exception -> L47
            goto L30
        L47:
            r0 = move-exception
            goto L3f
        L49:
            int r0 = r0 + 1
            goto L27
        L4c:
            ecarx.diagnosis.IDiagnosisService r0 = ecarx.diagnosis.IDiagnosisService.Stub.a(r0)
            r4.W = r0
            goto L3f
        */
        throw new UnsupportedOperationException("Method not decompiled: ecarx.app.HWDiagnosisManager.d():ecarx.diagnosis.IDiagnosisService");
    }

    public DiagnosisStatus a() {
        try {
            return this.W.a();
        } catch (RemoteException e2) {
            Log.e(U, "Dead object in getDiagnosisStatus():" + e2.getMessage());
            d();
            return null;
        }
    }

    public boolean a(IDiagnosisObserver iDiagnosisObserver) {
        try {
            return this.W.a(iDiagnosisObserver);
        } catch (RemoteException e2) {
            Log.e(U, "Dead object in registerDiagnosisObserver(): " + e2.getMessage());
            d();
            return false;
        }
    }

    public boolean b(IDiagnosisObserver iDiagnosisObserver) {
        try {
            return this.W.b(iDiagnosisObserver);
        } catch (RemoteException e2) {
            Log.e(U, "Dead object in unregisterDiagnosisObserver(): " + e2.getMessage());
            d();
            return false;
        }
    }

    public int b() {
        try {
            return this.W.b();
        } catch (RemoteException e2) {
            Log.e(U, "Dead object in getDiagnosisStatus():" + e2.getMessage());
            d();
            return -1;
        }
    }

    public int c() {
        try {
            return this.W.c();
        } catch (RemoteException e2) {
            Log.e(U, "Dead object in getDiagnosisStatus():" + e2.getMessage());
            d();
            return -1;
        }
    }

    public boolean a(int i2) {
        try {
            return this.W.a(i2);
        } catch (RemoteException e2) {
            Log.e(U, "Dead object in getDiagnosisStatus():" + e2.getMessage());
            d();
            return false;
        }
    }
}
