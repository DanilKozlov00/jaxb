package com.tencent.bugly.beta.ui;

import android.R;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.view.KeyEvent;
import android.view.View;
import com.tencent.bugly.beta.Beta;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class BetaActivity extends FragmentActivity {
    public Runnable onDestroyRunnable = null;

    @Override // android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            requestWindowFeature(1);
            if (Beta.dialogFullScreen) {
                getWindow().setFlags(1024, 1024);
            }
            View viewFindViewById = getWindow().getDecorView().findViewById(R.id.content);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(new com.tencent.bugly.beta.global.b(1, this, viewFindViewById));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        int intExtra = getIntent().getIntExtra("frag", -1);
        b bVar = g.a.get(Integer.valueOf(intExtra));
        if (bVar != null) {
            getSupportFragmentManager().beginTransaction().add(R.id.content, bVar).commit();
            g.a.remove(Integer.valueOf(intExtra));
        } else {
            finish();
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (this.onDestroyRunnable != null) {
            this.onDestroyRunnable.run();
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        boolean zA;
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(R.id.content);
        try {
            zA = fragmentFindFragmentById instanceof b ? ((b) fragmentFindFragmentById).a(i, keyEvent) : false;
        } catch (Exception e) {
            zA = false;
        }
        if (!zA) {
            return super.onKeyDown(i, keyEvent);
        }
        return true;
    }
}
