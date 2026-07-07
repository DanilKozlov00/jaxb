package com.ecarx.reception;

import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.Log;
import com.ecarx.changeenv.Utils;
import com.ecarx.config.BuildConfig;
import com.ecarx.config.aidl.model.EcarxIdInfo;
import com.ecarx.config.aidl.model.MachineInfoKey;
import com.ecarx.config.aidl.model.TspEnvType;
import com.ecarx.config.aidl.service.IDebugToolsService;
import com.ecarx.config.aidl.service.IReportMachineInfoCallback;
import com.ecarx.config.aidl.service.IUploadLogCallback;
import com.ecarx.config_plugin.ReportService;
import com.ecarx.config_plugin.repo.local.SPUtils;
import com.ecarx.config_plugin.utils.impl.AndroidPropUtils;
import com.ecarx.config_plugin.utils.impl.ConfigImplUtils;
import com.ecarx.config_plugin.utils.impl.SysApiImplUtils;
import com.ecarx.framework.AppPlugins;
import com.ecarx.uploadlog.interfacies.UploadManager;
import com.ecarx.uploadlog.interfacies.impl.AspectUpload;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class DebugToolsService extends Service implements AspectUpload {
    private static final String c = DebugToolsService.class.getSimpleName();
    UploadManager a;
    SPUtils b;
    private IUploadLogCallback d;
    private IBinder e = new IDebugToolsService.Stub() { // from class: com.ecarx.reception.DebugToolsService.1
        @Override // com.ecarx.config.aidl.service.IDebugToolsService
        public String a() throws RemoteException {
            return Utils.a("persist.sys.tsp_env");
        }

        @Override // com.ecarx.config.aidl.service.IDebugToolsService
        public boolean a(TspEnvType tspEnvType) throws RemoteException {
            Log.e(DebugToolsService.c, "switchTspEnv, tspEnvType: " + tspEnvType);
            return Utils.a("persist.sys.tsp_env", tspEnvType.getValue());
        }

        @Override // com.ecarx.config.aidl.service.IDebugToolsService
        public Map b() throws RemoteException {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("vin", SysApiImplUtils.e());
            linkedHashMap.put("ihu", SysApiImplUtils.d());
            linkedHashMap.put("tboxId", SysApiImplUtils.h());
            linkedHashMap.put("iccid", SysApiImplUtils.i());
            linkedHashMap.put("msisdn", SysApiImplUtils.j());
            linkedHashMap.put("imsi", SysApiImplUtils.k());
            linkedHashMap.put("imei", SysApiImplUtils.l());
            linkedHashMap.put("xdsn", SysApiImplUtils.q());
            linkedHashMap.put("dvrId", SysApiImplUtils.r());
            linkedHashMap.put("ihuPlatform", SysApiImplUtils.I());
            linkedHashMap.put("tspAuth", String.valueOf(ConfigImplUtils.b()));
            linkedHashMap.put("supplierCode", SysApiImplUtils.m());
            linkedHashMap.put("projectCode", SysApiImplUtils.n());
            linkedHashMap.put("vehicleType", SysApiImplUtils.o());
            linkedHashMap.put("operatorCode", SysApiImplUtils.p());
            linkedHashMap.put("vehicleModel", "");
            linkedHashMap.put("supplierCode", "");
            linkedHashMap.put("ihuHwVersion", SysApiImplUtils.s());
            linkedHashMap.put("ihuSwVersion", SysApiImplUtils.t());
            linkedHashMap.put("ihuSwVersionCode", SysApiImplUtils.u());
            linkedHashMap.put("ihuBaseSwVersion", SysApiImplUtils.v());
            linkedHashMap.put("ihuBaseSwVersionCode", SysApiImplUtils.w());
            linkedHashMap.put("tboxHwVersion", SysApiImplUtils.x());
            linkedHashMap.put("tboxSwVersion", SysApiImplUtils.y());
            linkedHashMap.put("tboxSwVersionCode", SysApiImplUtils.z());
            linkedHashMap.put("mcuHwVersion", SysApiImplUtils.A());
            linkedHashMap.put("mcuSwVersion", SysApiImplUtils.B());
            linkedHashMap.put("mpuHwVersion", SysApiImplUtils.C());
            linkedHashMap.put("mpuSwVersion", SysApiImplUtils.D());
            linkedHashMap.put("openApiVersion", SysApiImplUtils.E());
            linkedHashMap.put("openApiVersionCode", SysApiImplUtils.F());
            linkedHashMap.put("adaptApiVersion", SysApiImplUtils.G());
            linkedHashMap.put("adaptApiVersionCode", SysApiImplUtils.H());
            linkedHashMap.put("productName", AndroidPropUtils.c());
            linkedHashMap.put("productManufacturer", AndroidPropUtils.d());
            linkedHashMap.put("productBrand", AndroidPropUtils.e());
            linkedHashMap.put("productModel", AndroidPropUtils.f());
            linkedHashMap.put("productBoard", AndroidPropUtils.g());
            linkedHashMap.put("productDevice", AndroidPropUtils.h());
            linkedHashMap.put("buildId", AndroidPropUtils.i());
            linkedHashMap.put("buildDisplayId", AndroidPropUtils.j());
            linkedHashMap.put("buildDateUtc", AndroidPropUtils.k());
            linkedHashMap.put("buildVersionRelease", AndroidPropUtils.l());
            linkedHashMap.put("buildVersionSdk", AndroidPropUtils.m());
            linkedHashMap.put("deviceSize", AndroidPropUtils.n());
            linkedHashMap.put("deviceDensity", AndroidPropUtils.o());
            linkedHashMap.put("statusBarHeight", AndroidPropUtils.p());
            linkedHashMap.put("navigationBarHeight", AndroidPropUtils.q());
            return linkedHashMap;
        }

        @Override // com.ecarx.config.aidl.service.IDebugToolsService
        public boolean a(MachineInfoKey machineInfoKey, String str) throws RemoteException {
            Log.e(DebugToolsService.c, "setMachineInfo, key: " + machineInfoKey + ", value: " + str);
            String strA = SysApiImplUtils.a(machineInfoKey.getValue());
            if (TextUtils.isEmpty(strA)) {
                return false;
            }
            return SysApiImplUtils.a(strA, str);
        }

        @Override // com.ecarx.config.aidl.service.IDebugToolsService
        public void a(IReportMachineInfoCallback iReportMachineInfoCallback) throws RemoteException {
        }

        @Override // com.ecarx.config.aidl.service.IDebugToolsService
        public void a(String str, String str2, IUploadLogCallback iUploadLogCallback) throws RemoteException {
            Log.e(DebugToolsService.c, "uploadLog, requestId: " + str + ", fileName: " + str2);
            DebugToolsService.this.a = UploadManager.a();
            DebugToolsService.this.a.b();
            if (!DebugToolsService.this.a.b(DebugToolsService.this)) {
                DebugToolsService.this.a.a(DebugToolsService.this);
            }
            if (DebugToolsService.this.d == null) {
                DebugToolsService.this.d = iUploadLogCallback;
            }
            Intent intent = new Intent();
            intent.setAction(ReceptionReceiver.a);
            intent.setComponent(new ComponentName(BuildConfig.b, "com.ecarx.reception.ReceptionReceiver"));
            if (!TextUtils.isEmpty(str2)) {
                intent.putExtra(ReceptionReceiver.b, str2);
            }
            DebugToolsService.this.sendBroadcast(intent);
        }

        @Override // com.ecarx.config.aidl.service.IDebugToolsService
        public void a(EcarxIdInfo ecarxIdInfo) throws RemoteException {
            SPUtils.a(DebugToolsService.this).a("etManufacturer", ecarxIdInfo.getEtManufacturer());
            SPUtils.a(DebugToolsService.this).a("etOemModel", ecarxIdInfo.getEtOemModel());
            SPUtils.a(DebugToolsService.this).a("etSupplierCode", ecarxIdInfo.getEtSupplierCode());
            SPUtils.a(DebugToolsService.this).a("etProjectCode", ecarxIdInfo.getEtProjectCode());
            SPUtils.a(DebugToolsService.this).a("etDeviceId", ecarxIdInfo.getEtDeviceId());
            SPUtils.a(DebugToolsService.this).a("etSn", ecarxIdInfo.getEtSn());
            SPUtils.a(DebugToolsService.this).a("etPartnum", ecarxIdInfo.getEtPartnum());
            Intent intent = new Intent(DebugToolsService.this, (Class<?>) ReportService.class);
            intent.putExtra("fromsp", true);
            if (Build.VERSION.SDK_INT >= 26) {
                DebugToolsService.this.startForegroundService(intent);
            } else {
                DebugToolsService.this.startService(intent);
            }
        }
    };

    @Override // android.app.Service
    public void onCreate() {
        this.b = SPUtils.a(AppPlugins.a());
        super.onCreate();
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return this.e;
    }

    @Override // com.ecarx.uploadlog.interfacies.impl.AspectUpload
    public void a(String str) {
        try {
            this.d.a(str);
        } catch (RemoteException e) {
            AppPlugins.a(DebugToolsService.class.getName(), e);
        }
    }

    @Override // com.ecarx.uploadlog.interfacies.impl.AspectUpload
    public void a(String str, String str2) {
        try {
            this.d.a(str, str2);
        } catch (RemoteException e) {
            AppPlugins.a(DebugToolsService.class.getName(), e);
        }
    }

    @Override // com.ecarx.uploadlog.interfacies.impl.AspectUpload
    public void b(String str, String str2) {
        try {
            this.d.b(str, str2);
        } catch (RemoteException e) {
            AppPlugins.a(DebugToolsService.class.getName(), e);
        }
    }

    @Override // com.ecarx.uploadlog.interfacies.impl.AspectUpload
    public void a() {
        try {
            this.d.a();
        } catch (RemoteException e) {
            AppPlugins.a(DebugToolsService.class.getName(), e);
        }
    }

    @Override // com.ecarx.uploadlog.interfacies.impl.AspectUpload
    public void c(String str, String str2) {
        try {
            this.d.c(str, str2);
        } catch (RemoteException e) {
            AppPlugins.a(DebugToolsService.class.getName(), e);
        }
    }

    @Override // com.ecarx.uploadlog.interfacies.impl.AspectUpload
    public void d(String str, String str2) {
        try {
            this.d.b(str);
        } catch (RemoteException e) {
            AppPlugins.a(DebugToolsService.class.getName(), e);
        }
    }
}
