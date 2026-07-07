package com.geely.car.rawnet;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemProperties;
import android.os.UEventObserver;
import android.util.Log;
import com.geely.car.factory.DefLib;
import com.lge.car.base.LgeCarServiceBase;
import com.lge.car.base.LgeCarServiceHelper;
import com.lge.config.Features;
import geely.car.rawnet.ILGEthernetCallback;
import geely.car.rawnet.LGEthernetManager;
import geely.car.telematics.temil.CarTemilManager;
import geely.car.telematics.temil.CarTemilSIMConnectionStatus;
import geely.car.telematics.temil.CarTemilSOSStatus;
import geely.car.telematics.temil.ICarTemilConnectivityServiceCallback;
import geely.car.telematics.temil.ICarTemilConnectivityServiceNotification;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.UnknownHostException;
import java.util.NoSuchElementException;
import lge.car.LgeCar;
import lge.car.base.LgeCarNotConnectedException;
import vendor.lge.hardware.automotive.rawnet.geely.V1_0.IRawnet;

/* JADX INFO: loaded from: classes.dex */
public class RawnetService implements LgeCarServiceBase {
    private static final String ACTION_BOOT_COMPLETED = "android.intent.action.BOOT_COMPLETED";
    private static final String ACTION_RAWNET_SIM_STATUS_CHANGED = "lge.rawnet.RAWNET_SIM_CONNECTION_STATUS_CHANGED";
    private static final String ACTION_REQUEST_DATA_ENABLED = "android.intent.action.REQUEST_DATA_ENABLED";
    private static final String ACTION_REQUEST_DATA_ENABLED_NOTI = "lge.rawnet.REQUEST_DATA_ENABLED_NOTI";
    private static final String DOCK_UEVENT_MATCH = "DEVPATH=/devices/soc/7600000.hsusb/7600000.dwc3/xhci-hcd.0.auto/usb1/1-1/1-1:1.4/net/tem0";
    private static final String INTENT_KEY_DATA_ENABLE = "enable";
    private static final String INTENT_KEY_DATA_ENABLE_NOTI = "enable";
    private static final String INTENT_KEY_SIM_DATA_STATUS = "dataConnectionStatus";
    private static final String INTENT_KEY_SIM_SSTRENGTH = "signalStrength";
    private static final String INTENT_KEY_SIM_STATUS = "simStatus";
    private static final String INTENT_KEY_SIM_TECHNOLOGY = "technology";
    private static final int MOBILE_DATA_DISABLED = 0;
    private static final int MOBILE_DATA_ENABLED = 1;
    private static final int RAWNET_CONNECTIVITY_ACTION = 0;
    private static final int RAWNET_DATAENABLED = 1;
    private static final String SERVICE_NAME = "RawnetService";
    private static final String TAG = "RawnetService";
    private static final String m_cn_host = "www.baidu.com";
    private static final String m_eu_host = "www.google.com";
    private CarTemilManager mCarTemilManager;
    private final Context mContext;
    private int mDataConnectionStatus;
    private LGEthernetManager mLGEthernetManager;
    private LgeCar mLgeCar;
    PingThread mPingThread;
    private RawnetHalController mRawnetHalController;
    private int mSignalStrength;
    private int mSimStatus;
    private int mTechnology;
    private static final String LGE_TARGET_CN = Features.LAMPAUTO_FEATURE_RAWNET_CN;
    private static final String LGE_TARGET_EU = Features.LAMPAUTO_FEATURE_RAWNET_EU;
    private static final String LGE_CONNECTIVITY = Features.LAMPAUTO_FEATURE_CONNECTIVITY_OEM;
    private static int PING_TIME_DELAY = 1000;
    private static final int[] arr_PING_TIME_DELAY = {1000, 5000, 10000, 15000};
    static volatile IRawnet mRawnet = null;
    private boolean isWifi = false;
    private boolean isTem = false;
    private boolean isTemOnByUser = false;
    private String mHost = null;
    private CurrentSource mCurrentSource = CurrentSource.NONE;
    private int dataEnabledStatus = 0;
    private int mLogCount = 0;
    private Handler handler = new Handler() { // from class: com.geely.car.rawnet.RawnetService.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            switch (msg.what) {
                case 0:
                    NetworkInfo ni = (NetworkInfo) msg.obj;
                    RawnetService.this.handleConnectivityAction(ni);
                    break;
                case 1:
                    int dataEnabledStatus = msg.arg1;
                    RawnetService.this.handleDataEnabled(dataEnabledStatus);
                    break;
            }
        }
    };
    private BroadcastReceiver mRawnetReceiver = new BroadcastReceiver() { // from class: com.geely.car.rawnet.RawnetService.2
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
                Log.i("RawnetService", "receive Connectivity Source changed");
                NetworkInfo ni = (NetworkInfo) intent.getParcelableExtra("networkInfo");
                Message msg = RawnetService.this.handler.obtainMessage();
                msg.what = 0;
                msg.obj = ni;
                RawnetService.this.handler.sendMessage(msg);
                return;
            }
            if (RawnetService.ACTION_REQUEST_DATA_ENABLED.equals(action)) {
                Log.i("RawnetService", "receive ACTION_REQUEST_DATA_ENABLED");
                RawnetService.this.dataEnabledStatus = intent.getIntExtra("enable", 0);
                Message msg2 = RawnetService.this.handler.obtainMessage();
                msg2.what = 1;
                msg2.arg1 = RawnetService.this.dataEnabledStatus;
                RawnetService.this.handler.sendMessage(msg2);
                return;
            }
            if (RawnetService.ACTION_BOOT_COMPLETED.equals(action)) {
                Log.d("RawnetService", "### ACTION_BOOT_COMPLETED   ");
                Log.d("RawnetService", "### boot complete getSource()" + RawnetService.this.getSource());
            }
        }
    };
    private ICarTemilConnectivityServiceNotification mConnectivityServiceNotification = new ICarTemilConnectivityServiceNotification.Stub() { // from class: com.geely.car.rawnet.RawnetService.3
        public void onCarSIMConnectionStatusReceived(CarTemilSIMConnectionStatus simStatus) throws RemoteException {
            int status = simStatus.getStatus();
            int technology = simStatus.getTechnology();
            int dataConnectionStatus = simStatus.getDataConnectionStatus();
            int signalStrength = simStatus.getSignalStrength();
            boolean displayLog = (RawnetService.this.mSimStatus == status && RawnetService.this.mTechnology == technology && RawnetService.this.mDataConnectionStatus == dataConnectionStatus && RawnetService.this.mSignalStrength == signalStrength) ? false : true;
            RawnetService.access$1008(RawnetService.this);
            if (displayLog || RawnetService.this.mLogCount > 10) {
                Log.d("RawnetService", "[Rawnet] onCarSIMConnectionStatusReceived() - status : " + status + " technology : " + technology + " dataConnectionStatus : " + dataConnectionStatus + "signal strength : " + signalStrength);
                RawnetService.this.mLogCount = 0;
            }
            RawnetService.this.mSimStatus = status;
            RawnetService.this.mTechnology = technology;
            RawnetService.this.mDataConnectionStatus = dataConnectionStatus;
            RawnetService.this.mSignalStrength = signalStrength;
            RawnetService.this.notifyToConnService(status, technology, dataConnectionStatus, signalStrength);
        }

        public void onCarRequestSOSStatusReceived(CarTemilSOSStatus status) throws RemoteException {
            Log.d("RawnetService", "[Rawnet] onCarRequestSOSStatusReceived()");
        }
    };
    private ICarTemilConnectivityServiceCallback mConnectivityServiceCallback = new ICarTemilConnectivityServiceCallback.Stub() { // from class: com.geely.car.rawnet.RawnetService.4
        public void onCarRequestSIMConnectionStatus(boolean result, String errMsg, CarTemilSIMConnectionStatus simstatus) throws RemoteException {
            int status = simstatus.getStatus();
            int technology = simstatus.getTechnology();
            int dataConnectionStatus = simstatus.getDataConnectionStatus();
            int sstrength = simstatus.getSignalStrength();
            Log.d("RawnetService", "[Rawnet] onCarRequestSIMConnectionStatus() - result : " + result + " errMsg : " + errMsg + " status : " + status + " technology : " + technology + " dataConnectionStatus : " + technology + " sstrength : " + sstrength);
            RawnetService.this.notifyToConnService(status, technology, dataConnectionStatus, sstrength);
        }

        public void onCarRequestSOSStatus(boolean result, String errMsg, CarTemilSOSStatus status) throws RemoteException {
            int sosStatus = status.getSosStatus();
            Log.d("RawnetService", "[Rawnet] onCarRequestSOSStatus() - ret : " + result + " msg : " + errMsg + " sosStatus : " + sosStatus);
        }
    };
    private ILGEthernetCallback mLGEthernetCallback = new ILGEthernetCallback.Stub() { // from class: com.geely.car.rawnet.RawnetService.5
        public void onDataConnectionStateChanged(int state, int networkType) throws RemoteException {
            Log.d("RawnetService", "[Rawnet] ILGEthernetCallback result, state = " + state + ", networkType : " + networkType);
        }

        public void onSignalStrengthsChanged(int signalStrength) throws RemoteException {
            Log.d("RawnetService", "[Rawnet] ILGEthernetCallback result, signal strength : " + signalStrength);
        }
    };
    private final ServiceConnection mLgeCarConnectionListener = new ServiceConnection() { // from class: com.geely.car.rawnet.RawnetService.6
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder iBinder) {
            try {
                RawnetService.this.mCarTemilManager = RawnetService.this.mLgeCar.getLgeCarManager("temil");
                RawnetService.this.mCarTemilManager.registerCarTemilConnectivityServiceNotification(RawnetService.this.mConnectivityServiceNotification);
                RawnetService.this.mCarTemilManager.registerCarTemilConnectivityServiceCallback(RawnetService.this.mConnectivityServiceCallback);
                Log.i("RawnetService", "[Rawnet] onServiceConnected() register CarTemil Connectivity call back & request sim data");
                RawnetService.this.requestSimData();
            } catch (LgeCarNotConnectedException e) {
                Log.e("RawnetService", "[Rawnet] onServiceConnected() Failed to get a connection", e);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
        }
    };
    private final UEventObserver mObserver = new UEventObserver() { // from class: com.geely.car.rawnet.RawnetService.7
        public void onUEvent(UEventObserver.UEvent event) {
            Log.d("RawnetService", "[Rawnet] onUEvent() UEVENT: " + event.toString());
            String action = event.get("ACTION");
            String device = event.get("INTERFACE");
            if (action != null && device != null && action.equals("add") && device.equals(DefLib.TEM_INTERFACE_NAME)) {
                Log.d("RawnetService", "[Rawnet] uevent action : " + action + " , device : " + device);
                RawnetService.this.requestSimData();
            }
        }
    };

    public enum CurrentSource {
        NONE,
        TEM,
        WIFI
    }

    static /* synthetic */ int access$1008(RawnetService x0) {
        int i = x0.mLogCount;
        x0.mLogCount = i + 1;
        return i;
    }

    public RawnetService(Context context) {
        Log.d("RawnetService", "create RawnetService");
        this.mContext = context;
    }

    public CurrentSource getSource() {
        if (this.isWifi) {
            return CurrentSource.WIFI;
        }
        if (this.isTem) {
            return CurrentSource.TEM;
        }
        return CurrentSource.NONE;
    }

    public void enableTem() {
        this.isTem = true;
        this.isTemOnByUser = true;
        Log.d("RawnetService", "enableTem: " + this.isTem);
        notifyDataConnectByUser(1);
    }

    public void disableTem() {
        this.isTem = false;
        Log.d("RawnetService", "disableTem " + this.isTem);
        notifyDataConnectByUser(0);
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void init() {
        Log.d("RawnetService", "call RawnetService init");
        this.mLGEthernetManager = new LGEthernetManager(new Handler(Looper.getMainLooper()));
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        intentFilter.addAction(ACTION_REQUEST_DATA_ENABLED);
        intentFilter.addAction(ACTION_BOOT_COMPLETED);
        this.mContext.registerReceiver(this.mRawnetReceiver, intentFilter);
        this.mLgeCar = LgeCar.createLgeCar(this.mContext, this.mLgeCarConnectionListener);
        if (this.mLgeCar != null) {
            this.mLgeCar.connect();
        }
        Log.d("RawnetService", "start UEVENT listening");
        this.mObserver.startObserving(DOCK_UEVENT_MATCH);
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void release() {
        Log.d("RawnetService", "[Rawnet] release() Called release");
        try {
            this.mCarTemilManager.unregisterCarTemilConnectivityServiceNotification(this.mConnectivityServiceNotification);
            this.mCarTemilManager.unregisterCarTemilConnectivityServiceCallback(this.mConnectivityServiceCallback);
            this.mLGEthernetManager.unregisterCallback(this.mLGEthernetCallback);
        } catch (LgeCarNotConnectedException e) {
            Log.e("RawnetService", "[Rawnet] release() unregister CarTemil or LGEthernet call back failed", e);
        }
        this.mCarTemilManager = null;
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void setHelper(LgeCarServiceHelper helper) {
        Log.i("RawnetService", "[Rawnet] setHelper() Called setHelper");
        this.mLGEthernetManager.registerService((IBinder) helper.getInternalLgeCarService("LGEthernetService"));
        Log.i("RawnetService", "register LGEthernet service done");
        try {
            this.mLGEthernetManager.registerCallback(this.mLGEthernetCallback);
        } catch (LgeCarNotConnectedException e) {
            Log.e("RawnetService", "register LGEthernet call back failed");
        }
        initPingThread();
        if (LGE_TARGET_CN.equals("true")) {
            String dataInitEnabled = SystemProperties.get("persist.vendor.lge.data.init");
            if (dataInitEnabled.equals("true")) {
                Log.i("RawnetService", "enable network [initialization of Settings App. at the early stage]");
                handleDataEnabled(1);
            }
            SystemProperties.set("persist.vendor.lge.data.init", "false");
        }
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void dump(PrintWriter writer) {
        writer.println("*RawnetService*");
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getServicePermission() {
        return null;
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getServiceName() {
        return "RawnetService";
    }

    class PingThread extends Thread {
        String host;
        String line;
        StringBuilder stringBuilder = new StringBuilder();
        boolean ping_success_flag = false;
        int arrIdx = 0;

        public PingThread(String host) {
            this.host = host;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    Log.d("RawnetService", "ping : " + this.host);
                    this.stringBuilder.setLength(0);
                    Process p = Runtime.getRuntime().exec("ping -c 1 -w 100 " + this.host);
                    InputStream is = p.getInputStream();
                    BufferedReader reader = new BufferedReader(new InputStreamReader(is));
                    while (true) {
                        String line = reader.readLine();
                        this.line = line;
                        if (line == null) {
                            break;
                        } else {
                            this.stringBuilder.append(this.line);
                        }
                    }
                    reader.close();
                    is.close();
                    int status = p.waitFor();
                    if (status != 0) {
                        int unused = RawnetService.PING_TIME_DELAY = RawnetService.arr_PING_TIME_DELAY[0];
                        Log.d("RawnetService", "ping failed,");
                    } else {
                        this.ping_success_flag = true;
                        int[] iArr = RawnetService.arr_PING_TIME_DELAY;
                        int i = this.arrIdx;
                        this.arrIdx = i + 1;
                        int unused2 = RawnetService.PING_TIME_DELAY = iArr[i];
                        Log.d("RawnetService", "successfully ping to the target website, result : " + this.stringBuilder.toString() + " PING_TIME_DELAY : " + RawnetService.PING_TIME_DELAY);
                    }
                    Thread.sleep(RawnetService.PING_TIME_DELAY);
                } catch (IOException e) {
                    Log.e("RawnetService", "Ping test Fail:  IOException");
                } catch (InterruptedException e2) {
                    Log.e("RawnetService", "Ping test Fail: InterruptedException");
                } catch (UnknownHostException e3) {
                    Log.e("RawnetService", "Ping test Fail: Unknown Host");
                } catch (Exception e4) {
                    Log.e("RawnetService", "Ping test Fail: Exception");
                }
                if (!this.ping_success_flag) {
                    int unused3 = RawnetService.PING_TIME_DELAY = RawnetService.arr_PING_TIME_DELAY[0];
                    this.arrIdx = 0;
                    Log.d("RawnetService", "ping_success_flag : false, Ping time initilization : " + RawnetService.PING_TIME_DELAY);
                }
                if (RawnetService.PING_TIME_DELAY >= RawnetService.arr_PING_TIME_DELAY[RawnetService.arr_PING_TIME_DELAY.length - 1]) {
                    int unused4 = RawnetService.PING_TIME_DELAY = RawnetService.arr_PING_TIME_DELAY[0];
                    this.arrIdx = 0;
                    Log.d("RawnetService", "Ping time initilization! : " + RawnetService.PING_TIME_DELAY);
                }
                this.ping_success_flag = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleConnectivityAction(NetworkInfo ni) {
        Log.i("RawnetService", "receive Connectivity Source changed");
        if (LGE_TARGET_CN.equals("true")) {
            Log.i("RawnetService", "isConnected state : " + ni.isConnected());
            Log.i("RawnetService", "Changed Network getType : " + ni.getType() + " isTemOnByUser:" + this.isTemOnByUser);
            if (ni.getType() == 1) {
                if (ni.isConnected()) {
                    this.isWifi = true;
                    disableTem();
                    Log.d("RawnetService", "disable data svc");
                } else if (ni.getDetailedState() == NetworkInfo.DetailedState.DISCONNECTED) {
                    this.isWifi = false;
                    if (this.isTemOnByUser) {
                        enableTem();
                        Log.d("RawnetService", "enable data svc");
                    }
                }
            } else {
                this.isWifi = false;
            }
            Log.d("RawnetService", "### getSource: " + getSource() + " ni getType:" + ni.getType());
            return;
        }
        LGE_TARGET_EU.equals("true");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleDataEnabled(int dataEnabledStatus) {
        Log.d("RawnetService", "### ACTION_REQUEST_DATA_ENABLED  status: " + dataEnabledStatus);
        if (dataEnabledStatus == 1) {
            this.isTemOnByUser = true;
        } else {
            this.isTemOnByUser = false;
        }
        if (getSource() != CurrentSource.WIFI) {
            if (dataEnabledStatus == 1) {
                enableTem();
                Log.d("RawnetService", "notifyDataConnectByUser:" + dataEnabledStatus);
            } else {
                disableTem();
                Log.d("RawnetService", "notifyDataConnectByUser:" + dataEnabledStatus);
            }
        } else if (dataEnabledStatus == 0) {
            disableTem();
            Log.d("RawnetService", "disable data svc status:" + dataEnabledStatus);
        }
        Log.d("RawnetService", "### getSource(): " + getSource());
    }

    private void initPingThread() {
        if (LGE_TARGET_CN.equals("true")) {
            this.mHost = m_cn_host;
        } else if (LGE_TARGET_EU.equals("true")) {
            this.mHost = m_eu_host;
        }
        if (this.mHost != null) {
            Log.d("RawnetService", "ping host name : " + this.mHost);
            this.mPingThread = new PingThread(this.mHost);
            if (this.mPingThread != null) {
                Log.i("RawnetService", "create ping thread");
                this.mPingThread.start();
            }
        }
    }

    private void deleteRoutingTable() {
        IRawnet rawnetHal = getRawnet();
        if (rawnetHal != null) {
            try {
                Log.i("RawnetService", "delete static routing table");
                rawnetHal.disableStaticRT();
            } catch (RemoteException e) {
                Log.e("RawnetService", "delete routing table failed", e);
            }
        }
    }

    private void updateRoutingTable() {
        IRawnet rawnetHal = getRawnet();
        if (rawnetHal != null) {
            try {
                Log.i("RawnetService", "try to set up static routing table");
                rawnetHal.enableStaticRT();
            } catch (RemoteException e) {
                Log.e("RawnetService", "set up static routing table failed", e);
            }
        }
    }

    private static IRawnet getRawnet() {
        if (mRawnet != null) {
            Log.i("RawnetService", "getRawnet) - IRawnet = " + mRawnet);
            return mRawnet;
        }
        try {
            Log.i("RawnetService", "getRawnet - service = " + IRawnet.getService());
            return IRawnet.getService();
        } catch (RemoteException e) {
            Log.e("RawnetService", "getRawnet() - Failed to get IRawnet service", e);
            return null;
        } catch (NoSuchElementException e2) {
            Log.e("RawnetService", "getRawnet() - IRawnet service not registered yet", e2);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestSimData() {
        try {
            if (this.mCarTemilManager != null) {
                Log.i("RawnetService", "[Rawnet] requestSimData() request sim data");
                this.mCarTemilManager.requestSIMConnectionStatus();
            }
        } catch (LgeCarNotConnectedException e) {
            Log.e("RawnetService", "[Rawnet] requestSimData() CarNotConnectedException");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyToConnService(int status, int technology, int dataConnectionStatus, int sstrength) {
        Intent intent = new Intent(ACTION_RAWNET_SIM_STATUS_CHANGED);
        Bundle simInfo = new Bundle();
        simInfo.putInt(INTENT_KEY_SIM_STATUS, status);
        simInfo.putInt("technology", technology);
        simInfo.putInt("dataConnectionStatus", dataConnectionStatus);
        simInfo.putInt("signalStrength", sstrength);
        intent.putExtras(simInfo);
        this.mContext.sendStickyBroadcast(intent);
        Log.i("RawnetService", "send broadcast to connectivity service status: " + status + " tech:" + technology + " dataConStatus:" + dataConnectionStatus);
    }

    private void notifyDataConnectByUser(int dataEnabledStatus) {
        Intent intent = new Intent(ACTION_REQUEST_DATA_ENABLED_NOTI);
        Bundle setDataEnabled = new Bundle();
        if (dataEnabledStatus == 1) {
            setDataEnabled.putInt("enable", 1);
        } else {
            setDataEnabled.putInt("enable", 0);
        }
        intent.putExtras(setDataEnabled);
        this.mContext.sendStickyBroadcast(intent);
        Log.d("RawnetService", "[notifyDataConnectByUser] dataEnabledStatus: " + dataEnabledStatus);
    }
}
