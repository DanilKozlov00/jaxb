package ecarx.policy;

import android.view.IKeyEventListener;
import android.view.KeyEvent;
import android.view.WindowManagerPolicy;

/* JADX INFO: loaded from: classes.dex */
public interface IKeyPolicy {
    public static final int a = 71;
    public static final int b = 72;
    public static final int c = 73;
    public static final int d = 74;
    public static final int e = 75;
    public static final int f = 76;
    public static final int g = 76;

    int a(KeyEvent keyEvent, int i, boolean z, boolean[] zArr);

    long a(WindowManagerPolicy.WindowState windowState, KeyEvent keyEvent, int i, boolean[] zArr);

    void a(IKeyEventListener iKeyEventListener);

    void a(boolean z);

    void a(boolean z, int[] iArr);

    void b(IKeyEventListener iKeyEventListener);
}
