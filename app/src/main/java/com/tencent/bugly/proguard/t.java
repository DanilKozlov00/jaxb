package com.tencent.bugly.proguard;

import com.tencent.bugly.beta.download.BetaReceiver;
import com.tencent.bugly.beta.download.DownloadTask;
import java.io.File;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class t extends DownloadTask implements Runnable {
    public long k;
    private File l;
    private long m;

    public t(String str, String str2, long j, long j2, String str3) {
        super(str, "", "", str3);
        this.k = 0L;
        this.m = 0L;
        this.l = new File(str2);
        this.b = this.l.getParent();
        this.c = this.l.getName();
        this.e = j;
        this.f = j2;
        getStatus();
    }

    public t(String str, String str2, String str3, String str4) {
        super(str, str2, str3, str4);
        this.k = 0L;
        this.m = 0L;
        getStatus();
    }

    @Override // com.tencent.bugly.beta.download.DownloadTask
    public File getSaveFile() {
        return this.l;
    }

    @Override // com.tencent.bugly.beta.download.DownloadTask
    public void download() {
        if (getStatus() == 1) {
            b();
            return;
        }
        if (getStatus() != 2) {
            if (getSaveFile() == null || !getSaveFile().exists()) {
                this.e = 0L;
                this.f = 0L;
                this.k = 0L;
            } else {
                this.e = getSaveFile().length();
            }
            if (this.g) {
                com.tencent.bugly.beta.ui.c.a.a(this);
            }
            this.m = System.currentTimeMillis();
            this.i = 2;
            s.a.b.put(getDownloadUrl(), this);
            s.a.a(this);
        }
    }

    @Override // com.tencent.bugly.beta.download.DownloadTask
    public void delete(boolean z) {
        stop();
        if (z) {
            if (getSaveFile() != null && getSaveFile().exists() && !getSaveFile().isDirectory()) {
                getSaveFile().delete();
            }
            p.a.b(this);
        }
        BetaReceiver.netListeners.remove(getDownloadUrl());
        this.c = null;
        this.e = 0L;
        this.f = 0L;
        this.i = 4;
    }

    @Override // com.tencent.bugly.beta.download.DownloadTask
    public void stop() {
        if (this.i != 5) {
            this.i = 3;
        }
    }

    @Override // com.tencent.bugly.beta.download.DownloadTask
    public int getStatus() {
        if (getSaveFile() != null && getSaveFile().exists() && getSaveFile().length() == this.f && !s.a.b.contains(this)) {
            this.e = this.f;
            this.i = 1;
        }
        if (getSaveFile() != null && getSaveFile().exists() && getSaveFile().length() > 0 && getSaveFile().length() < this.f && !s.a.b.contains(this)) {
            this.e = getSaveFile().length();
            this.i = 3;
        }
        if ((getSaveFile() == null || !getSaveFile().exists()) && !s.a.b.contains(this)) {
            this.i = 0;
        }
        return this.i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x00a2, code lost:
    
        if (r1 == null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00a4, code lost:
    
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00a7, code lost:
    
        if (r2 == null) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00a9, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00ac, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00c2, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00c3, code lost:
    
        r0.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0147, code lost:
    
        if (r2 == null) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0149, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x014c, code lost:
    
        if (r3 == null) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x014e, code lost:
    
        r3.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0153, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0154, code lost:
    
        r0.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01d7, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01d8, code lost:
    
        r3 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01da, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01db, code lost:
    
        r3 = r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01ce A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:150:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 496
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.proguard.t.run():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x000a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String a(java.net.HttpURLConnection r8) {
        /*
            r7 = this;
            java.lang.String r0 = r7.c     // Catch: java.lang.Exception -> L9d
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Exception -> L9d
            if (r0 != 0) goto Lb
            java.lang.String r0 = r7.c     // Catch: java.lang.Exception -> L9d
        La:
            return r0
        Lb:
            java.util.Map r2 = r8.getHeaderFields()     // Catch: java.lang.Exception -> L9d
            if (r2 == 0) goto L69
            java.util.Set r0 = r2.keySet()     // Catch: java.lang.Exception -> L9d
            java.util.Iterator r3 = r0.iterator()     // Catch: java.lang.Exception -> L9d
        L19:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Exception -> L9d
            if (r0 == 0) goto L69
            java.lang.Object r0 = r3.next()     // Catch: java.lang.Exception -> L9d
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L9d
            if (r0 == 0) goto L19
            java.lang.Object r1 = r2.get(r0)     // Catch: java.lang.Exception -> L9d
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Exception -> L9d
            if (r1 == 0) goto L19
            java.util.Iterator r4 = r1.iterator()     // Catch: java.lang.Exception -> L9d
        L33:
            boolean r1 = r4.hasNext()     // Catch: java.lang.Exception -> L9d
            if (r1 == 0) goto L19
            java.lang.Object r1 = r4.next()     // Catch: java.lang.Exception -> L9d
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L9d
            if (r1 == 0) goto L33
            java.lang.String r5 = "content-disposition"
            java.lang.String r6 = r0.toLowerCase()     // Catch: java.lang.Exception -> L9d
            boolean r5 = r5.equals(r6)     // Catch: java.lang.Exception -> L9d
            if (r5 == 0) goto L33
            java.lang.String r5 = ".*filename=(.*)"
            java.util.regex.Pattern r5 = java.util.regex.Pattern.compile(r5)     // Catch: java.lang.Exception -> L9d
            java.lang.String r1 = r1.toLowerCase()     // Catch: java.lang.Exception -> L9d
            java.util.regex.Matcher r1 = r5.matcher(r1)     // Catch: java.lang.Exception -> L9d
            boolean r5 = r1.find()     // Catch: java.lang.Exception -> L9d
            if (r5 == 0) goto L33
            r0 = 1
            java.lang.String r0 = r1.group(r0)     // Catch: java.lang.Exception -> L9d
            goto La
        L69:
            java.lang.String r0 = r7.getDownloadUrl()     // Catch: java.lang.Exception -> L9d
            java.lang.String r1 = r7.getDownloadUrl()     // Catch: java.lang.Exception -> L9d
            r2 = 47
            int r1 = r1.lastIndexOf(r2)     // Catch: java.lang.Exception -> L9d
            int r1 = r1 + 1
            java.lang.String r0 = r0.substring(r1)     // Catch: java.lang.Exception -> L9d
            boolean r1 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Exception -> L9d
            if (r1 == 0) goto La
        L83:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.util.UUID r1 = java.util.UUID.randomUUID()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".apk"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            goto La
        L9d:
            r0 = move-exception
            r0.printStackTrace()
            goto L83
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.proguard.t.a(java.net.HttpURLConnection):java.lang.String");
    }

    protected void a(int i, String str) {
        this.i = 5;
        com.tencent.bugly.beta.ui.c.a.a();
        s.a.b.remove(getDownloadUrl());
        com.tencent.bugly.beta.utils.e.a(new com.tencent.bugly.beta.global.d(10, this.d, this, Integer.valueOf(i), str));
    }

    protected void a() {
        this.k += System.currentTimeMillis() - this.m;
        p.a.a(this);
        this.m = System.currentTimeMillis();
        com.tencent.bugly.beta.ui.c.a.a();
        com.tencent.bugly.beta.utils.e.a(new com.tencent.bugly.beta.global.d(9, this.d, this));
    }

    protected void b() {
        this.i = 1;
        a();
        s.a.b.remove(getDownloadUrl());
        BetaReceiver.netListeners.remove(getDownloadUrl());
        com.tencent.bugly.beta.utils.e.a(new com.tencent.bugly.beta.global.d(8, this.d, this));
    }

    @Override // com.tencent.bugly.beta.download.DownloadTask
    public long getCostTime() {
        return this.k;
    }
}
