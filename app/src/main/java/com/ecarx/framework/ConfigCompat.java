package com.ecarx.framework;

import android.text.TextUtils;
import android.util.Log;
import com.ecarx.sdk.device.DeviceAPI;
import com.ecarx.sdk.pki.EnvType;
import com.ecarx.sdk.pki.PKIAPI;

/* JADX INFO: loaded from: classes.dex */
public class ConfigCompat {
    private static DeviceAPI a;

    private ConfigCompat() {
        throw new RuntimeException("ConfigCompat is a util can not instance");
    }

    public static void a() {
        a = DeviceAPI.get(AppPlugins.a());
    }

    private static String a(String str) {
        return TextUtils.isEmpty(str) ? "" : str;
    }

    public static String b() {
        try {
            if (a != null) {
                return a.getIHUID();
            }
        } catch (Exception e) {
            Log.e("ConfigCompat", "sDeviceAPI getIHUID error" + e.getMessage());
        }
        return "";
    }

    public static String c() {
        try {
            EnvType envType = PKIAPI.getInstance().getEnvType();
            return envType == null ? "production" : envType.getValue();
        } catch (Exception e) {
            return "production";
        }
    }

    public static String d() {
        if (a == null) {
            return "";
        }
        try {
            return a(a.getSupplierCode()) + "_" + a(a.getProjectCode()) + "_" + a(a.getVehicleType());
        } catch (Exception e) {
            return "";
        }
    }
}
