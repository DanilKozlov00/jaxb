package telematics.net.rtp;

import android.app.ActivityThread;
import android.util.Log;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class AudioGroup {
    public static final int MODE_ECHO_SUPPRESSION = 3;
    private static final int MODE_LAST = 3;
    public static final int MODE_MUTED = 1;
    public static final int MODE_NORMAL = 2;
    public static final int MODE_ON_HOLD = 0;
    private static final int XCALL_ID_BCALL = 2;
    private static final int XCALL_ID_ECALL = 1;
    private static final int XCALL_ID_ICALL = 3;
    private static final int XCALL_ID_NONE = 0;
    private static final int XCALL_ID_SDNCALL = 4;
    private long mNative;
    private int mMode = 0;
    private int mXCallType = 0;
    private final Map<AudioStream, Long> mStreams = new HashMap();

    private native long nativeAdd(int i, int i2, int i3, String str, int i4, String str2, int i5, String str3);

    private native void nativeRemove(long j);

    private native void nativeSendDtmf(int i);

    private native void nativeSetMode(int i);

    static {
        System.loadLibrary("rtp_telematics_jni");
    }

    public AudioStream[] getStreams() {
        AudioStream[] audioStreamArr;
        synchronized (this) {
            audioStreamArr = (AudioStream[]) this.mStreams.keySet().toArray(new AudioStream[this.mStreams.size()]);
        }
        return audioStreamArr;
    }

    public int getMode() {
        return this.mMode;
    }

    public void setMode(int mode) {
        if (mode < 0 || mode > 3) {
            throw new IllegalArgumentException("Invalid mode");
        }
        synchronized (this) {
            nativeSetMode(mode);
            this.mMode = mode;
        }
    }

    synchronized void add(AudioStream stream) {
        if (!this.mStreams.containsKey(stream)) {
            try {
                AudioCodec codec = stream.getCodec();
                String codecSpec = String.format(Locale.US, "%d %s %s", Integer.valueOf(codec.type), codec.rtpmap, codec.fmtp);
                long id = nativeAdd(this.mXCallType, stream.getMode(), stream.getSocket(), stream.getRemoteAddress().getHostAddress(), stream.getRemotePort(), codecSpec, stream.getDtmfType(), ActivityThread.currentOpPackageName());
                this.mStreams.put(stream, Long.valueOf(id));
            } catch (NullPointerException e) {
                throw new IllegalStateException(e);
            }
        }
    }

    synchronized void remove(AudioStream stream) {
        Long id = this.mStreams.remove(stream);
        if (id != null) {
            nativeRemove(id.longValue());
        }
    }

    public void sendDtmf(int event) {
        if (event < 0 || event > 15) {
            throw new IllegalArgumentException("Invalid event");
        }
        synchronized (this) {
            nativeSendDtmf(event);
        }
    }

    public void setXCallType(int type) {
        if (type != 0 && type != 1 && type != 2 && type != 3 && type != 4) {
            throw new IllegalArgumentException("Invalid type");
        }
        Log.d("Telematics_AudioGroup", "setXCallType : " + type);
        this.mXCallType = type;
    }

    public void clear() {
        for (AudioStream stream : getStreams()) {
            stream.join(null);
        }
    }

    protected void finalize() throws Throwable {
        nativeRemove(0L);
        super.finalize();
    }
}
