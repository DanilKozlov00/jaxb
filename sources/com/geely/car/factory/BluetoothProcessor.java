package com.geely.car.factory;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemProperties;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
class BluetoothProcessor {
    private static final String TAG = "MPAT.Bluetooth";
    private static BluetoothProcessor bluetoothProcessor;
    private static BluetoothDevice mBondedDevice;
    private Handler broadcastReceiverHandler;
    private HandlerThread broadcastReceiverThread;
    private Looper broadcastReceiverThreadLooper;
    private BluetoothAdapter mBluetoothAdapter;
    private final BroadcastReceiver mBroadcastReceiver = new BroadcastReceiver() { // from class: com.geely.car.factory.BluetoothProcessor.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            switch (action) {
                case "android.bluetooth.device.action.BOND_STATE_CHANGED":
                    int bondState = intent.getIntExtra("android.bluetooth.device.extra.BOND_STATE", -1);
                    if (bondState == 12) {
                        boolean unused = BluetoothProcessor.bIsBtStartDiscoveryMode = false;
                        boolean unused2 = BluetoothProcessor.bIsRSSIintentReceived = false;
                        BluetoothDevice unused3 = BluetoothProcessor.mBondedDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                        BluetoothProcessor.mBondedDevice.requestSignalStrength(4, 1, true);
                        break;
                    }
                    break;
                case "android.bluetooth.device.action.SIGNAL_STRENGTH_INFO":
                    intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                    int signalMask = intent.getIntExtra("android.bluetooth.device.extra.SIGNAL_STRENGTH_MASK", 0);
                    if ((signalMask & 4) == 4) {
                        int unused4 = BluetoothProcessor.mRSSI = intent.getIntExtra("android.bluetooth.device.extra.RAW_RSSI", -1);
                        BluetoothProcessor.mBondedDevice.requestSignalStrength(4, 0, false);
                        boolean unused5 = BluetoothProcessor.bIsRSSIintentReceived = true;
                        break;
                    }
                    break;
                case "android.bluetooth.device.action.PAIRING_REQUEST":
                    if (SystemProperties.getInt(DefLib.PROP_MP_AUTO_TEST_MODE, 0) == 1) {
                        BluetoothDevice pairingDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                        if (pairingDevice != null) {
                            Log.i(BluetoothProcessor.TAG, "onReceive() setPairingConfirmation(true)");
                            pairingDevice.setPairingConfirmation(true);
                        } else {
                            Log.e(BluetoothProcessor.TAG, "onReceive() pairing device is NULL...");
                        }
                        break;
                    }
                    break;
                case "android.bluetooth.adapter.action.DISCOVERY_FINISHED":
                    if (SystemProperties.getInt(DefLib.PROP_MP_AUTO_TEST_MODE, 0) == 1 && BluetoothProcessor.bIsBtStartDiscoveryMode) {
                        BluetoothProcessor.this.handleBTStartDiscovery();
                        break;
                    }
                    break;
                case "android.bluetooth.adapter.action.DISCOVERY_STARTED":
                    if (SystemProperties.getInt(DefLib.PROP_MP_AUTO_TEST_MODE, 0) == 1) {
                        boolean unused6 = BluetoothProcessor.bIsBtStartDiscoveryMode = true;
                        break;
                    }
                    break;
            }
        }
    };
    private Context mContext;
    private static boolean bIsRSSIintentReceived = false;
    private static boolean bIsBtStartDiscoveryMode = false;
    private static int mRSSI = 0;

    private BluetoothProcessor() {
    }

    public static synchronized BluetoothProcessor getInstance() {
        if (bluetoothProcessor == null) {
            bluetoothProcessor = new BluetoothProcessor();
        }
        return bluetoothProcessor;
    }

    public void initBluetoothProcessor(Context context) {
        this.mContext = context;
        this.mBluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
        this.broadcastReceiverThread = new HandlerThread("broadcastReceiverThread");
        this.broadcastReceiverThread.start();
        this.broadcastReceiverThreadLooper = this.broadcastReceiverThread.getLooper();
        this.broadcastReceiverHandler = new Handler(this.broadcastReceiverThreadLooper);
        IntentFilter intentfilter = new IntentFilter();
        intentfilter.addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
        intentfilter.addAction("android.bluetooth.device.action.SIGNAL_STRENGTH_INFO");
        intentfilter.addAction("android.bluetooth.device.action.PAIRING_REQUEST");
        intentfilter.addAction("android.bluetooth.adapter.action.DISCOVERY_FINISHED");
        intentfilter.addAction("android.bluetooth.adapter.action.DISCOVERY_STARTED");
        this.mContext.registerReceiver(this.mBroadcastReceiver, intentfilter, null, this.broadcastReceiverHandler);
    }

    public boolean getBTBootStatus() {
        if (this.mBluetoothAdapter == null) {
            Log.e(TAG, "getBTBootStatus() BT not support");
            return false;
        }
        if (!this.mBluetoothAdapter.isEnabled()) {
            this.mBluetoothAdapter.enable();
            int btState = this.mBluetoothAdapter.getState();
            if (btState != 12 && btState != 11) {
                return false;
            }
        }
        handleBTStartDiscovery();
        return true;
    }

    public void handleBTStartDiscovery() {
        if (this.mBluetoothAdapter.isDiscovering()) {
            try {
                Method m = this.mBluetoothAdapter.getClass().getMethod("cancelDiscovery", (Class[]) null);
                m.invoke(this.mBluetoothAdapter, (Object[]) null);
            } catch (Exception e) {
                Log.e(TAG, "startBTDiscoveryMode() failed to cancelDiscovery");
                return;
            }
        }
        this.mBluetoothAdapter.setScanMode(23);
        try {
            Method m2 = this.mBluetoothAdapter.getClass().getMethod("startDiscovery", (Class[]) null);
            m2.invoke(this.mBluetoothAdapter, (Object[]) null);
            int cnt = 0;
            while (!bIsBtStartDiscoveryMode) {
                cnt++;
                if (40 <= cnt) {
                    Log.e(TAG, "startBTDiscoveryMode() timeout");
                    return;
                } else {
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e2) {
                        Log.e(TAG, "startBTDiscoveryMode() sleep error");
                    }
                }
            }
        } catch (Exception e3) {
            Log.e(TAG, "startBTDiscoveryMode() failed to startDiscovery");
        }
    }

    public String getBTMacAddress() {
        if (this.mBluetoothAdapter == null) {
            Log.e(TAG, "getBTMacAddress() BT not support");
            return new String("");
        }
        return this.mBluetoothAdapter.getAddress();
    }

    public boolean handleBTReset() {
        if (this.mBluetoothAdapter == null) {
            Log.e(TAG, "handleBTReset() BT not support");
            return false;
        }
        if (!handleBTDisconnect()) {
            Log.e(TAG, "handleBTReset() failed to removeBond");
            return false;
        }
        if (!this.mBluetoothAdapter.disable()) {
            Log.e(TAG, "handleBTReset() failed to disable bluetooth");
            return false;
        }
        return true;
    }

    public boolean handleBTConnect(String macAddr) {
        if (this.mBluetoothAdapter == null) {
            Log.e(TAG, "handleBtConnect() BT not support");
            return false;
        }
        UUID uuId = UUID.fromString(DefLib.TEST_UUID);
        BluetoothDevice device = this.mBluetoothAdapter.getRemoteDevice(macAddr);
        try {
            BluetoothSocket socket = device.createRfcommSocketToServiceRecord(uuId);
            socket.connect();
            return true;
        } catch (IOException e) {
            Log.e(TAG, "handleBtConnect() failed to connect by mac address");
            return false;
        }
    }

    public boolean getBTConnectionState() {
        if (this.mBluetoothAdapter == null) {
            Log.e(TAG, "getBTConnectionState() BT not support");
            return false;
        }
        if (mBondedDevice == null) {
            return false;
        }
        Set<BluetoothDevice> pairedDevices = this.mBluetoothAdapter.getBondedDevices();
        if (pairedDevices.size() > 0) {
            for (BluetoothDevice device : pairedDevices) {
                if (mBondedDevice.getName().equals(device.getName())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int getBTRssiValue() {
        int cnt = 0;
        while (true) {
            if (bIsRSSIintentReceived) {
                break;
            }
            cnt++;
            if (40 <= cnt) {
                Log.e(TAG, "getBTRssiValue() timeout");
                break;
            }
            try {
                Thread.sleep(100L);
            } catch (InterruptedException e) {
                Log.e(TAG, "getBTRssiValue() sleep error");
            }
        }
        return mRSSI;
    }

    public boolean handleBTDisconnect() {
        if (this.mBluetoothAdapter == null) {
            Log.e(TAG, "handleBTDisconnect() BT not support");
            return false;
        }
        Set<BluetoothDevice> pairedDevices = this.mBluetoothAdapter.getBondedDevices();
        if (pairedDevices.size() > 0) {
            for (BluetoothDevice device : pairedDevices) {
                try {
                    Method m = device.getClass().getMethod("removeBond", (Class[]) null);
                    m.invoke(device, (Object[]) null);
                } catch (Exception e) {
                    Log.e(TAG, "handleBTDisconnect() failed to removeBond");
                    return false;
                }
            }
            return true;
        }
        return true;
    }
}
