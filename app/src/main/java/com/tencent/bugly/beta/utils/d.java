package com.tencent.bugly.beta.utils;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class d {
    a a = null;
    private String b;
    private long c;
    private long d;

    public d(String str, long j, long j2) {
        this.b = null;
        this.c = 0L;
        this.d = 0L;
        this.b = str;
        this.c = j;
        this.d = j2;
    }

    private boolean b() {
        return (this.c == 0 || this.d == 0) ? false : true;
    }

    public synchronized void a() {
        if (this.a != null) {
            this.a.a();
            this.a = null;
        }
    }

    private synchronized boolean c() {
        boolean z = false;
        synchronized (this) {
            if (b()) {
                if (this.a == null) {
                    try {
                        this.a = new a(this.b);
                        z = true;
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else {
                    z = true;
                }
            }
        }
        return z;
    }

    private synchronized String b(long j) {
        long j2;
        String string = null;
        synchronized (this) {
            if (this.a != null) {
                StringBuffer stringBuffer = new StringBuffer();
                try {
                    this.a.b(this.c);
                    this.a.b(j);
                    j2 = 0;
                } catch (Exception e) {
                    this.a = null;
                    e.printStackTrace();
                }
                while (true) {
                    byte b = this.a.b();
                    if (b == 0) {
                        break;
                    }
                    stringBuffer.append((char) b);
                    j2++;
                    string = stringBuffer.toString();
                }
                this.a.a();
                this.a = new a(this.b);
                string = stringBuffer.toString();
            }
        }
        return string;
    }

    public synchronized String a(long j) {
        String strB = null;
        synchronized (this) {
            if (j >= 0) {
                if (j < this.d && (this.a != null || c())) {
                    strB = b(j);
                }
            }
        }
        return strB;
    }
}
