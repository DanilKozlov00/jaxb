package com.ecarx.config_plugin.app.view;

import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.DividerItemDecoration;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import butterknife.BindView;
import com.ecarx.config_plugin.R2;
import com.ecarx.config_plugin.app.MainContract;
import com.ecarx.config_plugin.app.model.KVModel;
import com.ecarx.config_plugin.app.presenter.InfoPresenter;
import com.ecarx.config_plugin.base.inter.LayoutId;
import com.ecarx.config_plugin.base.view.BaseFragment;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@LayoutId(R2.layout.D)
public class InfoFragment extends BaseFragment implements MainContract.IInfoView {
    private static final String a = "VehicleCodeFragment";
    private InfoRecyclerAdapter d;
    private MainContract.IInfoPresenter e;

    @BindView(2131492928)
    RecyclerView recyclerView;

    @Override // com.ecarx.config_plugin.base.view.BaseFragment, com.ecarx.config_plugin.base.inter.IUIInit
    public void a() {
        super.a();
        this.e = new InfoPresenter(this, this);
    }

    @Override // com.ecarx.config_plugin.base.view.BaseFragment, com.ecarx.config_plugin.base.inter.IUIInit
    public void b() {
        super.b();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.recyclerView.setLayoutManager(new LinearLayoutManager(activity));
            this.recyclerView.addItemDecoration(new DividerItemDecoration(activity, 1));
            this.d = new InfoRecyclerAdapter(activity);
            this.recyclerView.setAdapter(this.d);
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        String tag = getTag();
        if (tag != null) {
            this.e.a(tag);
        }
    }

    @Override // com.ecarx.config_plugin.app.MainContract.IInfoView
    public void a(List<KVModel> list) {
        if (this.d != null) {
            this.d.a(list);
        }
    }
}
