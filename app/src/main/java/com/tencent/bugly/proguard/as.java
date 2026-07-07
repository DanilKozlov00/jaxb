package com.tencent.bugly.proguard;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class as extends Thread {
    private static boolean b = false;
    private static Context c;
    final List<ar> a = Collections.synchronizedList(new ArrayList());
    private List<at> d = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: compiled from: BUGLY */
    private static class a {
        public static final as a = new as();
    }

    public static as a(Context context) {
        c = context;
        return a.a;
    }

    public void a() {
        a(new Handler(Looper.getMainLooper()));
    }

    public void b() {
        b(new Handler(Looper.getMainLooper()));
    }

    public void a(Handler handler) {
        a(handler, 5000L);
    }

    public void a(Handler handler, long j) {
        if (handler == null) {
            an.e("addThread handler should not be null", new Object[0]);
            return;
        }
        String name = handler.getLooper().getThread().getName();
        for (int i = 0; i < this.a.size(); i++) {
            if (this.a.get(i).e().equals(handler.getLooper().getThread().getName())) {
                an.e("addThread fail ,this thread has been added in monitor queue", new Object[0]);
                return;
            }
        }
        this.a.add(new ar(handler, name, j));
    }

    public void b(Handler handler) {
        if (handler == null) {
            an.e("removeThread handler should not be null", new Object[0]);
            return;
        }
        for (int i = 0; i < this.a.size(); i++) {
            if (this.a.get(i).e().equals(handler.getLooper().getThread().getName())) {
                an.c("remove handler::%s", this.a.get(i));
                this.a.remove(i);
            }
        }
    }

    public boolean c() {
        if (!isAlive()) {
            return false;
        }
        interrupt();
        b = true;
        return true;
    }

    public boolean d() {
        if (isAlive()) {
            return false;
        }
        b = false;
        start();
        return true;
    }

    private int e() {
        int iMax = 0;
        for (int i = 0; i < this.a.size(); i++) {
            iMax = Math.max(iMax, this.a.get(i).c());
        }
        return iMax;
    }

    public void a(at atVar) {
        if (this.d.contains(atVar)) {
            an.e("addThreadMonitorListeners fail ,this threadMonitorListener has been added in monitor queue", new Object[0]);
        } else {
            this.d.add(atVar);
        }
    }

    public void b(at atVar) {
        this.d.remove(atVar);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        setName("Bugly-ThreadMonitor");
        while (!b) {
            for (int i = 0; i < this.a.size(); i++) {
                this.a.get(i).a();
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            for (long jUptimeMillis2 = 2000; jUptimeMillis2 > 0 && !isInterrupted(); jUptimeMillis2 = 2000 - (SystemClock.uptimeMillis() - jUptimeMillis)) {
                try {
                    sleep(jUptimeMillis2);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            int iE = e();
            if (iE != 0 && iE != 1) {
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < this.a.size(); i2++) {
                    ar arVar = this.a.get(i2);
                    if (arVar.b()) {
                        arrayList.add(arVar);
                        arVar.a(Long.MAX_VALUE);
                        an.d("to avoid upload block state repeated. as thread is blocked ,it may not be monitor until thread is unblock or this state has not been dealed with.", new Object[0]);
                    }
                }
                int i3 = 0;
                boolean z = false;
                while (i3 < arrayList.size()) {
                    ar arVar2 = (ar) arrayList.get(i3);
                    Thread threadD = arVar2.d();
                    boolean z2 = z;
                    for (int i4 = 0; i4 < this.d.size(); i4++) {
                        if (this.d.get(i4).a(threadD)) {
                            z2 = true;
                        }
                    }
                    if (!z2) {
                        a(arVar2);
                    }
                    i3++;
                    z = z2;
                }
            }
        }
    }

    private void a(ar arVar) {
        if (arVar.e().contains("main")) {
            arVar.f();
            an.d("although thread is blocked ,may not be anr error,so restore handler check wait time and restart check main thread", new Object[0]);
        }
    }
}
