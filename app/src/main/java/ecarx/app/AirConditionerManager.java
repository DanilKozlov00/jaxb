package ecarx.app;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.util.Log;
import ecarx.airconditioner.AirConditionerObserver;
import ecarx.airconditioner.AirConditionerStatus;
import ecarx.airconditioner.IAirConditionerService;

/* JADX INFO: loaded from: classes.dex */
public class AirConditionerManager implements IHavcControler {
    public static final int a = 0;
    public static final int b = -1;
    private static final String c = "ACMng";
    private static Object f = new Object();
    private static AirConditionerManager h = null;
    private Context d;
    private IAirConditionerService e;
    private Object g = new Object();

    public static AirConditionerManager a(Context context) {
        AirConditionerManager airConditionerManager;
        synchronized (f) {
            if (h == null) {
                h = new AirConditionerManager(context);
            }
            airConditionerManager = h;
        }
        return airConditionerManager;
    }

    public AirConditionerStatus a() {
        IAirConditionerService iAirConditionerServiceD = d();
        if (iAirConditionerServiceD != null) {
            try {
                return iAirConditionerServiceD.a();
            } catch (RemoteException e) {
                Log.e(c, "Dead object in AirConditionerStatus(), resetService", e);
                c();
            }
        }
        return null;
    }

    public boolean a(AirConditionerObserver airConditionerObserver) {
        IAirConditionerService iAirConditionerServiceD = d();
        if (iAirConditionerServiceD != null) {
            try {
                return iAirConditionerServiceD.a(airConditionerObserver);
            } catch (RemoteException e) {
                Log.e(c, "Dead object in attachAirConditionerObserver(), resetService", e);
                c();
            }
        }
        return false;
    }

    public boolean b(AirConditionerObserver airConditionerObserver) {
        IAirConditionerService iAirConditionerServiceD = d();
        if (iAirConditionerServiceD != null) {
            try {
                return iAirConditionerServiceD.b(airConditionerObserver);
            } catch (RemoteException e) {
                Log.e(c, "Dead object in detachAirConditionerObserver(), resetService", e);
                c();
            }
        }
        return false;
    }

    public int a(int i) {
        IAirConditionerService iAirConditionerServiceD = d();
        if (iAirConditionerServiceD != null) {
            try {
                return iAirConditionerServiceD.a(i);
            } catch (RemoteException e) {
                Log.e(c, "Dead object in detachAirConditionerObserver(), resetService", e);
                c();
            }
        }
        return -1;
    }

    public int a(int i, int i2) {
        IAirConditionerService iAirConditionerServiceD = d();
        if (iAirConditionerServiceD != null) {
            try {
                return iAirConditionerServiceD.a(i, i2);
            } catch (RemoteException e) {
                Log.e(c, "Dead object in detachAirConditionerObserver(), resetService", e);
                c();
            }
        }
        return -1;
    }

    public int b(int i) {
        IAirConditionerService iAirConditionerServiceD = d();
        if (iAirConditionerServiceD != null) {
            try {
                return iAirConditionerServiceD.b(i);
            } catch (RemoteException e) {
                Log.e(c, "Dead object in detachAirConditionerObserver(), resetService", e);
                c();
            }
        }
        return -1;
    }

    private AirConditionerManager(Context context) {
        this.d = context;
        c();
    }

    private static void a(String str) {
        Log.d(c, str);
    }

    private static void b(String str) {
        Log.i(c, str);
    }

    private static void c(String str) {
        Log.w(c, str);
    }

    private static void d(String str) {
        Log.e(c, str);
    }

    private IAirConditionerService c() {
        IAirConditionerService iAirConditionerServiceD;
        synchronized (this.g) {
            this.e = null;
            iAirConditionerServiceD = d();
        }
        return iAirConditionerServiceD;
    }

