package org.greenrobot.eventbus.util;

import android.util.Log;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes.dex */
public class ExceptionToResourceMapping {
    public final Map<Class<? extends Throwable>, Integer> a = new HashMap();

    public Integer a(Throwable th) {
        int i = 20;
        Throwable cause = th;
        do {
            Integer numB = b(cause);
            if (numB != null) {
                return numB;
            }
            cause = cause.getCause();
            i--;
            if (i <= 0 || cause == th) {
                break;
            }
        } while (cause != null);
        Log.d(EventBus.a, "No specific message ressource ID found for " + th);
        return null;
    }

    protected Integer b(Throwable th) {
        Class<?> cls = th.getClass();
        Integer value = this.a.get(cls);
        if (value != null) {
            return value;
        }
        Class<? extends Throwable> cls2 = null;
        Iterator<Map.Entry<Class<? extends Throwable>, Integer>> it = this.a.entrySet().iterator();
        while (true) {
            Integer num = value;
            if (it.hasNext()) {
                Map.Entry<Class<? extends Throwable>, Integer> next = it.next();
                Class<? extends Throwable> key = next.getKey();
                if (key.isAssignableFrom(cls) && (cls2 == null || cls2.isAssignableFrom(key))) {
                    value = next.getValue();
                } else {
                    key = cls2;
                    value = num;
                }
                cls2 = key;
            } else {
                return num;
            }
        }
    }

    public ExceptionToResourceMapping a(Class<? extends Throwable> cls, int i) {
        this.a.put(cls, Integer.valueOf(i));
        return this;
    }
}
