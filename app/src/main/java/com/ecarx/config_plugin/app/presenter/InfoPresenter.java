package com.ecarx.config_plugin.app.presenter;

import android.support.annotation.NonNull;
import com.ecarx.config_plugin.app.MainContract;
import com.ecarx.config_plugin.app.model.KVModel;
import com.ecarx.config_plugin.repo.entity.AppInfoEntity;
import com.ecarx.config_plugin.utils.impl.AndroidPropUtils;
import com.ecarx.config_plugin.utils.impl.ConfigImplUtils;
import com.ecarx.config_plugin.utils.impl.SysApiImplUtils;
import com.trello.rxlifecycle2.LifecycleProvider;
import com.trello.rxlifecycle2.android.FragmentEvent;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.observers.DefaultObserver;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class InfoPresenter implements MainContract.IInfoPresenter {
    private static final String a = "InfoPresenter";
    private MainContract.IInfoView b;
    private LifecycleProvider<FragmentEvent> c;

    public interface TAGS {
        public static final String a = "BuildInfo";
        public static final String b = "SixCode";
        public static final String c = "Vehicle";
        public static final String d = "System";
        public static final String e = "Other";
        public static final String f = "AppsInfo";
    }

    public InfoPresenter(MainContract.IInfoView iInfoView, LifecycleProvider<FragmentEvent> lifecycleProvider) {
        this.b = iInfoView;
        this.c = lifecycleProvider;
    }

    @Override // com.ecarx.config_plugin.base.contract.BasePresenter
    public void a() {
    }

    @Override // com.ecarx.config_plugin.app.MainContract.IInfoPresenter
    public void a(@NonNull final String str) {
        Observable.create(new ObservableOnSubscribe<List<KVModel>>() { // from class: com.ecarx.config_plugin.app.presenter.InfoPresenter.2
            @Override // io.reactivex.ObservableOnSubscribe
            public void a(ObservableEmitter<List<KVModel>> observableEmitter) throws Exception {
                ArrayList arrayList;
                arrayList = new ArrayList();
                switch (str) {
                    case "BuildInfo":
                        InfoPresenter.this.a(arrayList);
                        break;
                    case "SixCode":
                        InfoPresenter.this.b(arrayList);
                        break;
                    case "Vehicle":
                        InfoPresenter.this.c(arrayList);
                        break;
                    case "System":
                        InfoPresenter.this.d(arrayList);
                        break;
                    case "Other":
                        InfoPresenter.this.e(arrayList);
                        break;
                    case "AppsInfo":
                        InfoPresenter.this.f(arrayList);
                        break;
                }
                observableEmitter.a(arrayList);
                observableEmitter.a();
            }
        }).subscribeOn(Schedulers.b()).observeOn(AndroidSchedulers.a()).compose(this.c.a(FragmentEvent.DESTROY_VIEW)).subscribe(new DefaultObserver<List<KVModel>>() { // from class: com.ecarx.config_plugin.app.presenter.InfoPresenter.1
            @Override // io.reactivex.Observer
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onNext(List<KVModel> list) {
                InfoPresenter.this.b.a(list);
            }

            @Override // io.reactivex.Observer
            public void onError(Throwable th) {
            }

            @Override // io.reactivex.Observer
            public void onComplete() {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<KVModel> list) {
        list.add(new KVModel("productName", AndroidPropUtils.c()));
        list.add(new KVModel("productManufacturer", AndroidPropUtils.d()));
        list.add(new KVModel("productBrand", AndroidPropUtils.e()));
        list.add(new KVModel("productModel", AndroidPropUtils.f()));
        list.add(new KVModel("productBoard", AndroidPropUtils.g()));
        list.add(new KVModel("productDevice", AndroidPropUtils.h()));
        list.add(new KVModel("buildId", AndroidPropUtils.i()));
        list.add(new KVModel("buildDisplayId", AndroidPropUtils.j()));
        list.add(new KVModel("buildDateUtc", AndroidPropUtils.k()));
        list.add(new KVModel("buildVersionRelease", AndroidPropUtils.l()));
        list.add(new KVModel("buildVersionSdk", AndroidPropUtils.m()));
        list.add(new KVModel("deviceSize", AndroidPropUtils.n()));
        list.add(new KVModel("deviceDensity", AndroidPropUtils.o()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(List<KVModel> list) {
        list.add(new KVModel("vin", SysApiImplUtils.e()));
        list.add(new KVModel("ihuId", SysApiImplUtils.d()));
        list.add(new KVModel("tboxId", SysApiImplUtils.h()));
        list.add(new KVModel("iccid", SysApiImplUtils.i()));
        list.add(new KVModel("msisdn", SysApiImplUtils.j()));
        list.add(new KVModel("imsi", SysApiImplUtils.k()));
        list.add(new KVModel("imei", SysApiImplUtils.l()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(List<KVModel> list) {
        list.add(new KVModel("supplierCode", SysApiImplUtils.m()));
        list.add(new KVModel("projectCode", SysApiImplUtils.n()));
        list.add(new KVModel("vehicleType", SysApiImplUtils.o()));
        list.add(new KVModel("operatorCode", SysApiImplUtils.p()));
        list.add(new KVModel("vehicleModel", ""));
        list.add(new KVModel("dmsCarSeries", ""));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(List<KVModel> list) {
        list.add(new KVModel("ihuHwVersion", SysApiImplUtils.s()));
        list.add(new KVModel("ihuSwVersion", SysApiImplUtils.t()));
        list.add(new KVModel("ihuSwVersionCode", SysApiImplUtils.u()));
        list.add(new KVModel("ihuBaseSwVersion", SysApiImplUtils.v()));
        list.add(new KVModel("ihuBaseSwVersionCode", SysApiImplUtils.w()));
        list.add(new KVModel("tboxHwVersion", SysApiImplUtils.x()));
        list.add(new KVModel("tboxSwVersion", SysApiImplUtils.y()));
        list.add(new KVModel("tboxSwVersionCode", SysApiImplUtils.z()));
        list.add(new KVModel("mcuHwVersion", SysApiImplUtils.A()));
        list.add(new KVModel("mcuSwVersion", SysApiImplUtils.B()));
        list.add(new KVModel("mpuHwVersion", SysApiImplUtils.C()));
        list.add(new KVModel("mpuSwVersion", SysApiImplUtils.D()));
        list.add(new KVModel("openApiVersion", SysApiImplUtils.E()));
        list.add(new KVModel("openApiVersionCode", SysApiImplUtils.F()));
        list.add(new KVModel("adaptApiVersion", SysApiImplUtils.G()));
        list.add(new KVModel("adaptApiVersionCode", SysApiImplUtils.H()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(List<KVModel> list) {
        list.add(new KVModel("xdsn", SysApiImplUtils.q()));
        list.add(new KVModel("dvrId", SysApiImplUtils.r()));
        list.add(new KVModel("ihuPlatform", SysApiImplUtils.I()));
        list.add(new KVModel("tspAuth", ConfigImplUtils.b()));
        list.add(new KVModel("tspEnv", SysApiImplUtils.b()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(List<KVModel> list) {
        for (AppInfoEntity appInfoEntity : SysApiImplUtils.J()) {
            KVModel kVModel = new KVModel();
            kVModel.setKey(appInfoEntity.getPkgName());
            kVModel.setValue("versionName: " + appInfoEntity.getVersionName() + "\nversionCode: " + appInfoEntity.getVersionCode());
            list.add(kVModel);
        }
    }
}
