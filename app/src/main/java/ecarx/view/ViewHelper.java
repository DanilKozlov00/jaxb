package ecarx.view;

import android.graphics.Paint;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class ViewHelper {
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 2;
    public static final int d = 0;
    public static final int e = 1;
    public static final int f = 2;
    public static final int g = Integer.MIN_VALUE;

    public interface OnSystemUiVisibilityChangeListener {
        void a(int i);
    }

    public static void a(View view, int i) {
        if (view == null) {
            throw new IllegalArgumentException("view must not null");
        }
        view.setSystemUiVisibility(i);
    }

    public static void a(View view, final OnSystemUiVisibilityChangeListener onSystemUiVisibilityChangeListener) {
        if (view == null) {
            throw new IllegalArgumentException("view must not null");
        }
        view.setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: ecarx.view.ViewHelper.1
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public void onSystemUiVisibilityChange(int i) {
                onSystemUiVisibilityChangeListener.a(i);
            }
        });
    }

    public static void a(View view, int i, Paint paint) {
        if (view == null) {
            throw new IllegalArgumentException("view must not null");
        }
    }
}
