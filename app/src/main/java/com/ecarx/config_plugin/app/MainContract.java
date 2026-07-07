package com.ecarx.config_plugin.app;

import com.ecarx.config_plugin.app.model.KVModel;
import com.ecarx.config_plugin.base.contract.BasePresenter;
import com.ecarx.config_plugin.base.contract.BaseView;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface MainContract {

    public interface IInfoPresenter extends BasePresenter {
        void a(String str);
    }

    public interface IInfoView extends BaseView<IInfoPresenter> {
        void a(List<KVModel> list);
    }
}
