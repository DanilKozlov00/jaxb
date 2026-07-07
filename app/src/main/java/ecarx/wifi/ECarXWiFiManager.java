package ecarx.wifi;

import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiManager;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class ECarXWiFiManager {
    private static final String h = "ECarXWiFiManager";
    public ECarXconnectListener a;
    public ECarXsaveListener b;
    public ECarXforgetListener c;
    WifiManager.ActionListener d;
    WifiManager.ActionListener e;
    WifiManager.ActionListener f;
    private boolean g;
    private WifiManager i;

    public interface ECarXconnectListener {
        void a();

        void a(int i);
    }

    public interface ECarXforgetListener {
        void a();

        void a(int i);
    }

    public interface ECarXsaveListener {
        void a();

        void a(int i);
    }

    public void a(ECarXconnectListener eCarXconnectListener) {
        this.a = eCarXconnectListener;
    }

    public void a(ECarXsaveListener eCarXsaveListener) {
        this.b = eCarXsaveListener;
    }

    public void a(ECarXforgetListener eCarXforgetListener) {
        this.c = eCarXforgetListener;
    }

    public ECarXWiFiManager(WifiManager wifiManager) {
        this.g = false;
        this.i = null;
        this.d = new WifiManager.ActionListener() { // from class: ecarx.wifi.ECarXWiFiManager.1
            public void a() {
                if (ECarXWiFiManager.this.g) {
                    Log.d(ECarXWiFiManager.h, "coListener onSuccess");
                }
                ECarXWiFiManager.this.a.a();
            }

            public void a(int i) {
                if (ECarXWiFiManager.this.g) {
                    Log.d(ECarXWiFiManager.h, "coListener onFailure");
                }
                ECarXWiFiManager.this.a.a(i);
            }
        };
        this.e = new WifiManager.ActionListener() { // from class: ecarx.wifi.ECarXWiFiManager.2
            public void a() {
                if (ECarXWiFiManager.this.g) {
                    Log.d(ECarXWiFiManager.h, "saListener onSuccess");
                }
                ECarXWiFiManager.this.b.a();
            }

            public void a(int i) {
                if (ECarXWiFiManager.this.g) {
                    Log.d(ECarXWiFiManager.h, "saListener onFailure");
                }
                ECarXWiFiManager.this.b.a(i);
            }
        };
        this.f = new WifiManager.ActionListener() { // from class: ecarx.wifi.ECarXWiFiManager.3
            public void a() {
                if (ECarXWiFiManager.this.g) {
                    Log.d(ECarXWiFiManager.h, "foListener onSuccess");
                }
                ECarXWiFiManager.this.c.a();
            }

            public void a(int i) {
                if (ECarXWiFiManager.this.g) {
                    Log.d(ECarXWiFiManager.h, "foListener onFailure");
                }
                ECarXWiFiManager.this.c.a(i);
            }
        };
        this.i = wifiManager;
    }

    public ECarXWiFiManager() {
        this.g = false;
        this.i = null;
        this.d = new WifiManager.ActionListener() { // from class: ecarx.wifi.ECarXWiFiManager.1
            public void a() {
                if (ECarXWiFiManager.this.g) {
                    Log.d(ECarXWiFiManager.h, "coListener onSuccess");
                }
                ECarXWiFiManager.this.a.a();
            }

            public void a(int i) {
                if (ECarXWiFiManager.this.g) {
                    Log.d(ECarXWiFiManager.h, "coListener onFailure");
                }
                ECarXWiFiManager.this.a.a(i);
            }
        };
        this.e = new WifiManager.ActionListener() { // from class: ecarx.wifi.ECarXWiFiManager.2
            public void a() {
                if (ECarXWiFiManager.this.g) {
                    Log.d(ECarXWiFiManager.h, "saListener onSuccess");
                }
                ECarXWiFiManager.this.b.a();
            }

            public void a(int i) {
                if (ECarXWiFiManager.this.g) {
                    Log.d(ECarXWiFiManager.h, "saListener onFailure");
                }
                ECarXWiFiManager.this.b.a(i);
            }
        };
        this.f = new WifiManager.ActionListener() { // from class: ecarx.wifi.ECarXWiFiManager.3
            public void a() {
                if (ECarXWiFiManager.this.g) {
                    Log.d(ECarXWiFiManager.h, "foListener onSuccess");
                }
                ECarXWiFiManager.this.c.a();
            }

            public void a(int i) {
                if (ECarXWiFiManager.this.g) {
                    Log.d(ECarXWiFiManager.h, "foListener onFailure");
                }
                ECarXWiFiManager.this.c.a(i);
            }
        };
    }

    public void a(WifiConfiguration wifiConfiguration) {
        if (this.i != null) {
            this.i.connect(wifiConfiguration, this.d);
        } else {
            Log.e(h, "WifiManager is null");
        }
    }

    public void b(WifiConfiguration wifiConfiguration) {
        if (this.i != null) {
            this.i.save(wifiConfiguration, this.e);
        } else {
            Log.e(h, "WifiManager is null");
        }
    }

    public void a(int i) {
        if (this.i != null) {
            this.i.forget(i, this.f);
        } else {
            Log.e(h, "WifiManager is null");
        }
    }
}