    private IAirConditionerService d() {
        IAirConditionerService iAirConditionerService;
        synchronized (this.g) {
            if (this.e != null) {
                iAirConditionerService = this.e;
            } else {
                IBinder service = ServiceManager.getService(ContextHelper.m);
                if (service == null) {
                    Intent intent = new Intent();
                    intent.setAction("ecarx.intent.action.START_AIRCONDITIONER_SERVICE");
                    intent.addCategory("ecarx.intent.category.AIRCONDITIONER");
                    this.d.startService(intent);
                    int i = 0;
                    while (true) {
                        if (i >= 10) {
                            break;
                        }
                        try {
                            Thread.sleep(60L);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        IBinder service2 = ServiceManager.getService(ContextHelper.m);
                        if (service2 == null) {
                            i++;
                        } else {
                            this.e = IAirConditionerService.Stub.a(service2);
                            break;
                        }
                    }
                } else {
                    this.e = IAirConditionerService.Stub.a(service);
                }
                iAirConditionerService = this.e;
            }
        }
        return iAirConditionerService;
    }

    private AirConditionerManager() {
    }

    @Override // ecarx.app.IHavcControler
    public int c(int i) {
        IAirConditionerService iAirConditionerServiceD = d();
        if (iAirConditionerServiceD != null) {
            try {
                return iAirConditionerServiceD.c(i);
            } catch (RemoteException e) {
                Log.e(c, "Dead object in detachAirConditionerObserver(), resetService", e);
                c();
            }
        }
        return 0;
    }

    @Override // ecarx.app.IHavcControler
    public int d(int i) {
        IAirConditionerService iAirConditionerServiceD = d();
        if (iAirConditionerServiceD != null) {
            try {
                return iAirConditionerServiceD.d(i);
            } catch (RemoteException e) {
                Log.e(c, "Dead object in detachAirConditionerObserver(), resetService", e);
                c();
            }
        }
        return 0;
    }

    @Override // ecarx.app.IHavcControler
    public int e(int i) {
        IAirConditionerService iAirConditionerServiceD = d();
        if (iAirConditionerServiceD != null) {
            try {
                return iAirConditionerServiceD.e(i);
            } catch (RemoteException e) {
                Log.e(c, "Dead object in detachAirConditionerObserver(), resetService", e);
                c();
            }
        }
        return 0;
    }

    @Override // ecarx.app.IHavcControler
    public int f(int i) {
        IAirConditionerService iAirConditionerServiceD = d();
        if (iAirConditionerServiceD != null) {
            try {
                return iAirConditionerServiceD.f(i);
            } catch (RemoteException e) {
                Log.e(c, "Dead object in detachAirConditionerObserver(), resetService", e);
                c();
            }
        }
        return 0;
    }

    @Override // ecarx.app.IHavcControler
    public int g(int i) {
        IAirConditionerService iAirConditionerServiceD = d();
        if (iAirConditionerServiceD != null) {
            try {
                return iAirConditionerServiceD.g(i);
            } catch (RemoteException e) {
                Log.e(c, "Dead object in detachAirConditionerObserver(), resetService", e);
                c();
            }
        }
        return 0;
    }

    @Override // ecarx.app.IHavcControler
    public int h(int i) {
        IAirConditionerService iAirConditionerServiceD = d();
        if (iAirConditionerServiceD != null) {
            try {
                return iAirConditionerServiceD.h(i);
            } catch (RemoteException e) {
                Log.e(c, "Dead object in detachAirConditionerObserver(), resetService", e);
                c();
            }
        }
        return 0;
    }

    @Override // ecarx.app.IHavcControler
    public int i(int i) {
        IAirConditionerService iAirConditionerServiceD = d();
        if (iAirConditionerServiceD != null) {
            try {
                return iAirConditionerServiceD.i(i);
            } catch (RemoteException e) {
                Log.e(c, "Dead object in detachAirConditionerObserver(), resetService", e);
                c();
            }
        }
        return 0;
    }

    @Override // ecarx.app.IHavcControler
    public int j(int i) {
        IAirConditionerService iAirConditionerServiceD = d();
        if (iAirConditionerServiceD != null) {
            try {
                return iAirConditionerServiceD.j(i);
            } catch (RemoteException e) {
                Log.e(c, "Dead object in detachAirConditionerObserver(), resetService", e);
                c();
            }
        }
        return 0;
    }

    @Override // ecarx.app.IHavcControler
    public int k(int i) {
        IAirConditionerService iAirConditionerServiceD = d();
        if (iAirConditionerServiceD != null) {
            try {
                return iAirConditionerServiceD.k(i);
            } catch (RemoteException e) {
                Log.e(c, "Dead object in detachAirConditionerObserver(), resetService", e);
                c();
            }
        }
        return 0;
    }

    @Override // ecarx.app.IHavcControler
    public int l(int i) {
        IAirConditionerService iAirConditionerServiceD = d();
        if (iAirConditionerServiceD != null) {
            try {
                return iAirConditionerServiceD.l(i);
            } catch (RemoteException e) {
                Log.e(c, "Dead object in detachAirConditionerObserver(), resetService", e);
                c();
            }
        }
        return 0;
    }

    @Override // ecarx.app.IHavcControler
    public int m(int i) {
        IAirConditionerService iAirConditionerServiceD = d();
        if (iAirConditionerServiceD != null) {
            try {
                return iAirConditionerServiceD.m(i);
            } catch (RemoteException e) {
                Log.e(c, "Dead object in detachAirConditionerObserver(), resetService", e);
                c();
            }
        }
        return 0;
    }

    @Override // ecarx.app.IHavcControler
    public int n(int i) {
        IAirConditionerService iAirConditionerServiceD = d();
        if (iAirConditionerServiceD != null) {
            try {
                return iAirConditionerServiceD.n(i);
            } catch (RemoteException e) {
                Log.e(c, "Dead object in detachAirConditionerObserver(), resetService", e);
                c();
            }
        }
        return 0;
    }

    @Override // ecarx.app.IHavcControler
    public int o(int i) {
        IAirConditionerService iAirConditionerServiceD = d();
        if (iAirConditionerServiceD != null) {
            try {
                return iAirConditionerServiceD.o(i);
            } catch (RemoteException e) {
                Log.e(c, "Dead object in detachAirConditionerObserver(), resetService", e);
                c();
            }
        }
        return 0;
    }

    @Override // ecarx.app.IHavcControler
    public int p(int i) {
        IAirConditionerService iAirConditionerServiceD = d();
        if (iAirConditionerServiceD != null) {
            try {
                return iAirConditionerServiceD.p(i);
            } catch (RemoteException e) {
                Log.e(c, "Dead object in detachAirConditionerObserver(), resetService", e);
                c();
            }
        }
        return 0;
    }

    @Override // ecarx.app.IHavcControler
    public int b() {
        IAirConditionerService iAirConditionerServiceD = d();
        if (iAirConditionerServiceD != null) {
            try {
                return iAirConditionerServiceD.b();
            } catch (RemoteException e) {
                Log.e(c, "Dead object in detachAirConditionerObserver(), resetService", e);
                c();
            }
        }
        return 0;
    }
}
