package com.tencent.tinker.loader.hotplug;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.tinker.loader.shareutil.ShareReflectUtil;
import ecarx.app.CarSignalManager;
import ecarx.content.IntentHelper;
import ecarx.provider.ECarXSettings;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class IncrementComponentManager {
    private static final String TAG = "Tinker.IncrementCompMgr";
    private static final int TAG_ACTIVITY = 0;
    private static final int TAG_PROVIDER = 2;
    private static final int TAG_RECEIVER = 3;
    private static final int TAG_SERVICE = 1;
    private static Context sContext = null;
    private static String sPackageName = null;
    private static volatile boolean sInitialized = false;
    private static final Map<String, ActivityInfo> sClassNameToActivityInfoMap = new HashMap();
    private static final Map<String, IntentFilter> sClassNameToIntentFilterMap = new HashMap();
    private static final AttrTranslator<ActivityInfo> sActivityInfoAttrTranslator = new AttrTranslator<ActivityInfo>() { // from class: com.tencent.tinker.loader.hotplug.IncrementComponentManager.1
        @Override // com.tencent.tinker.loader.hotplug.IncrementComponentManager.AttrTranslator
        void onInit(Context context, int i, XmlPullParser xmlPullParser) {
            if (i == 0) {
                try {
                    if (xmlPullParser.getEventType() != 2 || !EnvConsts.ACTIVITY_MANAGER_SRVNAME.equals(xmlPullParser.getName())) {
                        throw new IllegalStateException("unexpected xml parser state when parsing incremental component manifest.");
                    }
                } catch (XmlPullParserException e) {
                    throw new IllegalStateException(e);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.tencent.tinker.loader.hotplug.IncrementComponentManager.AttrTranslator
        public void onTranslate(Context context, int i, String str, String str2, ActivityInfo activityInfo) {
            int identifier = 0;
            if ("name".equals(str)) {
                if (str2.charAt(0) == '.') {
                    activityInfo.name = context.getPackageName() + str2;
                    return;
                } else {
                    activityInfo.name = str2;
                    return;
                }
            }
            if ("parentActivityName".equals(str)) {
                if (Build.VERSION.SDK_INT >= 16) {
                    if (str2.charAt(0) == '.') {
                        activityInfo.parentActivityName = context.getPackageName() + str2;
                        return;
                    } else {
                        activityInfo.parentActivityName = str2;
                        return;
                    }
                }
                return;
            }
            if ("exported".equals(str)) {
                activityInfo.exported = "true".equalsIgnoreCase(str2);
                return;
            }
            if ("launchMode".equals(str)) {
                activityInfo.launchMode = parseLaunchMode(str2);
                return;
            }
            if ("theme".equals(str)) {
                activityInfo.theme = context.getResources().getIdentifier(str2, "style", context.getPackageName());
                return;
            }
            if ("uiOptions".equals(str)) {
                if (Build.VERSION.SDK_INT >= 14) {
                    activityInfo.uiOptions = Integer.decode(str2).intValue();
                    return;
                }
                return;
            }
            if ("permission".equals(str)) {
                activityInfo.permission = str2;
                return;
            }
            if ("taskAffinity".equals(str)) {
                activityInfo.taskAffinity = str2;
                return;
            }
            if ("multiprocess".equals(str)) {
                if ("true".equalsIgnoreCase(str2)) {
                    activityInfo.flags |= 1;
                    return;
                } else {
                    activityInfo.flags &= -2;
                    return;
                }
            }
            if ("finishOnTaskLaunch".equals(str)) {
                if ("true".equalsIgnoreCase(str2)) {
                    activityInfo.flags |= 2;
                    return;
                } else {
                    activityInfo.flags &= -3;
                    return;
                }
            }
            if ("clearTaskOnLaunch".equals(str)) {
                if ("true".equalsIgnoreCase(str2)) {
                    activityInfo.flags |= 4;
                    return;
                } else {
                    activityInfo.flags &= -5;
                    return;
                }
            }
            if ("noHistory".equals(str)) {
                if ("true".equalsIgnoreCase(str2)) {
                    activityInfo.flags |= 128;
                    return;
                } else {
                    activityInfo.flags &= -129;
                    return;
                }
            }
            if ("alwaysRetainTaskState".equals(str)) {
                if ("true".equalsIgnoreCase(str2)) {
                    activityInfo.flags |= 8;
                    return;
                } else {
                    activityInfo.flags &= -9;
                    return;
                }
            }
            if ("stateNotNeeded".equals(str)) {
                if ("true".equalsIgnoreCase(str2)) {
                    activityInfo.flags |= 16;
                    return;
                } else {
                    activityInfo.flags &= -17;
                    return;
                }
            }
            if ("excludeFromRecents".equals(str)) {
                if ("true".equalsIgnoreCase(str2)) {
                    activityInfo.flags |= 32;
                    return;
                } else {
                    activityInfo.flags &= -33;
                    return;
                }
            }
            if ("allowTaskReparenting".equals(str)) {
                if ("true".equalsIgnoreCase(str2)) {
                    activityInfo.flags |= 64;
                    return;
                } else {
                    activityInfo.flags &= -65;
                    return;
                }
            }
            if ("finishOnCloseSystemDialogs".equals(str)) {
                if ("true".equalsIgnoreCase(str2)) {
                    activityInfo.flags |= 256;
                    return;
                } else {
                    activityInfo.flags &= -257;
                    return;
                }
            }
            if ("showOnLockScreen".equals(str) || "showForAllUsers".equals(str)) {
                if (Build.VERSION.SDK_INT >= 23) {
                    int valueOfStaticIntField = ShareReflectUtil.getValueOfStaticIntField(ActivityInfo.class, "FLAG_SHOW_FOR_ALL_USERS", 0);
                    if ("true".equalsIgnoreCase(str2)) {
                        activityInfo.flags = valueOfStaticIntField | activityInfo.flags;
                        return;
                    } else {
                        activityInfo.flags = (valueOfStaticIntField ^ (-1)) & activityInfo.flags;
                        return;
                    }
                }
                return;
            }
            if ("immersive".equals(str)) {
                if (Build.VERSION.SDK_INT >= 18) {
                    if ("true".equalsIgnoreCase(str2)) {
                        activityInfo.flags |= 2048;
                        return;
                    } else {
                        activityInfo.flags &= -2049;
                        return;
                    }
                }
                return;
            }
            if ("hardwareAccelerated".equals(str)) {
                if (Build.VERSION.SDK_INT >= 11) {
                    if ("true".equalsIgnoreCase(str2)) {
                        activityInfo.flags |= 512;
                        return;
                    } else {
                        activityInfo.flags &= -513;
                        return;
                    }
                }
                return;
            }
            if ("documentLaunchMode".equals(str)) {
                if (Build.VERSION.SDK_INT >= 21) {
                    activityInfo.documentLaunchMode = Integer.decode(str2).intValue();
                    return;
                }
                return;
            }
            if ("maxRecents".equals(str)) {
                if (Build.VERSION.SDK_INT >= 21) {
                    activityInfo.maxRecents = Integer.decode(str2).intValue();
                    return;
                }
                return;
            }
            if ("configChanges".equals(str)) {
                activityInfo.configChanges = Integer.decode(str2).intValue();
                return;
            }
            if ("windowSoftInputMode".equals(str)) {
                activityInfo.softInputMode = Integer.decode(str2).intValue();
                return;
            }
            if ("persistableMode".equals(str)) {
                if (Build.VERSION.SDK_INT >= 21) {
                    activityInfo.persistableMode = Integer.decode(str2).intValue();
                    return;
                }
                return;
            }
            if ("allowEmbedded".equals(str)) {
                int valueOfStaticIntField2 = ShareReflectUtil.getValueOfStaticIntField(ActivityInfo.class, "FLAG_ALLOW_EMBEDDED", 0);
                if ("true".equalsIgnoreCase(str2)) {
                    activityInfo.flags = valueOfStaticIntField2 | activityInfo.flags;
                    return;
                } else {
                    activityInfo.flags = (valueOfStaticIntField2 ^ (-1)) & activityInfo.flags;
                    return;
                }
            }
            if ("autoRemoveFromRecents".equals(str)) {
                if (Build.VERSION.SDK_INT >= 21) {
                    if ("true".equalsIgnoreCase(str2)) {
                        activityInfo.flags |= 8192;
                        return;
                    } else {
                        activityInfo.flags &= -8193;
                        return;
                    }
                }
                return;
            }
            if ("relinquishTaskIdentity".equals(str)) {
                if (Build.VERSION.SDK_INT >= 21) {
                    if ("true".equalsIgnoreCase(str2)) {
                        activityInfo.flags |= 4096;
                        return;
                    } else {
                        activityInfo.flags &= -4097;
                        return;
                    }
                }
                return;
            }
            if ("resumeWhilePausing".equals(str)) {
                if (Build.VERSION.SDK_INT >= 21) {
                    if ("true".equalsIgnoreCase(str2)) {
                        activityInfo.flags |= 16384;
                        return;
                    } else {
                        activityInfo.flags &= -16385;
                        return;
                    }
                }
                return;
            }
            if ("screenOrientation".equals(str)) {
                activityInfo.screenOrientation = parseScreenOrientation(str2);
                return;
            }
            if ("label".equals(str)) {
                try {
                    identifier = context.getResources().getIdentifier(str2, "string", IncrementComponentManager.sPackageName);
                } catch (Throwable th) {
                }
                if (identifier != 0) {
                    activityInfo.labelRes = identifier;
                    return;
                } else {
                    activityInfo.nonLocalizedLabel = str2;
                    return;
                }
            }
            if ("icon".equals(str)) {
                try {
                    activityInfo.icon = context.getResources().getIdentifier(str2, null, IncrementComponentManager.sPackageName);
                } catch (Throwable th2) {
                }
            } else {
                if ("banner".equals(str)) {
                    if (Build.VERSION.SDK_INT >= 20) {
                        try {
                            activityInfo.banner = context.getResources().getIdentifier(str2, null, IncrementComponentManager.sPackageName);
                            return;
                        } catch (Throwable th3) {
                            return;
                        }
                    }
                    return;
                }
                if ("logo".equals(str)) {
                    try {
                        activityInfo.logo = context.getResources().getIdentifier(str2, null, IncrementComponentManager.sPackageName);
                    } catch (Throwable th4) {
                    }
                }
            }
        }

        private int parseLaunchMode(String str) {
            if ("standard".equalsIgnoreCase(str)) {
                return 0;
            }
            if ("singleTop".equalsIgnoreCase(str)) {
                return 1;
            }
            if ("singleTask".equalsIgnoreCase(str)) {
                return 2;
            }
            if ("singleInstance".equalsIgnoreCase(str)) {
                return 3;
            }
            Log.w(IncrementComponentManager.TAG, "Unknown launchMode: " + str);
            return 0;
        }

        private int parseScreenOrientation(String str) {
            if ("unspecified".equalsIgnoreCase(str)) {
                return -1;
            }
            if ("behind".equalsIgnoreCase(str)) {
                return 3;
            }
            if ("landscape".equalsIgnoreCase(str)) {
                return 0;
            }
            if ("portrait".equalsIgnoreCase(str)) {
                return 1;
            }
            if ("reverseLandscape".equalsIgnoreCase(str)) {
                return 8;
            }
            if ("reversePortrait".equalsIgnoreCase(str)) {
                return 9;
            }
            if ("sensorLandscape".equalsIgnoreCase(str)) {
                return 6;
            }
            if ("sensorPortrait".equalsIgnoreCase(str)) {
                return 7;
            }
            if ("sensor".equalsIgnoreCase(str)) {
                return 4;
            }
            if ("fullSensor".equalsIgnoreCase(str)) {
                return 10;
            }
            if ("nosensor".equalsIgnoreCase(str)) {
                return 5;
            }
            if ("user".equalsIgnoreCase(str)) {
                return 2;
            }
            if (Build.VERSION.SDK_INT >= 18 && "fullUser".equalsIgnoreCase(str)) {
                return 13;
            }
            if (Build.VERSION.SDK_INT >= 18 && "locked".equalsIgnoreCase(str)) {
                return 14;
            }
            if (Build.VERSION.SDK_INT < 18 || !"userLandscape".equalsIgnoreCase(str)) {
                return (Build.VERSION.SDK_INT < 18 || !"userPortrait".equalsIgnoreCase(str)) ? -1 : 12;
            }
            return 11;
        }
    };

    private static abstract class AttrTranslator<T_RESULT> {
        abstract void onTranslate(Context context, int i, String str, String str2, T_RESULT t_result);

        private AttrTranslator() {
        }

        final void translate(Context context, int i, XmlPullParser xmlPullParser, T_RESULT t_result) {
            onInit(context, i, xmlPullParser);
            int attributeCount = xmlPullParser.getAttributeCount();
            for (int i2 = 0; i2 < attributeCount; i2++) {
                if ("android".equals(xmlPullParser.getAttributePrefix(i2))) {
                    onTranslate(context, i, xmlPullParser.getAttributeName(i2), xmlPullParser.getAttributeValue(i2), t_result);
                }
            }
        }

        void onInit(Context context, int i, XmlPullParser xmlPullParser) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized boolean init(android.content.Context r9, com.tencent.tinker.loader.shareutil.ShareSecurityCheck r10) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.tinker.loader.hotplug.IncrementComponentManager.init(android.content.Context, com.tencent.tinker.loader.shareutil.ShareSecurityCheck):boolean");
    }

    private static synchronized ActivityInfo parseActivity(Context context, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        ActivityInfo activityInfo;
        activityInfo = new ActivityInfo();
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        activityInfo.applicationInfo = applicationInfo;
        activityInfo.packageName = sPackageName;
        activityInfo.processName = applicationInfo.processName;
        activityInfo.launchMode = 0;
        activityInfo.permission = applicationInfo.permission;
        activityInfo.screenOrientation = -1;
        activityInfo.taskAffinity = applicationInfo.taskAffinity;
        if (Build.VERSION.SDK_INT >= 11 && (applicationInfo.flags & CarSignalManager.da) != 0) {
            activityInfo.flags |= 512;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            activityInfo.documentLaunchMode = 0;
        }
        if (Build.VERSION.SDK_INT >= 14) {
            activityInfo.uiOptions = applicationInfo.uiOptions;
        }
        sActivityInfoAttrTranslator.translate(context, 0, xmlPullParser, activityInfo);
        int depth = xmlPullParser.getDepth();
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1 || (next == 3 && xmlPullParser.getDepth() <= depth)) {
                break;
            }
            if (next != 3 && next != 4) {
                String name = xmlPullParser.getName();
                if ("intent-filter".equalsIgnoreCase(name)) {
                    parseIntentFilter(context, activityInfo.name, xmlPullParser);
                } else if ("meta-data".equalsIgnoreCase(name)) {
                    parseMetaData(context, activityInfo, xmlPullParser);
                }
            }
        }
        return activityInfo;
    }

    private static synchronized void parseIntentFilter(Context context, String str, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        IntentFilter intentFilter = new IntentFilter();
        String attributeValue = xmlPullParser.getAttributeValue(null, "priority");
        if (!TextUtils.isEmpty(attributeValue)) {
            intentFilter.setPriority(Integer.decode(attributeValue).intValue());
        }
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "autoVerify");
        if (!TextUtils.isEmpty(attributeValue2)) {
            try {
                ShareReflectUtil.findMethod((Class<?>) IntentFilter.class, "setAutoVerify", (Class<?>[]) new Class[]{Boolean.TYPE}).invoke(intentFilter, Boolean.valueOf("true".equalsIgnoreCase(attributeValue2)));
            } catch (Throwable th) {
            }
        }
        int depth = xmlPullParser.getDepth();
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1 || (next == 3 && xmlPullParser.getDepth() <= depth)) {
                break;
            }
            if (next != 3 && next != 4) {
                String name = xmlPullParser.getName();
                if (ECarXSettings.MultiAudioPolicy.g.equals(name)) {
                    String attributeValue3 = xmlPullParser.getAttributeValue(null, "name");
                    if (attributeValue3 != null) {
                        intentFilter.addAction(attributeValue3);
                    }
                } else if (IntentHelper.cr.equals(name)) {
                    String attributeValue4 = xmlPullParser.getAttributeValue(null, "name");
                    if (attributeValue4 != null) {
                        intentFilter.addCategory(attributeValue4);
                    }
                } else if ("data".equals(name)) {
                    String attributeValue5 = xmlPullParser.getAttributeValue(null, "mimeType");
                    if (attributeValue5 != null) {
                        try {
                            intentFilter.addDataType(attributeValue5);
                        } catch (IntentFilter.MalformedMimeTypeException e) {
                            throw new XmlPullParserException("bad mimeType", xmlPullParser, e);
                        }
                    }
                    String attributeValue6 = xmlPullParser.getAttributeValue(null, "scheme");
                    if (attributeValue6 != null) {
                        intentFilter.addDataScheme(attributeValue6);
                    }
                    if (Build.VERSION.SDK_INT >= 19) {
                        String attributeValue7 = xmlPullParser.getAttributeValue(null, "ssp");
                        if (attributeValue7 != null) {
                            intentFilter.addDataSchemeSpecificPart(attributeValue7, 0);
                        }
                        String attributeValue8 = xmlPullParser.getAttributeValue(null, "sspPrefix");
                        if (attributeValue8 != null) {
                            intentFilter.addDataSchemeSpecificPart(attributeValue8, 1);
                        }
                        String attributeValue9 = xmlPullParser.getAttributeValue(null, "sspPattern");
                        if (attributeValue9 != null) {
                            intentFilter.addDataSchemeSpecificPart(attributeValue9, 2);
                        }
                    }
                    String attributeValue10 = xmlPullParser.getAttributeValue(null, "host");
                    String attributeValue11 = xmlPullParser.getAttributeValue(null, "port");
                    if (attributeValue10 != null) {
                        intentFilter.addDataAuthority(attributeValue10, attributeValue11);
                    }
                    String attributeValue12 = xmlPullParser.getAttributeValue(null, "path");
                    if (attributeValue12 != null) {
                        intentFilter.addDataPath(attributeValue12, 0);
                    }
                    String attributeValue13 = xmlPullParser.getAttributeValue(null, "pathPrefix");
                    if (attributeValue13 != null) {
                        intentFilter.addDataPath(attributeValue13, 1);
                    }
                    String attributeValue14 = xmlPullParser.getAttributeValue(null, "pathPattern");
                    if (attributeValue14 != null) {
                        intentFilter.addDataPath(attributeValue14, 2);
                    }
                }
                skipCurrentTag(xmlPullParser);
            }
        }
        sClassNameToIntentFilterMap.put(str, intentFilter);
    }

    private static synchronized void parseMetaData(Context context, ActivityInfo activityInfo, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        ClassLoader classLoader = IncrementComponentManager.class.getClassLoader();
        String attributeValue = xmlPullParser.getAttributeValue(null, "name");
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "value");
        if (!TextUtils.isEmpty(attributeValue)) {
            if (activityInfo.metaData == null) {
                activityInfo.metaData = new Bundle(classLoader);
            }
            activityInfo.metaData.putString(attributeValue, attributeValue2);
        }
    }

    private static void skipCurrentTag(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth();
        while (true) {
            int next = xmlPullParser.next();
            if (next != 1) {
                if (next == 3 && xmlPullParser.getDepth() <= depth) {
                    return;
                }
            } else {
                return;
            }
        }
    }

    private static synchronized void ensureInitialized() {
        if (!sInitialized) {
            throw new IllegalStateException("Not initialized!!");
        }
    }

    public static boolean isIncrementActivity(String str) {
        ensureInitialized();
        return str != null && sClassNameToActivityInfoMap.containsKey(str);
    }

    public static ActivityInfo queryActivityInfo(String str) {
        ensureInitialized();
        if (str != null) {
            return sClassNameToActivityInfoMap.get(str);
        }
        return null;
    }

    public static ResolveInfo resolveIntent(Intent intent) {
        int i;
        String className;
        ensureInitialized();
        int priority = -1;
        IntentFilter intentFilter = null;
        int i2 = 0;
        ComponentName component = intent.getComponent();
        if (component != null) {
            className = component.getClassName();
            if (!sClassNameToActivityInfoMap.containsKey(className)) {
                className = null;
            } else {
                priority = 0;
            }
        } else {
            Iterator<Map.Entry<String, IntentFilter>> it = sClassNameToIntentFilterMap.entrySet().iterator();
            String str = null;
            while (true) {
                i = priority;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<String, IntentFilter> next = it.next();
                String key = next.getKey();
                IntentFilter value = next.getValue();
                int iMatch = value.match(intent.getAction(), intent.getType(), intent.getScheme(), intent.getData(), intent.getCategories(), TAG);
                boolean z = (iMatch == -3 || iMatch == -4 || iMatch == -2 || iMatch == -1) ? false : true;
                priority = value.getPriority();
                if (!z || priority <= i) {
                    iMatch = i2;
                    value = intentFilter;
                    key = str;
                    priority = i;
                }
                i2 = iMatch;
                intentFilter = value;
                str = key;
            }
            className = str;
            priority = i;
        }
        if (className != null) {
            ResolveInfo resolveInfo = new ResolveInfo();
            resolveInfo.activityInfo = sClassNameToActivityInfoMap.get(className);
            resolveInfo.filter = intentFilter;
            resolveInfo.match = i2;
            resolveInfo.priority = priority;
            resolveInfo.resolvePackageName = sPackageName;
            resolveInfo.icon = resolveInfo.activityInfo.icon;
            resolveInfo.labelRes = resolveInfo.activityInfo.labelRes;
            return resolveInfo;
        }
        return null;
    }

    private IncrementComponentManager() {
        throw new UnsupportedOperationException();
    }
}
