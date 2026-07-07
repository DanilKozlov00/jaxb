package ecarx.voiceservice;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import ecarx.app.ContextHelper;
import ecarx.content.IntentHelper;
import ecarx.voiceservice.IVoiceService;

/* JADX INFO: loaded from: classes.dex */
public class ManagerBase implements IBinder.DeathRecipient {
    protected static final String b = "ManagerBase";
    protected static Object c = new Object();
    protected Context a;
    protected Object d = new Object();
    protected IVoiceService e;

    public ManagerBase(Context context) {
        this.a = context;
        if (context == null) {
            throw new IllegalArgumentException("ManagerBase context is null!");
        }
        if (b() == null) {
            throw new RuntimeException("ECarX voice service not available!");
        }
    }

    protected IVoiceService a() {
        IVoiceService iVoiceServiceB;
        synchronized (this.d) {
            this.e = null;
            iVoiceServiceB = b();
        }
        return iVoiceServiceB;
    }

    protected IVoiceService b() {
        IVoiceService iVoiceService;
        int i = 0;
        synchronized (this.d) {
            if (this.e != null) {
                iVoiceService = this.e;
            } else {
                IBinder service = ServiceManager.getService(ContextHelper.q);
                if (service == null) {
                    Intent intent = new Intent();
                    intent.setAction(IntentHelper.U);
                    intent.addCategory(IntentHelper.V);
                    this.a.startService(intent);
                    while (true) {
                        if (i >= 1) {
                            break;
                        }
                        try {
                            Thread.sleep(100L);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        service = ServiceManager.getService(ContextHelper.q);
                        if (service == null) {
                            i++;
                        } else {
                            this.e = IVoiceService.Stub.a(service);
                            break;
                        }
                    }
                } else {
                    this.e = IVoiceService.Stub.a(service);
                }
                try {
                    service.linkToDeath(this, 0);
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                }
                iVoiceService = this.e;
            }
        }
        return iVoiceService;
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        this.e = null;
    }
}
