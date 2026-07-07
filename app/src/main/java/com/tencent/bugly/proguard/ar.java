package com.tencent.bugly.proguard;

import android.os.Handler;
import android.os.SystemClock;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class ar implements Runnable {
    private final Handler a;
    private final String b;
    private long c;
    private final long d;
    private boolean e = true;
    private long f;

    ar(Handler handler, String str, long j) {
        this.a = handler;
        this.b = str;
        this.c = j;
        this.d = j;
    }

    public void a() {
        if (!this.e) {
            an.d("scheduleCheckBlock fail as %s thread is blocked.", e());
            return;
        }
        this.e = false;
        this.f = SystemClock.uptimeMillis();
        this.a.postAtFrontOfQueue(this);
    }

    public boolean b() {
        an.c("%s thread waitTime:%d", e(), Long.valueOf(this.c));
        return !this.e && SystemClock.uptimeMillis() > this.f + this.c;
    }

    public int c() {
        if (this.e) {
            return 0;
        }
        if (SystemClock.uptimeMillis() - this.f < this.c) {
            return 1;
        }
        return 3;
    }

    public Thread d() {
        return this.a.getLooper().getThread();
    }

    public String e() {
        return this.b;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.e = true;
        f();
    }

    public void a(long j) {
        this.c = j;
    }

    public void f() {
        this.c = this.d;
    }
}
