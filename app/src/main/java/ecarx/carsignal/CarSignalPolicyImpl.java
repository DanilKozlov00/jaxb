package ecarx.carsignal;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.ServiceManager;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import ecarx.app.ContextHelper;
import ecarx.app.ICarSignalManager;

/* JADX INFO: loaded from: classes.dex */
public class CarSignalPolicyImpl implements ICarsignalPolicy {
    private static final int b = 1;
    private static final String c = "KeyEvent";
    private ICarSignalManager a;
    private boolean f = true;
    private CarSignalDeathRecipient g = new CarSignalDeathRecipient();
    private TaskThread e = new TaskThread("notify dispatch key");
    private TaskHandler d = new TaskHandler(this.e.a());

    private class TaskHandler extends Handler {
        public TaskHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Bundle data;
            switch (message.what) {
                case 1:
                    try {
                        if (CarSignalPolicyImpl.this.c() != null && (data = message.getData()) != null) {
                            CarSignalPolicyImpl.this.c().a((KeyEvent) data.getParcelable(CarSignalPolicyImpl.c));
                            break;
                        }
                    } catch (Exception e) {
                        return;
                    }
                    break;
            }
        }
    }

    private class TaskThread implements Runnable {
        private final Object b = new Object();
        private Looper c;

        TaskThread(String str) {
            Thread thread = new Thread(null, this, str);
            thread.setPriority(1);
            thread.start();
            synchronized (this.b) {
                while (this.c == null) {
                    try {
                        this.b.wait();
                    } catch (InterruptedException e) {
                    }
                }
            }
        }

        public Looper a() {
            return this.c;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.b) {
                Looper.prepare();
                this.c = Looper.myLooper();
                this.b.notifyAll();
            }
            Looper.loop();
        }

        public void b() {
            this.c.quit();
        }
    }

    private class CarSignalDeathRecipient implements IBinder.DeathRecipient {
        private CarSignalDeathRecipient() {
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            Log.d("CarSignalPolicyImpl", "CarSignalDeathRecipient client has died");
            CarSignalPolicyImpl.this.f = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ICarSignalManager c() {
        if (this.a != null && !this.f) {
            return this.a;
        }
        try {
            IBinder service = ServiceManager.getService(ContextHelper.e);
            if (service != null) {
                this.a = ICarSignalManager.Stub.a(service);
                service.linkToDeath(this.g, 0);
            }
            this.f = false;
            return this.a;
        } catch (Exception e) {
            Log.i("CarSignalPolicyImpl", "get CarSignalPolicyImpl error:" + e.getMessage());
            return null;
        }
    }

    @Override // ecarx.carsignal.ICarsignalPolicy
    public boolean a(MotionEvent motionEvent) {
        try {
            if (c() != null) {
                return c().a(motionEvent);
            }
        } catch (Exception e) {
        }
        return false;
    }

    @Override // ecarx.carsignal.ICarsignalPolicy
    public boolean a(KeyEvent keyEvent) {
        boolean zE = false;
        if (keyEvent.getAction() == 0) {
            try {
                if (c() != null) {
                    zE = c().E();
                } else {
                    Log.i("CarSignalPolicyImpl", "NotifyForDispatchKeyEvent CarSignalManager is null....");
                }
            } catch (Exception e) {
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            Bundle bundle = new Bundle();
            bundle.putParcelable(c, keyEvent);
            messageObtain.setData(bundle);
            this.d.sendMessage(messageObtain);
        }
        return zE;
    }

    @Override // ecarx.carsignal.ICarsignalPolicy
    public void a() {
        try {
            if (c() != null) {
                Log.i("CarSignalPolicyImpl", "OnHomeKeyLongClick");
                c().x();
            }
        } catch (Exception e) {
        }
    }

    @Override // ecarx.carsignal.ICarsignalPolicy
    public boolean b() {
        try {
            if (c() != null) {
                return c().i() == 1;
            }
        } catch (Exception e) {
        }
        return false;
    }
}
