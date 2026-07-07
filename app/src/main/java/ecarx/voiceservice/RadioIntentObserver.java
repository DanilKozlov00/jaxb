package ecarx.voiceservice;

import android.os.RemoteException;
import ecarx.voiceservice.IRadioIntentObserver;
import ecarx.voiceservice.scene.QRadioResult;

/* JADX INFO: loaded from: classes.dex */
public class RadioIntentObserver extends IRadioIntentObserver.Stub {
    @Override // ecarx.voiceservice.IRadioIntentObserver
    public boolean a(QRadioResult qRadioResult) throws RemoteException {
        return false;
    }

    @Override // ecarx.voiceservice.IRadioIntentObserver
    public boolean a(int i) throws RemoteException {
        return false;
    }
}
