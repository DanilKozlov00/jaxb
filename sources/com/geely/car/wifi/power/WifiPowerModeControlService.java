package com.geely.car.wifi.power;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.os.Message;
import android.os.SystemProperties;
import android.util.Slog;
import com.geely.car.factory.DefLib;
import com.lge.car.base.LgeCarPropertyAgent;
import com.lge.car.base.LgeCarServiceBase;
import com.lge.car.base.LgeCarServiceHelper;
import java.io.PrintWriter;
import java.util.List;
import lge.car.property.ILgeCarPropertyEventListener;
import lge.car.property.LgeCarPropertyConfig;
import lge.car.property.LgeCarPropertyEvent;
import lge.car.property.LgeCarPropertyValue;
import vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyVehicleProperty;

/* JADX INFO: loaded from: classes.dex */
public class WifiPowerModeControlService implements LgeCarServiceBase {
    private static final int POWER_STATE_OFF = 0;
    private static final int POWER_STATE_ON = 1;
    private static final int POWER_STATE_PARTIAL = 2;
    private static final String PREF_KEY_WIFI_STATE = "wifi_power_state";
    private static final String SERVICE_NAME = "GeelyWifiPowerModeService";
    private static final int STATE_CHANGE_GPIO_OFF = 2;
    private static final int STATE_CHANGE_WIFI_AP_ENABLE = 0;
    private static final int STATE_CHANGE_WIFI_STA_ENABLE = 1;
    private static final String TAG = "GeelyWifiPowerModeService";
    private static final int WIFI_STATE_AP_ENABLE = 2;
    private static final int WIFI_STATE_DISABLE = 0;
    private static final int WIFI_STATE_STA_ENABLE = 1;
    private static final int WIFI_STATE_STA_PARTIAL_ENABLE = 3;
    private static Context mContext;
    private static int mGPIO_PowerState = -1;
    private boolean bWiFiPowerOff;
    private int bWiFiPowerOn;
    private int bWlanCheck;
    private ConnectivityManager mConnectivityManager;
    private LgeCarPropertyAgent mPropertyAgent;
    private List<LgeCarPropertyConfig> mPropertyList;
    private int mRetryEnablelimit;
    private StateTrackerHandler mStateMachineHandler;
    private WifiManager mWifiManager;
    private final ConnectivityManager.OnStartTetheringCallback mOnStartTetheringCallback = new ConnectivityManager.OnStartTetheringCallback() { // from class: com.geely.car.wifi.power.WifiPowerModeControlService.1
        public void onTetheringStarted() {
            super.onTetheringStarted();
            Slog.d("GeelyWifiPowerModeService", " Tethering has been successfully started !");
        }

        public void onTetheringFailed() {
            super.onTetheringFailed();
            Slog.d("GeelyWifiPowerModeService", " Starting tethering failed !");
        }
    };
    private final ILgeCarPropertyEventListener mPropertyListener = new ILgeCarPropertyEventListener.Stub() { // from class: com.geely.car.wifi.power.WifiPowerModeControlService.2
        public void onEvent(LgeCarPropertyEvent event) {
            int eventType = event.getEventType();
            LgeCarPropertyValue prop = event.getLgeCarPropertyValue();
            switch (eventType) {
                case 0:
                    WifiPowerModeControlService.this.handleEvent(prop);
                    break;
                case 1:
                    String propId = prop == null ? "UNKNOWN" : String.valueOf(prop.getPropertyId());
                    Slog.d("GeelyWifiPowerModeService", "Property error : " + propId);
                    break;
            }
        }
    };
    private BroadcastReceiver mBroadcastReceiver = new BroadcastReceiver() { // from class: com.geely.car.wifi.power.WifiPowerModeControlService.3
        /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
        @Override // android.content.BroadcastReceiver
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onReceive(android.content.Context r10, android.content.Intent r11) {
            /*
                Method dump skipped, instruction units count: 482
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.geely.car.wifi.power.WifiPowerModeControlService.AnonymousClass3.onReceive(android.content.Context, android.content.Intent):void");
        }
    };

    static /* synthetic */ int access$308(WifiPowerModeControlService x0) {
        int i = x0.bWiFiPowerOn;
        x0.bWiFiPowerOn = i + 1;
        return i;
    }

    static /* synthetic */ int access$708(WifiPowerModeControlService x0) {
        int i = x0.bWlanCheck;
        x0.bWlanCheck = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleEvent(LgeCarPropertyValue prop) {
        int propId = prop.getPropertyId();
        Slog.d("GeelyWifiPowerModeService", "Power Mode Change, Prop ID : " + propId);
        if (propId == 557859585) {
            parseIMMode(prop);
        }
    }

    private void turnGpioOn() {
        Slog.d("GeelyWifiPowerModeService", "set gpio 141 & 142 to 1");
        SystemProperties.set("persist.vendor.lge.service.wifi.gpio", DefLib.AM_RADIO_MODE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void turnGpioOff() {
        Slog.d("GeelyWifiPowerModeService", "set gpio 141 & 142 to 0");
        SystemProperties.set("persist.vendor.lge.service.wifi.gpio", DefLib.FM_RADIO_MODE);
    }

    class StateTrackerHandler extends Handler {
        StateTrackerHandler() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            Slog.d("GeelyWifiPowerModeService", "  StateTrackerHandler  state:" + msg.what);
            switch (msg.what) {
                case 0:
                    WifiPowerModeControlService.this.bWiFiPowerOn = 1;
                    WifiPowerModeControlService.this.mConnectivityManager.startTethering(0, true, WifiPowerModeControlService.this.mOnStartTetheringCallback);
                    break;
                case 1:
                    if (WifiPowerModeControlService.this.mWifiManager.getWifiState() == 2) {
                        WifiPowerModeControlService.this.mStateMachineHandler.sendEmptyMessageDelayed(1, 300L);
                    } else {
                        WifiPowerModeControlService.this.bWiFiPowerOn = 1;
                        WifiPowerModeControlService.this.mWifiManager.setWifiEnabled(true);
                    }
                    break;
                case 2:
                    if (WifiPowerModeControlService.this.WlanCheck()) {
                        WifiPowerModeControlService.this.bWlanCheck = 0;
                        WifiPowerModeControlService.this.turnGpioOff();
                    } else if (WifiPowerModeControlService.this.bWlanCheck > 2) {
                        Slog.e("GeelyWifiPowerModeService", "wlan driver check fail.");
                        WifiPowerModeControlService.this.bWlanCheck = 0;
                    } else {
                        WifiPowerModeControlService.access$708(WifiPowerModeControlService.this);
                        WifiPowerModeControlService.this.mStateMachineHandler.sendEmptyMessageDelayed(2, 150L);
                    }
                    break;
            }
        }
    }

    private void parseIMMode(LgeCarPropertyValue prop) {
        int propVal = ((Integer) prop.getValue()).intValue();
        Slog.d("GeelyWifiPowerModeService", "power mode value : " + propVal + ", GPIO PowerState: " + mGPIO_PowerState);
        switch (propVal) {
            case 0:
                if (mGPIO_PowerState != 0) {
                    mGPIO_PowerState = 0;
                    if (this.mWifiManager.isWifiApEnabled()) {
                        Slog.d("GeelyWifiPowerModeService", "power mode : IM_OFF(AP-ENABLE)");
                        writeWifiState(0);
                        this.bWiFiPowerOff = true;
                        this.mConnectivityManager.stopTethering(0);
                    } else if (this.mWifiManager.isWifiEnabled()) {
                        Slog.d("GeelyWifiPowerModeService", "power mode :  propVal == IM_OFF(STA-ENABLE)");
                        writeWifiState(1);
                        this.bWiFiPowerOff = true;
                        this.mWifiManager.setWifiEnabled(false);
                    } else {
                        if (loadWifiState() == 3) {
                            writeWifiState(1);
                            Slog.d("GeelyWifiPowerModeService", "power mode : IM_OFF(WIFI-STA_ENABLE)");
                        } else {
                            writeWifiState(0);
                            Slog.d("GeelyWifiPowerModeService", "power mode : IM_OFF(WIFI-DISABLE)");
                        }
                        if (!WlanCheck()) {
                            this.mStateMachineHandler.sendEmptyMessageDelayed(2, 200L);
                        } else {
                            this.bWlanCheck = 0;
                            turnGpioOff();
                        }
                    }
                } else {
                    Slog.w("GeelyWifiPowerModeService", "unexpected power mode value");
                }
                break;
            case 1:
                if (mGPIO_PowerState != 1) {
                    mGPIO_PowerState = 1;
                    turnGpioOn();
                    int wifi_state = loadWifiState();
                    if (wifi_state == 1 || wifi_state == 3) {
                        Slog.d("GeelyWifiPowerModeService", "power mode : IM_OM(STA-ENABLE)");
                        if (!this.mWifiManager.isWifiEnabled()) {
                            this.mStateMachineHandler.sendEmptyMessageDelayed(1, 400L);
                        }
                    } else if (wifi_state == 2) {
                        Slog.d("GeelyWifiPowerModeService", "power mode : IM_OM(AP-ENABLE)");
                        if (!this.mWifiManager.isWifiApEnabled()) {
                            this.mStateMachineHandler.sendEmptyMessageDelayed(0, 400L);
                        }
                    }
                } else {
                    Slog.w("GeelyWifiPowerModeService", "unexpected power mode value");
                }
                break;
            case 2:
                if (mGPIO_PowerState != 2) {
                    mGPIO_PowerState = 2;
                    if (this.mWifiManager.isWifiApEnabled()) {
                        Slog.d("GeelyWifiPowerModeService", "power mode : IM_PARTIAL(AP-ENABLE)");
                        writeWifiState(2);
                        this.bWiFiPowerOff = true;
                        this.mConnectivityManager.stopTethering(0);
                    } else if (this.mWifiManager.isWifiEnabled()) {
                        Slog.d("GeelyWifiPowerModeService", "power mode : IM_PARTIAL(STA-ENABLE)");
                        writeWifiState(3);
                        this.bWiFiPowerOff = true;
                        this.mWifiManager.setWifiEnabled(false);
                    } else {
                        writeWifiState(0);
                        Slog.d("GeelyWifiPowerModeService", "power mode :  IM_PARTIAL(WIFI-DISABLE)");
                        if (!WlanCheck()) {
                            this.mStateMachineHandler.sendEmptyMessageDelayed(2, 200L);
                        } else {
                            this.bWlanCheck = 0;
                            turnGpioOff();
                        }
                    }
                } else {
                    Slog.w("GeelyWifiPowerModeService", "unexpected power mode value");
                }
                break;
        }
    }

    public void registerBroadcastReceiver() {
        IntentFilter filter = new IntentFilter();
        filter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        filter.addAction("android.net.wifi.WIFI_AP_STATE_CHANGED");
        mContext.registerReceiver(this.mBroadcastReceiver, filter);
    }

    public void unregisterBroadcastReceiver() {
        if (this.mBroadcastReceiver != null) {
            mContext.unregisterReceiver(this.mBroadcastReceiver);
        }
    }

    public WifiPowerModeControlService(Context context) {
        this.bWiFiPowerOff = false;
        this.bWiFiPowerOn = 0;
        this.bWlanCheck = 0;
        this.mRetryEnablelimit = 3;
        this.mStateMachineHandler = null;
        Slog.d("GeelyWifiPowerModeService", "create GeelyWifiPowerModeService");
        mContext = context;
        this.bWiFiPowerOff = false;
        this.bWiFiPowerOn = 0;
        this.bWlanCheck = 0;
        mGPIO_PowerState = -1;
        this.mRetryEnablelimit = 3;
        this.mStateMachineHandler = new StateTrackerHandler();
        this.mWifiManager = (WifiManager) context.getSystemService("wifi");
        this.mConnectivityManager = (ConnectivityManager) mContext.getSystemService("connectivity");
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void init() {
        Slog.d("GeelyWifiPowerModeService", "init()");
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void setHelper(LgeCarServiceHelper helper) {
        Slog.d("GeelyWifiPowerModeService", "setHelper()");
        this.mPropertyAgent = helper.getLgeCarPropertyAgent();
        this.mPropertyList = this.mPropertyAgent.getPropertyList();
        this.mPropertyAgent.registerListener(GeelyVehicleProperty.IM_Mode, 0.0f, this.mPropertyListener);
        registerBroadcastReceiver();
        if (!WlanCheck()) {
            this.mRetryEnablelimit = 10;
        }
        initializeImMode();
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getServicePermission() {
        return null;
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void dump(PrintWriter writer) {
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void release() {
        Slog.d("GeelyWifiPowerModeService", "Called release");
        mGPIO_PowerState = -1;
        this.bWiFiPowerOff = false;
        this.bWiFiPowerOn = 0;
        this.bWlanCheck = 0;
        mGPIO_PowerState = -1;
        this.mPropertyAgent.unregisterListener(GeelyVehicleProperty.IM_Mode, this.mPropertyListener);
        unregisterBroadcastReceiver();
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getServiceName() {
        return "GeelyWifiPowerModeService";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void writeWifiState(int state) {
        String pro = String.valueOf(state);
        Slog.d("GeelyWifiPowerModeService", " save power mode Wi-Fi state : " + pro);
        SystemProperties.set("persist.vendor.lge.wifimodestate", pro);
    }

    private int loadWifiState() {
        int state = SystemProperties.getInt("persist.vendor.lge.wifimodestate", 0);
        Slog.d("GeelyWifiPowerModeService", " loading power mode Wi-Fi state : " + state);
        return state;
    }

    private void initializeImMode() {
        if (this.mPropertyAgent != null) {
            LgeCarPropertyValue prop = this.mPropertyAgent.getProperty(GeelyVehicleProperty.IM_Mode, 0);
            Slog.d("GeelyWifiPowerModeService", " initializeImMode()  : " + ((Integer) prop.getValue()).intValue());
            if (1 == ((Integer) prop.getValue()).intValue()) {
                parseIMMode(prop);
                return;
            }
            return;
        }
        Slog.e("GeelyWifiPowerModeService", "LGE Car Property Agent is null & cannot get initial IM_MODE value!");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean WlanCheck() {
        int pro_wifi = SystemProperties.getInt("sys.wifitracing.started", 0);
        if (pro_wifi == 1) {
            Slog.d("GeelyWifiPowerModeService", "I find the existFile '/sys/class/net/wlan0'");
            return true;
        }
        Slog.e("GeelyWifiPowerModeService", "No, there is not a no file '/sys/class/net/wlan0'");
        return false;
    }
}
