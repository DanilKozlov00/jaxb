package android.speech.tts;

import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.speech.tts.ITextToSpeechService;

/* JADX INFO: loaded from: classes.dex */
public class TextToSpeechSvr extends ITextToSpeechService.Stub {
    public int a(IBinder iBinder, String str, int i, Bundle bundle) {
        return 0;
    }

    public int a(IBinder iBinder, String str, ParcelFileDescriptor parcelFileDescriptor, Bundle bundle) {
        return 0;
    }

    public int a(IBinder iBinder, Uri uri, int i, Bundle bundle) {
        return 0;
    }

    public int a(IBinder iBinder, long j, int i, Bundle bundle) {
        return 0;
    }

    public boolean a() {
        return false;
    }

    public int a(IBinder iBinder) {
        return 0;
    }

    public int b(IBinder iBinder) throws RemoteException {
        return 0;
    }

    public int c(IBinder iBinder) throws RemoteException {
        return 0;
    }

    public String[] b() {
        return null;
    }

    public String[] c() {
        return new String[]{"country", "language", "variant"};
    }

    public int a(String str, String str2, String str3) {
        return 0;
    }

    public String[] b(String str, String str2, String str3) {
        return null;
    }

    public int a(IBinder iBinder, String str, String str2, String str3) {
        return 0;
    }

    public void a(IBinder iBinder, ITextToSpeechCallback iTextToSpeechCallback) {
    }
}
