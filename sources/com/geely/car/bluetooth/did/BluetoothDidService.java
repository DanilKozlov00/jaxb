package com.geely.car.bluetooth.did;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import com.lge.car.base.LgeCarPropertyAgent;
import com.lge.car.base.LgeCarServiceBase;
import com.lge.car.base.LgeCarServiceHelper;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.List;
import lge.car.property.LgeCarPropertyConfig;
import lge.car.property.LgeCarPropertyValue;
import vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyVehicleProperty;

/* JADX INFO: loaded from: classes.dex */
public class BluetoothDidService implements LgeCarServiceBase {
    private static final boolean DEBUG = true;
    private static final int GLOBAL = 0;
    public static final String SERVICE_NAME = "BluetoothDidService";
    private static final String TAG = "BluetoothDidService";
    private final Context mContext;
    private LgeCarPropertyAgent mPropertyAgent;
    private List<LgeCarPropertyConfig> mPropertyList;
    private HashMap<String, Integer> mPropertyMap;
    private BroadcastReceiver mBluetoothStatusReceiver = new BroadcastReceiver() { // from class: com.geely.car.bluetooth.did.BluetoothDidService.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals("android.intent.action.BOOT_COMPLETED")) {
                Log.d("BluetoothDidService", "BOOT_COMPLETED");
                return;
            }
            if (action.equals(BluetoothDidDefine.ACTION_DID_CHANGE)) {
                String state = intent.getStringExtra(BluetoothDidDefine.BT_Fail_State);
                Log.d("BluetoothDidService", "DID_CHANGE state:" + state);
                if (state.equals(BluetoothDidDefine.PairCar_Fail)) {
                    BluetoothDidService.this.setData(GeelyVehicleProperty.DID_BT_PairCar_Fail_Cnt, 0, state);
                    return;
                }
                if (state.equals(BluetoothDidDefine.PairPhone_Fail)) {
                    BluetoothDidService.this.setData(GeelyVehicleProperty.DID_BT_PairPhone_Fail_Cnt, 0, state);
                    return;
                }
                if (state.equals(BluetoothDidDefine.Search_Fail)) {
                    BluetoothDidService.this.setData(GeelyVehicleProperty.DID_BT_Search_Fail_Cnt, 0, state);
                    return;
                }
                int cnt = 0;
                for (String did : BluetoothDidService.this.AppProperty) {
                    if (state.equals(did)) {
                        BluetoothDidService.this.setData(BluetoothDidService.this.VehicleProperty[cnt], 0, state);
                        return;
                    }
                    cnt++;
                }
                return;
            }
            if (action.equals("android.bluetooth.headsetclient.profile.action.RESULT") && intent.getIntExtra("android.bluetooth.headsetclient.extra.RESULT_CODE", 1) != 0) {
                Log.d("BluetoothDidService", "DID_CHANGE state:Call_Fail");
                BluetoothDidService.this.setData(GeelyVehicleProperty.DID_BT_Call_Fail_Cnt, 0, BluetoothDidDefine.Call_Fail);
            }
        }
    };
    private String[] AppProperty = {BluetoothDidDefine.Device1_SCOFail, BluetoothDidDefine.Device1_PANFail, BluetoothDidDefine.Device1_MAPFail, BluetoothDidDefine.Device1_A2DPFail, BluetoothDidDefine.Device1_AVRCPFail, BluetoothDidDefine.Device1_HFPFail, BluetoothDidDefine.Device2_SCOFail, BluetoothDidDefine.Device2_PANFail, BluetoothDidDefine.Device2_MAPFail, BluetoothDidDefine.Device2_A2DPFail, BluetoothDidDefine.Device2_AVRCPFail, BluetoothDidDefine.Device2_HFPFail, BluetoothDidDefine.Device3_SCOFail, BluetoothDidDefine.Device3_PANFail, BluetoothDidDefine.Device3_MAPFail, BluetoothDidDefine.Device3_A2DPFail, BluetoothDidDefine.Device3_AVRCPFail, BluetoothDidDefine.Device3_HFPFail, BluetoothDidDefine.Device4_SCOFail, BluetoothDidDefine.Device4_PANFail, BluetoothDidDefine.Device4_MAPFail, BluetoothDidDefine.Device4_A2DPFail, BluetoothDidDefine.Device4_AVRCPFail, BluetoothDidDefine.Device4_HFPFail, BluetoothDidDefine.Device5_SCOFail, BluetoothDidDefine.Device5_PANFail, BluetoothDidDefine.Device5_MAPFail, BluetoothDidDefine.Device5_A2DPFail, BluetoothDidDefine.Device5_AVRCPFail, BluetoothDidDefine.Device5_HFPFail};
    private int[] VehicleProperty = {GeelyVehicleProperty.DID_BT_Device1_SCOFail_Cnt, GeelyVehicleProperty.DID_BT_Device1_PANFail_Cnt, GeelyVehicleProperty.DID_BT_Device1_MAPFail_Cnt, GeelyVehicleProperty.DID_BT_Device1_A2DPFail_Cnt, GeelyVehicleProperty.DID_BT_Device1_AVRCPFail_Cnt, GeelyVehicleProperty.DID_BT_Device1_HFPFail_Cnt, GeelyVehicleProperty.DID_BT_Device2_SCOFail_Cnt, GeelyVehicleProperty.DID_BT_Device2_PANFail_Cnt, GeelyVehicleProperty.DID_BT_Device2_MAPFail_Cnt, GeelyVehicleProperty.DID_BT_Device2_A2DPFail_Cnt, GeelyVehicleProperty.DID_BT_Device2_AVRCPFail_Cnt, GeelyVehicleProperty.DID_BT_Device2_HFPFail_Cnt, GeelyVehicleProperty.DID_BT_Device3_SCOFail_Cnt, GeelyVehicleProperty.DID_BT_Device3_PANFail_Cnt, GeelyVehicleProperty.DID_BT_Device3_MAPFail_Cnt, GeelyVehicleProperty.DID_BT_Device3_A2DPFail_Cnt, GeelyVehicleProperty.DID_BT_Device3_AVRCPFail_Cnt, GeelyVehicleProperty.DID_BT_Device3_HFPFail_Cnt, GeelyVehicleProperty.DID_BT_Device4_SCOFail_Cnt, GeelyVehicleProperty.DID_BT_Device4_PANFail_Cnt, GeelyVehicleProperty.DID_BT_Device4_MAPFail_Cnt, GeelyVehicleProperty.DID_BT_Device4_A2DPFail_Cnt, GeelyVehicleProperty.DID_BT_Device4_AVRCPFail_Cnt, GeelyVehicleProperty.DID_BT_Device4_HFPFail_Cnt, GeelyVehicleProperty.DID_BT_Device5_SCOFail_Cnt, GeelyVehicleProperty.DID_BT_Device5_PANFail_Cnt, GeelyVehicleProperty.DID_BT_Device5_MAPFail_Cnt, GeelyVehicleProperty.DID_BT_Device5_A2DPFail_Cnt, GeelyVehicleProperty.DID_BT_Device5_AVRCPFail_Cnt, GeelyVehicleProperty.DID_BT_Device5_HFPFail_Cnt};

    public BluetoothDidService(Context context) {
        Log.d("BluetoothDidService", "Called constructor");
        this.mContext = context;
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void init() {
        Log.d("BluetoothDidService", "Called init");
        IntentFilter intentfilter = new IntentFilter();
        intentfilter.addAction("android.intent.action.BOOT_COMPLETED");
        intentfilter.addAction(BluetoothDidDefine.ACTION_DID_CHANGE);
        intentfilter.addAction("android.bluetooth.headsetclient.profile.action.RESULT");
        this.mContext.registerReceiver(this.mBluetoothStatusReceiver, intentfilter);
        initProperty();
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void release() {
        Log.d("BluetoothDidService", "Called release");
        cleanUp();
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void setHelper(LgeCarServiceHelper helper) {
        Log.d("BluetoothDidService", "Called setHelper");
        this.mPropertyAgent = helper.getLgeCarPropertyAgent();
        this.mPropertyList = this.mPropertyAgent.getPropertyList();
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getServiceName() {
        return "BluetoothDidService";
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

    private void initProperty() {
        this.mPropertyMap = new HashMap<>();
        for (int index = 0; index < this.AppProperty.length; index++) {
            this.mPropertyMap.put(this.AppProperty[index], 0);
        }
        this.mPropertyMap.put(BluetoothDidDefine.PairCar_Fail, 0);
        this.mPropertyMap.put(BluetoothDidDefine.PairPhone_Fail, 0);
        this.mPropertyMap.put(BluetoothDidDefine.Search_Fail, 0);
        this.mPropertyMap.put(BluetoothDidDefine.Call_Fail, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setData(int key, int area, String id) {
        int failCnt = this.mPropertyMap.get(id).intValue() + 1;
        Log.d("BluetoothDidService", "DID_CHANGE Fail Count:" + failCnt);
        this.mPropertyAgent.setProperty(new LgeCarPropertyValue(key, area, Integer.valueOf(failCnt)));
        this.mPropertyMap.replace(id, Integer.valueOf(failCnt));
        Log.d("BluetoothDidService", "DID_CHANGE id:" + id + " failCnt:" + this.mPropertyMap.get(id));
    }

    private void cleanUp() {
        for (int cnt = 0; cnt < this.VehicleProperty.length; cnt++) {
            this.mPropertyAgent.setProperty(new LgeCarPropertyValue(this.VehicleProperty[cnt], 0, 0));
        }
        this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_BT_PairCar_Fail_Cnt, 0, 0));
        this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_BT_PairPhone_Fail_Cnt, 0, 0));
        this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_BT_Search_Fail_Cnt, 0, 0));
        this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_BT_Call_Fail_Cnt, 0, 0));
        initProperty();
    }
}
