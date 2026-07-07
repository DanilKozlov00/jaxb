package com.tencent.tinker.loader;

import android.annotation.TargetApi;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import com.tencent.tinker.loader.shareutil.ShareReflectUtil;
import dalvik.system.DexFile;
import dalvik.system.PathClassLoader;
import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(14)
class AndroidNClassLoader extends PathClassLoader {
    private static final String TAG = "Tinker.NClassLoader";
    private String applicationClassName;
    private final PathClassLoader originClassLoader;
    private static Object oldDexPathListHolder = null;
    private static String baseApkFullPath = null;

    private AndroidNClassLoader(String str, PathClassLoader pathClassLoader, Application application) {
        super(str, pathClassLoader.getParent());
        this.originClassLoader = pathClassLoader;
        String name = application.getClass().getName();
        if (name != null && !name.equals("android.app.Application")) {
            this.applicationClassName = name;
        }
        baseApkFullPath = application.getPackageCodePath();
    }

    private static Object recreateDexPathList(Object obj, ClassLoader classLoader, boolean z) throws Exception {
        Constructor<?> constructorFindConstructor = ShareReflectUtil.findConstructor(obj, ClassLoader.class, String.class, String.class, File.class);
        if (z) {
            return constructorFindConstructor.newInstance(classLoader, "", null, null);
        }
        Object[] objArr = (Object[]) ShareReflectUtil.findField(obj, "dexElements").get(obj);
        List<File> list = (List) ShareReflectUtil.findField(obj, "nativeLibraryDirectories").get(obj);
        StringBuilder sb = new StringBuilder();
        Field fieldFindField = ShareReflectUtil.findField(objArr.getClass().getComponentType(), "dexFile");
        boolean z2 = true;
        for (Object obj2 : objArr) {
            DexFile dexFile = (DexFile) fieldFindField.get(obj2);
            if (dexFile != null && dexFile.getName() != null && dexFile.getName().equals(baseApkFullPath)) {
                if (z2) {
                    z2 = false;
                } else {
                    sb.append(File.pathSeparator);
                }
                sb.append(dexFile.getName());
            }
        }
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        boolean z3 = true;
        for (File file : list) {
            if (file != null) {
                if (z3) {
                    z3 = false;
                } else {
                    sb2.append(File.pathSeparator);
                }
                sb2.append(file.getAbsolutePath());
            }
        }
        return constructorFindConstructor.newInstance(classLoader, string, sb2.toString(), null);
    }

    private static AndroidNClassLoader createAndroidNClassLoader(PathClassLoader pathClassLoader, Application application) throws Exception {
        AndroidNClassLoader androidNClassLoader = new AndroidNClassLoader("", pathClassLoader, application);
        Field fieldFindField = ShareReflectUtil.findField(pathClassLoader, "pathList");
        Object obj = fieldFindField.get(pathClassLoader);
        fieldFindField.set(androidNClassLoader, recreateDexPathList(obj, androidNClassLoader, false));
        ShareReflectUtil.findField(obj, "definingContext").set(obj, androidNClassLoader);
        oldDexPathListHolder = obj;
        return androidNClassLoader;
    }

    private static void reflectPackageInfoClassloader(Application application, ClassLoader classLoader) throws Exception {
        Context context = (Context) ShareReflectUtil.findField(application, "mBase").get(application);
        Object obj = ShareReflectUtil.findField(context, "mPackageInfo").get(context);
        ShareReflectUtil.findField(obj, "mClassLoader").set(obj, classLoader);
        if (Build.VERSION.SDK_INT < 27) {
            Resources resources = application.getResources();
            ShareReflectUtil.findField(resources, "mClassLoader").set(resources, classLoader);
            Object obj2 = ShareReflectUtil.findField(resources, "mDrawableInflater").get(resources);
            if (obj2 != null) {
                ShareReflectUtil.findField(obj2, "mClassLoader").set(obj2, classLoader);
            }
        }
        Thread.currentThread().setContextClassLoader(classLoader);
    }

    public static AndroidNClassLoader inject(PathClassLoader pathClassLoader, Application application) throws Exception {
        AndroidNClassLoader androidNClassLoaderCreateAndroidNClassLoader = createAndroidNClassLoader(pathClassLoader, application);
        reflectPackageInfoClassloader(application, androidNClassLoaderCreateAndroidNClassLoader);
        return androidNClassLoaderCreateAndroidNClassLoader;
    }

    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    public Class<?> findClass(String str) throws ClassNotFoundException {
        if (this.applicationClassName != null && this.applicationClassName.equals(str)) {
            return this.originClassLoader.loadClass(str);
        }
        if (str != null && str.startsWith("com.tencent.tinker.loader.") && !str.equals(SystemClassLoaderAdder.CHECK_DEX_CLASS)) {
            return this.originClassLoader.loadClass(str);
        }
        if (str != null && (str.startsWith("org.apache.commons.codec.") || str.startsWith("org.apache.commons.logging.") || str.startsWith("org.apache.http."))) {
            return this.originClassLoader.loadClass(str);
        }
        try {
            return super.findClass(str);
        } catch (ClassNotFoundException e) {
            return this.originClassLoader.loadClass(str);
        }
    }

    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    public String findLibrary(String str) {
        return super.findLibrary(str);
    }
}
