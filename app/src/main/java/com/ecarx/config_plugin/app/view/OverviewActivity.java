package com.ecarx.config_plugin.app.view;

import android.R;
import android.graphics.drawable.Drawable;
import android.support.v4.app.FragmentTabHost;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TabHost;
import android.widget.TextView;
import butterknife.BindView;
import com.ecarx.config_plugin.R2;
import com.ecarx.config_plugin.app.presenter.InfoPresenter;
import com.ecarx.config_plugin.base.inter.LayoutId;
import com.ecarx.config_plugin.base.view.BaseActivity;

/* JADX INFO: loaded from: classes.dex */
@LayoutId(R2.layout.C)
public class OverviewActivity extends BaseActivity {
    private static final String a = "OverviewActivity";

    @BindView(R.id.tabhost)
    FragmentTabHost tabHost;

    @Override // com.ecarx.config_plugin.base.view.BaseActivity, com.ecarx.config_plugin.base.inter.IUIInit
    public void b() {
        super.b();
        this.tabHost.setup(this, getSupportFragmentManager(), R.id.tabcontent);
        this.tabHost.getTabWidget().setDividerDrawable((Drawable) null);
        String[] strArr = {InfoPresenter.TAGS.a, InfoPresenter.TAGS.b, InfoPresenter.TAGS.c, InfoPresenter.TAGS.d, InfoPresenter.TAGS.e, InfoPresenter.TAGS.f};
        for (String str : strArr) {
            this.tabHost.addTab(this.tabHost.newTabSpec(str).setIndicator(a(this.tabHost, str)), InfoFragment.class, null);
        }
        this.tabHost.addTab(this.tabHost.newTabSpec(ReportFragment.a).setIndicator(a(this.tabHost, ReportFragment.a)), ReportFragment.class, null);
        int length = strArr.length + 1;
        for (int i = 0; i < length; i++) {
            this.tabHost.getTabWidget().getChildAt(i).setBackgroundResource(com.ecarx.config_plugin.R.drawable.selector_tabwidget_bg);
        }
    }

    @Override // com.ecarx.config_plugin.base.view.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        finish();
    }

    private View a(TabHost tabHost, String str) {
        View viewInflate = ((LayoutInflater) getSystemService("layout_inflater")).inflate(com.ecarx.config_plugin.R.layout.item_tabhost, (ViewGroup) tabHost.getTabWidget(), false);
        ((TextView) viewInflate.findViewById(com.ecarx.config_plugin.R.id.txt_tab_name)).setText(str);
        return viewInflate;
    }
}
