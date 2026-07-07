package com.tencent.bugly.crashreport.crash.jni;

import android.content.Context;
import android.support.v4.os.EnvironmentCompat;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import com.tencent.bugly.proguard.an;
import com.tencent.bugly.proguard.aq;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class b {
    private static List<File> a = new ArrayList();

    protected static Map<String, Integer> a(String str) {
        if (str == null) {
            return null;
        }
        try {
            HashMap map = new HashMap();
            for (String str2 : str.split(",")) {
                String[] strArrSplit = str2.split(":");
                if (strArrSplit.length != 2) {
                    an.e("error format at %s", str2);
                    return null;
                }
                map.put(strArrSplit[0], Integer.valueOf(Integer.parseInt(strArrSplit[1])));
            }
            return map;
        } catch (Exception e) {
            an.e("error format intStateStr %s", str);
            e.printStackTrace();
            return null;
        }
    }

    protected static String b(String str) {
        if (str == null) {
            return "";
        }
        String[] strArrSplit = str.split("\n");
        if (strArrSplit != null && strArrSplit.length != 0) {
            StringBuilder sb = new StringBuilder();
            for (String str2 : strArrSplit) {
                if (!str2.contains("java.lang.Thread.getStackTrace(")) {
                    sb.append(str2).append("\n");
                }
            }
            return sb.toString();
        }
        return str;
    }

    protected static CrashDetailBean a(Context context, Map<String, String> map, NativeExceptionHandler nativeExceptionHandler) {
        if (map == null) {
            return null;
        }
        if (com.tencent.bugly.crashreport.common.info.a.a(context) == null) {
            an.e("abnormal com info not created", new Object[0]);
            return null;
        }
        String str = map.get("intStateStr");
        if (str == null || str.trim().length() <= 0) {
            an.e("no intStateStr", new Object[0]);
            return null;
        }
        Map<String, Integer> mapA = a(str);
        if (mapA == null) {
            an.e("parse intSateMap fail", Integer.valueOf(map.size()));
            return null;
        }
        try {
            mapA.get("sino").intValue();
            mapA.get("sud").intValue();
            String str2 = map.get("soVersion");
            if (str2 == null) {
                an.e("error format at version", new Object[0]);
                return null;
            }
            String str3 = map.get("errorAddr");
            String str4 = str3 == null ? EnvironmentCompat.MEDIA_UNKNOWN : str3;
            String str5 = map.get("codeMsg");
            String str6 = str5 == null ? EnvironmentCompat.MEDIA_UNKNOWN : str5;
            String str7 = map.get("tombPath");
            String str8 = str7 == null ? EnvironmentCompat.MEDIA_UNKNOWN : str7;
            String str9 = map.get("signalName");
            String str10 = str9 == null ? EnvironmentCompat.MEDIA_UNKNOWN : str9;
            map.get("errnoMsg");
            String str11 = map.get("stack");
            String str12 = str11 == null ? EnvironmentCompat.MEDIA_UNKNOWN : str11;
            String str13 = map.get("jstack");
            if (str13 != null) {
                str12 = str12 + "java:\n" + str13;
            }
            Integer num = mapA.get("sico");
            if (num != null && num.intValue() > 0) {
                str10 = str10 + "(" + str6 + ")";
                str6 = "KERNEL";
            }
            String str14 = map.get("nativeLog");
            byte[] bArrA = null;
            if (str14 != null && !str14.isEmpty()) {
                bArrA = aq.a((File) null, str14, "BuglyNativeLog.txt");
            }
            String str15 = map.get("sendingProcess");
            String str16 = str15 == null ? EnvironmentCompat.MEDIA_UNKNOWN : str15;
            Integer num2 = mapA.get("spd");
            if (num2 != null) {
                str16 = str16 + "(" + num2 + ")";
            }
            String str17 = map.get("threadName");
            String str18 = str17 == null ? EnvironmentCompat.MEDIA_UNKNOWN : str17;
            Integer num3 = mapA.get("et");
            if (num3 != null) {
                str18 = str18 + "(" + num3 + ")";
            }
            String str19 = map.get("processName");
            String str20 = str19 == null ? EnvironmentCompat.MEDIA_UNKNOWN : str19;
            Integer num4 = mapA.get("ep");
            if (num4 != null) {
                str20 = str20 + "(" + num4 + ")";
            }
            HashMap map2 = null;
            String str21 = map.get("key-value");
            if (str21 != null) {
                map2 = new HashMap();
                String[] strArrSplit = str21.split("\n");
                for (String str22 : strArrSplit) {
                    String[] strArrSplit2 = str22.split("=");
                    if (strArrSplit2.length == 2) {
                        map2.put(strArrSplit2[0], strArrSplit2[1]);
                    }
                }
            }
            CrashDetailBean crashDetailBeanPackageCrashDatas = nativeExceptionHandler.packageCrashDatas(str20, str18, (((long) mapA.get("etms").intValue()) / 1000) + (((long) mapA.get("ets").intValue()) * 1000), str10, str4, b(str12), str6, str16, str8, map.get("sysLogPath"), map.get("jniLogPath"), str2, bArrA, map2, false, false);
            if (crashDetailBeanPackageCrashDatas != null) {
                String str23 = map.get("userId");
                if (str23 != null) {
                    an.c("[Native record info] userId: %s", str23);
                    crashDetailBeanPackageCrashDatas.m = str23;
                }
                String str24 = map.get("sysLog");
                if (str24 != null) {
                    crashDetailBeanPackageCrashDatas.w = str24;
                }
                String str25 = map.get("appVersion");
                if (str25 != null) {
                    an.c("[Native record info] appVersion: %s", str25);
                    crashDetailBeanPackageCrashDatas.f = str25;
                }
                String str26 = map.get("isAppForeground");
                if (str26 != null) {
                    an.c("[Native record info] isAppForeground: %s", str26);
                    crashDetailBeanPackageCrashDatas.O = str26.equalsIgnoreCase("true");
                }
                String str27 = map.get("launchTime");
                if (str27 != null) {
                    an.c("[Native record info] launchTime: %s", str27);
                    try {
                        crashDetailBeanPackageCrashDatas.N = Long.parseLong(str27);
                    } catch (NumberFormatException e) {
                        if (!an.a(e)) {
                            e.printStackTrace();
                        }
                    }
                }
                crashDetailBeanPackageCrashDatas.z = null;
                crashDetailBeanPackageCrashDatas.k = true;
            }
            return crashDetailBeanPackageCrashDatas;
        } catch (Throwable th) {
            an.e("error format", new Object[0]);
            th.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0020, code lost:
    
        if (r2 == null) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0014, code lost:
    
        r1 = new java.lang.String(r2.toByteArray(), "UTf-8");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected static java.lang.String a(java.io.BufferedInputStream r5) throws java.lang.Throwable {
        /*
            r0 = 0
            if (r5 != 0) goto L4
        L3:
            return r0
        L4:
            java.io.ByteArrayOutputStream r2 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L3b java.lang.Throwable -> L46
            r1 = 1024(0x400, float:1.435E-42)
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L3b java.lang.Throwable -> L46
        Lb:
            int r1 = r5.read()     // Catch: java.lang.Throwable -> L2b java.lang.Throwable -> L43
            r3 = -1
            if (r1 == r3) goto L35
            if (r1 != 0) goto L27
            java.lang.String r1 = new java.lang.String     // Catch: java.lang.Throwable -> L2b java.lang.Throwable -> L43
            byte[] r3 = r2.toByteArray()     // Catch: java.lang.Throwable -> L2b java.lang.Throwable -> L43
            java.lang.String r4 = "UTf-8"
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> L2b java.lang.Throwable -> L43
            if (r2 == 0) goto L25
            r2.close()
        L25:
            r0 = r1
            goto L3
        L27:
            r2.write(r1)     // Catch: java.lang.Throwable -> L2b java.lang.Throwable -> L43
            goto Lb
        L2b:
            r1 = move-exception
        L2c:
            com.tencent.bugly.proguard.an.a(r1)     // Catch: java.lang.Throwable -> L43
            if (r2 == 0) goto L3
            r2.close()
            goto L3
        L35:
            if (r2 == 0) goto L3
            r2.close()
            goto L3
        L3b:
            r1 = move-exception
            r2 = r0
        L3d:
            if (r2 == 0) goto L42
            r2.close()
        L42:
            throw r1
        L43:
            r0 = move-exception
            r1 = r0
            goto L3d
        L46:
            r1 = move-exception
            r2 = r0
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.crashreport.crash.jni.b.a(java.io.BufferedInputStream):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static CrashDetailBean a(Context context, String str, NativeExceptionHandler nativeExceptionHandler) throws Throwable {
        Throwable th;
        BufferedInputStream bufferedInputStream;
        BufferedInputStream bufferedInputStream2;
        CrashDetailBean crashDetailBeanA = null;
        if (context == null || str == null || nativeExceptionHandler == null) {
            an.e("get eup record file args error", new Object[0]);
        } else {
            File file = new File(str, "rqd_record.eup");
            if (file.exists()) {
                boolean zCanRead = file.canRead();
                try {
                    if (zCanRead) {
                        try {
                            bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
                        } catch (IOException e) {
                            e = e;
                            bufferedInputStream2 = null;
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedInputStream = 0;
                            if (bufferedInputStream != 0) {
                                try {
                                    bufferedInputStream.close();
                                } catch (IOException e2) {
                                    e2.printStackTrace();
                                }
                            }
                            throw th;
                        }
                        try {
                            String strA = a(bufferedInputStream2);
                            if (strA == null || !strA.equals("NATIVE_RQD_REPORT")) {
                                an.e("record read fail! %s", strA);
                                if (bufferedInputStream2 != null) {
                                    try {
                                        bufferedInputStream2.close();
                                    } catch (IOException e3) {
                                        e3.printStackTrace();
                                    }
                                }
                            } else {
                                HashMap map = new HashMap();
                                String str2 = null;
                                while (true) {
                                    String strA2 = a(bufferedInputStream2);
                                    if (strA2 == null) {
                                        break;
                                    }
                                    if (str2 == null) {
                                        str2 = strA2;
                                    } else {
                                        map.put(str2, strA2);
                                        str2 = null;
                                    }
                                }
                                if (str2 != null) {
                                    an.e("record not pair! drop! %s", str2);
                                    if (bufferedInputStream2 != null) {
                                        try {
                                            bufferedInputStream2.close();
                                        } catch (IOException e4) {
                                            e4.printStackTrace();
                                        }
                                    }
                                } else {
                                    crashDetailBeanA = a(context, map, nativeExceptionHandler);
                                    if (bufferedInputStream2 != null) {
                                        try {
                                            bufferedInputStream2.close();
                                        } catch (IOException e5) {
                                            e5.printStackTrace();
                                        }
                                    }
                                }
                            }
                        } catch (IOException e6) {
                            e = e6;
                            e.printStackTrace();
                            if (bufferedInputStream2 != null) {
                                try {
                                    bufferedInputStream2.close();
                                } catch (IOException e7) {
                                    e7.printStackTrace();
                                }
                            }
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bufferedInputStream = zCanRead;
                }
            }
        }
        return crashDetailBeanA;
    }

    private static String b(String str, String str2) {
        String string = null;
        BufferedReader bufferedReaderA = aq.a(str, "reg_record.txt");
        try {
            if (bufferedReaderA != null) {
                try {
                    StringBuilder sb = new StringBuilder();
                    String line = bufferedReaderA.readLine();
                    if (line != null && line.startsWith(str2)) {
                        int i = 18;
                        int i2 = 0;
                        int i3 = 0;
                        while (true) {
                            String line2 = bufferedReaderA.readLine();
                            if (line2 == null) {
                                break;
                            }
                            if (i2 % 4 == 0) {
                                if (i2 > 0) {
                                    sb.append("\n");
                                }
                                sb.append("  ");
                            } else {
                                if (line2.length() > 16) {
                                    i = 28;
                                }
                                sb.append("                ".substring(0, i - i3));
                            }
                            int length = line2.length();
                            sb.append(line2);
                            i2++;
                            i3 = length;
                        }
                        sb.append("\n");
                        string = sb.toString();
                        if (bufferedReaderA != null) {
                            try {
                                bufferedReaderA.close();
                            } catch (Exception e) {
                                an.a(e);
                            }
                        }
                    } else if (bufferedReaderA != null) {
                        try {
                            bufferedReaderA.close();
                        } catch (Exception e2) {
                            an.a(e2);
                        }
                    }
                } catch (Throwable th) {
                    an.a(th);
                    if (bufferedReaderA != null) {
                        try {
                            bufferedReaderA.close();
                        } catch (Exception e3) {
                            an.a(e3);
                        }
                    }
                }
            }
            return string;
        } catch (Throwable th2) {
            if (bufferedReaderA != null) {
                try {
                    bufferedReaderA.close();
                } catch (Exception e4) {
                    an.a(e4);
                }
            }
            throw th2;
        }
    }

    private static String c(String str, String str2) {
        String string = null;
        BufferedReader bufferedReaderA = aq.a(str, "map_record.txt");
        if (bufferedReaderA != null) {
            try {
                try {
                    StringBuilder sb = new StringBuilder();
                    String line = bufferedReaderA.readLine();
                    if (line != null && line.startsWith(str2)) {
                        while (true) {
                            String line2 = bufferedReaderA.readLine();
                            if (line2 == null) {
                                break;
                            }
                            sb.append("  ");
                            sb.append(line2);
                            sb.append("\n");
                        }
                        string = sb.toString();
                        if (bufferedReaderA != null) {
                            try {
                                bufferedReaderA.close();
                            } catch (Exception e) {
                                an.a(e);
                            }
                        }
                    } else if (bufferedReaderA != null) {
                        try {
                            bufferedReaderA.close();
                        } catch (Exception e2) {
                            an.a(e2);
                        }
                    }
                } catch (Throwable th) {
                    if (bufferedReaderA != null) {
                        try {
                            bufferedReaderA.close();
                        } catch (Exception e3) {
                            an.a(e3);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                an.a(th2);
                if (bufferedReaderA != null) {
                    try {
                        bufferedReaderA.close();
                    } catch (Exception e4) {
                        an.a(e4);
                    }
                }
            }
        }
        return string;
    }

    public static String a(String str, String str2) {
        if (str == null || str2 == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        String strB = b(str, str2);
        if (strB != null && !strB.isEmpty()) {
            sb.append("Register infos:\n");
            sb.append(strB);
        }
        String strC = c(str, str2);
        if (strC != null && !strC.isEmpty()) {
            if (sb.length() > 0) {
                sb.append("\n");
            }
            sb.append("System SO infos:\n");
            sb.append(strC);
        }
        return sb.toString();
    }

    public static String c(String str) {
        if (str == null) {
            return null;
        }
        File file = new File(str, "backup_record.txt");
        if (file.exists()) {
            return file.getAbsolutePath();
        }
        return null;
    }

    public static void d(String str) {
        File[] fileArrListFiles;
        if (str != null) {
            try {
                File file = new File(str);
                if (file.canRead() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                    for (File file2 : fileArrListFiles) {
                        if (file2.canRead() && file2.canWrite() && file2.length() == 0) {
                            file2.delete();
                            an.c("Delete empty record file %s", file2.getAbsoluteFile());
                        }
                    }
                }
            } catch (Throwable th) {
                an.a(th);
            }
        }
    }

    public static void a(boolean z, String str) {
        if (str != null) {
            a.add(new File(str, "rqd_record.eup"));
            a.add(new File(str, "reg_record.txt"));
            a.add(new File(str, "map_record.txt"));
            a.add(new File(str, "backup_record.txt"));
            if (z) {
                d(str);
            }
        }
        if (a != null && a.size() > 0) {
            for (File file : a) {
                if (file.exists() && file.canWrite()) {
                    file.delete();
                    an.c("Delete record file %s", file.getAbsoluteFile());
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.io.BufferedReader] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String a(java.lang.String r7, int r8, java.lang.String r9, boolean r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.crashreport.crash.jni.b.a(java.lang.String, int, java.lang.String, boolean):java.lang.String");
    }
}
