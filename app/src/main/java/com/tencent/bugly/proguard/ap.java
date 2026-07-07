package com.tencent.bugly.proguard;

import android.content.Context;
import android.os.Process;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class ap {
    private static SimpleDateFormat b;
    private static StringBuilder d;
    private static StringBuilder e;
    private static boolean f;
    private static a g;
    private static String h;
    private static String i;
    private static Context j;
    private static String k;
    private static boolean l;
    private static int n;
    public static boolean a = true;
    private static int c = 5120;
    private static boolean m = false;
    private static final Object o = new Object();

    static {
        b = null;
        try {
            b = new SimpleDateFormat("MM-dd HH:mm:ss");
        } catch (Throwable th) {
        }
    }

    private static boolean b(String str, String str2, String str3) {
        try {
            com.tencent.bugly.crashreport.common.info.a aVarB = com.tencent.bugly.crashreport.common.info.a.b();
            if (aVarB != null && aVarB.M != null) {
                return aVarB.M.appendLogToNative(str, str2, str3);
            }
        } catch (Throwable th) {
            if (!an.a(th)) {
                th.printStackTrace();
            }
        }
        return false;
    }

    private static String f() {
        try {
            com.tencent.bugly.crashreport.common.info.a aVarB = com.tencent.bugly.crashreport.common.info.a.b();
            if (aVarB != null && aVarB.M != null) {
                return aVarB.M.getLogFromNative();
            }
        } catch (Throwable th) {
            if (!an.a(th)) {
                th.printStackTrace();
            }
        }
        return null;
    }

    public static synchronized void a(Context context) {
        if (!l && context != null && a) {
            try {
                e = new StringBuilder(0);
                d = new StringBuilder(0);
                j = context;
                com.tencent.bugly.crashreport.common.info.a aVarA = com.tencent.bugly.crashreport.common.info.a.a(context);
                h = aVarA.e;
                aVarA.getClass();
                i = "";
                k = j.getFilesDir().getPath() + "/buglylog_" + h + "_" + i + ".txt";
                n = Process.myPid();
            } catch (Throwable th) {
            }
            l = true;
        }
    }

    public static void a(int i2) {
        synchronized (o) {
            c = i2;
            if (i2 < 0) {
                c = 0;
            } else if (i2 > 10240) {
                c = 10240;
            }
        }
    }

    public static void a(boolean z) {
        an.a("[LogUtil] Whether can record user log into native: " + z, new Object[0]);
        m = z;
    }

    public static void a(String str, String str2, Throwable th) {
        if (th != null) {
            String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            a(str, str2, message + '\n' + aq.b(th));
        }
    }

    public static synchronized void a(String str, String str2, String str3) {
        if (l && a && (!m || !b(str, str2, str3))) {
            String strA = a(str, str2, str3, Process.myTid());
            synchronized (o) {
                e.append(strA);
                if (e.length() > c) {
                    if (!f) {
                        f = true;
                        am.a().a(new Runnable() { // from class: com.tencent.bugly.proguard.ap.1
                            @Override // java.lang.Runnable
                            public void run() {
                                synchronized (ap.o) {
                                    try {
                                        if (ap.g == null) {
                                            a unused = ap.g = new a(ap.k);
                                        } else if (ap.g.b == null || ap.g.b.length() + ((long) ap.e.length()) > ap.g.e) {
                                            ap.g.a();
                                        }
                                        if (ap.g.a(ap.e.toString())) {
                                            ap.e.setLength(0);
                                            boolean unused2 = ap.f = false;
                                        }
                                    } catch (Throwable th) {
                                    }
                                }
                            }
                        });
                    }
                }
            }
        }
    }

    private static String a(String str, String str2, String str3, long j2) {
        String string;
        d.setLength(0);
        if (str3.length() > 30720) {
            str3 = str3.substring(str3.length() - 30720, str3.length() - 1);
        }
        Date date = new Date();
        if (b != null) {
            string = b.format(date);
        } else {
            string = date.toString();
        }
        d.append(string).append(" ").append(n).append(" ").append(j2).append(" ").append(str).append(" ").append(str2).append(": ").append(str3).append("\u0001\r\n");
        return d.toString();
    }

    public static byte[] a() {
        if (!a) {
            return null;
        }
        if (m) {
            an.a("[LogUtil] Get user log from native.", new Object[0]);
            String strF = f();
            if (strF != null) {
                an.a("[LogUtil] Got user log from native: %d bytes", Integer.valueOf(strF.length()));
                return aq.a((File) null, strF, "BuglyNativeLog.txt");
            }
        }
        StringBuilder sb = new StringBuilder();
        synchronized (o) {
            if (g != null && g.a && g.b != null && g.b.length() > 0) {
                sb.append(aq.a(g.b, 30720, true));
            }
            if (e != null && e.length() > 0) {
                sb.append(e.toString());
            }
        }
        return aq.a((File) null, sb.toString(), "BuglyLog.txt");
    }

    /* JADX INFO: compiled from: BUGLY */
    public static class a {
        private boolean a;
        private File b;
        private String c;
        private long d;
        private long e = 30720;

        public a(String str) {
            if (str != null && !str.equals("")) {
                this.c = str;
                this.a = a();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean a() {
            boolean z = false;
            try {
                this.b = new File(this.c);
                if ((this.b.exists() && !this.b.delete()) || !this.b.createNewFile()) {
                    this.a = false;
                } else {
                    z = true;
                }
            } catch (Throwable th) {
                an.a(th);
                this.a = z;
            }
            return z;
        }

        /* JADX WARN: Removed duplicated region for block: B:39:0x0045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean a(java.lang.String r9) throws java.lang.Throwable {
            /*
                r8 = this;
                r1 = 1
                r0 = 0
                boolean r2 = r8.a
                if (r2 != 0) goto L7
            L6:
                return r0
            L7:
                r3 = 0
                java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L31 java.lang.Throwable -> L41
                java.io.File r4 = r8.b     // Catch: java.lang.Throwable -> L31 java.lang.Throwable -> L41
                r5 = 1
                r2.<init>(r4, r5)     // Catch: java.lang.Throwable -> L31 java.lang.Throwable -> L41
                java.lang.String r3 = "UTF-8"
                byte[] r3 = r9.getBytes(r3)     // Catch: java.lang.Throwable -> L4d java.lang.Throwable -> L4f
                r2.write(r3)     // Catch: java.lang.Throwable -> L4d java.lang.Throwable -> L4f
                r2.flush()     // Catch: java.lang.Throwable -> L4d java.lang.Throwable -> L4f
                r2.close()     // Catch: java.lang.Throwable -> L4d java.lang.Throwable -> L4f
                long r4 = r8.d     // Catch: java.lang.Throwable -> L4d java.lang.Throwable -> L4f
                int r3 = r3.length     // Catch: java.lang.Throwable -> L4d java.lang.Throwable -> L4f
                long r6 = (long) r3     // Catch: java.lang.Throwable -> L4d java.lang.Throwable -> L4f
                long r4 = r4 + r6
                r8.d = r4     // Catch: java.lang.Throwable -> L4d java.lang.Throwable -> L4f
                r3 = 1
                r8.a = r3     // Catch: java.lang.Throwable -> L4d java.lang.Throwable -> L4f
                if (r2 == 0) goto L2f
                r2.close()     // Catch: java.io.IOException -> L49
            L2f:
                r0 = r1
                goto L6
            L31:
                r1 = move-exception
                r2 = r3
            L33:
                com.tencent.bugly.proguard.an.a(r1)     // Catch: java.lang.Throwable -> L4d
                r1 = 0
                r8.a = r1     // Catch: java.lang.Throwable -> L4d
                if (r2 == 0) goto L6
                r2.close()     // Catch: java.io.IOException -> L3f
                goto L6
            L3f:
                r1 = move-exception
                goto L6
            L41:
                r0 = move-exception
                r2 = r3
            L43:
                if (r2 == 0) goto L48
                r2.close()     // Catch: java.io.IOException -> L4b
            L48:
                throw r0
            L49:
                r0 = move-exception
                goto L2f
            L4b:
                r1 = move-exception
                goto L48
            L4d:
                r0 = move-exception
                goto L43
            L4f:
                r1 = move-exception
                goto L33
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.proguard.ap.a.a(java.lang.String):boolean");
        }
    }
}
