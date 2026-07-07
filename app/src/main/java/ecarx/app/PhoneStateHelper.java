package ecarx.app;

import android.content.Context;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.SystemProperties;
import android.util.Log;
import com.android.internal.telephony.ITelephony;

/* JADX INFO: loaded from: classes.dex */
public class PhoneStateHelper {
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 2;
    private static final String e = "PhoneStateHelper";
    private static final boolean f = true;
    private Context d;

    private ITelephony f() {
        return ITelephony.Stub.asInterface(ServiceManager.getService("phone"));
    }

    public PhoneStateHelper(Context context) {
        this.d = context;
    }

    public int a() {
        try {
            return f().getCallState();
        } catch (RemoteException e2) {
            Log.e(e, "getPhoneState exception:" + e2.getMessage());
            return 0;
        } catch (NullPointerException e3) {
            Log.e(e, "getPhoneState exception:" + e3.getMessage());
            return 0;
        }
    }

    public static int b() {
        return SystemProperties.getInt("rw.xcall.state", 0);
    }

    public static void a(int i) {
        Log.d(e, "setXCallPhoneState :" + i);
        SystemProperties.set("rw.xcall.state", String.valueOf(i));
    }

    public boolean c() {
        try {
            boolean zIsIdle = f().isIdle();
            Log.d(e, "  ============= isIDLE:" + zIsIdle);
            return zIsIdle;
        } catch (RemoteException e2) {
            Log.e(e, "PhoneStateHelper.isIdle() exception:" + e2.getMessage() + ", return true!");
            return true;
        } catch (NullPointerException e3) {
            Log.e(e, "PhoneStateHelper.isIdle() exception:" + e3.getMessage() + ", return true!");
            return true;
        }
    }

    public boolean d() {
        try {
            boolean zIsRinging = f().isRinging();
            Log.d(e, "  ============= isRinging:" + zIsRinging);
            return zIsRinging;
        } catch (RemoteException e2) {
            Log.e(e, "PhoneStateHelper.isRinging() exception:" + e2.getMessage() + ", return true!");
            return false;
        } catch (NullPointerException e3) {
            Log.e(e, "PhoneStateHelper.isRinging() exception:" + e3.getMessage() + ", return true!");
            return false;
        }
    }

    public boolean e() {
        try {
            boolean zIsOffhook = f().isOffhook();
            Log.d(e, "  ============= isOffhook:" + zIsOffhook);
            return zIsOffhook;
        } catch (RemoteException e2) {
            Log.e(e, "PhoneStateHelper.isOffhook() exception:" + e2.getMessage() + ", return true!");
            return false;
        } catch (NullPointerException e3) {
            Log.e(e, "PhoneStateHelper.isOffhook() exception:" + e3.getMessage() + ", return true!");
            return false;
        }
    }
}
