package ecarx.os;

import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class ECarXUEventObserver {
    private static final int NETLINK_CIS_TBOX = 22;
    private static final String TAG = ECarXUEventObserver.class.getSimpleName();
    private char delimiter;
    private int protocol;
    private UEventThread sThread;
    private int socket_fd = 0;
    private boolean sThreadStarted = false;

    /* JADX INFO: Access modifiers changed from: private */
    public static native int native_setup(int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static native int next_event(byte[] bArr, int i);

    public abstract void onUEvent(UEvent uEvent);

    static {
        try {
            Class.forName("ecarx.os.SystemProperties");
            Log.i("ECarXUEventObserver", "Loaded ecarx.os.SystemProperties ...");
        } catch (Exception e) {
            Log.e("ECarXUEventObserver", "WARING : could not load ecarx.os.SystemProperties");
        }
    }

    public ECarXUEventObserver(int i) {
        this.protocol = 0;
        this.delimiter = '=';
        this.protocol = i;
        this.delimiter = '=';
        Log.d(TAG, "Set protocol to  " + this.protocol);
    }

    public ECarXUEventObserver(int i, char c) {
        this.protocol = 0;
        this.delimiter = '=';
        this.protocol = i;
        this.delimiter = c;
        Log.d(TAG, "Set protocol to  " + this.protocol + ", delimiter to " + c);
    }

    public class UEvent {
        public HashMap<String, String> mMap = new HashMap<>();

        public UEvent(String str) {
            int length = str.length();
            int i = 0;
            while (i < length) {
                int iIndexOf = str.indexOf(ECarXUEventObserver.this.delimiter, i);
                int iIndexOf2 = str.indexOf(0, i);
                if (iIndexOf2 >= 0) {
                    if (iIndexOf > i && iIndexOf < iIndexOf2) {
                        this.mMap.put(str.substring(i, iIndexOf), str.substring(iIndexOf + 1, iIndexOf2));
                    }
                    i = iIndexOf2 + 1;
                } else {
                    return;
                }
            }
        }

        public String get(String str) {
            return this.mMap.get(str);
        }

        public String get(String str, String str2) {
            String str3 = this.mMap.get(str);
            return str3 == null ? str2 : str3;
        }

        public String toString() {
            return this.mMap.toString();
        }

        public Set<String> getKeys() {
            return this.mMap.keySet();
        }
    }

    private class UEventThread extends Thread {
        private ArrayList<Object> mObservers;

        UEventThread() {
            super("ECarXUEventObserver");
            this.mObservers = new ArrayList<>();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ECarXUEventObserver.this.socket_fd = ECarXUEventObserver.native_setup(ECarXUEventObserver.this.protocol);
            byte[] bArr = new byte[1024];
            while (true) {
                int iNext_event = ECarXUEventObserver.next_event(bArr, ECarXUEventObserver.this.socket_fd);
                if (iNext_event > 0) {
                    String str = new String(bArr, 0, iNext_event);
                    synchronized (this.mObservers) {
                        for (int i = 0; i < this.mObservers.size(); i += 2) {
                            if (str.indexOf((String) this.mObservers.get(i)) != -1) {
                                ((ECarXUEventObserver) this.mObservers.get(i + 1)).onUEvent(ECarXUEventObserver.this.new UEvent(str));
                            }
                        }
                    }
                }
            }
        }

        public void addObserver(String str, ECarXUEventObserver eCarXUEventObserver) {
            synchronized (this.mObservers) {
                this.mObservers.add(str);
                this.mObservers.add(eCarXUEventObserver);
            }
        }

        public void removeObserver(ECarXUEventObserver eCarXUEventObserver) {
            synchronized (this.mObservers) {
                boolean z = true;
                while (z) {
                    int i = 0;
                    while (true) {
                        if (i >= this.mObservers.size()) {
                            z = false;
                            break;
                        } else if (this.mObservers.get(i + 1) != eCarXUEventObserver) {
                            i += 2;
                        } else {
                            this.mObservers.remove(i + 1);
                            this.mObservers.remove(i);
                            z = true;
                            break;
                        }
                    }
                }
            }
        }
    }

    private final synchronized void ensureThreadStarted() {
        if (!this.sThreadStarted) {
            this.sThread = new UEventThread();
            this.sThread.start();
            this.sThreadStarted = true;
        }
    }

    public final synchronized void startObserving(String str) {
        ensureThreadStarted();
        this.sThread.addObserver(str, this);
    }

    public final synchronized void stopObserving() {
        this.sThread.removeObserver(this);
    }

    protected void finalize() throws Throwable {
        try {
            stopObserving();
        } finally {
            super.finalize();
        }
    }
}
