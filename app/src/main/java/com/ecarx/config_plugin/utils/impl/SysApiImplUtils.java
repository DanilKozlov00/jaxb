package com.ecarx.config_plugin.utils.impl;

import android.annotation.SuppressLint;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.ecarx.config_plugin.repo.entity.AppInfoEntity;
import com.ecarx.config_plugin.repo.local.SPUtils;
import com.ecarx.config_plugin.utils.base.StringUtils;
import com.ecarx.framework.AppPlugins;
import com.ecarx.sdk.ECarXAPIBase;
import com.ecarx.sdk.device.DeviceAPI;
import com.ecarx.sdk.pki.EnvType;
import com.ecarx.sdk.pki.PKIAPI;
import com.ecarx.sdk.pki.SslType;
import com.ecarx.xui.adaptapi.AdaptAPI;
import com.ecarx.xui.adaptapi.device.Device;
import com.ecarx.xui.adaptapi.ota.OTA;
import com.ecarx.xui.adaptapi.tbox.TBox;
import ecarx.app.TBoxManager;
import ecarx.minirecovery.MiniRecNative;
import ecarx.os.SystemProperties;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class SysApiImplUtils {
    public static final String a = "persist.device.ihuid";
    public static final String b = "persist.device.xdsn";
    public static final String c = "persist.device.vin";
    public static final String d = "persist.device.mcu_soft_ver";
    public static final String e = "persist.device.mcu_hard_ve";
    public static final String f = "persist.device.vehicle_type";
    public static final String g = "persist.device.pcode";
    public static final String h = "persist.device.supplier_code";
    public static final String i = "persist.tbox.imei";
    public static final String j = "persist.tbox.imsi";
    public static final String k = "persist.tbox.tboxid";
    public static final String l = "persist.tbox.iccid";
    public static final String m = "persist.tbox.msisdn";
    public static Map<String, String> n = new HashMap();
    private static Device o;
    private static TBox p;
    private static OTA q;
    private static DeviceAPI r;

    static {
        try {
            p = TBox.create(AppPlugins.a());
            Log.i("ReportService", "TboxApi create");
        } catch (Throwable th) {
            p = null;
        }
        try {
            q = OTA.create(AppPlugins.a());
        } catch (Throwable th2) {
            q = null;
        }
        try {
            r = DeviceAPI.get(AppPlugins.a());
        } catch (Throwable th3) {
            r = null;
        }
        n.put("vin", c);
        n.put("ihu", a);
        n.put("tboxId", k);
        n.put("iccid", l);
        n.put("msisdn", m);
        n.put("imsi", j);
        n.put("imei", i);
        n.put("xdsn", b);
        n.put("mcuHwVersion", e);
        n.put("mcuSwVersion", d);
        n.put("vehicleType", f);
        n.put("projectCode", g);
        n.put("supplierCode", h);
    }

    public static Device a() {
        try {
            if (o == null) {
                o = Device.create(AppPlugins.a());
            }
        } catch (Throwable th) {
        }
        return o;
    }

    public static String b() {
        try {
            EnvType envType = PKIAPI.getInstance().getEnvType();
            return envType == null ? "production" : envType.getValue();
        } catch (Exception e2) {
            return "production";
        }
    }

    public static String c() {
        try {
            SslType authType = PKIAPI.getInstance().getAuthType();
            return authType == null ? "0" : authType.getValue();
        } catch (Throwable th) {
            a(th);
            return "0";
        }
    }

    public static String d() {
        if (o != null) {
            try {
                return b(o.getIhuId());
            } catch (Throwable th) {
                a(th);
            }
        }
        if (r != null) {
            try {
                return b(r.getIHUID());
            } catch (Throwable th2) {
                a(th2);
            }
        }
        return b("");
    }

    public static String e() {
        if (o != null) {
            try {
                String vin = o.getVin();
                Log.i("ReportService", vin + "");
                return b(vin.trim());
            } catch (Throwable th) {
                a(th);
            }
        }
        if (r != null) {
            try {
                return b(r.getVIN());
            } catch (Throwable th2) {
                a(th2);
            }
        }
        return b("");
    }

    public static String f() {
        if (o != null) {
            try {
                String serialNo = o.getSerialNo();
                Log.i("ReportService", "sn " + serialNo);
                return b(serialNo.trim());
            } catch (Throwable th) {
                a(th);
            }
        }
        return b("");
    }

    public static String g() {
        if (o != null) {
            try {
                String partNo = o.getPartNo();
                Log.i("ReportService", "getPartNumber " + partNo);
                return b(partNo.trim());
            } catch (Throwable th) {
                a(th);
            }
        }
        return b("");
    }

    public static String h() {
        String tBoxID = "";
        if (p != null) {
            try {
                tBoxID = p.getTBoxID();
            } catch (Throwable th) {
                a(th);
            }
        }
        Log.i("ReportService", "getTBoxID " + tBoxID);
        if (!TextUtils.isEmpty(tBoxID)) {
            SPUtils.a(AppPlugins.a()).a(k, tBoxID);
        } else {
            tBoxID = SPUtils.a(AppPlugins.a()).a(k);
        }
        return b(tBoxID);
    }

    @SuppressLint({"HardwareIds"})
    public static String i() {
        String iccid = "";
        if (p != null) {
            try {
                iccid = p.getICCID();
            } catch (Throwable th) {
                a(th);
            }
        }
        Log.i("ReportService", "getIccid " + iccid);
        if (!TextUtils.isEmpty(iccid)) {
            SPUtils.a(AppPlugins.a()).a(l, iccid);
        } else {
            iccid = SPUtils.a(AppPlugins.a()).a(l);
        }
        return b(iccid);
    }

    @SuppressLint({"HardwareIds"})
    public static String j() {
        if (p != null) {
            try {
                return b(p.getMSISDN());
            } catch (Throwable th) {
                a(th);
            }
        }
        return b("");
    }

    @SuppressLint({"HardwareIds"})
    public static String k() {
        String imsi = "";
        if (p != null) {
            try {
                imsi = p.getIMSI();
            } catch (Throwable th) {
                a(th);
            }
        }
        if (!TextUtils.isEmpty(imsi)) {
            SPUtils.a(AppPlugins.a()).a(j, imsi);
        } else {
            imsi = SPUtils.a(AppPlugins.a()).a(j);
        }
        return b(imsi);
    }

    @SuppressLint({"HardwareIds"})
    public static String l() {
        String imei = "";
        if (p != null) {
            try {
                imei = p.getIMEI();
            } catch (Throwable th) {
                a(th);
            }
        }
        Log.i("ReportService", "getIMEI " + imei);
        if (!TextUtils.isEmpty(imei)) {
            SPUtils.a(AppPlugins.a()).a(i, imei);
        } else {
            imei = SPUtils.a(AppPlugins.a()).a(i);
        }
        return b(imei);
    }

    public static String m() {
        if (o != null) {
            try {
                return b(o.getSupplierCode());
            } catch (Throwable th) {
                a(th);
            }
        }
        if (r != null) {
            try {
                return b(r.getSupplierCode());
            } catch (Throwable th2) {
                a(th2);
            }
        }
        return b("");
    }

    public static String n() {
        if (o != null) {
            try {
                return b(o.getProjectCode());
            } catch (Throwable th) {
                a(th);
            }
        }
        if (r != null) {
            try {
                return b(r.getProjectCode());
            } catch (Throwable th2) {
                a(th2);
            }
        }
        return b("");
    }

    public static String o() {
        if (o != null) {
            try {
                return b(o.getVehicleType());
            } catch (Throwable th) {
                a(th);
            }
        }
        if (r != null) {
            try {
                return b(r.getVehicleType());
            } catch (Throwable th2) {
                a(th2);
            }
        }
        return b("");
    }

    public static String p() {
        if (o != null) {
            try {
                return b(o.getOperatorName());
            } catch (Throwable th) {
                a(th);
            }
        }
        if (r != null) {
            try {
                return b(r.getOperatorName());
            } catch (Throwable th2) {
                a(th2);
            }
        }
        return b("");
    }

    public static String q() {
        if (o != null) {
            try {
                return b(o.getXdsn());
            } catch (Throwable th) {
                a(th);
            }
        }
        if (r != null) {
            try {
                return b(r.getXDSN());
            } catch (Throwable th2) {
                a(th2);
            }
        }
        return b("");
    }

    public static String r() {
        String dvrid = "";
        if (r != null) {
            try {
                dvrid = r.getDVRID();
            } catch (Throwable th) {
                a(th);
            }
        }
        return b(dvrid);
    }

    public static String s() {
        String iHUHardwareVersion = "";
        try {
            iHUHardwareVersion = SystemProperties.getIHUHardwareVersion();
            if (iHUHardwareVersion != null && iHUHardwareVersion.length() >= 7) {
                iHUHardwareVersion = ((Object) iHUHardwareVersion.subSequence(6, 7)) + "." + ((Object) iHUHardwareVersion.subSequence(7, 8));
            }
            return b(iHUHardwareVersion);
        } catch (Throwable th) {
            a(th);
            return b(iHUHardwareVersion);
        }
    }

    public static String t() {
        Throwable th;
        String strB;
        String strA;
        String sysVersionName = "";
        if (q != null) {
            try {
                sysVersionName = q.getSysVersionName();
                strB = b(sysVersionName);
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                if (!TextUtils.isEmpty(strB)) {
                    return strB;
                }
                strA = strB;
            } catch (Throwable th3) {
                th = th3;
                sysVersionName = strB;
                a(th);
                strA = sysVersionName;
            }
        } else {
            strA = sysVersionName;
        }
        try {
            strA = MiniRecNative.a(MiniRecNative.getBootSystem());
            return b(strA);
        } catch (Throwable th4) {
            a(th4);
            return b(strA);
        }
    }

    public static String u() {
        Throwable th;
        String strB;
        String strValueOf;
        String strValueOf2 = "";
        if (q != null) {
            try {
                strValueOf2 = String.valueOf(q.getSysVersionCode());
                strB = b(strValueOf2);
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                if (!TextUtils.isEmpty(strB)) {
                    return strB;
                }
                strValueOf = strB;
            } catch (Throwable th3) {
                th = th3;
                strValueOf2 = strB;
                a(th);
                strValueOf = strValueOf2;
            }
        } else {
            strValueOf = strValueOf2;
        }
        try {
            strValueOf = String.valueOf(MiniRecNative.b(MiniRecNative.getBootSystem()));
            return b(strValueOf);
        } catch (Throwable th4) {
            a(th4);
            return b(strValueOf);
        }
    }

    public static String v() {
        Throwable th;
        String strA;
        String otaBaseSysVersionName = "";
        if (q != null) {
            try {
                otaBaseSysVersionName = q.getOtaBaseSysVersionName();
                String strB = b(otaBaseSysVersionName);
                try {
                    if (!TextUtils.isEmpty(strB)) {
                        return strB;
                    }
                    strA = strB;
                } catch (Throwable th2) {
                    th = th2;
                    otaBaseSysVersionName = strB;
                    a(th);
                    strA = otaBaseSysVersionName;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            strA = otaBaseSysVersionName;
        }
        try {
            strA = MiniRecNative.a(MiniRecNative.getBootSystem() == 1 ? 2 : 1);
            return b(strA);
        } catch (Throwable th4) {
            a(th4);
            return b(strA);
        }
    }

    public static String w() {
        Throwable th;
        String strValueOf;
        String strValueOf2 = "";
        if (q != null) {
            try {
                strValueOf2 = String.valueOf(q.getOtaBaseSysVersionCode());
                String strB = b(strValueOf2);
                try {
                    if (!TextUtils.isEmpty(strB)) {
                        return strB;
                    }
                    strValueOf = strB;
                } catch (Throwable th2) {
                    th = th2;
                    strValueOf2 = strB;
                    a(th);
                    strValueOf = strValueOf2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            strValueOf = strValueOf2;
        }
        try {
            strValueOf = String.valueOf(MiniRecNative.b(MiniRecNative.getBootSystem() == 1 ? 2 : 1));
            return b(strValueOf);
        } catch (Throwable th4) {
            a(th4);
            return b(strValueOf);
        }
    }

    public static String x() {
        String strB = "";
        if (p != null) {
            try {
                strB = b(p.getHardwareVersion());
                if (!TextUtils.isEmpty(strB)) {
                    return strB;
                }
            } catch (Throwable th) {
                a(th);
            }
        }
        return b(strB);
    }

    public static String y() {
        String strB = "";
        if (p != null) {
            try {
                strB = b(p.getSoftwareVersion());
                if (!TextUtils.isEmpty(strB)) {
                    return strB;
                }
            } catch (Throwable th) {
                a(th);
            }
        }
        return b(strB);
    }

    public static String z() {
        String strB = "";
        if (p != null) {
            try {
                strB = b(String.valueOf(p.getSoftwareVersionCode()));
                if (!TextUtils.isEmpty(strB)) {
                    return strB;
                }
            } catch (Throwable th) {
                a(th);
            }
        }
        return b(strB);
    }

    public static String A() {
        if (o != null) {
            try {
                return b(o.getMcuHardwareVersion());
            } catch (Throwable th) {
                a(th);
            }
        }
        return b("");
    }

    public static String B() {
        String strB = "";
        if (o != null) {
            try {
                strB = b(o.getMcuSoftwareVersion());
                if (!TextUtils.isEmpty(strB)) {
                    return strB;
                }
            } catch (Throwable th) {
                a(th);
            }
        }
        return b(strB);
    }

    public static String C() {
        if (o != null) {
            try {
                return b(o.getMpuHardwareVersion());
            } catch (Throwable th) {
                a(th);
            }
        }
        return b("");
    }

    public static String D() {
        String strB = "";
        if (o != null) {
            try {
                strB = b(o.getMpuSoftwareVersion());
                if (!TextUtils.isEmpty(strB)) {
                    return strB;
                }
            } catch (Throwable th) {
                a(th);
            }
        }
        return b(strB);
    }

    public static String E() {
        String str = "";
        try {
            str = ECarXAPIBase.VERSION;
        } catch (Throwable th) {
            a(th);
        }
        return b(str);
    }

    public static String F() {
        int i2 = 0;
        try {
            i2 = ECarXAPIBase.VERSION_INT;
        } catch (Throwable th) {
            a(th);
        }
        return b(String.valueOf(i2));
    }

    public static String G() {
        String str = "";
        try {
            str = AdaptAPI.VERSION;
        } catch (Throwable th) {
            a(th);
        }
        return b(str);
    }

    public static String H() {
        int i2 = 0;
        try {
            i2 = AdaptAPI.VERSION_INT;
        } catch (Throwable th) {
            a(th);
        }
        return b(String.valueOf(i2));
    }

    public static String I() {
        String string = "";
        try {
            string = AppPlugins.a().getPackageManager().getApplicationInfo("ecarx.naviservice", 128).metaData.getString("com.ecarx.config.BuildInfo.IHUPLATFORM_MQTT", "");
        } catch (Throwable th) {
            a(th);
        }
        return b(string);
    }

    @SuppressLint({"NewApi"})
    public static List<AppInfoEntity> J() {
        ArrayList arrayList = new ArrayList();
        for (PackageInfo packageInfo : AppPlugins.a().getPackageManager().getInstalledPackages(0)) {
            if (packageInfo != null && (packageInfo.applicationInfo.flags & 1) != 0) {
                AppInfoEntity appInfoEntity = new AppInfoEntity();
                appInfoEntity.setPkgName(packageInfo.packageName);
                appInfoEntity.setVersionName(packageInfo.versionName);
                if (Build.VERSION.SDK_INT >= 28) {
                    appInfoEntity.setVersionCode(packageInfo.getLongVersionCode());
                } else {
                    appInfoEntity.setVersionCode(packageInfo.versionCode);
                }
                arrayList.add(appInfoEntity);
            }
        }
        Collections.sort(arrayList, new Comparator() { // from class: com.ecarx.config_plugin.utils.impl.SysApiImplUtils.1
            @Override // java.util.Comparator
            public int compare(Object obj, Object obj2) {
                return ((AppInfoEntity) obj).getPkgName().compareToIgnoreCase(((AppInfoEntity) obj2).getPkgName()) < 0 ? -1 : 1;
            }
        });
        return arrayList;
    }

    private static String b(String str) {
        return (str == null || StringUtils.b(str.trim()) || str.equalsIgnoreCase(TBoxManager.b)) ? "" : str.trim();
    }

    private static void a(Throwable th) {
        AppPlugins.a(SysApiImplUtils.class.getName(), th);
    }

    public static boolean a(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            cls.getMethod("set", String.class, String.class).invoke(cls, str, str2);
            return true;
        } catch (Exception e2) {
            AppPlugins.a(SysApiImplUtils.class.getName(), e2);
            return false;
        }
    }

    public static String a(String str) {
        return n.get(str);
    }
}
