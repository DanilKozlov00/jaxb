package ecarx.voiceservice;

import android.os.RemoteException;
import ecarx.voiceservice.IMusicIntentObserver;
import ecarx.voiceservice.scene.QMusicResult;

/* JADX INFO: loaded from: classes.dex */
public class MusicIntentObserver extends IMusicIntentObserver.Stub {
    @Override // ecarx.voiceservice.IMusicIntentObserver
    public boolean a(QMusicResult qMusicResult) throws RemoteException {
        return false;
    }

    @Override // ecarx.voiceservice.IMusicIntentObserver
    public boolean b(QMusicResult qMusicResult) throws RemoteException {
        return false;
    }

    @Override // ecarx.voiceservice.IMusicIntentObserver
    public boolean a(int i) throws RemoteException {
        return false;
    }

    @Override // ecarx.voiceservice.IMusicIntentObserver
    public boolean b(int i) throws RemoteException {
        return false;
    }
}
