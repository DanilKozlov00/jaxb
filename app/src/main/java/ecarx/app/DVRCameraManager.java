package ecarx.app;

import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.util.Log;
import ecarx.app.ICarSignalManager;
import ecarx.app.IDVRService;
import ecarx.carsignal.IReverseScreenControl;

/* JADX INFO: loaded from: classes.dex */
public class DVRCameraManager {
    private static final String d = "DVRCameraManager";
    private static DVRCameraManager e;
    private static Object f = new Object();
    private Context c;
    private ICarSignalManager a = null;
    private IDVRService b = null;
    private final IBinder g = new Binder();

    protected ICarSignalManager a() {
        ICarSignalManager iCarSignalManager;
        synchronized (f) {
            if (this.a != null) {
                iCarSignalManager = this.a;
            } else {
                IBinder service = ServiceManager.getService(ContextHelper.e);
                if (service == null) {
                    Intent intent = new Intent();
                    intent.setAction("android.intent.action.START_CARSIGNAL_SERVICE");
                    intent.addCategory("android.intent.category.CARSIGNAL");
                    this.c.startService(intent);
                    int i = 0;
                    while (true) {
                        if (i >= 10) {
                            break;
                        }
                        try {
                            Thread.sleep(100L);
                        } catch (InterruptedException e2) {
                            e2.printStackTrace();
                        }
                        IBinder service2 = ServiceManager.getService(ContextHelper.e);
                        if (service2 == null) {
                            i++;
                        } else {
                            this.a = ICarSignalManager.Stub.a(service2);
                            break;
                        }
                    }
                } else {
                    this.a = ICarSignalManager.Stub.a(service);
                }
                iCarSignalManager = this.a;
            }
        }
        return iCarSignalManager;
    }

    protected IDVRService b() {
        IBinder service = ServiceManager.getService(ContextHelper.s);
        if (service == null) {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.START_DVR_SERVICE");
            intent.addCategory("android.intent.category.DVR");
            this.c.startService(intent);
            int i = 0;
            while (true) {
                if (i >= 10) {
                    break;
                }
                try {
                    Thread.sleep(100L);
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
                IBinder service2 = ServiceManager.getService(ContextHelper.s);
                if (service2 == null) {
                    i++;
                } else {
                    this.b = IDVRService.Stub.a(service2);
                    break;
                }
            }
        } else {
            this.b = IDVRService.Stub.a(service);
        }
        return this.b;
    }

    protected ICarSignalManager c() {
        ICarSignalManager iCarSignalManagerA;
        synchronized (f) {
            this.a = null;
            iCarSignalManagerA = a();
        }
        return iCarSignalManagerA;
    }

    public static DVRCameraManager a(Context context) {
        if (e == null) {
            synchronized (DVRCameraManager.class) {
                if (e == null) {
                    try {
                        e = new DVRCameraManager(context);
                    } catch (RuntimeException e2) {
                    } catch (Exception e3) {
                        Log.e(d, "Create AVMCameraManager error : " + e3.getMessage());
                    }
                }
            }
        }
        return e;
    }

    private DVRCameraManager(Context context) {
        this.c = context;
        if (this.c == null) {
            throw new IllegalArgumentException("AVMCameraManager context is null!");
        }
        if (a() == null) {
            throw new RuntimeException("Car Signal service not available!");
        }
        if (b() == null) {
            throw new RuntimeException("DVR service not available!");
        }
        Log.d(d, "new AVMCameraManager");
    }

    public int a(int i) {
        ICarSignalManager iCarSignalManagerA;
        if (3 != i || (iCarSignalManagerA = a()) == null) {
            return -1;
        }
        try {
            return iCarSignalManagerA.a(i, this.g);
        } catch (RemoteException e2) {
            Log.e(d, "cameraOpenCamera CarSignalManagerService died, relaunch!");
            c();
            return -1;
        }
    }

    public int d() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.b(3, this.g);
            } catch (RemoteException e2) {
                Log.e(d, "cameraCloseCamera CarSignalManagerService died, relaunch!");
                c();
            }
        }
        return -1;
    }

    public int e() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.A();
            } catch (RemoteException e2) {
                Log.e(d, "cameraGetSignalStatus CarSignalManagerService died, relaunch!");
                c();
            }
        }
        return 0;
    }

    public boolean f() {
        return true;
    }

    public int a(int i, int i2, int i3) {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.a(i, i2, i3);
            } catch (RemoteException e2) {
                Log.e(d, "cameraTouchEvent CarSignalManagerService died, relaunch!");
                c();
            }
        }
        return -1;
    }

    public int g() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.i();
            } catch (RemoteException e2) {
                Log.e(d, "getReverseState CarSignalManagerService died, relaunch!");
                c();
            }
        }
        return -1;
    }

    public boolean a(IReverseScreenControl iReverseScreenControl) {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.a(iReverseScreenControl);
            } catch (RemoteException e2) {
                Log.e(d, "registerCallback CarSignalManagerService died, relaunch!");
                c();
            }
        }
        return false;
    }

    public boolean b(IReverseScreenControl iReverseScreenControl) {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.b(iReverseScreenControl);
            } catch (RemoteException e2) {
                Log.e(d, "unregisterCallback CarSignalManagerService died, relaunch!");
                c();
            }
        }
        return false;
    }

    public void a(int i, int i2) {
        try {
            this.b.a(i, i2);
        } catch (RemoteException e2) {
            Log.e(d, "mDVRService.setTouchEvent(x, y) failed : " + e2);
        }
    }
}
