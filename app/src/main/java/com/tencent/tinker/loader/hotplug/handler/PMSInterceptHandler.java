package com.tencent.tinker.loader.hotplug.handler;

import android.content.ComponentName;
import android.content.Intent;
import android.util.Log;
import com.tencent.tinker.loader.hotplug.IncrementComponentManager;
import com.tencent.tinker.loader.hotplug.interceptor.ServiceBinderInterceptor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class PMSInterceptHandler implements ServiceBinderInterceptor.BinderInvocationHandler {
    private static final String TAG = "Tinker.PMSIntrcptHndlr";

    @Override // com.tencent.tinker.loader.hotplug.interceptor.ServiceBinderInterceptor.BinderInvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        String name = method.getName();
        if ("getActivityInfo".equals(name)) {
            return handleGetActivityInfo(obj, method, objArr);
        }
        if ("resolveIntent".equals(name)) {
            return handleResolveIntent(obj, method, objArr);
        }
        return method.invoke(obj, objArr);
    }

    private Object handleGetActivityInfo(Object obj, Method method, Object[] objArr) throws Throwable {
        ComponentName componentName;
        Class<?>[] exceptionTypes = method.getExceptionTypes();
        try {
            Object objInvoke = method.invoke(obj, objArr);
            if (objInvoke == null) {
                int i = 0;
                while (true) {
                    if (i >= objArr.length) {
                        componentName = null;
                        break;
                    }
                    if (objArr[i] instanceof ComponentName) {
                        Log.i(TAG, "locate componentName field of " + method.getName() + " done at idx: " + i);
                        componentName = (ComponentName) objArr[i];
                        break;
                    }
                    i++;
                }
                if (componentName != null) {
                    return IncrementComponentManager.queryActivityInfo(componentName.getClassName());
                }
                Log.w(TAG, "failed to locate componentName field of " + method.getName() + ", notice any crashes or mistakes after resolve works.");
                return null;
            }
            return objInvoke;
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            if (exceptionTypes != null && exceptionTypes.length > 0) {
                if (targetException != null) {
                    throw targetException;
                }
                throw e;
            }
            if (targetException == null) {
                targetException = e;
            }
            Log.e(TAG, "unexpected exception.", targetException);
            return null;
        } catch (Throwable th) {
            Log.e(TAG, "unexpected exception.", th);
            return null;
        }
    }

    private Object handleResolveIntent(Object obj, Method method, Object[] objArr) throws Throwable {
        Intent intent;
        Class<?>[] exceptionTypes = method.getExceptionTypes();
        try {
            Object objInvoke = method.invoke(obj, objArr);
            if (objInvoke == null) {
                Log.w(TAG, "failed to resolve activity in base package, try again in patch package.");
                int i = 0;
                while (true) {
                    if (i >= objArr.length) {
                        intent = null;
                        break;
                    }
                    if (objArr[i] instanceof Intent) {
                        Log.i(TAG, "locate intent field of " + method.getName() + " done at idx: " + i);
                        intent = (Intent) objArr[i];
                        break;
                    }
                    i++;
                }
                if (intent != null) {
                    return IncrementComponentManager.resolveIntent(intent);
                }
                Log.w(TAG, "failed to locate intent field of " + method.getName() + ", notice any crashes or mistakes after resolve works.");
                return null;
            }
            return objInvoke;
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            if (exceptionTypes != null && exceptionTypes.length > 0) {
                if (targetException != null) {
                    throw targetException;
                }
                throw e;
            }
            if (targetException == null) {
                targetException = e;
            }
            Log.e(TAG, "unexpected exception.", targetException);
            return null;
        } catch (Throwable th) {
            Log.e(TAG, "unexpected exception.", th);
            return null;
        }
    }
}
