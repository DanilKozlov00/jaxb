package com.ecarx.config_plugin.base.view;

import android.app.Activity;
import android.os.Bundle;
import android.support.annotation.LayoutRes;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import com.ecarx.config_plugin.base.inter.IActive;
import com.ecarx.config_plugin.base.inter.ILoading;
import com.ecarx.config_plugin.base.inter.IToast;
import com.ecarx.config_plugin.base.inter.IUIInit;
import com.ecarx.config_plugin.base.inter.LayoutId;
import com.trello.rxlifecycle2.components.support.RxFragment;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseFragment extends RxFragment implements IActive, ILoading, IToast, IUIInit {
    private boolean a;
    protected View b;
    protected Unbinder c;
    private ILoading d;

    @LayoutRes
    protected int g() {
        if (getClass().isAnnotationPresent(LayoutId.class)) {
            return ((LayoutId) getClass().getAnnotation(LayoutId.class)).value();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.trello.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof ILoading) {
            this.d = (ILoading) activity;
        } else {
            this.d = null;
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        a();
    }

    @Override // android.support.v4.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        if (this.b == null) {
            if (g() == 0) {
                return super.onCreateView(layoutInflater, viewGroup, bundle);
            }
            this.b = layoutInflater.inflate(g(), viewGroup, false);
            this.c = ButterKnife.bind(this, this.b);
            b();
        } else {
            ViewGroup viewGroup2 = (ViewGroup) this.b.getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(this.b);
            }
        }
        return this.b;
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        e();
        f();
        if (this.c != null) {
            this.c.unbind();
            this.c = null;
        }
    }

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
        if (this.d != null) {
            this.d.d();
        }
    }

    @Override // com.ecarx.config_plugin.base.inter.ILoading
    public void e() {
        if (this.d != null) {
            this.d.e();
        }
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

    @Override // android.support.v4.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        this.a = !z;
    }
}
