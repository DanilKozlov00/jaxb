package com.ecarx.config_plugin;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.annotation.Nullable;
import android.support.v4.content.LocalBroadcastManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.ecarx.config_plugin.repo.HttpUtils;
import com.ecarx.config_plugin.repo.entity.BaseEntity;
import com.ecarx.config_plugin.repo.entity.ECarxIdRes;
import com.ecarx.config_plugin.repo.entity.EcarxInfoBody;
import com.ecarx.config_plugin.repo.entity.ErrorEntity;
import com.ecarx.config_plugin.repo.entity.OtherCodeEntity;
import com.ecarx.config_plugin.repo.entity.SixCodeEntity;
import com.ecarx.config_plugin.repo.entity.VehicleCodeEntity;
import com.ecarx.config_plugin.repo.local.SPUtils;
import com.ecarx.config_plugin.repo.network.api.ConfigApi;
import com.ecarx.config_plugin.repo.network.body.MachineInfoBody;
import com.ecarx.config_plugin.repo.network.interceptor.HeaderInterceptor;
import com.ecarx.config_plugin.utils.base.EncryptUtils;
import com.ecarx.config_plugin.utils.impl.AndroidPropUtils;
import com.ecarx.config_plugin.utils.impl.ConfigImplUtils;
import com.ecarx.config_plugin.utils.impl.EcarxIdUtil;
import com.ecarx.config_plugin.utils.impl.SysApiImplUtils;
import com.ecarx.framework.AppPlugins;
import com.ecarx.sdk.ECarXAPIBase;
import com.ecarx.sdk.openapi.ECarXApiClient;
import com.ecarx.sdk.pki.PKIAPI;
import com.ecarx.xui.adaptapi.binder.IConnectable;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.UnsupportedEncodingException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
public class ReportService extends Service {
    public static final String a = "KEY_REPORT";
    public static final String b = "KEY_REPORT_RESULT";
    public static final String c = "ecarx.intent.action.REPORT_SERVICE_REPORT_RESULT";
    public static final String d = "ecarx.intent.action.ECARXID_CHANGED";
    private static final String j = "ReportService";
    private static final String k = "GKUI_CONFIG_MD5";
    boolean f;
    boolean g;
    private boolean l;
    private ConfigApi m;
    private SPUtils n;
    private ConnectivityManager o;
    private TelephonyManager p;
    private BroadcastReceiver q;
    private ConnectivityManager.NetworkCallback r;
    private ExecutorService s;
    private Future<?> t;
    public Uri e = Uri.parse("content://com.ecarx.config.ConfigProvider/ecarxId");
    long h = 5000;
    Handler i = new Handler() { // from class: com.ecarx.config_plugin.ReportService.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 1) {
                ReportService.this.h *= 2;
                ReportService.this.g();
            }
        }
    };

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        Log.w(j, "onCreate");
        this.l = false;
        this.n = SPUtils.a(this);
        this.p = (TelephonyManager) getSystemService("phone");
        this.o = (ConnectivityManager) getSystemService("connectivity");
        if (this.o != null) {
            if (Build.VERSION.SDK_INT < 24) {
                this.q = new BroadcastReceiver() { // from class: com.ecarx.config_plugin.ReportService.2
                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context, Intent intent) {
                        if (intent != null && intent.getAction() != null && ReportService.this.c() && ReportService.this.f && ReportService.this.g) {
                            ReportService.this.g();
                        }
                    }
                };
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                registerReceiver(this.q, intentFilter);
                return;
            }
            this.r = new ConnectivityManager.NetworkCallback() { // from class: com.ecarx.config_plugin.ReportService.3
                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onAvailable(Network network) {
                    super.onAvailable(network);
                    Log.i(ReportService.j, "onAvailable" + ReportService.this.c());
                    if (ReportService.this.c() && ReportService.this.f && ReportService.this.g) {
                        ReportService.this.g();
                    }
                }
            };
            this.o.registerDefaultNetworkCallback(this.r);
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        Log.w(j, "onStartCommand");
        i();
        d();
        return 1;
    }

    private void d() {
        if (ECarXAPIBase.VERSION_INT >= 330) {
            PKIAPI.getInstance().init(getApplicationContext(), new ECarXApiClient.Callback() { // from class: com.ecarx.config_plugin.ReportService.4
                public void onAPIReady(boolean z) {
                    Log.e(ReportService.j, "initPKI ready " + z);
                    ReportService.this.f = z;
                    if (z) {
                        ReportService.this.m = (ConfigApi) HttpUtils.a().a(ConfigApi.class);
                        ReportService.this.e();
                        return;
                    }
                    Log.e(ReportService.j, "isNetworkConnected " + ReportService.this.c() + "ready " + z);
                }
            });
        } else {
            this.m = (ConfigApi) HttpUtils.a().a(ConfigApi.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        IConnectable iConnectableA = SysApiImplUtils.a();
        if (iConnectableA instanceof IConnectable) {
            Log.w(j, "IConnectable");
            iConnectableA.registerConnectWatcher(new IConnectable.IConnectWatcher() { // from class: com.ecarx.config_plugin.ReportService.5
                public void onConnected() {
                    Log.w(ReportService.j, "IConnectable onConnected net :" + ReportService.this.c());
                    if (ReportService.this.c() && ReportService.this.f) {
                        ReportService.this.g();
                    }
                    ReportService.this.g = true;
                }

                public void onDisConnected() {
                }
            });
            return;
        }
        Log.w(j, "not IConnectable");
        if (c() && this.f) {
            g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        Log.i(j, "isNetworkConnected " + c() + " ready " + this.f);
        if (c() && this.f) {
            String strI = SysApiImplUtils.i();
            Log.i(j, "iccid= " + strI);
            if (TextUtils.isEmpty(strI)) {
                this.i.postDelayed(new Runnable() { // from class: com.ecarx.config_plugin.ReportService.6
                    @Override // java.lang.Runnable
                    public void run() {
                        ReportService.this.k();
                    }
                }, 10000L);
            } else {
                k();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.t == null || this.t.isDone()) {
            if (this.s == null) {
                this.s = Executors.newSingleThreadExecutor();
            }
            if (c()) {
                this.t = this.s.submit(new EcarxIdProcessor());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public EcarxInfoBody h() {
        String strP = SysApiImplUtils.p();
        String strO = SysApiImplUtils.o();
        String strM = SysApiImplUtils.m();
        String strN = SysApiImplUtils.n();
        String strD = SysApiImplUtils.d();
        String strF = SysApiImplUtils.f();
        String strG = SysApiImplUtils.g();
        EcarxInfoBody ecarxInfoBody = new EcarxInfoBody();
        ecarxInfoBody.setManufacturer(strP);
        ecarxInfoBody.setOemModel(strO);
        ecarxInfoBody.setType("ihu");
        ecarxInfoBody.setSupplierCode(strM);
        ecarxInfoBody.setProjectCode(strN);
        ecarxInfoBody.setDeviceId(strD);
        ecarxInfoBody.setSn(strF);
        ecarxInfoBody.setPartNumber(strG);
        return ecarxInfoBody;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        Log.w(j, "onDestroy");
        if (this.o != null) {
            if (Build.VERSION.SDK_INT < 24) {
                if (this.q != null) {
                    unregisterReceiver(this.q);
                }
            } else if (this.r != null) {
                this.o.unregisterNetworkCallback(this.r);
            }
        }
        j();
    }

    private void i() {
        if (!this.l) {
            startForeground(1, a((Context) this));
            this.l = true;
        }
    }

    private void j() {
        stopForeground(true);
        this.l = false;
    }

    private Notification a(Context context) {
        Notification.Builder builder;
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            NotificationChannel notificationChannel = new NotificationChannel(j, j, 3);
            notificationChannel.setSound(null, null);
            notificationChannel.setImportance(2);
            notificationManager.createNotificationChannel(notificationChannel);
            builder = new Notification.Builder(context, notificationChannel.getId());
        } else {
            builder = new Notification.Builder(context);
            builder.setSound(null);
            builder.setPriority(-1);
        }
        return builder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        if (this.s != null) {
            this.s.submit(new ReportProcessor());
        }
    }

    private class EcarxIdProcessor implements Runnable {
        private EcarxIdProcessor() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            Response<ECarxIdRes> responseExecute;
            EcarxInfoBody ecarxInfoBodyH = ReportService.this.h();
            ECarxIdRes eCarxIdResA = EcarxIdUtil.a();
            String strB = SysApiImplUtils.b();
            if (!strB.equals(eCarxIdResA.getEnv())) {
                Log.e(ReportService.j, "TSP env change :" + strB);
                EcarxIdUtil.a(strB);
            }
            Gson gson = new Gson();
            String string = ecarxInfoBodyH.toString();
            Log.e(ReportService.j, "getEcarxIdParams info: " + string);
            String strB2 = EncryptUtils.b(string);
            Log.e(ReportService.j, "getEcarxIdParams current: MD5 = " + strB2);
            String md5 = EcarxIdUtil.a().getMd5();
            Log.e(ReportService.j, "getEcarxIdParams original: MD5 = " + md5);
            boolean z = !strB2.equals(md5);
            Log.e(ReportService.j, "getEcarxIdParams isChanged = " + z);
            if (!z) {
                ReportService.this.f();
                return;
            }
            String strReplaceAll = (gson.toJson(ecarxInfoBodyH) + HeaderInterceptor.a).replaceAll("\\s*", "");
            Log.e(ReportService.j, "context:" + z);
            try {
                str = new String(Base64.encode(EncryptUtils.b(strReplaceAll).toUpperCase().getBytes("UTF-8"), 2), "UTF-8");
                try {
                    Log.e(ReportService.j, "context:" + str);
                } catch (UnsupportedEncodingException e) {
                    e = e;
                    AppPlugins.a(ReportService.class.getName(), e);
                }
            } catch (UnsupportedEncodingException e2) {
                e = e2;
                str = "";
            }
            try {
                responseExecute = ReportService.this.m.getEcarxId(ecarxInfoBodyH, str).execute();
            } catch (Exception e3) {
                AppPlugins.a(ReportService.class.getName(), e3);
                responseExecute = null;
            }
            if (responseExecute != null) {
                if (responseExecute.isSuccessful()) {
                    ECarxIdRes eCarxIdResBody = responseExecute.body();
                    if (eCarxIdResBody != null) {
                        if (!TextUtils.isEmpty(eCarxIdResBody.getEcarxId())) {
                            EcarxIdUtil.a(eCarxIdResBody.getEcarxId(), strB2, ecarxInfoBodyH.getDeviceId(), strB, 200);
                            ReportService.this.getContentResolver().notifyChange(ReportService.this.e, null);
                            if (!TextUtils.isEmpty(md5) && z) {
                                Intent intent = new Intent();
                                intent.setAction(ReportService.d);
                                ReportService.this.sendStickyBroadcast(intent);
                            }
                        }
                        Log.e(ReportService.j, "getEcarxId success");
                    } else {
                        Log.e(ReportService.j, "report failure: response body = null");
                        EcarxIdUtil.a("", md5, ecarxInfoBodyH.getDeviceId(), strB, 500);
                        ReportService.this.getContentResolver().notifyChange(ReportService.this.e, null);
                    }
                } else if (responseExecute.code() == 400) {
                    EcarxIdUtil.a("", md5, ecarxInfoBodyH.getDeviceId(), strB, 400);
                    Log.e(ReportService.j, "400");
                    ReportService.this.getContentResolver().notifyChange(ReportService.this.e, null);
                } else {
                    EcarxIdUtil.a("", md5, ecarxInfoBodyH.getDeviceId(), strB, 500);
                    Log.e(ReportService.j, "500");
                    ReportService.this.getContentResolver().notifyChange(ReportService.this.e, null);
                }
            } else {
                EcarxIdUtil.a("", md5, ecarxInfoBodyH.getDeviceId(), strB, 500);
                ReportService.this.getContentResolver().notifyChange(ReportService.this.e, null);
                Log.e(ReportService.j, "report failure: response = null");
            }
            ECarxIdRes eCarxIdResA2 = EcarxIdUtil.a();
            if (TextUtils.isEmpty(eCarxIdResA2.getEcarxId()) && eCarxIdResA2.getCode() != 400) {
                ReportService.this.i.sendEmptyMessageDelayed(1, ReportService.this.h);
            }
            Log.e(ReportService.j, "ecarxIdInfo: " + eCarxIdResA2.toString());
            if (eCarxIdResA2.getIhuId().equals(ecarxInfoBodyH.getDeviceId()) || TextUtils.isEmpty(eCarxIdResA2.getEcarxId())) {
                ReportService.this.f();
            }
        }
    }

    private class ReportProcessor implements Runnable {
        private ReportProcessor() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            Response<BaseEntity> responseExecute;
            String strA = AndroidPropUtils.a();
            String strB = AndroidPropUtils.b();
            String strC = AndroidPropUtils.c();
            String strD = AndroidPropUtils.d();
            String strE = AndroidPropUtils.e();
            String strReplaceAll = AndroidPropUtils.f().replaceAll("\\s*", "");
            String strG = AndroidPropUtils.g();
            String strH = AndroidPropUtils.h();
            String strI = AndroidPropUtils.i();
            String strReplaceAll2 = AndroidPropUtils.j().replaceAll(" ", "");
            String strK = AndroidPropUtils.k();
            String strL = AndroidPropUtils.l();
            String strM = AndroidPropUtils.m();
            String strN = AndroidPropUtils.n();
            String strO = AndroidPropUtils.o();
            String strE2 = SysApiImplUtils.e();
            String strD2 = SysApiImplUtils.d();
            String strH2 = SysApiImplUtils.h();
            String strI2 = SysApiImplUtils.i();
            String strJ = SysApiImplUtils.j();
            String strK2 = SysApiImplUtils.k();
            String strL2 = SysApiImplUtils.l();
            SixCodeEntity sixCodeEntity = new SixCodeEntity();
            sixCodeEntity.setVin(strE2);
            sixCodeEntity.setIhuId(strD2);
            sixCodeEntity.setTboxId(strH2);
            sixCodeEntity.setIccid(strI2);
            sixCodeEntity.setMsisdn(strJ);
            sixCodeEntity.setImsi(strK2);
            sixCodeEntity.setImei(strL2);
            String strM2 = SysApiImplUtils.m();
            String strN2 = SysApiImplUtils.n();
            String strO2 = SysApiImplUtils.o();
            String strP = SysApiImplUtils.p();
            VehicleCodeEntity vehicleCodeEntity = new VehicleCodeEntity();
            vehicleCodeEntity.setSupplierCode(strM2);
            vehicleCodeEntity.setProjectCode(strN2);
            vehicleCodeEntity.setVehicleType(strO2);
            vehicleCodeEntity.setOperatorCode(strP);
            String strQ = SysApiImplUtils.q();
            String strR = SysApiImplUtils.r();
            String strI3 = SysApiImplUtils.I();
            String strB2 = ConfigImplUtils.b();
            String strB3 = SysApiImplUtils.b();
            OtherCodeEntity otherCodeEntity = new OtherCodeEntity();
            otherCodeEntity.setXdsn(strQ);
            otherCodeEntity.setDvrId(strR);
            otherCodeEntity.setIhuPlatform(strI3);
            otherCodeEntity.setTspAuth(strB2);
            otherCodeEntity.setTspEnv(strB3);
            String strS = SysApiImplUtils.s();
            String strT = SysApiImplUtils.t();
            String strU = SysApiImplUtils.u();
            String strV = SysApiImplUtils.v();
            String strW = SysApiImplUtils.w();
            String strX = SysApiImplUtils.x();
            String strY = SysApiImplUtils.y();
            String strZ = SysApiImplUtils.z();
            String strA2 = SysApiImplUtils.A();
            String strB4 = SysApiImplUtils.B();
            String strC2 = SysApiImplUtils.C();
            String strD3 = SysApiImplUtils.D();
            String strE3 = SysApiImplUtils.E();
            String strF = SysApiImplUtils.F();
            String strG2 = SysApiImplUtils.G();
            String strH3 = SysApiImplUtils.H();
            String ecarxId = EcarxIdUtil.a().getEcarxId();
            Gson gsonCreate = new GsonBuilder().disableHtmlEscaping().create();
            String json = gsonCreate.toJson(SysApiImplUtils.J());
            MachineInfoBody machineInfoBody = new MachineInfoBody();
            machineInfoBody.a(strA);
            machineInfoBody.b(strB);
            machineInfoBody.c(strC);
            machineInfoBody.d(strD);
            machineInfoBody.e(strE);
            machineInfoBody.f(strReplaceAll);
            machineInfoBody.g(strG);
            machineInfoBody.h(strH);
            machineInfoBody.i(strI);
            machineInfoBody.j(strReplaceAll2);
            machineInfoBody.k(strK);
            machineInfoBody.l(strL);
            machineInfoBody.m(strM);
            machineInfoBody.n(strN);
            machineInfoBody.o(strO);
            machineInfoBody.p(strS);
            machineInfoBody.q(strT);
            machineInfoBody.r(strU);
            machineInfoBody.s(strV);
            machineInfoBody.t(strW);
            machineInfoBody.u(strX);
            machineInfoBody.v(strY);
            machineInfoBody.w(strZ);
            machineInfoBody.x(strA2);
            machineInfoBody.y(strB4);
            machineInfoBody.z(strC2);
            machineInfoBody.A(strD3);
            machineInfoBody.B(strE3);
            machineInfoBody.C(strF);
            machineInfoBody.D(strG2);
            machineInfoBody.E(strH3);
            machineInfoBody.a(sixCodeEntity.toString(), vehicleCodeEntity.toString(), otherCodeEntity.toString(), ecarxId);
            machineInfoBody.G(json);
            String str2 = machineInfoBody.toString() + SysApiImplUtils.b();
            Log.e(ReportService.j, "info: " + str2);
            String strB5 = EncryptUtils.b(str2);
            Log.e(ReportService.j, "current: MD5 = " + strB5);
            String strA3 = ReportService.this.n.a(ReportService.k);
            Log.e(ReportService.j, "original: MD5 = " + strA3);
            boolean z = !strB5.equals(strA3);
            Log.e(ReportService.j, "isChanged = " + z);
            if (!z) {
                Log.e(ReportService.j, "not change return");
                return;
            }
            String strReplaceAll3 = (gsonCreate.toJson(machineInfoBody) + HeaderInterceptor.a).replaceAll("\\s*", "");
            Log.e(ReportService.j, "context:" + z);
            try {
                str = new String(Base64.encode(EncryptUtils.b(strReplaceAll3).toUpperCase().getBytes("UTF-8"), 2), "UTF-8");
            } catch (UnsupportedEncodingException e) {
                AppPlugins.a(ReportService.class.getName(), e);
                str = "";
            }
            try {
                responseExecute = ReportService.this.m.deviceRegister(strD2, machineInfoBody, str).execute();
            } catch (Exception e2) {
                AppPlugins.a(ReportService.class.getName(), e2);
                responseExecute = null;
            }
            if (responseExecute != null) {
                if (responseExecute.isSuccessful()) {
                    BaseEntity baseEntityBody = responseExecute.body();
                    if (baseEntityBody != null) {
                        ErrorEntity error = baseEntityBody.getError();
                        if (error == null || error.getCode() == 0) {
                            ReportService.this.n.a(ReportService.k, strB5);
                            Log.e(ReportService.j, "report success");
                            ReportService.this.a("report success");
                        } else {
                            String str3 = "report failure: " + error.toString();
                            Log.e(ReportService.j, str3);
                            ReportService.this.a(str3);
                        }
                    } else {
                        Log.e(ReportService.j, "report failure: response body = null");
                        ReportService.this.a("report failure: response body = null");
                    }
                    Log.e(ReportService.j, "record");
                    return;
                }
                ResponseBody responseBodyErrorBody = responseExecute.errorBody();
                if (responseBodyErrorBody != null) {
                    try {
                        Log.e(ReportService.j, "error: " + responseBodyErrorBody.string());
                        return;
                    } catch (Exception e3) {
                        AppPlugins.a(ReportService.class.getName(), e3);
                        return;
                    }
                }
                Log.e(ReportService.j, "report failure: status is not successful");
                ReportService.this.a("report failure: status is not successful");
                return;
            }
            Log.e(ReportService.j, "report failure: response = null");
            ReportService.this.a("report failure: response = null");
        }
    }

    private boolean l() {
        NetworkInfo activeNetworkInfo;
        return this.o != null && (activeNetworkInfo = this.o.getActiveNetworkInfo()) != null && activeNetworkInfo.isConnected() && activeNetworkInfo.isAvailable();
    }

    public boolean a() {
        NetworkInfo activeNetworkInfo = this.o.getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.getType() == 1;
    }

    public boolean b() {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.p.isDataEnabled();
        }
        return false;
    }

    public boolean c() {
        if (l()) {
            if (b()) {
                return true;
            }
            return a();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        Intent intent = new Intent();
        intent.setAction(c);
        intent.putExtra(b, str);
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
    }
}
