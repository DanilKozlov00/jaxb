package com.tencent.tinker.loader.hotplug.handler;

import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Build;
import android.os.IBinder;
import android.os.Message;
import android.util.Log;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import com.tencent.tinker.loader.hotplug.IncrementComponentManager;
import com.tencent.tinker.loader.hotplug.interceptor.HandlerMessageInterceptor;
import com.tencent.tinker.loader.shareutil.ShareIntentUtil;
import com.tencent.tinker.loader.shareutil.ShareReflectUtil;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: classes.dex */
public class MHMessageHandler implements HandlerMessageInterceptor.MessageHandler {
    private static final int LAUNCH_ACTIVITY;
    private static final String TAG = "Tinker.MHMsgHndlr";
    private final Context mContext;

    static {
        int i = 100;
        if (Build.VERSION.SDK_INT < 27) {
            try {
                i = ShareReflectUtil.findField(Class.forName("android.app.ActivityThread$H"), "LAUNCH_ACTIVITY").getInt(null);
            } catch (Throwable th) {
            }
        }
        LAUNCH_ACTIVITY = i;
    }

    public MHMessageHandler(Context context) {
        Context context2;
        do {
            context2 = context;
            if (!(context2 instanceof ContextWrapper)) {
                break;
            } else {
                context = ((ContextWrapper) context2).getBaseContext();
            }
        } while (context != null);
        this.mContext = context2;
    }

    @Override // com.tencent.tinker.loader.hotplug.interceptor.HandlerMessageInterceptor.MessageHandler
    public boolean handleMessage(Message message) {
        if (message.what == LAUNCH_ACTIVITY) {
            try {
                Object obj = message.obj;
                if (obj == null) {
                    Log.w(TAG, "msg: [" + message.what + "] has no 'obj' value.");
                } else {
                    Intent intent = (Intent) ShareReflectUtil.findField(obj, "intent").get(obj);
                    if (intent == null) {
                        Log.w(TAG, "cannot fetch intent from message received by mH.");
                    } else {
                        ShareIntentUtil.fixIntentClassLoader(intent, this.mContext.getClassLoader());
                        ComponentName componentName = (ComponentName) intent.getParcelableExtra(EnvConsts.INTENT_EXTRA_OLD_COMPONENT);
                        if (componentName == null) {
                            Log.w(TAG, "oldComponent was null, start " + intent.getComponent() + " next.");
                        } else {
                            ActivityInfo activityInfo = (ActivityInfo) ShareReflectUtil.findField(obj, "activityInfo").get(obj);
                            if (activityInfo != null) {
                                ActivityInfo activityInfoQueryActivityInfo = IncrementComponentManager.queryActivityInfo(componentName.getClassName());
                                if (activityInfoQueryActivityInfo == null) {
                                    Log.e(TAG, "Failed to query target activity's info, perhaps the target is not hotpluged component. Target: " + componentName.getClassName());
                                } else {
                                    fixActivityScreenOrientation(obj, activityInfoQueryActivityInfo.screenOrientation);
                                    fixStubActivityInfo(activityInfo, activityInfoQueryActivityInfo);
                                    intent.setComponent(componentName);
                                    intent.removeExtra(EnvConsts.INTENT_EXTRA_OLD_COMPONENT);
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                Log.e(TAG, "exception in handleMessage.", th);
            }
        }
        return false;
    }

    private void fixStubActivityInfo(ActivityInfo activityInfo, ActivityInfo activityInfo2) {
        copyInstanceFields(activityInfo2, activityInfo);
    }

    private <T> void copyInstanceFields(T t, T t2) {
        if (t != null && t2 != null) {
            for (Class<?> superclass = t.getClass(); !superclass.equals(Object.class); superclass = superclass.getSuperclass()) {
                for (Field field : superclass.getDeclaredFields()) {
                    if (!field.isSynthetic() && !Modifier.isStatic(field.getModifiers())) {
                        if (!field.isAccessible()) {
                            field.setAccessible(true);
                        }
                        try {
                            field.set(t2, field.get(t));
                        } catch (Throwable th) {
                        }
                    }
                }
            }
        }
    }

    private void fixActivityScreenOrientation(Object obj, int i) {
        if (i == -1) {
            i = 2;
        }
        try {
            Object obj2 = ShareReflectUtil.findField(obj, "token").get(obj);
            Object objInvoke = ShareReflectUtil.findMethod(Class.forName("android.app.ActivityManagerNative"), "getDefault", (Class<?>[]) new Class[0]).invoke(null, new Object[0]);
            ShareReflectUtil.findMethod(objInvoke, "setRequestedOrientation", (Class<?>[]) new Class[]{IBinder.class, Integer.TYPE}).invoke(objInvoke, obj2, Integer.valueOf(i));
        } catch (Throwable th) {
            Log.e(TAG, "Failed to fix screen orientation.", th);
        }
    }
}
