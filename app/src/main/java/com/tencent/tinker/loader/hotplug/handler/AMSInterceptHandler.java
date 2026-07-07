package com.tencent.tinker.loader.hotplug.handler;

import android.R;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import com.tencent.tinker.loader.hotplug.ActivityStubManager;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import com.tencent.tinker.loader.hotplug.IncrementComponentManager;
import com.tencent.tinker.loader.hotplug.interceptor.ServiceBinderInterceptor;
import com.tencent.tinker.loader.shareutil.ShareIntentUtil;
import com.tencent.tinker.loader.shareutil.ShareReflectUtil;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class AMSInterceptHandler implements ServiceBinderInterceptor.BinderInvocationHandler {
    private static final int INTENT_SENDER_ACTIVITY;
    private static final String TAG = "Tinker.AMSIntrcptHndlr";
    private static final int[] TRANSLUCENT_ATTR_ID = {R.attr.windowIsTranslucent};
    private final Context mContext;

    static {
        int iIntValue;
        if (Build.VERSION.SDK_INT < 27) {
            try {
                iIntValue = ((Integer) ShareReflectUtil.findField((Class<?>) ActivityManager.class, "INTENT_SENDER_ACTIVITY").get(null)).intValue();
            } catch (Throwable th) {
                th.printStackTrace();
                iIntValue = 2;
            }
        } else {
            iIntValue = 2;
        }
        INTENT_SENDER_ACTIVITY = iIntValue;
    }

    public AMSInterceptHandler(Context context) {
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

    @Override // com.tencent.tinker.loader.hotplug.interceptor.ServiceBinderInterceptor.BinderInvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        String name = method.getName();
        if ("startActivity".equals(name)) {
            return handleStartActivity(obj, method, objArr);
        }
        if ("startActivities".equals(name)) {
            return handleStartActivities(obj, method, objArr);
        }
        if ("startActivityAndWait".equals(name)) {
            return handleStartActivity(obj, method, objArr);
        }
        if ("startActivityWithConfig".equals(name)) {
            return handleStartActivity(obj, method, objArr);
        }
        if ("startActivityAsUser".equals(name)) {
            return handleStartActivity(obj, method, objArr);
        }
        if ("getIntentSender".equals(name)) {
            return handleGetIntentSender(obj, method, objArr);
        }
        return method.invoke(obj, objArr);
    }

    private Object handleStartActivity(Object obj, Method method, Object[] objArr) throws Throwable {
        int i;
        int i2 = 0;
        while (true) {
            if (i2 >= objArr.length) {
                i = -1;
                break;
            }
            if (objArr[i2] instanceof Intent) {
                i = i2;
                break;
            }
            i2++;
        }
        if (i != -1) {
            Intent intent = new Intent((Intent) objArr[i]);
            processActivityIntent(intent);
            objArr[i] = intent;
        }
        return method.invoke(obj, objArr);
    }

    private Object handleStartActivities(Object obj, Method method, Object[] objArr) throws Throwable {
        int i = 0;
        while (true) {
            if (i >= objArr.length) {
                i = -1;
                break;
            }
            if (objArr[i] instanceof Intent[]) {
                break;
            }
            i++;
        }
        if (i != -1) {
            Intent[] intentArr = (Intent[]) objArr[i];
            for (int i2 = 0; i2 < intentArr.length; i2++) {
                Intent intent = new Intent(intentArr[i2]);
                processActivityIntent(intent);
                intentArr[i2] = intent;
            }
        }
        return method.invoke(obj, objArr);
    }

    private Object handleGetIntentSender(Object obj, Method method, Object[] objArr) throws Throwable {
        int i;
        int i2 = 0;
        while (true) {
            if (i2 >= objArr.length) {
                i = -1;
                break;
            }
            if (objArr[i2] instanceof Intent[]) {
                i = i2;
                break;
            }
            i2++;
        }
        if (i != -1 && ((Integer) objArr[0]).intValue() == INTENT_SENDER_ACTIVITY) {
            Intent[] intentArr = (Intent[]) objArr[i];
            for (int i3 = 0; i3 < intentArr.length; i3++) {
                Intent intent = new Intent(intentArr[i3]);
                processActivityIntent(intent);
                intentArr[i3] = intent;
            }
        }
        return method.invoke(obj, objArr);
    }

    private void processActivityIntent(Intent intent) {
        String className;
        String str;
        if (intent.getComponent() != null) {
            String packageName = intent.getComponent().getPackageName();
            className = intent.getComponent().getClassName();
            str = packageName;
        } else {
            ResolveInfo resolveInfoResolveActivity = this.mContext.getPackageManager().resolveActivity(intent, 0);
            if (resolveInfoResolveActivity == null) {
                resolveInfoResolveActivity = IncrementComponentManager.resolveIntent(intent);
            }
            if (resolveInfoResolveActivity == null || resolveInfoResolveActivity.filter == null || !resolveInfoResolveActivity.filter.hasCategory("android.intent.category.DEFAULT")) {
                className = null;
                str = null;
            } else {
                String str2 = resolveInfoResolveActivity.activityInfo.packageName;
                className = resolveInfoResolveActivity.activityInfo.name;
                str = str2;
            }
        }
        if (IncrementComponentManager.isIncrementActivity(className)) {
            ActivityInfo activityInfoQueryActivityInfo = IncrementComponentManager.queryActivityInfo(className);
            storeAndReplaceOriginalComponentName(intent, str, className, ActivityStubManager.assignStub(className, activityInfoQueryActivityInfo.launchMode, hasTransparentTheme(activityInfoQueryActivityInfo)));
        }
    }

    private void storeAndReplaceOriginalComponentName(Intent intent, String str, String str2, String str3) {
        ComponentName componentName = new ComponentName(str, str2);
        ShareIntentUtil.fixIntentClassLoader(intent, this.mContext.getClassLoader());
        intent.putExtra(EnvConsts.INTENT_EXTRA_OLD_COMPONENT, componentName);
        intent.setComponent(new ComponentName(str, str3));
    }

    private boolean hasTransparentTheme(ActivityInfo activityInfo) {
        boolean z = false;
        int themeResource = activityInfo.getThemeResource();
        Resources.Theme themeNewTheme = this.mContext.getResources().newTheme();
        themeNewTheme.applyStyle(themeResource, true);
        TypedArray typedArrayObtainStyledAttributes = null;
        try {
            typedArrayObtainStyledAttributes = themeNewTheme.obtainStyledAttributes(TRANSLUCENT_ATTR_ID);
            z = typedArrayObtainStyledAttributes.getBoolean(0, false);
            if (typedArrayObtainStyledAttributes != null) {
                typedArrayObtainStyledAttributes.recycle();
            }
        } catch (Throwable th) {
            if (typedArrayObtainStyledAttributes != null) {
                typedArrayObtainStyledAttributes.recycle();
            }
            throw th;
        }
        return z;
    }
}
