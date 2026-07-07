package ecarx.input;

import android.content.Context;
import android.os.IBinder;
import android.util.Log;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: loaded from: classes.dex */
public class ECarXInputMethodManager {
    public static final int a = 2;
    public static final int b = 1;
    public static final int c = 1;
    public static final int d = 2;
    private static final String e = "ECarXInputMethodManager";
    private static ECarXInputMethodManager f = null;
    private static InputMethodManager g = null;

    private ECarXInputMethodManager() {
    }

    public static ECarXInputMethodManager a(Context context) {
        g = (InputMethodManager) context.getSystemService("input_method");
        if (f == null) {
            f = new ECarXInputMethodManager();
        }
        return f;
    }

    public void a() {
        Log.d(e, "switchShowInputMethod isActive=false");
    }

    public boolean b() {
        return false;
    }

    public void c() {
        Log.d(e, "switchShowInputMethod isActive=false");
        g.toggleSoftInput(0, 2);
    }

    public void a(IBinder iBinder, int i) {
        g.hideSoftInputFromWindow(iBinder, i);
    }

    public void b(IBinder iBinder, int i) {
        g.showSoftInputFromInputMethod(iBinder, i);
    }
}
