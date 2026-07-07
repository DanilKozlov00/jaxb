package com.tencent.bugly.proguard;

import android.content.Context;
import android.os.Process;
import android.util.Base64;
import ecarx.content.IntentHelper;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class ak {
    private static ak c = null;
    public aj a;
    public boolean b;
    private final Context e;
    private long g;
    private long h;
    private String l;
    private Map<Integer, Long> f = new HashMap();
    private LinkedBlockingQueue<Runnable> i = new LinkedBlockingQueue<>();
    private LinkedBlockingQueue<Runnable> j = new LinkedBlockingQueue<>();
    private final Object k = new Object();
    private byte[] m = null;
    private long n = 0;
    private byte[] o = null;
    private long p = 0;
    private String q = null;
    private long r = 0;
    private final Object s = new Object();
    private boolean t = false;
    private final Object u = new Object();
    private int v = 0;
    private final ae d = ae.a();

    static /* synthetic */ int b(ak akVar) {
        int i = akVar.v - 1;
        akVar.v = i;
        return i;
    }

    protected ak(Context context) {
        this.l = null;
        this.b = true;
        this.e = context;
        try {
            Class.forName("android.util.Base64");
        } catch (ClassNotFoundException e) {
            an.a("[UploadManager] Error: Can not find Base64 class, will not use stronger security way to upload", new Object[0]);
            this.b = false;
        }
        if (this.b) {
            StringBuilder sb = new StringBuilder();
            sb.append("MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDP9x32s5pPtZBXzJBz2GWM/").append("sbTvVO2+RvW0PH01IdaBxc/").append("fB6fbHZocC9T3nl1+").append("J5eAFjIRVuV8vHDky7Qo82Mnh0PVvcZIEQvMMVKU8dsMQopxgsOs2gkSHJwgWdinKNS8CmWobo6pFwPUW11lMv714jAUZRq2GBOqiO2vQI6iwIDAQAB");
            this.l = sb.toString();
        }
    }

    public static synchronized ak a(Context context) {
        if (c == null) {
            c = new ak(context);
        }
        return c;
    }

    public static synchronized ak a() {
        return c;
    }

    public void a(int i, int i2, byte[] bArr, String str, String str2, aj ajVar, long j, boolean z) {
        try {
            b(new al(this.e, i, i2, bArr, str, str2, ajVar, this.b, z), true, true, j);
        } catch (Throwable th) {
            if (!an.a(th)) {
                th.printStackTrace();
            }
        }
    }

    public void a(int i, bh bhVar, String str, String str2, aj ajVar, long j, boolean z) {
        a(i, bhVar.g, ah.a((Object) bhVar), str, str2, ajVar, j, z);
    }

    public void a(int i, int i2, byte[] bArr, String str, String str2, aj ajVar, int i3, int i4, boolean z, Map<String, String> map) {
        try {
            b(new al(this.e, i, i2, bArr, str, str2, ajVar, this.b, i3, i4, false, map), z, false, 0L);
        } catch (Throwable th) {
            if (!an.a(th)) {
                th.printStackTrace();
            }
        }
    }

    public void a(int i, int i2, byte[] bArr, String str, String str2, aj ajVar, boolean z, Map<String, String> map) {
        a(i, i2, bArr, str, str2, ajVar, 0, 0, z, map);
    }

    public void a(int i, bh bhVar, String str, String str2, aj ajVar, boolean z) {
        a(i, bhVar.g, ah.a((Object) bhVar), str, str2, ajVar, 0, 0, z, null);
    }

    public long a(boolean z) {
        long j;
        long jC = 0;
        long jB = aq.b();
        int i = z ? 5 : 3;
        List<ag> listA = this.d.a(i);
        if (listA != null && listA.size() > 0) {
            try {
                ag agVar = listA.get(0);
                if (agVar.e >= jB) {
                    jC = aq.c(agVar.g);
                    if (i == 3) {
                        this.g = jC;
                    } else {
                        this.h = jC;
                    }
                    listA.remove(agVar);
                }
                j = jC;
            } catch (Throwable th) {
                j = jC;
                an.a(th);
            }
            if (listA.size() > 0) {
                this.d.a(listA);
            }
        } else {
            j = z ? this.h : this.g;
        }
        an.c("[UploadManager] Local network consume: %d KB", Long.valueOf(j / 1024));
        return j;
    }

    protected synchronized void a(long j, boolean z) {
        int i = z ? 5 : 3;
        ag agVar = new ag();
        agVar.b = i;
        agVar.e = aq.b();
        agVar.c = "";
        agVar.d = "";
        agVar.g = aq.c(j);
        this.d.b(i);
        this.d.a(agVar);
        if (z) {
            this.h = j;
        } else {
            this.g = j;
        }
        an.c("[UploadManager] Network total consume: %d KB", Long.valueOf(j / 1024));
    }

    public synchronized void a(int i, long j) {
        if (i >= 0) {
            this.f.put(Integer.valueOf(i), Long.valueOf(j));
            ag agVar = new ag();
            agVar.b = i;
            agVar.e = j;
            agVar.c = "";
            agVar.d = "";
            agVar.g = new byte[0];
            this.d.b(i);
            this.d.a(agVar);
            an.c("[UploadManager] Uploading(ID:%d) time: %s", Integer.valueOf(i), aq.a(j));
        } else {
            an.e("[UploadManager] Unknown uploading ID: %d", Integer.valueOf(i));
        }
    }

    public synchronized long a(int i) {
        long jLongValue;
        jLongValue = 0;
        if (i >= 0) {
            Long l = this.f.get(Integer.valueOf(i));
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                List<ag> listA = this.d.a(i);
                if (listA != null && listA.size() > 0) {
                    if (listA.size() > 1) {
                        for (ag agVar : listA) {
                            jLongValue = agVar.e > jLongValue ? agVar.e : jLongValue;
                        }
                        this.d.b(i);
                    } else {
                        try {
                            jLongValue = listA.get(0).e;
                        } catch (Throwable th) {
                            an.a(th);
                        }
                    }
                }
            }
        } else {
            an.e("[UploadManager] Unknown upload ID: %d", Integer.valueOf(i));
        }
        return jLongValue;
    }

    public boolean b(int i) {
        if (com.tencent.bugly.b.c) {
            an.c("Uploading frequency will not be checked if SDK is in debug mode.", new Object[0]);
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - a(i);
        an.c("[UploadManager] Time interval is %d seconds since last uploading(ID: %d).", Long.valueOf(jCurrentTimeMillis / 1000), Integer.valueOf(i));
        if (jCurrentTimeMillis >= 30000) {
            return true;
        }
        an.a("[UploadManager] Data only be uploaded once in %d seconds.", 30L);
        return false;
    }

    private boolean c() {
        boolean zA = false;
        an.c("[UploadManager] Drop security info of database (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
        try {
            ae aeVarA = ae.a();
            if (aeVarA == null) {
                an.d("[UploadManager] Failed to get Database", new Object[0]);
            } else {
                zA = aeVarA.a(555, "security_info", (ad) null, true);
            }
        } catch (Throwable th) {
            an.a(th);
        }
        return zA;
    }

    private boolean d() {
        an.c("[UploadManager] Record security info to database (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
        try {
            ae aeVarA = ae.a();
            if (aeVarA == null) {
                an.d("[UploadManager] Failed to get database", new Object[0]);
                return false;
            }
            StringBuilder sb = new StringBuilder();
            if (this.o != null) {
                sb.append(Base64.encodeToString(this.o, 0));
                sb.append("#");
                if (this.p != 0) {
                    sb.append(Long.toString(this.p));
                } else {
                    sb.append(IntentHelper.bB);
                }
                sb.append("#");
                if (this.q != null) {
                    sb.append(this.q);
                } else {
                    sb.append(IntentHelper.bB);
                }
                sb.append("#");
                if (this.r != 0) {
                    sb.append(Long.toString(this.r));
                } else {
                    sb.append(IntentHelper.bB);
                }
                aeVarA.a(555, "security_info", sb.toString().getBytes(), (ad) null, true);
                return true;
            }
            an.c("[UploadManager] AES key is null, will not record", new Object[0]);
            return false;
        } catch (Throwable th) {
            an.a(th);
            c();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e() {
        boolean z;
        an.c("[UploadManager] Load security info from database (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
        try {
            ae aeVarA = ae.a();
            if (aeVarA == null) {
                an.d("[UploadManager] Failed to get database", new Object[0]);
                return false;
            }
            Map<String, byte[]> mapA = aeVarA.a(555, (ad) null, true);
            if (mapA != null && mapA.containsKey("security_info")) {
                String str = new String(mapA.get("security_info"));
                String[] strArrSplit = str.split("#");
                if (strArrSplit.length == 4) {
                    if (strArrSplit[0].isEmpty() || strArrSplit[0].equals(IntentHelper.bB)) {
                        z = false;
                    } else {
                        try {
                            this.o = Base64.decode(strArrSplit[0], 0);
                            z = false;
                        } catch (Throwable th) {
                            an.a(th);
                            z = true;
                        }
                    }
                    if (!z && !strArrSplit[1].isEmpty() && !strArrSplit[1].equals(IntentHelper.bB)) {
                        try {
                            this.p = Long.parseLong(strArrSplit[1]);
                        } catch (Throwable th2) {
                            an.a(th2);
                            z = true;
                        }
                    }
                    if (!z && !strArrSplit[2].isEmpty() && !strArrSplit[2].equals(IntentHelper.bB)) {
                        this.q = strArrSplit[2];
                    }
                    if (!z && !strArrSplit[3].isEmpty() && !strArrSplit[3].equals(IntentHelper.bB)) {
                        try {
                            this.r = Long.parseLong(strArrSplit[3]);
                        } catch (Throwable th3) {
                            an.a(th3);
                            z = true;
                        }
                    }
                } else {
                    an.a("SecurityInfo = %s, Strings.length = %d", str, Integer.valueOf(strArrSplit.length));
                    z = true;
                }
                if (z) {
                    c();
                }
            }
            return true;
        } catch (Throwable th4) {
            an.a(th4);
            return false;
        }
    }

    protected boolean b() {
        if (this.q == null || this.r == 0) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() + this.n;
        if (this.r >= jCurrentTimeMillis) {
            return true;
        }
        an.c("[UploadManager] Session ID expired time from server is: %d(%s), but now is: %d(%s)", Long.valueOf(this.r), new Date(this.r).toString(), Long.valueOf(jCurrentTimeMillis), new Date(jCurrentTimeMillis).toString());
        return false;
    }

    protected void b(boolean z) {
        synchronized (this.s) {
            an.c("[UploadManager] Clear security context (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
            this.o = null;
            this.q = null;
            this.r = 0L;
        }
        if (z) {
            c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(int i) {
        if (i < 0) {
            an.a("[UploadManager] Number of task to execute should >= 0", new Object[0]);
            return;
        }
        am amVarA = am.a();
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        final LinkedBlockingQueue linkedBlockingQueue2 = new LinkedBlockingQueue();
        synchronized (this.k) {
            an.c("[UploadManager] Try to poll all upload task need and put them into temp queue (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
            int size = this.i.size();
            int size2 = this.j.size();
            if (size == 0 && size2 == 0) {
                an.c("[UploadManager] There is no upload task in queue.", new Object[0]);
                return;
            }
            if (i == 0) {
                int i2 = size + size2;
                i = size;
            } else if (i < size) {
                size2 = 0;
            } else if (i < size + size2) {
                size2 = i - size;
                i = size;
            } else {
                i = size;
            }
            final int i3 = (amVarA == null || !amVarA.c()) ? 0 : size2;
            for (int i4 = 0; i4 < i; i4++) {
                Runnable runnablePeek = this.i.peek();
                if (runnablePeek == null) {
                    break;
                }
                try {
                    linkedBlockingQueue.put(runnablePeek);
                    this.i.poll();
                } catch (Throwable th) {
                    an.e("[UploadManager] Failed to add upload task to temp urgent queue: %s", th.getMessage());
                }
            }
            for (int i5 = 0; i5 < i3; i5++) {
                Runnable runnablePeek2 = this.j.peek();
                if (runnablePeek2 == null) {
                    break;
                }
                try {
                    linkedBlockingQueue2.put(runnablePeek2);
                    this.j.poll();
                } catch (Throwable th2) {
                    an.e("[UploadManager] Failed to add upload task to temp urgent queue: %s", th2.getMessage());
                }
            }
            if (i > 0) {
                an.c("[UploadManager] Execute urgent upload tasks of queue which has %d tasks (pid=%d | tid=%d)", Integer.valueOf(i), Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
            }
            for (int i6 = 0; i6 < i; i6++) {
                final Runnable runnable = (Runnable) linkedBlockingQueue.poll();
                if (runnable == null) {
                    break;
                }
                synchronized (this.k) {
                    if (this.v >= 2 && amVarA != null) {
                        amVarA.a(runnable);
                    } else {
                        an.a("[UploadManager] Create and start a new thread to execute a upload task: %s", "BUGLY_ASYNC_UPLOAD");
                        if (aq.a(new Runnable() { // from class: com.tencent.bugly.proguard.ak.1
                            @Override // java.lang.Runnable
                            public void run() {
                                runnable.run();
                                synchronized (ak.this.k) {
                                    ak.b(ak.this);
                                }
                            }
                        }, "BUGLY_ASYNC_UPLOAD") != null) {
                            synchronized (this.k) {
                                this.v++;
                            }
                        } else {
                            an.d("[UploadManager] Failed to start a thread to execute asynchronous upload task, will try again next time.", new Object[0]);
                            a(runnable, true);
                        }
                    }
                }
            }
            if (i3 > 0) {
                an.c("[UploadManager] Execute upload tasks of queue which has %d tasks (pid=%d | tid=%d)", Integer.valueOf(i3), Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
            }
            if (amVarA != null) {
                amVarA.a(new Runnable() { // from class: com.tencent.bugly.proguard.ak.2
                    @Override // java.lang.Runnable
                    public void run() {
                        Runnable runnable2;
                        int i7 = 0;
                        while (true) {
                            int i8 = i7;
                            if (i8 < i3 && (runnable2 = (Runnable) linkedBlockingQueue2.poll()) != null) {
                                runnable2.run();
                                i7 = i8 + 1;
                            } else {
                                return;
                            }
                        }
                    }
                });
            }
        }
    }

    private boolean a(Runnable runnable, boolean z) {
        if (runnable == null) {
            an.a("[UploadManager] Upload task should not be null", new Object[0]);
            return false;
        }
        try {
            an.c("[UploadManager] Add upload task to queue (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
            synchronized (this.k) {
                if (z) {
                    this.i.put(runnable);
                } else {
                    this.j.put(runnable);
                }
            }
            return true;
        } catch (Throwable th) {
            an.e("[UploadManager] Failed to add upload task to queue: %s", th.getMessage());
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Runnable runnable, long j) {
        if (runnable == null) {
            an.d("[UploadManager] Upload task should not be null", new Object[0]);
            return;
        }
        an.c("[UploadManager] Execute synchronized upload task (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
        Thread threadA = aq.a(runnable, "BUGLY_SYNC_UPLOAD");
        if (threadA == null) {
            an.e("[UploadManager] Failed to start a thread to execute synchronized upload task, add it to queue.", new Object[0]);
            a(runnable, true);
            return;
        }
        try {
            threadA.join(j);
        } catch (Throwable th) {
            an.e("[UploadManager] Failed to join upload synchronized task with message: %s. Add it to queue.", th.getMessage());
            a(runnable, true);
            c(0);
        }
    }

    private void a(Runnable runnable, boolean z, boolean z2, long j) {
        an.c("[UploadManager] Initialize security context now (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
        if (z2) {
            a(new a(this.e, runnable, j), 0L);
            return;
        }
        a(runnable, z);
        a aVar = new a(this.e);
        an.a("[UploadManager] Create and start a new thread to execute a task of initializing security context: %s", "BUGLY_ASYNC_UPLOAD");
        if (aq.a(aVar, "BUGLY_ASYNC_UPLOAD") == null) {
            an.d("[UploadManager] Failed to start a thread to execute task of initializing security context, try to post it into thread pool.", new Object[0]);
            am amVarA = am.a();
            if (amVarA != null) {
                amVarA.a(aVar);
                return;
            }
            an.e("[UploadManager] Asynchronous thread pool is unavailable now, try next time.", new Object[0]);
            synchronized (this.u) {
                this.t = false;
            }
        }
    }

    private void b(Runnable runnable, boolean z, boolean z2, long j) {
        if (runnable == null) {
            an.d("[UploadManager] Upload task should not be null", new Object[0]);
        }
        an.c("[UploadManager] Add upload task (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
        if (this.q != null) {
            if (b()) {
                an.c("[UploadManager] Sucessfully got session ID, try to execute upload task now (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
                if (z2) {
                    a(runnable, j);
                    return;
                } else {
                    a(runnable, z);
                    c(0);
                    return;
                }
            }
            an.a("[UploadManager] Session ID is expired, drop it (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
            b(false);
        }
        synchronized (this.u) {
            if (this.t) {
                a(runnable, z);
            } else {
                this.t = true;
                a(runnable, z, z2, j);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(int r11, com.tencent.bugly.proguard.bi r12) {
        /*
            Method dump skipped, instruction units count: 359
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.proguard.ak.a(int, com.tencent.bugly.proguard.bi):void");
    }

    /* JADX INFO: compiled from: BUGLY */
    class a implements Runnable {
        private final Context b;
        private final Runnable c;
        private final long d;

        public a(Context context) {
            this.b = context;
            this.c = null;
            this.d = 0L;
        }

        public a(Context context, Runnable runnable, long j) {
            this.b = context;
            this.c = runnable;
            this.d = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (aq.a(this.b, "security_info", 30000L)) {
                if (!ak.this.e()) {
                    an.d("[UploadManager] Failed to load security info from database", new Object[0]);
                    ak.this.b(false);
                }
                if (ak.this.q != null) {
                    if (ak.this.b()) {
                        an.c("[UploadManager] Sucessfully got session ID, try to execute upload tasks now (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
                        if (this.c != null) {
                            ak.this.a(this.c, this.d);
                        }
                        ak.this.c(0);
                        aq.c(this.b, "security_info");
                        synchronized (ak.this.u) {
                            ak.this.t = false;
                        }
                        return;
                    }
                    an.a("[UploadManager] Session ID is expired, drop it.", new Object[0]);
                    ak.this.b(true);
                }
                byte[] bArrA = aq.a(128);
                if (bArrA != null && bArrA.length * 8 == 128) {
                    ak.this.o = bArrA;
                    an.c("[UploadManager] Execute one upload task for requesting session ID (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
                    if (this.c != null) {
                        ak.this.a(this.c, this.d);
                        return;
                    } else {
                        ak.this.c(1);
                        return;
                    }
                }
                an.d("[UploadManager] Failed to create AES key (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
                ak.this.b(false);
                aq.c(this.b, "security_info");
                synchronized (ak.this.u) {
                    ak.this.t = false;
                }
                return;
            }
            an.c("[UploadManager] Sleep %d try to lock security file again (pid=%d | tid=%d)", 5000, Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
            aq.b(5000L);
            if (aq.a(this, "BUGLY_ASYNC_UPLOAD") == null) {
                an.d("[UploadManager] Failed to start a thread to execute task of initializing security context, try to post it into thread pool.", new Object[0]);
                am amVarA = am.a();
                if (amVarA != null) {
                    amVarA.a(this);
                } else {
                    an.e("[UploadManager] Asynchronous thread pool is unavailable now, try next time.", new Object[0]);
                }
            }
        }
    }

    public byte[] a(byte[] bArr) {
        if (this.o != null && this.o.length * 8 == 128) {
            return aq.a(1, bArr, this.o);
        }
        an.d("[UploadManager] AES key is invalid (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
        return null;
    }

    public byte[] b(byte[] bArr) {
        if (this.o != null && this.o.length * 8 == 128) {
            return aq.a(2, bArr, this.o);
        }
        an.d("[UploadManager] AES key is invalid (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
        return null;
    }

    public boolean a(Map<String, String> map) {
        if (map == null) {
            return false;
        }
        an.c("[UploadManager] Integrate security to HTTP headers (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
        if (this.q != null) {
            map.put("secureSessionId", this.q);
            return true;
        }
        if (this.o == null || this.o.length * 8 != 128) {
            an.d("[UploadManager] AES key is invalid", new Object[0]);
            return false;
        }
        if (this.m == null) {
            this.m = Base64.decode(this.l, 0);
            if (this.m == null) {
                an.d("[UploadManager] Failed to decode RSA public key", new Object[0]);
                return false;
            }
        }
        byte[] bArrB = aq.b(1, this.o, this.m);
        if (bArrB == null) {
            an.d("[UploadManager] Failed to encrypt AES key", new Object[0]);
            return false;
        }
        String strEncodeToString = Base64.encodeToString(bArrB, 0);
        if (strEncodeToString == null) {
            an.d("[UploadManager] Failed to encode AES key", new Object[0]);
            return false;
        }
        map.put("raKey", strEncodeToString);
        return true;
    }
}
