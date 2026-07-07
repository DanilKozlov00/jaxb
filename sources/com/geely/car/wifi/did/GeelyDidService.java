package com.geely.car.wifi.did;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemProperties;
import android.util.Slog;
import com.lge.car.base.LgeCarPropertyAgent;
import com.lge.car.base.LgeCarServiceBase;
import com.lge.car.base.LgeCarServiceHelper;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.UnknownHostException;
import java.util.Collections;
import java.util.List;
import lge.car.property.LgeCarPropertyConfig;
import lge.car.property.LgeCarPropertyValue;
import vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyVehicleProperty;

/* JADX INFO: loaded from: classes.dex */
public class GeelyDidService implements LgeCarServiceBase {
    private static final boolean DEBUG = true;
    private static final int EVENT_CONNECTIVITY_ACTION = 1;
    public static final String SERVICE_NAME = "GeelyDidService";
    private static final String TAG = "GeelyDidService";
    private static final int WIFI_STATE_AP_ENABLE = 2;
    private static final int WIFI_STATE_DISABLE = 0;
    private static final int WIFI_STATE_STA_ENABLE = 1;
    private static final int WIFI_STATE_STA_PARTIAL_ENABLE = 3;
    private static final String defaultWifiMac = "020000000000";
    private WifiConfiguration mConnectingAttempConfig;
    private ConnmanDidController mConnmanDidController;
    private final Context mContext;
    private final InternalHandler mHandler;
    protected final HandlerThread mHandlerThread;
    private InetAddress mIn;
    private NetworkInfo mNetworkInfo;
    private LgeCarPropertyAgent mPropertyAgent;
    private List<LgeCarPropertyConfig> mPropertyList;
    private WifiInfo mWifiInfo;
    private WifiManager mWifiManager;
    private int NumOfSuccessfulConnection_WLAN_STA = 0;
    private boolean NumOfSuccessfulConnectionInitialized = false;
    private int NumOfFailedConnection_WLAN_STA = 0;
    private boolean NumOfFailedConnectionInitialized = false;
    private boolean mWifiMacWasSent = false;
    private int[] RememberedSSID = {GeelyVehicleProperty.DID_WIFI_WLAN_STA_Remembered_Networks_Remembered_SSID1, GeelyVehicleProperty.DID_WIFI_WLAN_STA_Remembered_Networks_Remembered_SSID2, GeelyVehicleProperty.DID_WIFI_WLAN_STA_Remembered_Networks_Remembered_SSID3, GeelyVehicleProperty.DID_WIFI_WLAN_STA_Remembered_Networks_Remembered_SSID4, GeelyVehicleProperty.DID_WIFI_WLAN_STA_Remembered_Networks_Remembered_SSID5, GeelyVehicleProperty.DID_WIFI_WLAN_STA_Remembered_Networks_Remembered_SSID6};
    private int[] ConnectedSSID = {GeelyVehicleProperty.DID_WIFI_WLAN_AP_Connected_STA_SSID1, GeelyVehicleProperty.DID_WIFI_WLAN_AP_Connected_STA_SSID2};
    private int[] ConnectedMAC = {GeelyVehicleProperty.DID_WIFI_WLAN_AP_Connected_STA_MAC1, GeelyVehicleProperty.DID_WIFI_WLAN_AP_Connected_STA_MAC2};
    private int[] ConnectedIP = {GeelyVehicleProperty.DID_WIFI_WLAN_AP_Connected_STA_IP1, GeelyVehicleProperty.DID_WIFI_WLAN_AP_Connected_STA_IP2};
    private int NUM_LIST = 2;
    private BroadcastReceiver mWifiStatusReceiver = new BroadcastReceiver() { // from class: com.geely.car.wifi.did.GeelyDidService.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String ssid;
            String action = intent.getAction();
            int i = 1;
            if (action.equals("android.net.wifi.STATE_CHANGE")) {
                Slog.d("GeelyDidService", "NETWORK_STATE_CHANGED_ACTION ");
                NetworkInfo networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo");
                Slog.d("GeelyDidService", "NETWORK_STATE_CHANGED_ACTION CONNECTON INFO:: " + networkInfo.getDetailedState());
                if (networkInfo != null) {
                    if (networkInfo.isConnected()) {
                        GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_CONN_Connection_Status, 0, 1));
                    } else {
                        GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_WLAN_STA_Internet_Gateway, 0, 0));
                        GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_CONN_Connection_Status, 0, 0));
                    }
                }
                if (networkInfo.getDetailedState() == NetworkInfo.DetailedState.CONNECTED) {
                    Slog.d("GeelyDidService", "NETWORK_STATE_CHANGED_ACTION CONNECTON INFO:: CONNECTED");
                    GeelyDidService.this.mWifiInfo = GeelyDidService.this.mWifiManager.getConnectionInfo();
                    if (GeelyDidService.this.NumOfSuccessfulConnectionInitialized) {
                        GeelyDidService.access$408(GeelyDidService.this);
                        GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_Conn_Cnt_WLAN_STA, 0, Integer.valueOf(GeelyDidService.this.NumOfSuccessfulConnection_WLAN_STA)));
                        GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_Conn_Src, 0, 3));
                        GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_Conn_Cnt, 0, Integer.valueOf(GeelyDidService.this.NumOfSuccessfulConnection_WLAN_STA)));
                    }
                    GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_WLAN_STA_Connection_Status, 0, 1));
                    if (GeelyDidService.this.mWifiInfo != null && (ssid = GeelyDidService.this.mWifiInfo.getSSID()) != null) {
                        GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_WLAN_STA_Connection_Status_SSID, 0, ssid));
                        return;
                    }
                    return;
                }
                if (networkInfo.getDetailedState() == NetworkInfo.DetailedState.DISCONNECTED) {
                    Slog.d("GeelyDidService", "NETWORK_STATE_CHANGED_ACTION CONNECTON INFO:: DISCONNECTED");
                    GeelyDidService.this.mConnectingAttempConfig = GeelyDidService.this.mWifiManager.getCurrentConfiguration();
                    if (GeelyDidService.this.mConnectingAttempConfig != null) {
                        Slog.d("GeelyDidService", "NETWORK_STATE_CHANGED_ACTION CONNECTON INFO:: connecting networkId: " + GeelyDidService.this.mConnectingAttempConfig.networkId);
                        for (WifiConfiguration wifiConfiguration : GeelyDidService.this.mWifiManager.getConfiguredNetworks()) {
                            Slog.d("GeelyDidService", "NETWORK_STATE_CHANGED_ACTION CONNECTON INFO:: SSID of ConfiguredNetworks:" + wifiConfiguration.SSID + " NetworkID:" + wifiConfiguration.networkId + " MAC: " + wifiConfiguration.BSSID);
                            if (GeelyDidService.this.mConnectingAttempConfig.networkId == wifiConfiguration.networkId) {
                                Slog.d("GeelyDidService", "NETWORK_STATE_CHANGED_ACTION CONNECTON INFO:: " + wifiConfiguration.networkId + " is found for checking network status");
                                boolean z = false;
                                switch (wifiConfiguration.getNetworkSelectionStatus().getNetworkSelectionDisableReason()) {
                                    case 2:
                                        Slog.d("GeelyDidService", "NETWORK_STATE_CHANGED_ACTION CONNECTON INFO:: DISABLED_ASSOCIATION_REJECTION");
                                        z = GeelyDidService.DEBUG;
                                        break;
                                    case 3:
                                        Slog.d("GeelyDidService", "NETWORK_STATE_CHANGED_ACTION CONNECTON INFO:: DISABLED_AUTHENTICATION_FAILURE");
                                        z = GeelyDidService.DEBUG;
                                        break;
                                    case 4:
                                        Slog.d("GeelyDidService", "NETWORK_STATE_CHANGED_ACTION CONNECTON INFO:: DISABLED_DHCP_FAILURE");
                                        z = GeelyDidService.DEBUG;
                                        break;
                                    case 5:
                                        Slog.d("GeelyDidService", "NETWORK_STATE_CHANGED_ACTION CONNECTON INFO:: DISABLED_DNS_FAILURE");
                                        z = GeelyDidService.DEBUG;
                                        break;
                                    case 6:
                                        Slog.d("GeelyDidService", "NETWORK_STATE_CHANGED_ACTION CONNECTON INFO:: DISABLED_NO_INTERNET_TEMPORARY");
                                        z = GeelyDidService.DEBUG;
                                        break;
                                    case 7:
                                        Slog.d("GeelyDidService", "NETWORK_STATE_CHANGED_ACTION CONNECTON INFO:: DISABLED_WPS_START");
                                        z = GeelyDidService.DEBUG;
                                        break;
                                    case 8:
                                        Slog.d("GeelyDidService", "NETWORK_STATE_CHANGED_ACTION CONNECTON INFO:: DISABLED_TLS_VERSION_MISMATCH");
                                        z = GeelyDidService.DEBUG;
                                        break;
                                    case 9:
                                        Slog.d("GeelyDidService", "NETWORK_STATE_CHANGED_ACTION CONNECTON INFO:: DISABLED_AUTHENTICATION_NO_CREDENTIALS");
                                        z = GeelyDidService.DEBUG;
                                        break;
                                    case 10:
                                        Slog.d("GeelyDidService", "NETWORK_STATE_CHANGED_ACTION CONNECTON INFO:: DISABLED_NO_INTERNET_PERMANENT");
                                        z = GeelyDidService.DEBUG;
                                        break;
                                    case 11:
                                        Slog.d("GeelyDidService", "NETWORK_STATE_CHANGED_ACTION CONNECTON INFO:: DISABLED_BY_WIFI_MANAGER");
                                        z = GeelyDidService.DEBUG;
                                        break;
                                    case 12:
                                        Slog.d("GeelyDidService", "NETWORK_STATE_CHANGED_ACTION CONNECTON INFO:: DISABLED_DUE_TO_USER_SWITCH");
                                        z = GeelyDidService.DEBUG;
                                        break;
                                    case 13:
                                        Slog.d("GeelyDidService", "NETWORK_STATE_CHANGED_ACTION CONNECTON INFO:: DISABLED_BY_WRONG_PASSWORD");
                                        z = GeelyDidService.DEBUG;
                                        break;
                                }
                                if (GeelyDidService.this.NumOfFailedConnectionInitialized && z) {
                                    GeelyDidService.access$708(GeelyDidService.this);
                                    GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_Conn_Fail_Cnt_WLAN_STA, 0, Integer.valueOf(GeelyDidService.this.NumOfFailedConnection_WLAN_STA)));
                                    GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_Conn_Src, 0, 3));
                                    GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_Conn_Fail_Cnt, 0, Integer.valueOf(GeelyDidService.this.NumOfFailedConnection_WLAN_STA)));
                                }
                            }
                        }
                    }
                    GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_WLAN_STA_Connection_Status, 0, 0));
                    GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_CONN_Source_Select_WLAN_STA, 0, 0));
                    return;
                }
                return;
            }
            int i2 = 5;
            if (action.equals("android.net.wifi.SCAN_RESULTS")) {
                List<ScanResult> scanResults = GeelyDidService.this.mWifiManager.getScanResults();
                scanResults.size();
                for (ScanResult scanResult : scanResults) {
                    GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_WLAN_STA_Available_Networks_SSID, 0, scanResult.SSID));
                    GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_WLAN_STA_Available_Networks_Strength, 0, Integer.valueOf(scanResult.level)));
                    GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_WLAN_STA_Available_Networks_Channel, 0, Integer.valueOf(GeelyDidService.convertFrequencyToChannel(scanResult.frequency))));
                    Slog.d("GeelyDidService", "SCAN_RESULTS_AVAILABLE_ACTION: SSID->" + scanResult.SSID + " capabilities->" + scanResult.capabilities + " level->" + scanResult.level + " freq->" + scanResult.frequency);
                    if (!GeelyDidService.isSecured(scanResult).booleanValue()) {
                        GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_WLAN_STA_Available_Networks_Security_Type, 0, 0));
                    } else if (scanResult.capabilities.contains("WEP")) {
                        GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_WLAN_STA_Available_Networks_Security_Type, 0, 1));
                    } else if (scanResult.capabilities.contains("WPA2") && scanResult.capabilities.contains("EAP")) {
                        GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_WLAN_STA_Available_Networks_Security_Type, 0, 6));
                    } else if (scanResult.capabilities.contains("WPA2") && scanResult.capabilities.contains("PSK")) {
                        GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_WLAN_STA_Available_Networks_Security_Type, 0, Integer.valueOf(i2)));
                    } else if (scanResult.capabilities.contains("WPA") && scanResult.capabilities.contains("EAP")) {
                        GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_WLAN_STA_Available_Networks_Security_Type, 0, 3));
                    } else if (scanResult.capabilities.contains("WPA") && scanResult.capabilities.contains("PSK")) {
                        GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_WLAN_STA_Available_Networks_Security_Type, 0, 4));
                    }
                    GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_WLAN_STA_Available_Networks_Frequency_Band, 0, Integer.valueOf(GeelyDidService.convertFrequencyToFrequencyBand(scanResult.frequency).booleanValue() ? 1 : 0)));
                    i2 = 5;
                }
                return;
            }
            if (action.equals("android.net.wifi.WIFI_STATE_CHANGED")) {
                int intExtra = intent.getIntExtra("wifi_state", 4);
                Slog.d("GeelyDidService", "WIFI_STATE_CHANGED_ACTION:wifiStaState: " + intExtra);
                WifiManager unused = GeelyDidService.this.mWifiManager;
                if (intExtra != 3) {
                    WifiManager unused2 = GeelyDidService.this.mWifiManager;
                    if (intExtra == 1) {
                        Slog.d("GeelyDidService", "WIFI_STATE_CHANGED_ACTION:wifiStaState:mWifiManager.WIFI_STATE_DISABLED");
                        if (GeelyDidService.this.mWifiManager.getWifiApState() == 11) {
                            GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_WLAN_Mode, 0, 0));
                        }
                        Slog.d("GeelyDidService", "WIFI_STATE_CHANGED_ACTION: Connectivity Source Availability - WLAN STA FALSE ");
                        GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_CONN_Source_Availability_WLAN_STA, 0, 0));
                        GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_Conn_Src, 0, 0));
                        return;
                    }
                    return;
                }
                Slog.d("GeelyDidService", "WIFI_STATE_CHANGED_ACTION:wifiStaState:mWifiManager.WIFI_STATE_ENABLED");
                GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_WLAN_Mode, 0, 2));
                Slog.d("GeelyDidService", "WIFI_STATE_CHANGED_ACTION: Connectivity Source Availability - WLAN STA TRUE ");
                GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_CONN_Source_Availability_WLAN_STA, 0, 1));
                GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_Conn_Src, 0, 3));
                GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_Conn_Cnt, 0, Integer.valueOf(GeelyDidService.this.NumOfSuccessfulConnection_WLAN_STA)));
                GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_Conn_Fail_Cnt, 0, Integer.valueOf(GeelyDidService.this.NumOfFailedConnection_WLAN_STA)));
                if (!GeelyDidService.this.mWifiMacWasSent) {
                    String macAddr = GeelyDidService.getMacAddr();
                    Slog.d("GeelyDidService", "getMacAddr MAC: " + macAddr);
                    GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_WLAN_MAC_Address, 0, macAddr.replaceAll(":", "")));
                    GeelyDidService.this.mWifiMacWasSent = GeelyDidService.DEBUG;
                    return;
                }
                return;
            }
            if (action.equals("android.net.wifi.WIFI_AP_STATE_CHANGED")) {
                int intExtra2 = intent.getIntExtra("wifi_state", 4);
                WifiManager unused3 = GeelyDidService.this.mWifiManager;
                if (intExtra2 == 13) {
                    int softApFrequencyBand = GeelyDidService.this.mWifiManager.getSoftApFrequencyBand();
                    Slog.d("GeelyDidService", "WIFI_AP_STATE_CHANGED_ACTION:wifiAPState:mWifiManager.WIFI_AP_STATE_ENABLED: frequency band of SoftAP: " + softApFrequencyBand);
                    GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_WLAN_Mode, 0, 1));
                    GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_WLAN_AP_OnOff, 0, 1));
                    GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_WLAN_AP_FrequencyBand, 0, Integer.valueOf(softApFrequencyBand)));
                    return;
                }
                WifiManager unused4 = GeelyDidService.this.mWifiManager;
                if (intExtra2 == 11) {
                    Slog.d("GeelyDidService", "WIFI_AP_STATE_CHANGED_ACTION:wifiAPState:mWifiManager.WIFI_AP_STATE_DISABLED");
                    if (GeelyDidService.this.mWifiManager.getWifiState() == 1) {
                        GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_WLAN_Mode, 0, 0));
                    }
                    GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_WLAN_AP_OnOff, 0, 0));
                    for (int i3 = 0; i3 < GeelyDidService.this.NUM_LIST; i3++) {
                        GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyDidService.this.ConnectedSSID[i3], 0, ""));
                        GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyDidService.this.ConnectedMAC[i3], 0, ""));
                        GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyDidService.this.ConnectedIP[i3], 0, ""));
                    }
                    GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_WLAN_AP_Connected_STA_Cnt, 0, 0));
                    GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_WLAN_AP_FrequencyBand, 0, -1));
                    return;
                }
                return;
            }
            if (action.equals("android.net.wifi.CONFIGURED_NETWORKS_CHANGE") || action.equals("android.net.wifi.CONFIGURED_NETWORKS_FORGOTTEN")) {
                List<WifiConfiguration> configuredNetworks = GeelyDidService.this.mWifiManager.getConfiguredNetworks();
                Slog.d("GeelyDidService", "CONFIGURED_NETWORKS_CHANGED_ACTION:configured_network_size:" + configuredNetworks.size());
                for (int i4 = 0; i4 < 6; i4++) {
                    GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyDidService.this.RememberedSSID[i4], 0, ""));
                }
                int i5 = 0;
                for (WifiConfiguration wifiConfiguration2 : configuredNetworks) {
                    if (i5 <= 5) {
                        Slog.d("GeelyDidService", "CONFIGURED_NETWORKS_CHANGED_ACTION: " + wifiConfiguration2.SSID);
                        GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyDidService.this.RememberedSSID[i5], 0, wifiConfiguration2.SSID));
                        i5++;
                    } else {
                        return;
                    }
                }
                return;
            }
            if (action.equals("android.net.wifi.WIFI_AP_CLIENTINFO_CHANGED")) {
                Slog.d("GeelyDidService", "WIFI_AP_CLIENTINFO_CHANGED:: ");
                if (GeelyDidService.this.mWifiManager.getWifiApState() == 13) {
                    Slog.d("GeelyDidService", "WIFI_AP_CLIENTINFO_CHANGED::WifiManager.WIFI_AP_STATE_ENABLED ");
                    int assoStaListCount = GeelyDidService.this.mWifiManager.getAssoStaListCount();
                    WifiConfiguration wifiApConfiguration = GeelyDidService.this.mWifiManager.getWifiApConfiguration();
                    Slog.d("GeelyDidService", "WIFI_AP_CLIENTINFO_CHANGED:getWifiApConfiguration: BSSID " + wifiApConfiguration.BSSID + " SSID " + wifiApConfiguration.SSID);
                    StringBuilder sb = new StringBuilder();
                    sb.append("WIFI_AP_CLIENTINFO_CHANGED: Number of connected stations ");
                    sb.append(assoStaListCount);
                    Slog.d("GeelyDidService", sb.toString());
                    GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_WLAN_AP_Connected_STA_Cnt, 0, Integer.valueOf(assoStaListCount)));
                    List<ScanResult> assoStaList = GeelyDidService.this.mWifiManager.getAssoStaList();
                    int i6 = 0;
                    if (assoStaList != null) {
                        for (ScanResult scanResult2 : assoStaList) {
                            if (i6 > GeelyDidService.this.NUM_LIST - i) {
                                break;
                            }
                            Slog.d("GeelyDidService", "WIFI_AP_CLIENTINFO_CHANGED: SSID->" + scanResult2.SSID + " BSSID" + scanResult2.BSSID + " capabilities->" + scanResult2.capabilities + " level->" + scanResult2.level + " freq->" + scanResult2.frequency);
                            GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyDidService.this.ConnectedSSID[i6], 0, scanResult2.SSID));
                            GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyDidService.this.ConnectedMAC[i6], 0, scanResult2.BSSID.replace(":", "")));
                            GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyDidService.this.ConnectedIP[i6], 0, scanResult2.capabilities));
                            i6++;
                            i = 1;
                        }
                        while (i6 < GeelyDidService.this.NUM_LIST) {
                            GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyDidService.this.ConnectedSSID[i6], 0, ""));
                            GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyDidService.this.ConnectedMAC[i6], 0, ""));
                            GeelyDidService.this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyDidService.this.ConnectedIP[i6], 0, ""));
                            i6++;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (action.equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                Slog.d("GeelyDidService", "Connectivity Action Changed");
                GeelyDidService.this.mHandler.sendMessage(GeelyDidService.this.mHandler.obtainMessage(1, (NetworkInfo) intent.getParcelableExtra("networkInfo")));
            }
        }
    };

    static /* synthetic */ int access$408(GeelyDidService x0) {
        int i = x0.NumOfSuccessfulConnection_WLAN_STA;
        x0.NumOfSuccessfulConnection_WLAN_STA = i + 1;
        return i;
    }

    static /* synthetic */ int access$708(GeelyDidService x0) {
        int i = x0.NumOfFailedConnection_WLAN_STA;
        x0.NumOfFailedConnection_WLAN_STA = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getMacAddr() {
        try {
            List<NetworkInterface> all = Collections.list(NetworkInterface.getNetworkInterfaces());
            for (NetworkInterface nif : all) {
                if (nif.getName().equalsIgnoreCase("wlan0")) {
                    byte[] macBytes = nif.getHardwareAddress();
                    if (macBytes == null) {
                        return defaultWifiMac;
                    }
                    StringBuilder res1 = new StringBuilder();
                    for (byte b : macBytes) {
                        res1.append(String.format("%02X:", Byte.valueOf(b)));
                    }
                    if (res1.length() > 0) {
                        res1.deleteCharAt(res1.length() - 1);
                    }
                    return res1.toString();
                }
            }
            return defaultWifiMac;
        } catch (Exception ex) {
            ex.printStackTrace();
            return defaultWifiMac;
        }
    }

    private class InternalHandler extends Handler {
        public InternalHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) throws UnknownHostException {
            if (msg.what == 1) {
                GeelyDidService.this.mConnmanDidController.handleConnectivityAction((NetworkInfo) msg.obj);
            }
        }
    }

    public GeelyDidService(Context context) {
        Slog.d("GeelyDidService", "Called constructor");
        this.mContext = context;
        this.mHandlerThread = new HandlerThread("GeelyDidServiceThread");
        this.mHandlerThread.start();
        this.mHandler = new InternalHandler(this.mHandlerThread.getLooper());
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void init() {
        Slog.d("GeelyDidService", "Called init");
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void release() {
        Slog.d("GeelyDidService", "Called release");
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void setHelper(LgeCarServiceHelper helper) {
        Slog.d("GeelyDidService", "Called setHelper");
        this.mPropertyAgent = helper.getLgeCarPropertyAgent();
        this.mPropertyList = this.mPropertyAgent.getPropertyList();
        this.mWifiManager = (WifiManager) this.mContext.getSystemService("wifi");
        IntentFilter intentfilter = new IntentFilter();
        intentfilter.addAction("android.net.wifi.STATE_CHANGE");
        intentfilter.addAction("android.net.wifi.SCAN_RESULTS");
        intentfilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        intentfilter.addAction("android.net.wifi.CONFIGURED_NETWORKS_CHANGE");
        intentfilter.addAction("android.net.wifi.CONFIGURED_NETWORKS_FORGOTTEN");
        intentfilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        intentfilter.addAction("android.net.wifi.WIFI_AP_STATE_CHANGED");
        intentfilter.addAction("android.net.wifi.WIFI_AP_CLIENTINFO_CHANGED");
        intentfilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        this.mContext.registerReceiver(this.mWifiStatusReceiver, intentfilter);
        this.mConnmanDidController = new ConnmanDidController(this.mContext, this.mPropertyAgent, this.mHandler);
        int state = SystemProperties.getInt("persist.vendor.lge.wifimodestate", 0);
        this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_WLAN_MAC_Address, 0, defaultWifiMac));
        if (state == 1 || state == 3) {
            this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_WLAN_Mode, 0, 2));
            this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_WLAN_AP_OnOff, 0, 0));
        } else if (state == 2) {
            this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_WLAN_Mode, 0, 1));
            this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_WLAN_AP_OnOff, 0, 1));
        } else {
            this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_WLAN_Mode, 0, 0));
            this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_WLAN_AP_OnOff, 0, 0));
        }
        if (!this.NumOfSuccessfulConnectionInitialized) {
            LgeCarPropertyValue prop_Conn_Cnt_WLAN_STA = this.mPropertyAgent.getProperty(GeelyVehicleProperty.DID_WIFI_Conn_Cnt_WLAN_STA_Initial_Value, 0);
            this.NumOfSuccessfulConnection_WLAN_STA = ((Integer) prop_Conn_Cnt_WLAN_STA.getValue()).intValue();
            Slog.d("GeelyDidService", "read value of DID_WIFI_Conn_Cnt_WLAN_STA_Initial_Value: " + prop_Conn_Cnt_WLAN_STA.getValue() + " NumOfSuccessfulConnection WLAN_STA : " + this.NumOfSuccessfulConnection_WLAN_STA);
            this.NumOfSuccessfulConnectionInitialized = DEBUG;
        }
        if (!this.NumOfFailedConnectionInitialized) {
            LgeCarPropertyValue prop_Conn_Fail_Cnt_WLAN_STA = this.mPropertyAgent.getProperty(GeelyVehicleProperty.DID_WIFI_Conn_Fail_Cnt_WLAN_STA_Initial_Value, 0);
            this.NumOfFailedConnection_WLAN_STA = ((Integer) prop_Conn_Fail_Cnt_WLAN_STA.getValue()).intValue();
            Slog.d("GeelyDidService", "read value of DID_WIFI_Conn_Fail_Cnt_WLAN_STA_Initial_Value: " + prop_Conn_Fail_Cnt_WLAN_STA.getValue() + " NumOfFailedConnection WLAN_STA : " + this.NumOfFailedConnection_WLAN_STA);
            this.NumOfFailedConnectionInitialized = DEBUG;
        }
        this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_WLAN_AP_FrequencyBand, 0, -1));
        for (int cn = 0; cn < this.NUM_LIST; cn++) {
            this.mPropertyAgent.setProperty(new LgeCarPropertyValue(this.ConnectedSSID[cn], 0, ""));
            this.mPropertyAgent.setProperty(new LgeCarPropertyValue(this.ConnectedMAC[cn], 0, ""));
            this.mPropertyAgent.setProperty(new LgeCarPropertyValue(this.ConnectedIP[cn], 0, ""));
        }
        this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_WIFI_WLAN_AP_Connected_STA_Cnt, 0, 0));
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getServiceName() {
        return "GeelyDidService";
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getManagerName() {
        return null;
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getServicePermission() {
        return null;
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void dump(PrintWriter writer) {
    }

    public static Boolean convertFrequencyToFrequencyBand(int freq) {
        if (freq >= 2412 && freq <= 2484) {
            return false;
        }
        return Boolean.valueOf(DEBUG);
    }

    public static int convertFrequencyToChannel(int freq) {
        if (freq >= 2412 && freq <= 2484) {
            if (freq == 2484) {
                return (freq - 2412) / 5;
            }
            return ((freq - 2412) / 5) + 1;
        }
        return ((freq - 5170) / 5) + 34;
    }

    public static Boolean isSecured(ScanResult scanResult) {
        String cap = scanResult.capabilities;
        String[] securityModes = {"WEP", "PSK", "EAP"};
        for (int i = securityModes.length - 1; i >= 0; i--) {
            if (cap.contains(securityModes[i])) {
                return Boolean.valueOf(DEBUG);
            }
        }
        return false;
    }
}
