package ecarx.theme;

import android.content.res.IThemeManagerService;
import android.graphics.Bitmap;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.os.ServiceManager;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ThemeHelper {
    public static final String a = "/data/system/theme/wallpaper/default_wallpaper.jpg";
    public static final String b = "/data/system/theme/wallpaper/default_wallpaper_dark.jpg";
    public static final String c = "/data/system/theme/wallpaper/default_screensaver_wallpaper.jpg";
    public static final String d = "/data/system/theme/wallpaper/default_screensaver_wallpaper_dark.jpg";
    public static final String e = "default_wallpaper.jpg";
    public static final String f = "default_wallpaper_dark.jpg";
    public static final String g = "default_screensaver_wallpaper.jpg";
    public static final String h = "default_screensaver_wallpaper_dark.jpg";

    public static void a() throws RemoteException {
        IThemeManagerService.Stub.asInterface(ServiceManager.getService("ThemeService")).applyDefaultTheme();
    }

    public static void a(String str, List<String> list, boolean z, boolean z2, boolean z3, boolean z4) throws RemoteException {
        IThemeManagerService.Stub.asInterface(ServiceManager.getService("ThemeService")).applyTheme(str, list, z, z2, z3, z4);
    }

    public static void a(boolean z, boolean z2) throws RemoteException {
        IThemeManagerService.Stub.asInterface(ServiceManager.getService("ThemeService")).removeTheme(z, z2);
    }

    public static void b(boolean z, boolean z2) throws RemoteException {
        IThemeManagerService.Stub.asInterface(ServiceManager.getService("ThemeService")).removeThemeAndApply(z, z2);
    }

    public static void b() throws RemoteException {
        IThemeManagerService.Stub.asInterface(ServiceManager.getService("ThemeService")).applyInstalledTheme();
    }

    public static void c() throws RemoteException {
        IThemeManagerService.Stub.asInterface(ServiceManager.getService("ThemeService")).applyInstalledThemeReboot();
    }

    private static void s() throws RemoteException {
        IThemeManagerService.Stub.asInterface(ServiceManager.getService("ThemeService")).applyInstalledWallpaper();
    }

    public static void a(String str) throws RemoteException {
        IThemeManagerService.Stub.asInterface(ServiceManager.getService("ThemeService")).applyThemeIcons(str);
    }

    public static void b(String str) throws RemoteException {
        IThemeManagerService.Stub.asInterface(ServiceManager.getService("ThemeService")).applyThemeWallpaper(str);
    }

    public static void c(String str) throws RemoteException {
        IThemeManagerService.Stub.asInterface(ServiceManager.getService("ThemeService")).applyThemeSystemUI(str);
    }

    public static void d(String str) throws RemoteException {
        IThemeManagerService.Stub.asInterface(ServiceManager.getService("ThemeService")).applyThemeFramework(str);
    }

    public static void e(String str) throws RemoteException {
        IThemeManagerService.Stub.asInterface(ServiceManager.getService("ThemeService")).applyThemeRingtone(str);
    }

    public static void f(String str) throws RemoteException {
        IThemeManagerService.Stub.asInterface(ServiceManager.getService("ThemeService")).applyThemeLockscreenWallpaper(str);
    }

    public static void a(String str, boolean z) throws RemoteException {
        IThemeManagerService.Stub.asInterface(ServiceManager.getService("ThemeService")).applyThemeBootanimation(str, z);
    }

    public static void g(String str) throws RemoteException {
        IThemeManagerService.Stub.asInterface(ServiceManager.getService("ThemeService")).applyThemeMms(str);
    }

    public static void h(String str) throws RemoteException {
        IThemeManagerService.Stub.asInterface(ServiceManager.getService("ThemeService")).applyThemeFont(str);
    }

    public static void i(String str) throws RemoteException {
        IThemeManagerService.Stub.asInterface(ServiceManager.getService("ThemeService")).applyThemeFontReboot(str);
    }

    public static void j(String str) throws RemoteException {
        IThemeManagerService.Stub.asInterface(ServiceManager.getService("ThemeService")).applyThemeContacts(str);
    }

    public static void k(String str) throws RemoteException {
        IThemeManagerService.Stub.asInterface(ServiceManager.getService("ThemeService")).applyThemeDialer(str);
    }

    public static void l(String str) throws RemoteException {
        IThemeManagerService.Stub.asInterface(ServiceManager.getService("ThemeService")).applyThemeScreensaver(str);
    }

    public static void d() throws RemoteException {
        IThemeManagerService.Stub.asInterface(ServiceManager.getService("ThemeService")).updateSystemUI();
    }

    public static void e() throws RemoteException {
        IThemeManagerService.Stub.asInterface(ServiceManager.getService("ThemeService")).resetThemeIcons();
    }

    public static void f() throws RemoteException {
        IThemeManagerService.Stub.asInterface(ServiceManager.getService("ThemeService")).resetThemeWallpaper();
    }

    public static void g() throws RemoteException {
        IThemeManagerService.Stub.asInterface(ServiceManager.getService("ThemeService")).resetThemeSystemUI();
    }

    public static void h() throws RemoteException {
        IThemeManagerService.Stub.asInterface(ServiceManager.getService("ThemeService")).resetThemeFramework();
    }

    public static void i() throws RemoteException {
        IThemeManagerService.Stub.asInterface(ServiceManager.getService("ThemeService")).resetThemeRingtone();
    }

    public static void j() throws RemoteException {
        IThemeManagerService.Stub.asInterface(ServiceManager.getService("ThemeService")).resetThemeLockscreenWallpaper();
    }

    public static void k() throws RemoteException {
        IThemeManagerService.Stub.asInterface(ServiceManager.getService("ThemeService")).resetThemeScreensaverWallpaper();
    }

    public static void l() throws RemoteException {
        IThemeManagerService.Stub.asInterface(ServiceManager.getService("ThemeService")).resetThemeBootanimation();
    }

    public static void m() throws RemoteException {
        IThemeManagerService.Stub.asInterface(ServiceManager.getService("ThemeService")).resetThemeMms();
    }

    public static void n() throws RemoteException {
        IThemeManagerService.Stub.asInterface(ServiceManager.getService("ThemeService")).resetThemeFont();
    }

    public static void o() throws RemoteException {
        IThemeManagerService.Stub.asInterface(ServiceManager.getService("ThemeService")).resetThemeFontReboot();
    }

    public static void p() throws RemoteException {
        IThemeManagerService.Stub.asInterface(ServiceManager.getService("ThemeService")).resetThemeContacts();
    }

    public static void q() throws RemoteException {
        IThemeManagerService.Stub.asInterface(ServiceManager.getService("ThemeService")).resetThemeDialer();
    }

    public static void r() throws RemoteException {
        IThemeManagerService.Stub.asInterface(ServiceManager.getService("ThemeService")).resetThemeScreensaver();
    }

    public static void a(InputStream... inputStreamArr) throws Throwable {
        if (inputStreamArr.length > 0) {
            a(inputStreamArr[0], "default_wallpaper.jpg.tmp");
        }
        if (inputStreamArr.length > 1) {
            a(inputStreamArr[1], "default_wallpaper_dark.jpg.tmp");
        }
        try {
            Thread.sleep(inputStreamArr.length * 1000);
            s();
        } catch (RemoteException e2) {
        } catch (InterruptedException e3) {
        }
    }

    public static void a(Bitmap... bitmapArr) throws Throwable {
        if (bitmapArr.length > 0) {
            a(bitmapArr[0], "default_wallpaper.jpg.tmp");
        }
        if (bitmapArr.length > 1) {
            a(bitmapArr[1], "default_wallpaper_dark.jpg.tmp");
        }
        try {
            Thread.sleep(bitmapArr.length * 1000);
            s();
        } catch (RemoteException e2) {
        } catch (InterruptedException e3) {
        }
    }

    public static void b(InputStream... inputStreamArr) throws Throwable {
        if (inputStreamArr.length > 0) {
            a(inputStreamArr[0], g);
        }
        if (inputStreamArr.length > 1) {
            a(inputStreamArr[1], h);
        }
        try {
            Thread.sleep(inputStreamArr.length * 1000);
        } catch (InterruptedException e2) {
        }
    }

    public static void b(Bitmap... bitmapArr) throws Throwable {
        if (bitmapArr.length > 0) {
            a(bitmapArr[0], g);
        }
        if (bitmapArr.length > 1) {
            a(bitmapArr[1], h);
        }
        try {
            Thread.sleep(bitmapArr.length * 1000);
        } catch (InterruptedException e2) {
        }
    }

    private static void a(InputStream inputStream, String str) throws Throwable {
        ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream;
        try {
            ParcelFileDescriptor wallpaper = IThemeManagerService.Stub.asInterface(ServiceManager.getService("ThemeService")).setWallpaper(str);
            if (wallpaper != null) {
                try {
                    autoCloseOutputStream = new ParcelFileDescriptor.AutoCloseOutputStream(wallpaper);
                    try {
                        a(inputStream, autoCloseOutputStream);
                        if (autoCloseOutputStream != null) {
                            autoCloseOutputStream.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (autoCloseOutputStream != null) {
                            autoCloseOutputStream.close();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    autoCloseOutputStream = null;
                }
            }
        } catch (RemoteException e2) {
        }
    }

    private static void a(InputStream inputStream, FileOutputStream fileOutputStream) throws IOException {
        byte[] bArr = new byte[32768];
        while (true) {
            int i = inputStream.read(bArr);
            if (i > 0) {
                fileOutputStream.write(bArr, 0, i);
            } else {
                return;
            }
        }
    }

    private static void a(Bitmap bitmap, String str) throws Throwable {
        ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream;
        try {
            ParcelFileDescriptor wallpaper = IThemeManagerService.Stub.asInterface(ServiceManager.getService("ThemeService")).setWallpaper(str);
            if (wallpaper != null) {
                try {
                    autoCloseOutputStream = new ParcelFileDescriptor.AutoCloseOutputStream(wallpaper);
                    try {
                        bitmap.compress(Bitmap.CompressFormat.PNG, 90, autoCloseOutputStream);
                        if (autoCloseOutputStream != null) {
                            autoCloseOutputStream.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (autoCloseOutputStream != null) {
                            autoCloseOutputStream.close();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    autoCloseOutputStream = null;
                }
            }
        } catch (RemoteException e2) {
        }
    }
}
