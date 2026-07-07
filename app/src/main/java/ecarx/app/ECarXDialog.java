package ecarx.app;

import android.R;
import android.app.Activity;
import android.app.SearchManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.ActionMode;
import android.view.ContextMenu;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import com.android.internal.policy.PolicyManager;
import ecarx.app.ECarXDialogInterface;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class ECarXDialog implements KeyEvent.Callback, View.OnCreateContextMenuListener, Window.Callback, ECarXDialogInterface {
    private static final String A = "android:dialogShowing";
    private static final String B = "android:dialogHierarchy";
    private static final int v = 67;
    private static final int w = 68;
    private static final int x = 69;
    final Context a;
    final WindowManager b;
    Window c;
    View d;
    protected boolean e;
    private Activity l;
    private Message m;
    private Message n;
    private Message o;
    private boolean p;
    private ECarXDialogInterface.OnKeyListener q;
    private boolean r;
    private boolean s;
    private final Thread t;
    private final Handler u;
    private Handler y;
    private final Runnable z;

    public ECarXDialog(Context context) {
        this(context, 0);
    }

    public ECarXDialog(Context context, int i) {
        this.e = true;
        this.p = false;
        this.r = false;
        this.s = false;
        this.u = new Handler();
        this.z = new Runnable() { // from class: ecarx.app.ECarXDialog.1
            @Override // java.lang.Runnable
            public void run() {
                ECarXDialog.this.r();
            }
        };
        this.a = new ContextThemeWrapper(context, i == 0 ? R.style.Theme.Dialog : i);
        this.b = (WindowManager) context.getSystemService("window");
        Window windowMakeNewWindow = PolicyManager.makeNewWindow(this.a);
        this.c = windowMakeNewWindow;
        windowMakeNewWindow.setCallback(this);
        windowMakeNewWindow.setWindowManager(this.b, null, null);
        windowMakeNewWindow.setGravity(17);
        this.t = Thread.currentThread();
        this.y = new ListenersHandler(this);
    }

    @Deprecated
    protected ECarXDialog(Context context, boolean z, Message message) {
        this(context);
        this.e = z;
        this.m = message;
    }

    protected ECarXDialog(Context context, boolean z, ECarXDialogInterface.OnCancelListener onCancelListener) {
        this(context);
        this.e = z;
        a(onCancelListener);
    }

    public final Context a() {
        return this.a;
    }

    public final void a(Activity activity) {
        this.l = activity;
        j().setVolumeControlStream(this.l.getVolumeControlStream());
    }

    public final Activity b() {
        return this.l;
    }

    public boolean c() {
        return this.s;
    }

    public void d() {
        WindowManager.LayoutParams layoutParams;
        if (this.s) {
            if (this.d != null) {
                this.d.setVisibility(0);
                return;
            }
            return;
        }
        if (!this.r) {
            a((Bundle) null);
        }
        g();
        this.d = this.c.getDecorView();
        WindowManager.LayoutParams attributes = this.c.getAttributes();
        if ((attributes.softInputMode & 256) == 0) {
            layoutParams = new WindowManager.LayoutParams();
            layoutParams.copyFrom(attributes);
            layoutParams.softInputMode |= 256;
        } else {
            layoutParams = attributes;
        }
        this.b.addView(this.d, layoutParams);
        this.s = true;
        t();
    }

    public void e() {
        if (this.d != null) {
            this.d.setVisibility(8);
        }
    }

    @Override // ecarx.app.ECarXDialogInterface
    public void f() {
        if (Thread.currentThread() != this.t) {
            this.u.post(this.z);
        } else {
            this.z.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        if (this.d != null && this.s) {
            try {
                this.b.removeView(this.d);
            } finally {
                this.d = null;
                this.c.closeAllPanels();
                h();
                this.s = false;
                s();
            }
        }
    }

    private void s() {
        if (this.n != null) {
            Message.obtain(this.n).sendToTarget();
        }
    }

    private void t() {
        if (this.o != null) {
            Message.obtain(this.o).sendToTarget();
        }
    }

    void a(Bundle bundle) {
        if (!this.r) {
            b(bundle);
            this.r = true;
        }
    }

    protected void b(Bundle bundle) {
    }

    protected void g() {
    }

    protected void h() {
    }

    public Bundle i() {
        Bundle bundle = new Bundle();
        bundle.putBoolean(A, this.s);
        if (this.r) {
            bundle.putBundle(B, this.c.saveHierarchyState());
        }
        return bundle;
    }

    public void c(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(B);
        if (bundle2 != null) {
            a(bundle);
            this.c.restoreHierarchyState(bundle2);
            if (bundle.getBoolean(A)) {
                d();
            }
        }
    }

    public Window j() {
        return this.c;
    }

    public View k() {
        if (this.c != null) {
            return this.c.getCurrentFocus();
        }
        return null;
    }

    public View a(int i) {
        return this.c.findViewById(i);
    }

    public void b(int i) {
        this.c.setContentView(i);
    }

    public void a(View view) {
        this.c.setContentView(view);
    }

    public void a(View view, ViewGroup.LayoutParams layoutParams) {
        this.c.setContentView(view, layoutParams);
    }

    public void b(View view, ViewGroup.LayoutParams layoutParams) {
        this.c.addContentView(view, layoutParams);
    }

    public void a(CharSequence charSequence) {
        this.c.setTitle(charSequence);
        this.c.getAttributes().setTitle(charSequence);
    }

    public void c(int i) {
        a(this.a.getText(i));
    }

    @Override // android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return false;
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.KeyEvent.Callback
    public boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        return false;
    }

    @Override // android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i != 4 || !keyEvent.isTracking() || keyEvent.isCanceled()) {
            return false;
        }
        l();
        return true;
    }

    @Override // android.view.KeyEvent.Callback
    public boolean onKeyMultiple(int i, int i2, KeyEvent keyEvent) {
        return false;
    }

    public void l() {
        if (this.e) {
            p();
        }
    }

    public boolean a(MotionEvent motionEvent) {
        if (!this.e || !this.p || motionEvent.getAction() != 0 || !c(motionEvent)) {
            return false;
        }
        p();
        return true;
    }

    private boolean c(MotionEvent motionEvent) {
        int x2 = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int scaledWindowTouchSlop = ViewConfiguration.get(this.a).getScaledWindowTouchSlop();
        View decorView = j().getDecorView();
        return x2 < (-scaledWindowTouchSlop) || y < (-scaledWindowTouchSlop) || x2 > decorView.getWidth() + scaledWindowTouchSlop || y > decorView.getHeight() + scaledWindowTouchSlop;
    }

    public boolean b(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.Window.Callback
    public void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        if (this.d != null) {
            this.b.updateViewLayout(this.d, layoutParams);
        }
    }

    @Override // android.view.Window.Callback
    public void onContentChanged() {
    }

    @Override // android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
    }

    @Override // android.view.Window.Callback
    public void onAttachedToWindow() {
    }

    @Override // android.view.Window.Callback
    public void onDetachedFromWindow() {
    }

    @Override // android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if ((this.q == null || !this.q.a(this, keyEvent.getKeyCode(), keyEvent)) && !this.c.superDispatchKeyEvent(keyEvent)) {
            return keyEvent.dispatch(this, this.d != null ? this.d.getKeyDispatcherState() : null, this);
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.c.superDispatchTouchEvent(motionEvent)) {
            return true;
        }
        return a(motionEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        if (this.c.superDispatchTrackballEvent(motionEvent)) {
            return true;
        }
        return b(motionEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        accessibilityEvent.setClassName(getClass().getName());
        accessibilityEvent.setPackageName(this.a.getPackageName());
        WindowManager.LayoutParams attributes = j().getAttributes();
        accessibilityEvent.setFullScreen(((ViewGroup.LayoutParams) attributes).width == -1 && ((ViewGroup.LayoutParams) attributes).height == -1);
        return false;
    }

    @Override // android.view.Window.Callback
    public View onCreatePanelView(int i) {
        return null;
    }

    @Override // android.view.Window.Callback
    public boolean onCreatePanelMenu(int i, Menu menu) {
        if (i == 0) {
            return a(menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public boolean onPreparePanel(int i, View view, Menu menu) {
        if (i != 0 || menu == null) {
            return true;
        }
        return b(menu) && menu.hasVisibleItems();
    }

    @Override // android.view.Window.Callback
    public boolean onMenuOpened(int i, Menu menu) {
        return true;
    }

    @Override // android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        return false;
    }

    @Override // android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
    }

    public boolean a(Menu menu) {
        return true;
    }

    public boolean b(Menu menu) {
        return true;
    }

    public boolean a(MenuItem menuItem) {
        return false;
    }

    public void c(Menu menu) {
    }

    public void m() {
        this.c.openPanel(0, null);
    }

    public void n() {
        this.c.closePanel(0);
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
    }

    public void b(View view) {
        view.setOnCreateContextMenuListener(this);
    }

    public void c(View view) {
        view.setOnCreateContextMenuListener(null);
    }

    public void d(View view) {
        view.showContextMenu();
    }

    public boolean b(MenuItem menuItem) {
        return false;
    }

    public void d(Menu menu) {
    }

    @Override // android.view.Window.Callback
    public boolean onSearchRequested() {
        SearchManager searchManager = (SearchManager) this.a.getSystemService("search");
        ComponentName componentNameU = u();
        if (componentNameU == null) {
            return false;
        }
        searchManager.startSearch(null, false, componentNameU, null, false);
        f();
        return true;
    }

    private ComponentName u() {
        Activity activity = this.l;
        Context contextA = a();
        Activity activity2 = activity;
        while (activity2 == null && contextA != null) {
            if (contextA instanceof Activity) {
                activity2 = (Activity) contextA;
            } else {
                contextA = contextA instanceof ContextWrapper ? ((ContextWrapper) contextA).getBaseContext() : null;
            }
        }
        if (activity2 == null) {
            return null;
        }
        return activity2.getComponentName();
    }

    public void a(boolean z) {
        this.c.takeKeyEvents(z);
    }

    public final boolean d(int i) {
        return j().requestFeature(i);
    }

    public final void a(int i, int i2) {
        j().setFeatureDrawableResource(i, i2);
    }

    public final void a(int i, Uri uri) {
        j().setFeatureDrawableUri(i, uri);
    }

    public final void a(int i, Drawable drawable) {
        j().setFeatureDrawable(i, drawable);
    }

    public final void b(int i, int i2) {
        j().setFeatureDrawableAlpha(i, i2);
    }

    public LayoutInflater o() {
        return j().getLayoutInflater();
    }

    public void b(boolean z) {
        this.e = z;
    }

    public void c(boolean z) {
        if (z && !this.e) {
            this.e = true;
        }
        this.p = z;
    }

    @Override // ecarx.app.ECarXDialogInterface
    public void p() {
        if (this.m != null) {
            Message.obtain(this.m).sendToTarget();
        }
        f();
    }

    public void a(ECarXDialogInterface.OnCancelListener onCancelListener) {
        if (onCancelListener != null) {
            this.m = this.y.obtainMessage(68, onCancelListener);
        } else {
            this.m = null;
        }
    }

    public void a(Message message) {
        this.m = message;
    }

    public void a(ECarXDialogInterface.OnDismissListener onDismissListener) {
        if (onDismissListener != null) {
            this.n = this.y.obtainMessage(67, onDismissListener);
        } else {
            this.n = null;
        }
    }

    public void a(ECarXDialogInterface.OnShowListener onShowListener) {
        if (onShowListener != null) {
            this.o = this.y.obtainMessage(69, onShowListener);
        } else {
            this.o = null;
        }
    }

    public void b(Message message) {
        this.n = message;
    }

    public final void e(int i) {
        j().setVolumeControlStream(i);
    }

    public final int q() {
        return j().getVolumeControlStream();
    }

    public void a(ECarXDialogInterface.OnKeyListener onKeyListener) {
        this.q = onKeyListener;
    }

    private static final class ListenersHandler extends Handler {
        private WeakReference<ECarXDialogInterface> a;

        public ListenersHandler(ECarXDialog eCarXDialog) {
            this.a = new WeakReference<>(eCarXDialog);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 67:
                    ((ECarXDialogInterface.OnDismissListener) message.obj).a(this.a.get());
                    break;
                case 68:
                    ((ECarXDialogInterface.OnCancelListener) message.obj).a(this.a.get());
                    break;
                case 69:
                    ((ECarXDialogInterface.OnShowListener) message.obj).a(this.a.get());
                    break;
            }
        }
    }

    @Override // android.view.Window.Callback
    public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        return false;
    }

    @Override // android.view.Window.Callback
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.Window.Callback
    public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.Window.Callback
    public void onActionModeStarted(ActionMode actionMode) {
    }

    @Override // android.view.Window.Callback
    public void onActionModeFinished(ActionMode actionMode) {
    }
}
