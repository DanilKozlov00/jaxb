package ecarx.view;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class OnSystemUiVisibilityChangeListener {
    View.OnSystemUiVisibilityChangeListener a = new View.OnSystemUiVisibilityChangeListener() { // from class: ecarx.view.OnSystemUiVisibilityChangeListener.1
        @Override // android.view.View.OnSystemUiVisibilityChangeListener
        public void onSystemUiVisibilityChange(int i) {
            OnSystemUiVisibilityChangeListener.this.a(i);
        }
    };

    public abstract void a(int i);
}
