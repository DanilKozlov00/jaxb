package com.tencent.bugly.crashreport.common.info;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import com.tencent.bugly.proguard.an;
import com.tencent.bugly.proguard.aq;
import ecarx.content.IntentHelper;
import java.io.File;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class b {
    private static final String[] a = {"/su", "/su/bin/su", "/sbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/data/local/su", "/system/xbin/su", "/system/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/system/bin/cufsdosck", "/system/xbin/cufsdosck", "/system/bin/cufsmgr", "/system/xbin/cufsmgr", "/system/bin/cufaevdd", "/system/xbin/cufaevdd", "/system/bin/conbb", "/system/xbin/conbb"};
    private static final String[] b = {"com.ami.duosupdater.ui", "com.ami.launchmetro", "com.ami.syncduosservices", "com.bluestacks.home", "com.bluestacks.windowsfilemanager", "com.bluestacks.settings", "com.bluestacks.bluestackslocationprovider", "com.bluestacks.appsettings", "com.bluestacks.bstfolder", "com.bluestacks.BstCommandProcessor", "com.bluestacks.s2p", "com.bluestacks.setup", "com.kaopu001.tiantianserver", "com.kpzs.helpercenter", "com.kaopu001.tiantianime", "com.android.development_settings", "com.android.development", "com.android.customlocale2", "com.genymotion.superuser", "com.genymotion.clipboardproxy", "com.uc.xxzs.keyboard", "com.uc.xxzs", "com.blue.huang17.agent", "com.blue.huang17.launcher", "com.blue.huang17.ime", "com.microvirt.guide", "com.microvirt.market", "com.microvirt.memuime", "cn.itools.vm.launcher", "cn.itools.vm.proxy", "cn.itools.vm.softkeyboard", "cn.itools.avdmarket", "com.syd.IME", "com.bignox.app.store.hd", "com.bignox.launcher", "com.bignox.app.phone", "com.bignox.app.noxservice", "com.android.noxpush", "com.haimawan.push", "me.haima.helpcenter", "com.windroy.launcher", "com.windroy.superuser", "com.windroy.launcher", "com.windroy.ime", "com.android.flysilkworm", "com.android.emu.inputservice", "com.tiantian.ime", "com.microvirt.launcher", "me.le8.androidassist", "com.vphone.helper", "com.vphone.launcher", "com.duoyi.giftcenter.giftcenter"};
    private static final String[] c = {"/sys/devices/system/cpu/cpu0/cpufreq/scaling_cur_freq", "/system/lib/libc_malloc_debug_qemu.so", "/sys/qemu_trace", "/system/bin/qemu-props", "/dev/socket/qemud", "/dev/qemu_pipe", "/dev/socket/baseband_genyd", "/dev/socket/genyd"};
    private static String d = null;
    private static String e = null;

    public static String a() {
        try {
            return Build.MODEL;
        } catch (Throwable th) {
            if (!an.a(th)) {
                th.printStackTrace();
            }
            return "fail";
        }
    }

    public static String b() {
        try {
            return Build.VERSION.RELEASE;
        } catch (Throwable th) {
            if (!an.a(th)) {
                th.printStackTrace();
            }
            return "fail";
        }
    }

    public static int c() {
        try {
            return Build.VERSION.SDK_INT;
        } catch (Throwable th) {
            if (!an.a(th)) {
                th.printStackTrace();
            }
            return -1;
        }
    }

    public static String a(Context context) {
        return IntentHelper.bB;
    }

    public static String b(Context context) {
        return IntentHelper.bB;
    }

    public static String c(Context context) {
        if (context == null) {
            return "fail";
        }
        try {
            String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
            if (string == null) {
                return IntentHelper.bB;
            }
            return string.toLowerCase();
        } catch (Throwable th) {
            if (an.a(th)) {
                return "fail";
            }
            an.a("Failed to get Android ID.", new Object[0]);
            return "fail";
        }
    }

    public static String d(Context context) {
        return IntentHelper.bB;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static String e(Context context) {
        String simSerialNumber;
        if (context == null) {
            return "fail";
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null) {
                simSerialNumber = "fail";
            } else {
                simSerialNumber = telephonyManager.getSimSerialNumber();
                if (simSerialNumber == null) {
                    simSerialNumber = IntentHelper.bB;
                }
            }
        } catch (Throwable th) {
            simSerialNumber = "fail";
            an.a("Failed to get SIM serial number.", new Object[0]);
        }
        return simSerialNumber;
    }

    public static String d() {
        try {
            return Build.SERIAL;
        } catch (Throwable th) {
            an.a("Failed to get hardware serial number.", new Object[0]);
            return "fail";
        }
    }

    public static boolean e() {
        try {
        } catch (Throwable th) {
            if (!an.a(th)) {
                th.printStackTrace();
            }
        }
        if (Environment.getExternalStorageState().equals("mounted")) {
            return true;
        }
        return false;
    }

    public static String a(Context context, boolean z) {
        String property = null;
        if (z) {
            try {
                String strB = aq.b(context, "ro.product.cpu.abilist");
                if (aq.a(strB) || strB.equals("fail")) {
                    strB = aq.b(context, "ro.product.cpu.abi");
                }
                if (!aq.a(strB) && !strB.equals("fail")) {
                    an.b(b.class, "ABI list: " + strB, new Object[0]);
                    property = strB.split(",")[0];
                }
            } catch (Throwable th) {
                if (!an.a(th)) {
                    th.printStackTrace();
                }
                return "fail";
            }
        }
        if (property == null) {
            property = System.getProperty("os.arch");
        }
        return "" + property;
    }

    public static long f() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
        } catch (Throwable th) {
            if (an.a(th)) {
                return -1L;
            }
            th.printStackTrace();
            return -1L;
        }
    }

    public static long g() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
        } catch (Throwable th) {
            if (an.a(th)) {
                return -1L;
            }
            th.printStackTrace();
            return -1L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x00b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static long h() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.crashreport.common.info.b.h():long");
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0151 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0156 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static long i() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 382
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.crashreport.common.info.b.i():long");
    }

    public static long j() {
        if (!e()) {
            return 0L;
        }
        try {
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            int blockSize = statFs.getBlockSize();
            return ((long) blockSize) * ((long) statFs.getBlockCount());
        } catch (Throwable th) {
            if (!an.a(th)) {
                th.printStackTrace();
            }
            return -2L;
        }
    }

    public static long k() {
        if (!e()) {
            return 0L;
        }
        try {
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            int blockSize = statFs.getBlockSize();
            return ((long) blockSize) * ((long) statFs.getAvailableBlocks());
        } catch (Throwable th) {
            if (!an.a(th)) {
                th.printStackTrace();
            }
            return -2L;
        }
    }

    public static String l() {
        try {
            return Locale.getDefault().getCountry();
        } catch (Throwable th) {
            if (an.a(th)) {
                return "fail";
            }
            th.printStackTrace();
            return "fail";
        }
    }

    public static String m() {
        try {
            return Build.BRAND;
        } catch (Throwable th) {
            if (an.a(th)) {
                return "fail";
            }
            th.printStackTrace();
            return "fail";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String f(android.content.Context r4) {
        /*
            java.lang.String r1 = "unknown"
            java.lang.String r0 = "connectivity"
            java.lang.Object r0 = r4.getSystemService(r0)     // Catch: java.lang.Exception -> L90
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0     // Catch: java.lang.Exception -> L90
            android.net.NetworkInfo r0 = r0.getActiveNetworkInfo()     // Catch: java.lang.Exception -> L90
            if (r0 != 0) goto L14
            r1 = 0
        L13:
            return r1
        L14:
            int r2 = r0.getType()     // Catch: java.lang.Exception -> L90
            r3 = 1
            if (r2 != r3) goto L20
            java.lang.String r0 = "WIFI"
        L1e:
            r1 = r0
            goto L13
        L20:
            int r0 = r0.getType()     // Catch: java.lang.Exception -> L90
            if (r0 != 0) goto L9c
            java.lang.String r0 = "phone"
            java.lang.Object r0 = r4.getSystemService(r0)     // Catch: java.lang.Exception -> L90
            android.telephony.TelephonyManager r0 = (android.telephony.TelephonyManager) r0     // Catch: java.lang.Exception -> L90
            if (r0 == 0) goto L9c
            int r0 = r0.getNetworkType()     // Catch: java.lang.Exception -> L90
            switch(r0) {
                case 1: goto L54;
                case 2: goto L58;
                case 3: goto L5c;
                case 4: goto L6c;
                case 5: goto L70;
                case 6: goto L74;
                case 7: goto L78;
                case 8: goto L60;
                case 9: goto L64;
                case 10: goto L68;
                case 11: goto L7c;
                case 12: goto L80;
                case 13: goto L84;
                case 14: goto L88;
                case 15: goto L8c;
                default: goto L38;
            }     // Catch: java.lang.Exception -> L90
        L38:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L90
            r2.<init>()     // Catch: java.lang.Exception -> L90
            java.lang.String r3 = "MOBILE("
            java.lang.StringBuilder r2 = r2.append(r3)     // Catch: java.lang.Exception -> L90
            java.lang.StringBuilder r0 = r2.append(r0)     // Catch: java.lang.Exception -> L90
            java.lang.String r2 = ")"
            java.lang.StringBuilder r0 = r0.append(r2)     // Catch: java.lang.Exception -> L90
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L90
            goto L1e
        L54:
            java.lang.String r0 = "GPRS"
            goto L1e
        L58:
            java.lang.String r0 = "EDGE"
            goto L1e
        L5c:
            java.lang.String r0 = "UMTS"
            goto L1e
        L60:
            java.lang.String r0 = "HSDPA"
            goto L1e
        L64:
            java.lang.String r0 = "HSUPA"
            goto L1e
        L68:
            java.lang.String r0 = "HSPA"
            goto L1e
        L6c:
            java.lang.String r0 = "CDMA"
            goto L1e
        L70:
            java.lang.String r0 = "EVDO_0"
            goto L1e
        L74:
            java.lang.String r0 = "EVDO_A"
            goto L1e
        L78:
            java.lang.String r0 = "1xRTT"
            goto L1e
        L7c:
            java.lang.String r0 = "iDen"
            goto L1e
        L80:
            java.lang.String r0 = "EVDO_B"
            goto L1e
        L84:
            java.lang.String r0 = "LTE"
            goto L1e
        L88:
            java.lang.String r0 = "eHRPD"
            goto L1e
        L8c:
            java.lang.String r0 = "HSPA+"
            goto L1e
        L90:
            r0 = move-exception
            boolean r2 = com.tencent.bugly.proguard.an.a(r0)
            if (r2 != 0) goto L13
            r0.printStackTrace()
            goto L13
        L9c:
            r0 = r1
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.crashreport.common.info.b.f(android.content.Context):java.lang.String");
    }

    public static String g(Context context) throws Throwable {
        String strB = aq.b(context, "ro.miui.ui.version.name");
        if (!aq.a(strB) && !strB.equals("fail")) {
            return "XiaoMi/MIUI/" + strB;
        }
        String strB2 = aq.b(context, "ro.build.version.emui");
        if (!aq.a(strB2) && !strB2.equals("fail")) {
            return "HuaWei/EMOTION/" + strB2;
        }
        String strB3 = aq.b(context, "ro.lenovo.series");
        if (!aq.a(strB3) && !strB3.equals("fail")) {
            return "Lenovo/VIBE/" + aq.b(context, "ro.build.version.incremental");
        }
        String strB4 = aq.b(context, "ro.build.nubia.rom.name");
        if (!aq.a(strB4) && !strB4.equals("fail")) {
            return "Zte/NUBIA/" + strB4 + "_" + aq.b(context, "ro.build.nubia.rom.code");
        }
        String strB5 = aq.b(context, "ro.meizu.product.model");
        if (!aq.a(strB5) && !strB5.equals("fail")) {
            return "Meizu/FLYME/" + aq.b(context, "ro.build.display.id");
        }
        String strB6 = aq.b(context, "ro.build.version.opporom");
        if (!aq.a(strB6) && !strB6.equals("fail")) {
            return "Oppo/COLOROS/" + strB6;
        }
        String strB7 = aq.b(context, "ro.vivo.os.build.display.id");
        if (!aq.a(strB7) && !strB7.equals("fail")) {
            return "vivo/FUNTOUCH/" + strB7;
        }
        String strB8 = aq.b(context, "ro.aa.romver");
        if (!aq.a(strB8) && !strB8.equals("fail")) {
            return "htc/" + strB8 + "/" + aq.b(context, "ro.build.description");
        }
        String strB9 = aq.b(context, "ro.lewa.version");
        if (!aq.a(strB9) && !strB9.equals("fail")) {
            return "tcl/" + strB9 + "/" + aq.b(context, "ro.build.display.id");
        }
        String strB10 = aq.b(context, "ro.gn.gnromvernumber");
        if (!aq.a(strB10) && !strB10.equals("fail")) {
            return "amigo/" + strB10 + "/" + aq.b(context, "ro.build.display.id");
        }
        String strB11 = aq.b(context, "ro.build.tyd.kbstyle_version");
        if (!aq.a(strB11) && !strB11.equals("fail")) {
            return "dido/" + strB11;
        }
        return aq.b(context, "ro.build.fingerprint") + "/" + aq.b(context, "ro.build.rom.id");
    }

    public static String h(Context context) {
        return aq.b(context, "ro.board.platform");
    }

    public static boolean n() {
        boolean z;
        String[] strArr = a;
        int length = strArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                z = false;
                break;
            }
            if (new File(strArr[i]).exists()) {
                z = true;
                break;
            }
            i++;
        }
        return (Build.TAGS != null && Build.TAGS.contains("test-keys")) || z;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0070 A[Catch: all -> 0x00b4, Throwable -> 0x00c8, TRY_LEAVE, TryCatch #2 {all -> 0x00b4, blocks: (B:11:0x002e, B:13:0x0042, B:19:0x005c, B:21:0x0070), top: B:65:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x008c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0099 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String o() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.crashreport.common.info.b.o():java.lang.String");
    }

    public static String i(Context context) throws Throwable {
        StringBuilder sb = new StringBuilder();
        String strB = aq.b(context, "ro.genymotion.version");
        if (strB != null) {
            sb.append("ro.genymotion.version");
            sb.append("|");
            sb.append(strB);
            sb.append("\n");
        }
        String strB2 = aq.b(context, "androVM.vbox_dpi");
        if (strB2 != null) {
            sb.append("androVM.vbox_dpi");
            sb.append("|");
            sb.append(strB2);
            sb.append("\n");
        }
        String strB3 = aq.b(context, "qemu.sf.fake_camera");
        if (strB3 != null) {
            sb.append("qemu.sf.fake_camera");
            sb.append("|");
            sb.append(strB3);
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String j(android.content.Context r5) throws java.lang.Throwable {
        /*
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r0 = com.tencent.bugly.crashreport.common.info.b.d
            if (r0 != 0) goto L12
            java.lang.String r0 = "ro.secure"
            java.lang.String r0 = com.tencent.bugly.proguard.aq.b(r5, r0)
            com.tencent.bugly.crashreport.common.info.b.d = r0
        L12:
            java.lang.String r0 = com.tencent.bugly.crashreport.common.info.b.d
            if (r0 == 0) goto L2d
            java.lang.String r0 = "ro.secure"
            r3.append(r0)
            java.lang.String r0 = "|"
            r3.append(r0)
            java.lang.String r0 = com.tencent.bugly.crashreport.common.info.b.d
            r3.append(r0)
            java.lang.String r0 = "\n"
            r3.append(r0)
        L2d:
            java.lang.String r0 = com.tencent.bugly.crashreport.common.info.b.e
            if (r0 != 0) goto L3a
            java.lang.String r0 = "ro.debuggable"
            java.lang.String r0 = com.tencent.bugly.proguard.aq.b(r5, r0)
            com.tencent.bugly.crashreport.common.info.b.e = r0
        L3a:
            java.lang.String r0 = com.tencent.bugly.crashreport.common.info.b.e
            if (r0 == 0) goto L55
            java.lang.String r0 = "ro.debuggable"
            r3.append(r0)
            java.lang.String r0 = "|"
            r3.append(r0)
            java.lang.String r0 = com.tencent.bugly.crashreport.common.info.b.e
            r3.append(r0)
            java.lang.String r0 = "\n"
            r3.append(r0)
        L55:
            r2 = 0
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> La1 java.lang.Throwable -> Lb5
            java.io.FileReader r0 = new java.io.FileReader     // Catch: java.lang.Throwable -> La1 java.lang.Throwable -> Lb5
            java.lang.String r4 = "/proc/self/status"
            r0.<init>(r4)     // Catch: java.lang.Throwable -> La1 java.lang.Throwable -> Lb5
            r1.<init>(r0)     // Catch: java.lang.Throwable -> La1 java.lang.Throwable -> Lb5
        L63:
            java.lang.String r0 = r1.readLine()     // Catch: java.lang.Throwable -> Lc2 java.lang.Throwable -> Lc4
            if (r0 == 0) goto L72
            java.lang.String r2 = "TracerPid:"
            boolean r2 = r0.startsWith(r2)     // Catch: java.lang.Throwable -> Lc2 java.lang.Throwable -> Lc4
            if (r2 == 0) goto L63
        L72:
            if (r0 == 0) goto L92
            java.lang.String r2 = "TracerPid:"
            int r2 = r2.length()     // Catch: java.lang.Throwable -> Lc2 java.lang.Throwable -> Lc4
            java.lang.String r0 = r0.substring(r2)     // Catch: java.lang.Throwable -> Lc2 java.lang.Throwable -> Lc4
            java.lang.String r0 = r0.trim()     // Catch: java.lang.Throwable -> Lc2 java.lang.Throwable -> Lc4
            java.lang.String r2 = "tracer_pid"
            r3.append(r2)     // Catch: java.lang.Throwable -> Lc2 java.lang.Throwable -> Lc4
            java.lang.String r2 = "|"
            r3.append(r2)     // Catch: java.lang.Throwable -> Lc2 java.lang.Throwable -> Lc4
            r3.append(r0)     // Catch: java.lang.Throwable -> Lc2 java.lang.Throwable -> Lc4
        L92:
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> Lc2 java.lang.Throwable -> Lc4
            if (r1 == 0) goto L9b
            r1.close()     // Catch: java.io.IOException -> L9c
        L9b:
            return r0
        L9c:
            r1 = move-exception
            com.tencent.bugly.proguard.an.a(r1)
            goto L9b
        La1:
            r0 = move-exception
            r1 = r2
        La3:
            com.tencent.bugly.proguard.an.a(r0)     // Catch: java.lang.Throwable -> Lc2
            if (r1 == 0) goto Lab
            r1.close()     // Catch: java.io.IOException -> Lb0
        Lab:
            java.lang.String r0 = r3.toString()
            goto L9b
        Lb0:
            r0 = move-exception
            com.tencent.bugly.proguard.an.a(r0)
            goto Lab
        Lb5:
            r0 = move-exception
            r1 = r2
        Lb7:
            if (r1 == 0) goto Lbc
            r1.close()     // Catch: java.io.IOException -> Lbd
        Lbc:
            throw r0
        Lbd:
            r1 = move-exception
            com.tencent.bugly.proguard.an.a(r1)
            goto Lbc
        Lc2:
            r0 = move-exception
            goto Lb7
        Lc4:
            r0 = move-exception
            goto La3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.crashreport.common.info.b.j(android.content.Context):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e A[Catch: all -> 0x00db, Throwable -> 0x00ed, TRY_LEAVE, TryCatch #13 {all -> 0x00db, Throwable -> 0x00ed, blocks: (B:11:0x003a, B:13:0x004e), top: B:75:0x003a }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0088 A[Catch: all -> 0x00e3, Throwable -> 0x00f0, TRY_LEAVE, TryCatch #12 {Throwable -> 0x00f0, all -> 0x00e3, blocks: (B:19:0x0074, B:21:0x0088), top: B:77:0x0074 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00af A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ce A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0074 A[EXC_TOP_SPLITTER, PHI: r1
  0x0074: PHI (r1v2 java.io.BufferedReader) = (r1v1 java.io.BufferedReader), (r1v7 java.io.BufferedReader) binds: [B:12:0x004c, B:18:0x0073] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String k(android.content.Context r5) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 245
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.crashreport.common.info.b.k(android.content.Context):java.lang.String");
    }

    public static String l(Context context) throws Throwable {
        StringBuilder sb = new StringBuilder();
        String strB = aq.b(context, "gsm.sim.state");
        if (strB != null) {
            sb.append("gsm.sim.state");
            sb.append("|");
            sb.append(strB);
        }
        sb.append("\n");
        String strB2 = aq.b(context, "gsm.sim.state2");
        if (strB2 != null) {
            sb.append("gsm.sim.state2");
            sb.append("|");
            sb.append(strB2);
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0053 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static long m(android.content.Context r8) throws java.lang.Throwable {
        /*
            r0 = 0
            r2 = 0
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L39 java.lang.Throwable -> L4f
            java.io.FileReader r3 = new java.io.FileReader     // Catch: java.lang.Throwable -> L39 java.lang.Throwable -> L4f
            java.lang.String r4 = "/proc/uptime"
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L39 java.lang.Throwable -> L4f
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L39 java.lang.Throwable -> L4f
            java.lang.String r2 = r1.readLine()     // Catch: java.lang.Throwable -> L5c java.lang.Throwable -> L5e
            if (r2 == 0) goto L2d
            java.lang.String r3 = " "
            java.lang.String[] r2 = r2.split(r3)     // Catch: java.lang.Throwable -> L5c java.lang.Throwable -> L5e
            r3 = 0
            r2 = r2[r3]     // Catch: java.lang.Throwable -> L5c java.lang.Throwable -> L5e
            long r4 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L5c java.lang.Throwable -> L5e
            r6 = 1000(0x3e8, double:4.94E-321)
            long r4 = r4 / r6
            float r3 = (float) r4     // Catch: java.lang.Throwable -> L5c java.lang.Throwable -> L5e
            float r0 = java.lang.Float.parseFloat(r2)     // Catch: java.lang.Throwable -> L5c java.lang.Throwable -> L5e
            float r0 = r3 - r0
        L2d:
            if (r1 == 0) goto L32
            r1.close()     // Catch: java.io.IOException -> L34
        L32:
            long r0 = (long) r0
            return r0
        L34:
            r1 = move-exception
            com.tencent.bugly.proguard.an.a(r1)
            goto L32
        L39:
            r1 = move-exception
            r1 = r2
        L3b:
            java.lang.String r2 = "Failed to get boot time of device."
            r3 = 0
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L5c
            com.tencent.bugly.proguard.an.a(r2, r3)     // Catch: java.lang.Throwable -> L5c
            if (r1 == 0) goto L32
            r1.close()     // Catch: java.io.IOException -> L4a
            goto L32
        L4a:
            r1 = move-exception
            com.tencent.bugly.proguard.an.a(r1)
            goto L32
        L4f:
            r0 = move-exception
            r1 = r2
        L51:
            if (r1 == 0) goto L56
            r1.close()     // Catch: java.io.IOException -> L57
        L56:
            throw r0
        L57:
            r1 = move-exception
            com.tencent.bugly.proguard.an.a(r1)
            goto L56
        L5c:
            r0 = move-exception
            goto L51
        L5e:
            r2 = move-exception
            goto L3b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.crashreport.common.info.b.m(android.content.Context):long");
    }

    public static boolean n(Context context) {
        return (o(context) == null && p() == null) ? false : true;
    }

    public static String o(Context context) {
        PackageManager packageManager = context.getPackageManager();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < b.length; i++) {
            try {
                packageManager.getPackageInfo(b[i], 1);
                arrayList.add(Integer.valueOf(i));
            } catch (PackageManager.NameNotFoundException e2) {
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList.toString();
    }

    public static String p() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < c.length; i++) {
            if (0 == i) {
                if (!new File(c[i]).exists()) {
                    arrayList.add(Integer.valueOf(i));
                }
            } else if (new File(c[i]).exists()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList.toString();
    }

    public static boolean p(Context context) {
        return (((q(context) | r()) | s()) | q()) > 0;
    }

    public static int q() {
        try {
            Method method = Class.forName("android.app.ActivityManagerNative").getMethod("getDefault", new Class[0]);
            method.setAccessible(true);
            return method.invoke(null, new Object[0]).getClass().getName().startsWith("$Proxy") ? 256 : 0;
        } catch (Exception e2) {
            return 256;
        }
    }

    public static int q(Context context) {
        int i = 0;
        PackageManager packageManager = context.getPackageManager();
        try {
            packageManager.getInstallerPackageName("de.robv.android.xposed.installer");
            i = 1;
        } catch (Exception e2) {
        }
        try {
            packageManager.getInstallerPackageName("com.saurik.substrate");
            return i | 2;
        } catch (Exception e3) {
            return i;
        }
    }

    public static int r() {
        try {
            throw new Exception("detect hook");
        } catch (Exception e2) {
            StackTraceElement[] stackTrace = e2.getStackTrace();
            int i = 0;
            int i2 = 0;
            for (StackTraceElement stackTraceElement : stackTrace) {
                if (stackTraceElement.getClassName().equals("de.robv.android.xposed.XposedBridge") && stackTraceElement.getMethodName().equals("main")) {
                    i |= 4;
                }
                if (stackTraceElement.getClassName().equals("de.robv.android.xposed.XposedBridge") && stackTraceElement.getMethodName().equals("handleHookedMethod")) {
                    i |= 8;
                }
                if (stackTraceElement.getClassName().equals("com.saurik.substrate.MS$2") && stackTraceElement.getMethodName().equals("invoked")) {
                    i |= 16;
                }
                if (stackTraceElement.getClassName().equals("com.android.internal.os.ZygoteInit") && (i2 = i2 + 1) == 2) {
                    i |= 32;
                }
            }
            return i;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int s() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.crashreport.common.info.b.s():int");
    }
}
