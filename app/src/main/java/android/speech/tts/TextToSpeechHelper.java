package android.speech.tts;

import android.content.Context;
import android.speech.tts.TextToSpeech;
import android.text.TextUtils;
import android.util.Log;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class TextToSpeechHelper extends UtteranceProgressListener implements TextToSpeech.OnInitListener {
    public static final String a = "TextToSpeechHelper";
    private static final int e = 1;
    private static final int f = 2;
    private static final int g = 3;
    private static final int h = 4;
    private OnTextToSpeechCallback b;
    private final Context c;
    private TextToSpeech d;
    private String k;
    private final int m;
    private int i = 1;
    private final Object j = new Object();
    private boolean l = false;

    public interface OnTextToSpeechCallback {
        void a(String str);

        void b(String str);

        void c(String str);
    }

    @Override // android.speech.tts.TextToSpeech.OnInitListener
    public void onInit(int i) {
        synchronized (this.j) {
            Log.i("TextToSpeechHelper", "onTTS init, " + i);
            boolean z = i == 0;
            if (z) {
                this.i = 4;
            } else {
                this.i = 3;
            }
            if (z && this.k != null) {
                b(this.k);
            }
        }
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public void onStart(String str) {
        Log.d("TextToSpeechHelper", "in, onStart utteranceId: " + str);
        if (this.b != null) {
            this.b.a(str);
        }
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public void onDone(String str) {
        Log.d("TextToSpeechHelper", "in, onDone utteranceId: " + str);
        if (this.b != null) {
            this.b.b(str);
        }
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public void onError(String str) {
        Log.e("TextToSpeechHelper", "in, onError utteranceId: " + str);
        if (this.b != null) {
            this.b.c(str);
        }
    }

    private TextToSpeech a(boolean z) {
        TextToSpeech textToSpeech;
        synchronized (this.j) {
            if (this.d != null && !z) {
                textToSpeech = this.d;
            } else {
                this.i = 2;
                this.d = new TextToSpeech(this.c, this);
                this.d.setOnUtteranceProgressListener(this);
                this.d.setLanguage(Locale.CHINA);
                this.l = false;
                textToSpeech = this.d;
            }
        }
        return textToSpeech;
    }

    public TextToSpeechHelper(Context context, int i) {
        this.c = context;
        a(false);
        this.m = i;
    }

    private String b(String str) {
        String string;
        synchronized (this.j) {
            Log.i("TextToSpeechHelper", "TextToSpeechHelper doSpeak: ");
            string = UUID.randomUUID().toString();
            HashMap<String, String> map = new HashMap<>(0);
            map.put("streamType", "" + this.m);
            map.put("utteranceId", string);
            a(false).speak(str, 0, map);
            this.k = null;
        }
        return string;
    }

    public int a(String str) {
        int i;
        synchronized (this.j) {
            Log.i("TextToSpeechHelper", "TextToSpeechHelper play: ");
            if (this.i != 4) {
                this.k = str;
                a(this.i != 2);
                i = -1;
            } else {
                this.l = true;
                i = TextUtils.isEmpty(b(str)) ? 1 : 0;
            }
        }
        return i;
    }

    public boolean a() {
        return this.l;
    }

    public int b() {
        int iStop;
        synchronized (this.j) {
            Log.i("TextToSpeechHelper", "TextToSpeechHelper stop: ");
            iStop = a(false).stop();
            this.l = false;
        }
        return iStop;
    }

    public int c() {
        synchronized (this.j) {
            Log.i("TextToSpeechHelper", "TextToSpeechHelper pause: ");
            try {
                a(false).getClass().getMethod("pause", new Class[0]).invoke(a(false), new Object[0]);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            this.l = false;
        }
        return 0;
    }

    public int d() {
        synchronized (this.j) {
            Log.i("TextToSpeechHelper", "TextToSpeechHelper resume: ");
            try {
                a(false).getClass().getMethod("resume", new Class[0]).invoke(a(false), new Object[0]);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            this.l = true;
        }
        return 0;
    }

    public void e() {
        a(false).shutdown();
    }

    public void a(OnTextToSpeechCallback onTextToSpeechCallback) {
        this.b = onTextToSpeechCallback;
    }
}
