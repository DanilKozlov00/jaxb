package ecarx.app;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Process;
import android.os.ServiceManager;
import android.os.UserHandle;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class ContextHelper {
    public static final String a = "ecarx_bluetooth_service";
    public static final String b = "ecarx_audio";
    public static final String c = "ecarx_audio_policy";
    public static final String d = "ecarx_login_service";
    public static final String e = "ecarx_car_signal";
    public static final String f = "ecarx_tbox_service";
    public static final String g = "ecarx_canbus_service";
    public static final String h = "ecarx_canbus_component_service";
    public static final String i = "ecarx_stt_service";
    public static final String j = "ecarx_tts_service";
    public static final String k = "ecarx_download_service";
    public static final String l = "ecarx_phone_state";
    public static final String m = "ecarx_air_conditioner_service";
    public static final String n = "ecarx_diagnosis_service";
    public static final String o = "ecarx_carplay_service";
    public static final String p = "ecarx_iap2_service";
    public static final String q = "ecarx_voice_service";
    public static final String r = "ecarx_navi_service";
    public static final String s = "ecarx_dvr_service";
    private static final String t = "ContextHelper";
    private Context u;
    private File v;
    private final Object w = new Object();

    public ContextHelper(Context context) {
        this.u = context;
    }

    public static IBinder a(String str) {
        return ServiceManager.getService(str);
    }

    public static boolean a(Context context, Intent intent, ServiceConnection serviceConnection, int i2) {
        return context.bindServiceAsUser(intent, serviceConnection, i2, UserHandle.CURRENT);
    }

    public static void a(Context context, Intent intent) {
        context.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public static void a(Context context, Intent intent, String str) {
        context.sendBroadcastAsUser(intent, UserHandle.ALL, str);
    }

    public static final void a(boolean z) {
        Process.setCanSelfBackground(z);
    }
}
