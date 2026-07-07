package ecarx.usbhost;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import ecarx.usbhost.IUsbHostInfo;

/* JADX INFO: loaded from: classes.dex */
public class UsbHostInfo {
    public static final String a = "ecarx.usbhost.ACTION_USBHOST_DEVICE_ATTACHED";
    public static final String b = "ecarx.usbhost.ACTION_USBHOST_DEVICE_DETACHED";
    public static final String c = "device";
    public static final String d = "android.intent.action.START_USBHOST_SERVICE";
    public static final String e = "android.intent.category.UsbHostInfo";
    public static final int f = 0;
    public static final int g = -1;
    private static final String h = "UsbHostInfo";
    private ServiceConnection i;
    private Context k;
    private String l;
    private final ServiceListener o;
    private IUsbHostInfo j = null;
    private boolean m = false;
    private final Object n = new Object();

    public interface ServiceListener {
        void a();

        void b();
    }

    public UsbHostInfo(Context context, ServiceListener serviceListener) {
        this.l = "";
        this.k = context;
        this.o = serviceListener;
        this.l = this.k.getPackageName();
        b();
    }

    private void b() {
        this.m = false;
        this.i = new ServiceConnection() { // from class: ecarx.usbhost.UsbHostInfo.1
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                synchronized (UsbHostInfo.this.n) {
                    Log.i(UsbHostInfo.h, "UsbHostInfoService onServiceConnected");
                    UsbHostInfo.this.j = IUsbHostInfo.Stub.a(iBinder);
                    UsbHostInfo.this.m = true;
                    if (UsbHostInfo.this.o != null) {
                        UsbHostInfo.this.o.a();
                    }
                }
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                synchronized (UsbHostInfo.this.n) {
                    Log.i(UsbHostInfo.h, "UsbHostInfoService onServiceDisconnected");
                    if (UsbHostInfo.this.o != null) {
                        UsbHostInfo.this.o.b();
                    }
                }
            }
        };
        Intent intent = new Intent(d);
        intent.addCategory(e);
        if (!this.k.bindService(intent, this.i, 1)) {
            Log.e(h, "initUsbHostInfoService failed to bind to service");
        } else {
            Log.i(h, "initUsbHostInfoService successfully bound to service");
        }
    }

    public void a() {
        try {
            this.k.unbindService(this.i);
        } catch (IllegalArgumentException e2) {
        }
    }

    public void a(Bundle bundle) {
        synchronized (this.n) {
            if (!this.m) {
                Log.e(h, "getUsbHostDevice Service not started");
                b();
                return;
            }
            try {
                this.j.a(bundle);
            } catch (RemoteException e2) {
                Log.e(h, "getUsbHostDevice RemoteException");
                e2.printStackTrace();
                this.m = false;
                b();
            } catch (IllegalStateException e3) {
                Log.e(h, "getUsbHostDevice IllegalStateException");
                e3.printStackTrace();
                b();
            } catch (NullPointerException e4) {
                Log.e(h, "getUsbHostDevice NullPointerException");
                e4.printStackTrace();
                this.m = false;
                b();
            }
        }
    }
}
