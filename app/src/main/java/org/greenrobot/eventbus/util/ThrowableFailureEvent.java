package org.greenrobot.eventbus.util;

/* JADX INFO: loaded from: classes.dex */
public class ThrowableFailureEvent implements HasExecutionScope {
    protected final Throwable a;
    protected final boolean b;
    private Object c;

    public ThrowableFailureEvent(Throwable th) {
        this.a = th;
        this.b = false;
    }

    public ThrowableFailureEvent(Throwable th, boolean z) {
        this.a = th;
        this.b = z;
    }

    public Throwable b() {
        return this.a;
    }

    public boolean c() {
        return this.b;
    }

    @Override // org.greenrobot.eventbus.util.HasExecutionScope
    public Object a() {
        return this.c;
    }

    @Override // org.greenrobot.eventbus.util.HasExecutionScope
    public void a(Object obj) {
        this.c = obj;
    }
}
