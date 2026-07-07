package com.ecarx.config_plugin.base.view;

import android.os.Bundle;
import android.support.annotation.LayoutRes;
import android.support.annotation.Nullable;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import com.ecarx.config_plugin.base.inter.IActive;
import com.ecarx.config_plugin.base.inter.ILoading;
import com.ecarx.config_plugin.base.inter.IToast;
import com.ecarx.config_plugin.base.inter.IUIInit;
import com.ecarx.config_plugin.base.inter.LayoutId;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseActivity extends RxAppCompatActivity implements IActive, ILoading, IToast, IUIInit {
    private boolean a;
    private Unbinder b;

    @LayoutRes
    protected int g() {
        if (getClass().isAnnotationPresent(LayoutId.class)) {
            return ((LayoutId) getClass().getAnnotation(LayoutId.class)).value();
        }
        return 0;
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        a();
        int iG = g();
        if (iG != 0) {
            setContentView(iG);
            this.b = ButterKnife.bind(this);
            b();
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.a = true;
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        this.a = false;
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        f();
        e();
        if (this.b != null) {
            this.b.unbind();
            this.b = null;
        }
        super.onDestroy();
    }

    @Override // com.ecarx.config_plugin.base.inter.IUIInit
    public void a() {
    }

    public void b() {
    }

    @Override // com.ecarx.config_plugin.base.inter.IActive
    public boolean c() {
        return this.a;
    }

    @Override // com.ecarx.config_plugin.base.inter.ILoading
    public void d() {
    }

    @Override // com.ecarx.config_plugin.base.inter.ILoading
    public void e() {
    }

    @Override // com.ecarx.config_plugin.base.inter.IToast
    public void a(int i) {
        if (c()) {
        }
    }

    @Override // com.ecarx.config_plugin.base.inter.IToast
    public void a(String str) {
        if (c()) {
        }
    }

    @Override // com.ecarx.config_plugin.base.inter.IToast
    public void f() {
    }
}
