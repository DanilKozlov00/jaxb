package org.greenrobot.eventbus;

/* JADX INFO: loaded from: classes.dex */
public final class SubscriberExceptionEvent {
    public final EventBus a;
    public final Throwable b;
    public final Object c;
    public final Object d;

    public SubscriberExceptionEvent(EventBus eventBus, Throwable th, Object obj, Object obj2) {
        this.a = eventBus;
        this.b = th;
        this.c = obj;
        this.d = obj2;
    }
}
