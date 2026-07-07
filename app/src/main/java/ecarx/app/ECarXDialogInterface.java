package ecarx.app;

import android.view.KeyEvent;
import android.widget.Button;
import android.widget.EditText;

/* JADX INFO: loaded from: classes.dex */
public interface ECarXDialogInterface {
    public static final int f = -1;
    public static final int g = -2;
    public static final int h = -3;

    @Deprecated
    public static final int i = -1;

    @Deprecated
    public static final int j = -2;

    @Deprecated
    public static final int k = -3;

    public interface OnCancelListener {
        void a(ECarXDialogInterface eCarXDialogInterface);
    }

    public interface OnClickListener {
        void a(ECarXDialogInterface eCarXDialogInterface, int i);
    }

    public interface OnDismissListener {
        void a(ECarXDialogInterface eCarXDialogInterface);
    }

    public interface OnInputClickListener {
        void a(ECarXDialogInterface eCarXDialogInterface, EditText editText, Button button);
    }

    public interface OnKeyListener {
        boolean a(ECarXDialogInterface eCarXDialogInterface, int i, KeyEvent keyEvent);
    }

    public interface OnMultiChoiceClickListener {
        void a(ECarXDialogInterface eCarXDialogInterface, int i, boolean z);
    }

    public interface OnShowListener {
        void a(ECarXDialogInterface eCarXDialogInterface);
    }

    void f();

    void p();
}
