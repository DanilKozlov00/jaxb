package org.greenrobot.eventbus;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.greenrobot.eventbus.meta.SubscriberInfoIndex;

/* JADX INFO: loaded from: classes.dex */
public class EventBusBuilder {
    private static final ExecutorService l = Executors.newCachedThreadPool();
    boolean e;
    boolean g;
    boolean h;
    List<Class<?>> j;
    List<SubscriberInfoIndex> k;
    boolean a = true;
    boolean b = true;
    boolean c = true;
    boolean d = true;
    boolean f = true;
    ExecutorService i = l;

    EventBusBuilder() {
    }

    public EventBusBuilder a(boolean z) {
        this.a = z;
        return this;
    }

    public EventBusBuilder b(boolean z) {
        this.b = z;
        return this;
    }

    public EventBusBuilder c(boolean z) {
        this.c = z;
        return this;
    }

    public EventBusBuilder d(boolean z) {
        this.d = z;
        return this;
    }

    public EventBusBuilder e(boolean z) {
        this.e = z;
        return this;
    }

    public EventBusBuilder f(boolean z) {
        this.f = z;
        return this;
    }

    public EventBusBuilder a(ExecutorService executorService) {
        this.i = executorService;
        return this;
    }

    public EventBusBuilder a(Class<?> cls) {
        if (this.j == null) {
            this.j = new ArrayList();
        }
        this.j.add(cls);
        return this;
    }

    public EventBusBuilder g(boolean z) {
        this.g = z;
        return this;
    }

    public EventBusBuilder h(boolean z) {
        this.h = z;
        return this;
    }

    public EventBusBuilder a(SubscriberInfoIndex subscriberInfoIndex) {
        if (this.k == null) {
            this.k = new ArrayList();
        }
        this.k.add(subscriberInfoIndex);
        return this;
    }

    public EventBus a() {
        EventBus eventBus;
        synchronized (EventBus.class) {
            if (EventBus.b != null) {
                throw new EventBusException("Default instance already exists. It may be only set once before it's used the first time to ensure consistent behavior.");
            }
            EventBus.b = b();
            eventBus = EventBus.b;
        }
        return eventBus;
    }

    public EventBus b() {
        return new EventBus(this);
    }
}
