package ecarx.content.pm;

import android.content.Intent;
import android.content.pm.IPackageDeleteObserver;
import android.content.pm.IPackageInstallObserver;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class PackageManagerHelper {
    public static final String a = "com.ecarx.arbutus.appstore";
    public static final int b = 0;
    public static final int c = 0;

    public static Intent a(PackageManager packageManager, String str, String str2) {
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.setFlags(268435456);
        Intent intent2 = new Intent("android.intent.action.MAIN", (Uri) null);
        intent2.addCategory(str2);
        for (ResolveInfo resolveInfo : packageManager.queryIntentActivities(intent2, 0)) {
            if (resolveInfo.activityInfo.packageName.equals(str)) {
                intent.setClassName(str, resolveInfo.activityInfo.name);
                return intent;
            }
        }
        return null;
    }

    public static Intent a(PackageManager packageManager, String str) throws PackageManager.NameNotFoundException {
        Intent intentA = a(packageManager, str, "android.intent.category.INFO");
        if (intentA != null) {
            intentA.addCategory("android.intent.category.INFO");
            return intentA;
        }
        Intent intentA2 = a(packageManager, str, "android.intent.category.LAUNCHER");
        if (intentA2 != null) {
            intentA2.addCategory("android.intent.category.LAUNCHER");
            return intentA2;
        }
        return null;
    }

    public static List<Intent> b(PackageManager packageManager, String str) throws PackageManager.NameNotFoundException {
        return b(packageManager, str, "android.intent.category.LAUNCHER");
    }

    public static List<Intent> b(PackageManager packageManager, String str, String str2) {
        ArrayList arrayList = new ArrayList();
        Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
        intent.addCategory(str2);
        for (ResolveInfo resolveInfo : packageManager.queryIntentActivities(intent, 0)) {
            if (resolveInfo.activityInfo.packageName.equals(str)) {
                Intent intent2 = new Intent("android.intent.action.MAIN");
                intent2.setFlags(268435456);
                intent2.setClassName(str, resolveInfo.activityInfo.name);
                arrayList.add(intent2);
            }
        }
        return arrayList;
    }

    public static void a(PackageManager packageManager, Uri uri, IPackageInstallObserver iPackageInstallObserver, int i) {
        packageManager.installPackage(uri, iPackageInstallObserver, i | 8 | 2, a);
    }

    public static void a(PackageManager packageManager, String str, IPackageDeleteObserver iPackageDeleteObserver, int i) {
        packageManager.deletePackage(str, iPackageDeleteObserver, i);
    }
}
