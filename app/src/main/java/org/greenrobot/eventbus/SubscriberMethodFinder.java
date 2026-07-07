package org.greenrobot.eventbus;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.greenrobot.eventbus.meta.SubscriberInfo;
import org.greenrobot.eventbus.meta.SubscriberInfoIndex;

/* JADX INFO: loaded from: classes.dex */
class SubscriberMethodFinder {
    private static final int a = 64;
    private static final int b = 4096;
    private static final int c = 5192;
    private static final int h = 4;
    private List<SubscriberInfoIndex> e;
    private final boolean f;
    private final boolean g;
    private static final Map<Class<?>, List<SubscriberMethod>> d = new ConcurrentHashMap();
    private static final FindState[] i = new FindState[4];

    SubscriberMethodFinder(List<SubscriberInfoIndex> list, boolean z, boolean z2) {
        this.e = list;
        this.f = z;
        this.g = z2;
    }

    List<SubscriberMethod> a(Class<?> cls) {
        List<SubscriberMethod> listB = d.get(cls);
        if (listB == null) {
            if (this.g) {
                listB = c(cls);
            } else {
                listB = b(cls);
            }
            if (listB.isEmpty()) {
                throw new EventBusException("Subscriber " + cls + " and its super classes have no public methods with the @Subscribe annotation");
            }
            d.put(cls, listB);
        }
        return listB;
    }

    private List<SubscriberMethod> b(Class<?> cls) {
        FindState findStateB = b();
        findStateB.a(cls);
        while (findStateB.f != null) {
            findStateB.h = b(findStateB);
            if (findStateB.h != null) {
                for (SubscriberMethod subscriberMethod : findStateB.h.d()) {
                    if (findStateB.a(subscriberMethod.a, subscriberMethod.c)) {
                        findStateB.a.add(subscriberMethod);
                    }
                }
            } else {
                c(findStateB);
            }
            findStateB.b();
        }
        return a(findStateB);
    }

    private List<SubscriberMethod> a(FindState findState) {
        ArrayList arrayList = new ArrayList(findState.a);
        findState.a();
        synchronized (i) {
            int i2 = 0;
            while (true) {
                if (i2 >= 4) {
                    break;
                }
                if (i[i2] != null) {
                    i2++;
                } else {
                    i[i2] = findState;
                    break;
                }
            }
        }
        return arrayList;
    }

    private FindState b() {
        synchronized (i) {
            for (int i2 = 0; i2 < 4; i2++) {
                FindState findState = i[i2];
                if (findState != null) {
                    i[i2] = null;
                    return findState;
                }
            }
            return new FindState();
        }
    }

    private SubscriberInfo b(FindState findState) {
        if (findState.h != null && findState.h.b() != null) {
            SubscriberInfo subscriberInfoB = findState.h.b();
            if (findState.f == subscriberInfoB.a()) {
                return subscriberInfoB;
            }
        }
        if (this.e != null) {
            Iterator<SubscriberInfoIndex> it = this.e.iterator();
            while (it.hasNext()) {
                SubscriberInfo subscriberInfoA = it.next().a(findState.f);
                if (subscriberInfoA != null) {
                    return subscriberInfoA;
                }
            }
        }
        return null;
    }

    private List<SubscriberMethod> c(Class<?> cls) {
        FindState findStateB = b();
        findStateB.a(cls);
        while (findStateB.f != null) {
            c(findStateB);
            findStateB.b();
        }
        return a(findStateB);
    }

    private void c(FindState findState) {
        Method[] declaredMethods;
        try {
            declaredMethods = findState.f.getDeclaredMethods();
        } catch (Throwable th) {
            Method[] methods = findState.f.getMethods();
            findState.g = true;
            declaredMethods = methods;
        }
        for (Method method : declaredMethods) {
            int modifiers = method.getModifiers();
            if ((modifiers & 1) != 0 && (modifiers & c) == 0) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 1) {
                    Subscribe subscribe = (Subscribe) method.getAnnotation(Subscribe.class);
                    if (subscribe != null) {
                        Class<?> cls = parameterTypes[0];
                        if (findState.a(method, cls)) {
                            findState.a.add(new SubscriberMethod(method, cls, subscribe.threadMode(), subscribe.priority(), subscribe.sticky()));
                        }
                    }
                } else if (this.f && method.isAnnotationPresent(Subscribe.class)) {
                    throw new EventBusException("@Subscribe method " + (method.getDeclaringClass().getName() + "." + method.getName()) + "must have exactly 1 parameter but has " + parameterTypes.length);
                }
            } else if (this.f && method.isAnnotationPresent(Subscribe.class)) {
                throw new EventBusException((method.getDeclaringClass().getName() + "." + method.getName()) + " is a illegal @Subscribe method: must be public, non-static, and non-abstract");
            }
        }
    }

    static void a() {
        d.clear();
    }

    static class FindState {
        final List<SubscriberMethod> a = new ArrayList();
        final Map<Class, Object> b = new HashMap();
        final Map<String, Class> c = new HashMap();
        final StringBuilder d = new StringBuilder(128);
        Class<?> e;
        Class<?> f;
        boolean g;
        SubscriberInfo h;

        FindState() {
        }

        void a(Class<?> cls) {
            this.f = cls;
            this.e = cls;
            this.g = false;
            this.h = null;
        }

        void a() {
            this.a.clear();
            this.b.clear();
            this.c.clear();
            this.d.setLength(0);
            this.e = null;
            this.f = null;
            this.g = false;
            this.h = null;
        }

        boolean a(Method method, Class<?> cls) {
            Object objPut = this.b.put(cls, method);
            if (objPut == null) {
                return true;
            }
            if (objPut instanceof Method) {
                if (!b((Method) objPut, cls)) {
                    throw new IllegalStateException();
                }
                this.b.put(cls, this);
            }
            return b(method, cls);
        }

        private boolean b(Method method, Class<?> cls) {
            this.d.setLength(0);
            this.d.append(method.getName());
            this.d.append('>').append(cls.getName());
            String string = this.d.toString();
            Class<?> declaringClass = method.getDeclaringClass();
            Class clsPut = this.c.put(string, declaringClass);
            if (clsPut == null || clsPut.isAssignableFrom(declaringClass)) {
                return true;
            }
            this.c.put(string, clsPut);
            return false;
        }

        void b() {
            if (this.g) {
                this.f = null;
                return;
            }
            this.f = this.f.getSuperclass();
            String name = this.f.getName();
            if (name.startsWith("java.") || name.startsWith("javax.") || name.startsWith("android.")) {
                this.f = null;
            }
        }
    }
}
