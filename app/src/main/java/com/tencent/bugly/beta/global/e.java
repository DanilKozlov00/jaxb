package com.tencent.bugly.beta.global;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.util.DisplayMetrics;
import com.tencent.bugly.beta.UpgradeInfo;
import com.tencent.bugly.beta.download.DownloadListener;
import com.tencent.bugly.beta.interfaces.BetaPatchListener;
import com.tencent.bugly.beta.ui.UILifecycleListener;
import com.tencent.bugly.beta.upgrade.BetaUploadStrategy;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class e {
    public SharedPreferences A;
    public DisplayMetrics B;
    public BetaUploadStrategy F;
    public File G;
    public File H;
    public File I;
    public BetaPatchListener W;
    public boolean ad;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public UILifecycleListener<UpgradeInfo> k;
    public File l;
    public int o;
    public com.tencent.bugly.beta.download.b p;
    public DownloadListener q;
    public File r;
    public Context s;
    public File t;
    public String u;
    public String v;
    public PackageInfo z;
    public static int a = 0;
    public static e E = new e();
    public long b = 3000;
    public long c = 0;
    public boolean d = true;
    public boolean e = true;
    public final List<Class<? extends Activity>> m = new ArrayList();
    public final List<Class<? extends Activity>> n = new ArrayList();
    public int w = Integer.MIN_VALUE;
    public String x = "";
    public String y = "";
    public boolean C = true;
    public boolean D = false;
    public String J = "";
    public String K = "";
    public String L = "";
    public String M = "";
    public boolean N = false;
    public int O = 0;
    public String P = "";
    public boolean Q = false;
    public boolean R = true;
    public boolean S = false;
    public boolean T = false;
    public boolean U = true;
    public boolean V = true;
    public boolean X = false;
    public boolean Y = true;
    public boolean Z = false;
    public final List<String> aa = new ArrayList();
    public boolean ab = false;
    public boolean ac = false;
    public int ae = 1;

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a1 A[Catch: all -> 0x01cb, TryCatch #2 {, blocks: (B:4:0x0003, B:5:0x0011, B:7:0x0025, B:8:0x002b, B:10:0x0033, B:11:0x0039, B:13:0x004d, B:14:0x0058, B:16:0x006a, B:18:0x0070, B:19:0x0079, B:21:0x0099, B:66:0x01ce, B:24:0x00c4, B:28:0x00d4, B:30:0x00e1, B:32:0x00e9, B:34:0x00f1, B:36:0x00f9, B:47:0x0147, B:49:0x0190, B:50:0x0197, B:52:0x019d, B:53:0x01a5, B:55:0x01b6, B:38:0x0101, B:40:0x011b, B:42:0x0123, B:44:0x0127, B:46:0x012f, B:69:0x0210, B:71:0x0216, B:23:0x00a1, B:59:0x01c0, B:61:0x01c6), top: B:77:0x0003, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0101 A[Catch: all -> 0x01cb, Exception -> 0x020f, TryCatch #0 {Exception -> 0x020f, blocks: (B:28:0x00d4, B:30:0x00e1, B:32:0x00e9, B:34:0x00f1, B:36:0x00f9, B:38:0x0101, B:40:0x011b, B:42:0x0123, B:44:0x0127, B:46:0x012f), top: B:73:0x00d4, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0147 A[Catch: all -> 0x01cb, TRY_ENTER, TryCatch #2 {, blocks: (B:4:0x0003, B:5:0x0011, B:7:0x0025, B:8:0x002b, B:10:0x0033, B:11:0x0039, B:13:0x004d, B:14:0x0058, B:16:0x006a, B:18:0x0070, B:19:0x0079, B:21:0x0099, B:66:0x01ce, B:24:0x00c4, B:28:0x00d4, B:30:0x00e1, B:32:0x00e9, B:34:0x00f1, B:36:0x00f9, B:47:0x0147, B:49:0x0190, B:50:0x0197, B:52:0x019d, B:53:0x01a5, B:55:0x01b6, B:38:0x0101, B:40:0x011b, B:42:0x0123, B:44:0x0127, B:46:0x012f, B:69:0x0210, B:71:0x0216, B:23:0x00a1, B:59:0x01c0, B:61:0x01c6), top: B:77:0x0003, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0190 A[Catch: all -> 0x01cb, TryCatch #2 {, blocks: (B:4:0x0003, B:5:0x0011, B:7:0x0025, B:8:0x002b, B:10:0x0033, B:11:0x0039, B:13:0x004d, B:14:0x0058, B:16:0x006a, B:18:0x0070, B:19:0x0079, B:21:0x0099, B:66:0x01ce, B:24:0x00c4, B:28:0x00d4, B:30:0x00e1, B:32:0x00e9, B:34:0x00f1, B:36:0x00f9, B:47:0x0147, B:49:0x0190, B:50:0x0197, B:52:0x019d, B:53:0x01a5, B:55:0x01b6, B:38:0x0101, B:40:0x011b, B:42:0x0123, B:44:0x0127, B:46:0x012f, B:69:0x0210, B:71:0x0216, B:23:0x00a1, B:59:0x01c0, B:61:0x01c6), top: B:77:0x0003, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x019d A[Catch: all -> 0x01cb, TryCatch #2 {, blocks: (B:4:0x0003, B:5:0x0011, B:7:0x0025, B:8:0x002b, B:10:0x0033, B:11:0x0039, B:13:0x004d, B:14:0x0058, B:16:0x006a, B:18:0x0070, B:19:0x0079, B:21:0x0099, B:66:0x01ce, B:24:0x00c4, B:28:0x00d4, B:30:0x00e1, B:32:0x00e9, B:34:0x00f1, B:36:0x00f9, B:47:0x0147, B:49:0x0190, B:50:0x0197, B:52:0x019d, B:53:0x01a5, B:55:0x01b6, B:38:0x0101, B:40:0x011b, B:42:0x0123, B:44:0x0127, B:46:0x012f, B:69:0x0210, B:71:0x0216, B:23:0x00a1, B:59:0x01c0, B:61:0x01c6), top: B:77:0x0003, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01b6 A[Catch: all -> 0x01cb, TRY_LEAVE, TryCatch #2 {, blocks: (B:4:0x0003, B:5:0x0011, B:7:0x0025, B:8:0x002b, B:10:0x0033, B:11:0x0039, B:13:0x004d, B:14:0x0058, B:16:0x006a, B:18:0x0070, B:19:0x0079, B:21:0x0099, B:66:0x01ce, B:24:0x00c4, B:28:0x00d4, B:30:0x00e1, B:32:0x00e9, B:34:0x00f1, B:36:0x00f9, B:47:0x0147, B:49:0x0190, B:50:0x0197, B:52:0x019d, B:53:0x01a5, B:55:0x01b6, B:38:0x0101, B:40:0x011b, B:42:0x0123, B:44:0x0127, B:46:0x012f, B:69:0x0210, B:71:0x0216, B:23:0x00a1, B:59:0x01c0, B:61:0x01c6), top: B:77:0x0003, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void a(android.content.Context r11) {
        /*
            Method dump skipped, instruction units count: 539
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.beta.global.e.a(android.content.Context):void");
    }
}
