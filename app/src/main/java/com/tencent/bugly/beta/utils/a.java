package com.tencent.bugly.beta.utils;

import android.util.Log;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class a {
    public static long a = -1;
    public static long b = 0;
    public static long c = 1;
    private byte[] d;
    private byte[] e;
    private byte[] f;
    private long g;
    private String h;
    private BufferedInputStream i;
    private long j;
    private long k;

    public synchronized void a(long j) {
        this.g = j;
    }

    public a(String str) throws Exception {
        this.d = new byte[2];
        this.e = new byte[4];
        this.f = new byte[8];
        this.g = c;
        this.h = null;
        this.i = null;
        this.j = 0L;
        this.k = 0L;
        this.h = str;
        this.i = new BufferedInputStream(new FileInputStream(this.h));
        this.j = 0L;
        this.k = 0L;
    }

    public a(String str, long j) throws Exception {
        this.d = new byte[2];
        this.e = new byte[4];
        this.f = new byte[8];
        this.g = c;
        this.h = null;
        this.i = null;
        this.j = 0L;
        this.k = 0L;
        this.h = str;
        this.g = j;
        this.i = new BufferedInputStream(new FileInputStream(this.h));
        this.j = 0L;
        this.k = 0L;
    }

    public synchronized boolean a() {
        boolean z;
        try {
            if (this.i != null) {
                this.i.close();
            }
            this.i = null;
            this.h = null;
            this.j = 0L;
            this.k = 0L;
            z = true;
        } catch (IOException e) {
            Log.e("BinaryFileReader", e.getMessage());
            z = false;
        }
        return z;
    }

    public synchronized boolean b(long j) {
        boolean z = false;
        synchronized (this) {
            if (this.i == null) {
                Log.e("BinaryFileReader", "Please open file first！");
            } else if (j == 0) {
                z = true;
            } else {
                long jSkip = j;
                while (jSkip > 0) {
                    try {
                        jSkip -= this.i.skip(jSkip);
                    } catch (IOException e) {
                        Log.e("BinaryFileReader", "Failed to skip file pointer！");
                    }
                }
                this.j += j;
                z = true;
            }
        }
        return z;
    }

    public synchronized boolean a(byte[] bArr) {
        boolean z;
        try {
            this.i.read(bArr);
            this.j += (long) bArr.length;
            this.k += (long) bArr.length;
            z = true;
        } catch (IOException e) {
            Log.e("BinaryFileReader", e.getMessage());
            z = false;
        }
        return z;
    }

    public synchronized byte b() throws IOException {
        byte b2;
        b2 = 0;
        if (this.i == null) {
            Log.e("BinaryFileReader", "Failed to skip file pointer！");
        } else {
            b2 = (byte) this.i.read();
            this.j++;
            this.k++;
        }
        return b2;
    }

    public synchronized short c() throws IOException {
        short sA;
        sA = 0;
        if (this.i == null) {
            Log.e("BinaryFileReader", "Failed to skip file pointer！");
        } else {
            this.i.read(this.d);
            sA = a(this.d, this.g);
            this.j += 2;
            this.k += 2;
        }
        return sA;
    }

    public synchronized int d() throws IOException {
        int iB;
        iB = 0;
        if (this.i == null) {
            Log.e("BinaryFileReader", "Failed to skip file pointer！");
        } else {
            this.i.read(this.e);
            iB = b(this.e, this.g);
            this.j += 4;
            this.k += 4;
        }
        return iB;
    }

    public synchronized long e() throws IOException {
        long jC;
        jC = 0;
        if (this.i == null) {
            Log.e("BinaryFileReader", "Failed to skip file pointer！");
        } else {
            this.i.read(this.f);
            jC = c(this.f, this.g);
            this.j += 8;
            this.k += 8;
        }
        return jC;
    }

    public synchronized long f() throws IOException {
        return ((long) b()) & 255;
    }

    public synchronized long g() throws IOException {
        return ((long) c()) & 65535;
    }

    public synchronized long h() throws IOException {
        return ((long) d()) & 4294967295L;
    }

    public synchronized long i() throws IOException {
        return e();
    }

    private static short b(byte[] bArr) {
        if (bArr == null || bArr.length > 2) {
            return (short) -1;
        }
        return (short) c(bArr);
    }

    private static int c(byte[] bArr) {
        if (bArr == null || bArr.length > 4) {
            return -1;
        }
        return (int) d(bArr);
    }

    private static long d(byte[] bArr) {
        if (bArr == null || bArr.length > 8) {
            return -1L;
        }
        long j = 0;
        for (int length = bArr.length - 1; length >= 0; length--) {
            j = (j << 8) | (((long) bArr[length]) & 255);
        }
        return j;
    }

    private static short e(byte[] bArr) {
        if (bArr == null || bArr.length > 2) {
            return (short) -1;
        }
        return (short) f(bArr);
    }

    private static int f(byte[] bArr) {
        if (bArr == null || bArr.length > 4) {
            return -1;
        }
        return (int) g(bArr);
    }

    private static long g(byte[] bArr) {
        if (bArr == null || bArr.length > 8) {
            return -1L;
        }
        long j = 0;
        for (byte b2 : bArr) {
            j = (j << 8) | (((long) b2) & 255);
        }
        return j;
    }

    public static short a(byte[] bArr, long j) {
        return j == c ? b(bArr) : e(bArr);
    }

    public static int b(byte[] bArr, long j) {
        return j == c ? c(bArr) : f(bArr);
    }

    public static long c(byte[] bArr, long j) {
        return j == c ? d(bArr) : g(bArr);
    }
}
