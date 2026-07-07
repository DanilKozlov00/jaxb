package org.greenrobot.eventbus;

import android.os.Looper;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class EventBus {
    static volatile EventBus b;
    private final Map<Class<?>, CopyOnWriteArrayList<Subscription>> e;
    private final Map<Object, List<Class<?>>> f;
    private final Map<Class<?>, Object> g;
    private final ThreadLocal<PostingThreadState> h;
    private final HandlerPoster i;
    private final BackgroundPoster j;
    private final AsyncPoster k;
    private final SubscriberMethodFinder l;
    private final ExecutorService m;
    private final boolean n;
    private final boolean o;
    private final boolean p;
    private final boolean q;
    private final boolean r;
    private final boolean s;
    private final int t;
    public static String a = "EventBus";
    private static final EventBusBuilder c = new EventBusBuilder();
    private static final Map<Class<?>, List<Class<?>>> d = new HashMap();

    interface PostCallback {
        void a(List<SubscriberExceptionEvent> list);
    }

    public static EventBus a() {
        if (b == null) {
            synchronized (EventBus.class) {
                if (b == null) {
                    b = new EventBus();
                }
            }
        }
        return b;
    }

    public static EventBusBuilder b() {
        return new EventBusBuilder();
    }

    public static void c() {
        SubscriberMethodFinder.a();
        d.clear();
    }

    public EventBus() {
        this(c);
    }

    EventBus(EventBusBuilder eventBusBuilder) {
        this.h = new ThreadLocal<PostingThreadState>() { // from class: org.greenrobot.eventbus.EventBus.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // java.lang.ThreadLocal
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public PostingThreadState initialValue() {
                return new PostingThreadState();
            }
        };
        this.e = new HashMap();
        this.f = new HashMap();
        this.g = new ConcurrentHashMap();
        this.i = new HandlerPoster(this, Looper.getMainLooper(), 10);
        this.j = new BackgroundPoster(this);
        this.k = new AsyncPoster(this);
        this.t = eventBusBuilder.k != null ? eventBusBuilder.k.size() : 0;
        this.l = new SubscriberMethodFinder(eventBusBuilder.k, eventBusBuilder.h, eventBusBuilder.g);
        this.o = eventBusBuilder.a;
        this.p = eventBusBuilder.b;
        this.q = eventBusBuilder.c;
        this.r = eventBusBuilder.d;
        this.n = eventBusBuilder.e;
        this.s = eventBusBuilder.f;
        this.m = eventBusBuilder.i;
    }

    public void a(Object obj) {
        List<SubscriberMethod> listA = this.l.a(obj.getClass());
        synchronized (this) {
            Iterator<SubscriberMethod> it = listA.iterator();
            while (it.hasNext()) {
                a(obj, it.next());
            }
        }
    }

    private void a(Object obj, SubscriberMethod subscriberMethod) {
        CopyOnWriteArrayList<Subscription> copyOnWriteArrayList;
        Class<?> cls = subscriberMethod.c;
        Subscription subscription = new Subscription(obj, subscriberMethod);
        CopyOnWriteArrayList<Subscription> copyOnWriteArrayList2 = this.e.get(cls);
        if (copyOnWriteArrayList2 == null) {
            CopyOnWriteArrayList<Subscription> copyOnWriteArrayList3 = new CopyOnWriteArrayList<>();
            this.e.put(cls, copyOnWriteArrayList3);
            copyOnWriteArrayList = copyOnWriteArrayList3;
        } else {
            if (copyOnWriteArrayList2.contains(subscription)) {
                throw new EventBusException("Subscriber " + obj.getClass() + " already registered to event " + cls);
            }
            copyOnWriteArrayList = copyOnWriteArrayList2;
        }
        int size = copyOnWriteArrayList.size();
        for (int i = 0; i <= size; i++) {
            if (i == size || subscriberMethod.d > copyOnWriteArrayList.get(i).b.d) {
                copyOnWriteArrayList.add(i, subscription);
                break;
            }
        }
        List<Class<?>> arrayList = this.f.get(obj);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.f.put(obj, arrayList);
        }
        arrayList.add(cls);
        if (subscriberMethod.e) {
            if (this.s) {
                for (Map.Entry<Class<?>, Object> entry : this.g.entrySet()) {
                    if (cls.isAssignableFrom(entry.getKey())) {
                        b(subscription, entry.getValue());
                    }
                }
                return;
            }
            b(subscription, this.g.get(cls));
        }
    }

    private void b(Subscription subscription, Object obj) {
        if (obj != null) {
            a(subscription, obj, Looper.getMainLooper() == Looper.myLooper());
        }
    }

    public synchronized boolean b(Object obj) {
        return this.f.containsKey(obj);
    }

    private void a(Object obj, Class<?> cls) {
        int i;
        CopyOnWriteArrayList<Subscription> copyOnWriteArrayList = this.e.get(cls);
        if (copyOnWriteArrayList != null) {
            int size = copyOnWriteArrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Subscription subscription = copyOnWriteArrayList.get(i2);
                if (subscription.a == obj) {
                    subscription.c = false;
                    copyOnWriteArrayList.remove(i2);
                    i = i2 - 1;
                    size--;
                } else {
                    i = i2;
                }
                i2 = i + 1;
            }
        }
    }

    public synchronized void c(Object obj) {
        List<Class<?>> list = this.f.get(obj);
        if (list != null) {
            Iterator<Class<?>> it = list.iterator();
            while (it.hasNext()) {
                a(obj, it.next());
            }
            this.f.remove(obj);
        } else {
            Log.w(a, "Subscriber to unregister was not registered before: " + obj.getClass());
        }
    }

    public void d(Object obj) {
        PostingThreadState postingThreadState = this.h.get();
        List<Object> list = postingThreadState.a;
        list.add(obj);
        if (!postingThreadState.b) {
            postingThreadState.c = Looper.getMainLooper() == Looper.myLooper();
            postingThreadState.b = true;
            if (postingThreadState.f) {
                throw new EventBusException("Internal error. Abort state was not reset");
            }
            while (!list.isEmpty()) {
                try {
                    a(list.remove(0), postingThreadState);
                } finally {
                    postingThreadState.b = false;
                    postingThreadState.c = false;
                }
            }
        }
    }

    public void e(Object obj) {
        PostingThreadState postingThreadState = this.h.get();
        if (!postingThreadState.b) {
            throw new EventBusException("This method may only be called from inside event handling methods on the posting thread");
        }
        if (obj == null) {
            throw new EventBusException("Event may not be null");
        }
        if (postingThreadState.e != obj) {
            throw new EventBusException("Only the currently handled event may be aborted");
        }
        if (postingThreadState.d.b.b != ThreadMode.POSTING) {
            throw new EventBusException(" event handlers may only abort the incoming event");
        }
        postingThreadState.f = true;
    }

    public void f(Object obj) {
        synchronized (this.g) {
            this.g.put(obj.getClass(), obj);
        }
        d(obj);
    }

    public <T> T a(Class<T> cls) {
        T tCast;
        synchronized (this.g) {
            tCast = cls.cast(this.g.get(cls));
        }
        return tCast;
    }

    public <T> T b(Class<T> cls) {
        T tCast;
        synchronized (this.g) {
            tCast = cls.cast(this.g.remove(cls));
        }
        return tCast;
    }

    public boolean g(Object obj) {
        boolean z;
        synchronized (this.g) {
            Class<?> cls = obj.getClass();
            if (obj.equals(this.g.get(cls))) {
                this.g.remove(cls);
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    public void d() {
        synchronized (this.g) {
            this.g.clear();
        }
    }

    public boolean c(Class<?> cls) {
        CopyOnWriteArrayList<Subscription> copyOnWriteArrayList;
        List<Class<?>> listD = d(cls);
        if (listD != null) {
            int size = listD.size();
            for (int i = 0; i < size; i++) {
                Class<?> cls2 = listD.get(i);
                synchronized (this) {
                    copyOnWriteArrayList = this.e.get(cls2);
                }
                if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    private void a(Object obj, PostingThreadState postingThreadState) throws Error {
        boolean zA;
        Class<?> cls = obj.getClass();
        if (this.s) {
            List<Class<?>> listD = d(cls);
            int size = listD.size();
            boolean zA2 = false;
            for (int i = 0; i < size; i++) {
                zA2 |= a(obj, postingThreadState, listD.get(i));
            }
            zA = zA2;
        } else {
            zA = a(obj, postingThreadState, cls);
        }
        if (!zA) {
            if (this.p) {
                Log.d(a, "No subscribers registered for event " + cls);
            }
            if (this.r && cls != NoSubscriberEvent.class && cls != SubscriberExceptionEvent.class) {
                d(new NoSubscriberEvent(this, obj));
            }
        }
    }

    private boolean a(Object obj, PostingThreadState postingThreadState, Class<?> cls) {
        CopyOnWriteArrayList<Subscription> copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = this.e.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        for (Subscription subscription : copyOnWriteArrayList) {
            postingThreadState.e = obj;
            postingThreadState.d = subscription;
            try {
                a(subscription, obj, postingThreadState.c);
                if (postingThreadState.f) {
                    break;
                }
            } finally {
                postingThreadState.e = null;
                postingThreadState.d = null;
                postingThreadState.f = false;
            }
        }
        return true;
    }

    private void a(Subscription subscription, Object obj, boolean z) {
        switch (subscription.b.b) {
            case POSTING:
                a(subscription, obj);
                return;
            case MAIN:
                if (z) {
                    a(subscription, obj);
                    return;
                } else {
                    this.i.a(subscription, obj);
                    return;
                }
            case BACKGROUND:
                if (z) {
                    this.j.a(subscription, obj);
                    return;
                } else {
                    a(subscription, obj);
                    return;
                }
            case ASYNC:
                this.k.a(subscription, obj);
                return;
            default:
                throw new IllegalStateException("Unknown thread mode: " + subscription.b.b);
        }
    }

    private static List<Class<?>> d(Class<?> cls) {
        List<Class<?>> arrayList;
        synchronized (d) {
            arrayList = d.get(cls);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                for (Class<?> superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
                    arrayList.add(superclass);
                    a(arrayList, superclass.getInterfaces());
                }
                d.put(cls, arrayList);
            }
        }
        return arrayList;
    }

    static void a(List<Class<?>> list, Class<?>[] clsArr) {
        for (Class<?> cls : clsArr) {
            if (!list.contains(cls)) {
                list.add(cls);
                a(list, cls.getInterfaces());
            }
        }
    }

    void a(PendingPost pendingPost) {
        Object obj = pendingPost.a;
        Subscription subscription = pendingPost.b;
        PendingPost.a(pendingPost);
        if (subscription.c) {
            a(subscription, obj);
        }
    }

    void a(Subscription subscription, Object obj) {
        try {
            subscription.b.a.invoke(subscription.a, obj);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException("Unexpected exception", e);
        } catch (InvocationTargetException e2) {
            a(subscription, obj, e2.getCause());
        }
    }

    private void a(Subscription subscription, Object obj, Throwable th) {
        if (obj instanceof SubscriberExceptionEvent) {
            if (this.o) {
                Log.e(a, "SubscriberExceptionEvent subscriber " + subscription.a.getClass() + " threw an exception", th);
                SubscriberExceptionEvent subscriberExceptionEvent = (SubscriberExceptionEvent) obj;
                Log.e(a, "Initial event " + subscriberExceptionEvent.c + " caused exception in " + subscriberExceptionEvent.d, subscriberExceptionEvent.b);
                return;
            }
            return;
        }
        if (this.n) {
            throw new EventBusException("Invoking subscriber failed", th);
        }
        if (this.o) {
            Log.e(a, "Could not dispatch event: " + obj.getClass() + " to subscribing class " + subscription.a.getClass(), th);
        }
        if (this.q) {
            d(new SubscriberExceptionEvent(this, th, obj, subscription.a));
        }
    }

    static final class PostingThreadState {
        final List<Object> a = new ArrayList();
        boolean b;
        boolean c;
        Subscription d;
        Object e;
        boolean f;

        PostingThreadState() {
        }
    }

    ExecutorService e() {
        return this.m;
    }

    public String toString() {
        return "EventBus[indexCount=" + this.t + ", eventInheritance=" + this.s + "]";
    }
}
