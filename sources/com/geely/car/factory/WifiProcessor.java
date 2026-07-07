package com.geely.car.factory;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class WifiProcessor {
    private static final String TAG = "MPAT.Wifi";
    private static WifiProcessor wifiProcessor;
    private Handler broadcastReceiverHandler;
    private HandlerThread broadcastReceiverThread;
    private Looper broadcastReceiverThreadLooper;
    private BroadcastReceiver mBroadcastReceiver = new BroadcastReceiver() { // from class: com.geely.car.factory.WifiProcessor.1
        /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
        @Override // android.content.BroadcastReceiver
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onReceive(android.content.Context r8, android.content.Intent r9) {
            /*
                Method dump skipped, instruction units count: 214
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.geely.car.factory.WifiProcessor.AnonymousClass1.onReceive(android.content.Context, android.content.Intent):void");
        }
    };
    private Context mContext;
    private WifiConfiguration mWifiConfig;
    private WifiManager mWifiManager;
    private static boolean bWifiStatus = false;
    private static boolean bIsWifiStatusChanged = false;
    private static boolean bWifiAPSearchSSIDMatched = false;
    private static boolean bIsWifiAPSearchDone = false;
    private static boolean bWifiAPConnectSuccess = false;
    private static boolean bIsWifiAPConnectDone = false;
    private static String testSSID = "";
    private static String testPASSWORD = "";

    private WifiProcessor() {
    }

    public static synchronized WifiProcessor getInstance() {
        if (wifiProcessor == null) {
            wifiProcessor = new WifiProcessor();
        }
        return wifiProcessor;
    }

    public void initWifiProcessor(Context context) {
        this.mContext = context;
        Context context2 = this.mContext;
        Context context3 = this.mContext;
        this.mWifiManager = (WifiManager) context2.getSystemService("wifi");
        this.broadcastReceiverThread = new HandlerThread("broadcastReceiverThread");
        this.broadcastReceiverThread.start();
        this.broadcastReceiverThreadLooper = this.broadcastReceiverThread.getLooper();
        this.broadcastReceiverHandler = new Handler(this.broadcastReceiverThreadLooper);
        IntentFilter intentfilter = new IntentFilter();
        intentfilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        intentfilter.addAction("android.net.wifi.SCAN_RESULTS");
        intentfilter.addAction("android.net.wifi.STATE_CHANGE");
        this.mContext.registerReceiver(this.mBroadcastReceiver, intentfilter, null, this.broadcastReceiverHandler);
    }

    public void setWifiEnable(boolean bOnOff) {
        bIsWifiStatusChanged = false;
        bWifiStatus = !bOnOff;
        if (this.mWifiManager == null) {
            Log.e(TAG, "setWifiEnable() Wifi not support");
            bIsWifiStatusChanged = true;
            return;
        }
        bWifiStatus = this.mWifiManager.isWifiEnabled();
        if (this.mWifiManager.isWifiEnabled() == bOnOff) {
            bIsWifiStatusChanged = true;
        } else {
            this.mWifiManager.setWifiEnabled(bOnOff);
        }
    }

    public void handleWifiAPSearch(String accessPointSsid) {
        testSSID = accessPointSsid;
        bIsWifiAPSearchDone = false;
        bWifiAPSearchSSIDMatched = false;
        if (this.mWifiManager == null) {
            Log.e(TAG, "handleWifiAPsearch() Wifi not support");
            bIsWifiAPSearchDone = true;
        } else {
            this.mWifiConfig = new WifiConfiguration();
            this.mWifiManager.startScan();
        }
    }

    public void handleWifiAPConnect(String accessPointSsid) {
        testSSID = accessPointSsid;
        bIsWifiAPConnectDone = false;
        bWifiAPConnectSuccess = false;
        if (this.mWifiManager == null) {
            Log.e(TAG, "handleWifiAPConnect() Wifi not support");
            bIsWifiAPConnectDone = true;
            return;
        }
        if (!this.mWifiConfig.SSID.contains(testSSID)) {
            Log.e(TAG, "handleWifiAPConnect() unspeficied AP, use default wifi configuration");
            setWifiAPConfig(testSSID, "");
        }
        if (testPASSWORD.length() > 0) {
            this.mWifiConfig.preSharedKey = String.format("\"%s\"", testPASSWORD);
        }
        this.mWifiConfig.status = 1;
        this.mWifiConfig.priority = 40;
        int netId = this.mWifiManager.addNetwork(this.mWifiConfig);
        if (netId != -1) {
            this.mWifiManager.enableNetwork(netId, true);
        }
        this.mWifiManager.reconnect();
    }

    public boolean getWifiEnableResult(boolean bOnOff) {
        int cnt = 0;
        while (true) {
            if (bIsWifiStatusChanged) {
                break;
            }
            cnt++;
            if (40 <= cnt) {
                Log.e(TAG, "getWifiEnableResult() timeout");
                break;
            }
            try {
                Thread.sleep(100L);
            } catch (InterruptedException e) {
                Log.e(TAG, "getWifiEnableResult() sleep error");
            }
        }
        return bWifiStatus == bOnOff;
    }

    public boolean getWifiAPSearchResult() {
        int cnt = 0;
        while (true) {
            if (bIsWifiAPSearchDone) {
                break;
            }
            cnt++;
            if (40 <= cnt) {
                Log.e(TAG, "getWifiAPSearchResult() timeout");
                break;
            }
            try {
                Thread.sleep(100L);
            } catch (InterruptedException e) {
                Log.e(TAG, "getWifiAPSearchResult() sleep error");
            }
        }
        return bWifiAPSearchSSIDMatched;
    }

    public boolean getWifiAPConnectResult() {
        int cnt = 0;
        while (true) {
            if (bIsWifiAPConnectDone) {
                break;
            }
            cnt++;
            if (40 <= cnt) {
                Log.e(TAG, "getWifiAPConnectResult() timeout");
                break;
            }
            try {
                Thread.sleep(100L);
            } catch (InterruptedException e) {
                Log.e(TAG, "getWifiAPConnectResult() sleep error");
            }
        }
        return bWifiAPConnectSuccess;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWifiAPConfig(String ssId, String capabilities) {
        this.mWifiConfig.SSID = "\"".concat(ssId).concat("\"");
        if (capabilities.contains("WPA2") || capabilities.contains("WPA")) {
            this.mWifiConfig.allowedKeyManagement.set(1);
            this.mWifiConfig.allowedProtocols.set(1);
            this.mWifiConfig.allowedAuthAlgorithms.set(0);
            this.mWifiConfig.allowedPairwiseCiphers.set(2);
            this.mWifiConfig.allowedPairwiseCiphers.set(1);
            this.mWifiConfig.allowedGroupCiphers.set(3);
            this.mWifiConfig.allowedGroupCiphers.set(2);
            this.mWifiConfig.preSharedKey = "\"".concat(testPASSWORD).concat("\"");
            return;
        }
        if (capabilities.contains("WEP")) {
            this.mWifiConfig.allowedKeyManagement.set(0);
            this.mWifiConfig.allowedProtocols.set(1);
            this.mWifiConfig.allowedProtocols.set(0);
            this.mWifiConfig.allowedAuthAlgorithms.set(0);
            this.mWifiConfig.allowedAuthAlgorithms.set(1);
            this.mWifiConfig.allowedPairwiseCiphers.set(2);
            this.mWifiConfig.allowedGroupCiphers.set(0);
            this.mWifiConfig.allowedGroupCiphers.set(1);
            this.mWifiConfig.wepKeys[0] = testPASSWORD;
            this.mWifiConfig.wepTxKeyIndex = 0;
            return;
        }
        this.mWifiConfig.allowedKeyManagement.set(0);
        this.mWifiConfig.allowedProtocols.set(1);
        this.mWifiConfig.allowedProtocols.set(0);
        this.mWifiConfig.allowedAuthAlgorithms.clear();
        this.mWifiConfig.allowedPairwiseCiphers.set(2);
        this.mWifiConfig.allowedGroupCiphers.set(0);
        this.mWifiConfig.allowedGroupCiphers.set(1);
        this.mWifiConfig.allowedGroupCiphers.set(3);
        this.mWifiConfig.allowedGroupCiphers.set(2);
        this.mWifiConfig.hiddenSSID = false;
    }
}
