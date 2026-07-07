package com.tencent.bugly.beta.global;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.bugly.proguard.an;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class c implements View.OnTouchListener {
    final int a;
    final Object[] b;

    public c(int i, Object... objArr) {
        this.a = i;
        this.b = objArr;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        try {
            switch (this.a) {
                case 1:
                    switch (motionEvent.getAction()) {
                        case 0:
                        case 2:
                            view.setBackgroundDrawable((Drawable) this.b[0]);
                            break;
                        case 1:
                        default:
                            view.setBackgroundDrawable((Drawable) this.b[1]);
                            break;
                    }
                    break;
            }
        } catch (Exception e) {
            if (!an.b(e)) {
                e.printStackTrace();
            }
        }
        return false;
    }
}
