package com.tencent.bugly.beta.utils;

import android.util.Log;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class b {
    private String a;
    private long c;
    private long d;
    private a b = null;
    private String e = null;
    private final HashMap<Long, String> f = new HashMap<>();

    public b(String str, long j, long j2) {
        this.a = null;
        this.c = 0L;
        this.d = 0L;
        this.f.put(1L, "armeabi-v4");
        this.f.put(2L, "armeabi-v4t");
        this.f.put(3L, "armeabi-v5t");
        this.f.put(4L, "armeabi-v5te");
        this.f.put(5L, "armeabi-v5tej");
        this.f.put(6L, "armeabi-v6");
        this.f.put(7L, "armeabi-v6kz");
        this.f.put(8L, "armeabi-v6t2");
        this.f.put(9L, "armeabi-v6k");
        this.f.put(10L, "armeabi-v7a");
        this.f.put(11L, "armeabi-v6-m");
        this.f.put(12L, "armeabi-v6s-m");
        this.f.put(13L, "armeabi-v7e-m");
        this.f.put(14L, "armeabi-v8a");
        this.a = str;
        this.c = j;
        this.d = j2;
    }

    private boolean a() {
        return 0 != this.d;
    }

    private synchronized void b() {
        if (this.b != null && this.b.a()) {
            this.b = null;
        }
    }

    private synchronized boolean c() {
        boolean z = false;
        synchronized (this) {
            if (a()) {
                if (this.b != null) {
                    b();
                }
                try {
                    this.b = new a(this.a, this.c);
                    if (this.b.b(this.d)) {
                        z = true;
                    }
                } catch (Exception e) {
                    Log.e("ElfArmAttrParser", e.getMessage());
                }
            }
        }
        return z;
    }

    private synchronized String d() {
        String string;
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                char cB = (char) this.b.b();
                if (cB == 0) {
                    break;
                }
                sb.append(cB);
            } catch (IOException e) {
                Log.e("ElfArmAttrParser", e.getMessage());
                string = null;
            }
        }
        string = sb.toString();
        return string;
    }

    private String e() {
        return d();
    }

    private synchronized boolean a(long j) {
        boolean z;
        long length = j;
        while (true) {
            if (length > 0) {
                try {
                    switch ((int) a(this.b)) {
                        case 4:
                        case 5:
                        case 32:
                        case 65:
                        case 67:
                            String strD = d();
                            if (strD != null) {
                                length -= (long) strD.length();
                            }
                            break;
                        case 6:
                            this.e = this.f.get(Long.valueOf(a(this.b)));
                            z = true;
                            break;
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 34:
                        case 36:
                        case 38:
                        case 42:
                        case 44:
                        case 64:
                        case 66:
                        case 68:
                        case 70:
                            a(this.b);
                            break;
                        case 33:
                        case 35:
                        case 37:
                        case 39:
                        case 40:
                        case 41:
                        case 43:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                        case 50:
                        case 51:
                        case 52:
                        case 53:
                        case 54:
                        case 55:
                        case 56:
                        case 57:
                        case 58:
                        case 59:
                        case 60:
                        case 61:
                        case 62:
                        case 63:
                        case 69:
                        default:
                            Log.e("ElfArmAttrParser", "Unimplemented tag.");
                            z = false;
                            break;
                    }
                } catch (IOException e) {
                    Log.e("ElfArmAttrParser", e.getMessage());
                    z = false;
                }
            } else {
                z = false;
            }
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0046, code lost:
    
        r0 = a(r6);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized boolean f() {
        /*
            r10 = this;
            r0 = 0
            monitor-enter(r10)
            com.tencent.bugly.beta.utils.a r1 = r10.b     // Catch: java.io.IOException -> L51 java.lang.Throwable -> L5d
            long r2 = r1.f()     // Catch: java.io.IOException -> L51 java.lang.Throwable -> L5d
            r4 = 65
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 == 0) goto L10
        Le:
            monitor-exit(r10)
            return r0
        L10:
            com.tencent.bugly.beta.utils.a r1 = r10.b     // Catch: java.io.IOException -> L51 java.lang.Throwable -> L5d
            long r2 = r1.h()     // Catch: java.io.IOException -> L51 java.lang.Throwable -> L5d
            java.lang.String r1 = r10.e()     // Catch: java.io.IOException -> L51 java.lang.Throwable -> L5d
            if (r1 == 0) goto Le
            java.lang.String r4 = "aeabi"
            boolean r4 = r1.equals(r4)     // Catch: java.io.IOException -> L51 java.lang.Throwable -> L5d
            if (r4 == 0) goto Le
            int r1 = r1.length()     // Catch: java.io.IOException -> L51 java.lang.Throwable -> L5d
            long r4 = (long) r1     // Catch: java.io.IOException -> L51 java.lang.Throwable -> L5d
            long r2 = r2 - r4
        L2b:
            r4 = 0
            int r1 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r1 <= 0) goto L60
            com.tencent.bugly.beta.utils.a r1 = r10.b     // Catch: java.io.IOException -> L51 java.lang.Throwable -> L5d
            long r4 = r1.f()     // Catch: java.io.IOException -> L51 java.lang.Throwable -> L5d
            com.tencent.bugly.beta.utils.a r1 = r10.b     // Catch: java.io.IOException -> L51 java.lang.Throwable -> L5d
            long r6 = r1.h()     // Catch: java.io.IOException -> L51 java.lang.Throwable -> L5d
            r8 = 5
            long r6 = r6 - r8
            r8 = 1
            int r1 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r1 != 0) goto L4b
            boolean r0 = r10.a(r6)     // Catch: java.io.IOException -> L51 java.lang.Throwable -> L5d
            goto Le
        L4b:
            com.tencent.bugly.beta.utils.a r1 = r10.b     // Catch: java.io.IOException -> L51 java.lang.Throwable -> L5d
            r1.b(r6)     // Catch: java.io.IOException -> L51 java.lang.Throwable -> L5d
            goto L2b
        L51:
            r1 = move-exception
            java.lang.String r2 = "ElfArmAttrParser"
            java.lang.String r1 = r1.getMessage()     // Catch: java.lang.Throwable -> L5d
            android.util.Log.e(r2, r1)     // Catch: java.lang.Throwable -> L5d
            goto Le
        L5d:
            r0 = move-exception
            monitor-exit(r10)
            throw r0
        L60:
            r0 = 1
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.beta.utils.b.f():boolean");
    }

    private boolean g() {
        if (!c()) {
            b();
            return false;
        }
        if (!f()) {
            Log.e("ElfArmAttrParser", "Failed to parse elf header");
        }
        b();
        return true;
    }

    public static String a(String str, long j, long j2) {
        b bVar = new b(str, j, j2);
        if (bVar.g()) {
            return bVar.e;
        }
        Log.e("ElfArmAttrParser", "Failed to parse the arch.");
        return null;
    }

    public static synchronized long a(a aVar) throws IOException {
        byte b;
        long j = 0;
        synchronized (b.class) {
            long j2 = 0;
            do {
                long j3 = j;
                b = aVar.b();
                j = ((((long) b) & 127) << ((int) j2)) | j3;
                j2 += 7;
            } while ((b & 128) != 0);
        }
        return j;
    }
}
