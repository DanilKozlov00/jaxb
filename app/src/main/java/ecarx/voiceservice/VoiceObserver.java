package ecarx.voiceservice;

import ecarx.voiceservice.IVoiceObserver;
import ecarx.voiceservice.scene.QMusicResult;
import ecarx.voiceservice.scene.QRadioResult;

/* JADX INFO: loaded from: classes.dex */
public abstract class VoiceObserver extends IVoiceObserver.Stub {
    @Override // ecarx.voiceservice.IVoiceObserver
    public boolean a(QMusicResult qMusicResult) {
        return false;
    }

    @Override // ecarx.voiceservice.IVoiceObserver
    public boolean a(QRadioResult qRadioResult) {
        return false;
    }
}
