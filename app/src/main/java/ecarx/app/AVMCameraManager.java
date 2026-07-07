package ecarx.app;

import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.util.Log;
import ecarx.app.ICarSignalManager;
import ecarx.carsignal.AVMCameraStateCallback;

/* JADX INFO: loaded from: classes.dex */
public class AVMCameraManager {
    public static final int A = 0;
    public static final int B = 2;
    public static final int C = 3;
    public static final int D = 4;
    public static final int E = 0;
    public static final int F = 1;
    public static final int G = 2;
    public static final int H = 3;
    public static final int I = 1;
    public static final int J = 2;
    private static final String M = "AVMCameraManager";
    private static AVMCameraManager N = null;
    private static Object O = new Object();
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 2;
    public static final int d = 3;
    public static final int e = 4;
    public static final int f = 5;
    public static final int g = 6;
    public static final int h = 7;
    public static final int i = 8;
    public static final int j = 9;
    public static final int k = 10;
    public static final int l = 11;
    public static final int m = 12;
    public static final int n = 3;
    public static final int o = 1;
    public static final int p = 0;
    public static final int q = -1;
    public static final int r = 0;
    public static final int s = 1;
    public static final int t = 0;
    public static final int u = 1;
    public static final int v = 0;
    public static final int w = 1;
    public static final int x = 0;
    public static final int y = 1;
    public static final int z = 1;
    private ICarSignalManager K;
    private Context L;
    private final IBinder P = new Binder();

    protected ICarSignalManager a() {
        ICarSignalManager iCarSignalManager;
        synchronized (O) {
            if (this.K != null) {
                iCarSignalManager = this.K;
            } else {
                IBinder service = ServiceManager.getService(ContextHelper.e);
                if (service == null) {
                    Intent intent = new Intent();
                    intent.setAction("android.intent.action.START_CARSIGNAL_SERVICE");
                    intent.addCategory("android.intent.category.CARSIGNAL");
                    this.L.startService(intent);
                    int i2 = 0;
                    while (true) {
                        if (i2 >= 10) {
                            break;
                        }
                        try {
                            Thread.sleep(100L);
                        } catch (InterruptedException e2) {
                            e2.printStackTrace();
                        }
                        IBinder service2 = ServiceManager.getService(ContextHelper.e);
                        if (service2 == null) {
                            i2++;
                        } else {
                            this.K = ICarSignalManager.Stub.a(service2);
                            break;
                        }
                    }
                } else {
                    this.K = ICarSignalManager.Stub.a(service);
                }
                iCarSignalManager = this.K;
            }
        }
        return iCarSignalManager;
    }

    protected ICarSignalManager b() {
        ICarSignalManager iCarSignalManagerA;
        synchronized (O) {
            this.K = null;
            iCarSignalManagerA = a();
        }
        return iCarSignalManagerA;
    }

    public static AVMCameraManager a(Context context) {
        if (N == null) {
            synchronized (AVMCameraManager.class) {
                if (N == null) {
                    try {
                        N = new AVMCameraManager(context);
                    } catch (RuntimeException e2) {
                    } catch (Exception e3) {
                        Log.e(M, "Create AVMCameraManager error : " + e3.getMessage());
                    }
                }
            }
        }
        return N;
    }

    private AVMCameraManager(Context context) {
        this.L = context;
        if (this.L == null) {
            throw new IllegalArgumentException("AVMCameraManager context is null!");
        }
        if (a() == null) {
            throw new RuntimeException("Car Signal service not available!");
        }
        Log.d(M, "new AVMCameraManager");
    }

    public int a(int i2) {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.a(i2, this.P);
            } catch (RemoteException e2) {
                Log.e(M, "cameraOpenCamera CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return -1;
    }

    public int a(int i2, int i3) {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.a(i2, i3);
            } catch (RemoteException e2) {
                Log.e(M, "cameraSetSetting CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return -1;
    }

    public int b(int i2) {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.c(i2);
            } catch (RemoteException e2) {
                Log.e(M, "cameraGetSetting CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return -1;
    }

    public int c() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.b(4, this.P);
            } catch (RemoteException e2) {
                Log.e(M, "cameraCloseCamera CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return -1;
    }

    public int c(int i2) {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.a(i2);
            } catch (RemoteException e2) {
                Log.e(M, "setParkMode CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return -1;
    }

    public boolean d() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.o();
            } catch (RemoteException e2) {
                Log.e(M, "cameraIsSetEnable CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return false;
    }

    public boolean e() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.e(1);
            } catch (RemoteException e2) {
                Log.e(M, "cameraIsSetEnable CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return false;
    }

    public int a(int i2, int i3, int i4) {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.a(i2, i3, i4);
            } catch (RemoteException e2) {
                Log.e(M, "cameraTouchEvent CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return -1;
    }

    public int a(int i2, int i3, int i4, int i5, int i6, int i7) {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.a(i2, i3, i4, i5, i6, i7);
            } catch (RemoteException e2) {
                Log.e(M, "cameraTouchEventHD CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return -1;
    }

    public int f() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.i();
            } catch (RemoteException e2) {
                Log.e(M, "getReverseState CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return -1;
    }

    public float g() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.a();
            } catch (RemoteException e2) {
                Log.e(M, "getVehicleSpeed CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return 0.0f;
    }

    public int h() {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.A();
            } catch (RemoteException e2) {
                Log.e(M, "cameraGetSignalStatus CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return 0;
    }

    public int d(int i2) {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.b(i2);
            } catch (RemoteException e2) {
                Log.e(M, "cameraSetSettingMode CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return -1;
    }

    public int b(int i2, int i3) {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.b(i2, i3);
            } catch (RemoteException e2) {
                Log.e(M, "cameraCaliMoveStar CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return -1;
    }

    public int e(int i2) {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.d(i2);
            } catch (RemoteException e2) {
                Log.e(M, "cameraExitCalibration CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return -1;
    }

    public boolean a(AVMCameraStateCallback aVMCameraStateCallback) {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.a(aVMCameraStateCallback);
            } catch (RemoteException e2) {
                Log.e(M, "registerCameraCallback CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return false;
    }

    public boolean b(AVMCameraStateCallback aVMCameraStateCallback) {
        ICarSignalManager iCarSignalManagerA = a();
        if (iCarSignalManagerA != null) {
            try {
                return iCarSignalManagerA.b(aVMCameraStateCallback);
            } catch (RemoteException e2) {
                Log.e(M, "unregisterCameraCallback CarSignalManagerService died, relaunch!");
                b();
            }
        }
        return false;
    }
}
