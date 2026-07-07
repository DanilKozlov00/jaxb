package com.geely.car.factory;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.lge.car.base.LgeCarPropertyAgent;
import com.lge.car.base.LgeCarServiceHelper;
import com.lge.factory.atcommand.AtCmdResult;
import com.lge.factory.atcommand.LgeFactoryAtCmdService;
import java.util.List;
import lge.car.property.ILgeCarPropertyEventListener;
import lge.car.property.LgeCarPropertyConfig;
import lge.car.property.LgeCarPropertyEvent;
import lge.car.property.LgeCarPropertyValue;
import vendor.lge.hardware.automotive.vehicle.common.V2_0.LgeVehicleProperty;

/* JADX INFO: loaded from: classes.dex */
public class GeelyFactoryAtCmdService extends LgeFactoryAtCmdService {
    private static final String TAG = "MPAT.GeelyFactoryAtCmdService";
    private final int FACTORY_COMMAND_REQUEST;
    private final int FACTORY_COMMAND_RESULT;
    private BluetoothProcessor mBluetoothProcessor;
    private Context mContext;
    private GPSProcessor mGPSProcessor;
    private MicomProcessor mMicomProcessor;
    private ModeProcessor mModeProcessor;
    private GeelyCarAtCmdProcessor mProcessor;
    private LgeCarPropertyAgent mPropertyAgent;
    private final ILgeCarPropertyEventListener mPropertyEventListener;
    private List<LgeCarPropertyConfig> mPropertyList;
    private UtilProcessor mUtilProcessor;
    private WifiProcessor mWifiProcessor;

    public GeelyFactoryAtCmdService(Context context) {
        super(context);
        this.FACTORY_COMMAND_REQUEST = LgeVehicleProperty.FACTORY_COMMAND_REQUEST;
        this.FACTORY_COMMAND_RESULT = LgeVehicleProperty.FACTORY_COMMAND_RESULT;
        this.mPropertyEventListener = new ILgeCarPropertyEventListener.Stub() { // from class: com.geely.car.factory.GeelyFactoryAtCmdService.1
            public void onEvent(LgeCarPropertyEvent event) {
                switch (event.getEventType()) {
                    case 0:
                        LgeCarPropertyValue prop = event.getLgeCarPropertyValue();
                        if (String.class.equals(prop.getValue().getClass())) {
                            GeelyFactoryAtCmdService.this.mProcessor.handleAtCmdRequest((String) prop.getValue());
                        } else if (byte[].class.equals(prop.getValue().getClass())) {
                            byte[] temp = (byte[]) prop.getValue();
                            String req = new String(temp);
                            GeelyFactoryAtCmdService.this.mProcessor.handleAtCmdRequest(req);
                        }
                        break;
                }
            }
        };
        this.mContext = context;
    }

    @Override // com.lge.factory.atcommand.LgeFactoryAtCmdService, com.lge.car.base.LgeCarServiceBase
    public void init() {
        this.mProcessor = new GeelyCarAtCmdProcessor();
    }

    @Override // com.lge.factory.atcommand.LgeFactoryAtCmdService, com.lge.car.base.LgeCarServiceBase
    public void setHelper(LgeCarServiceHelper helper) {
        this.mPropertyAgent = helper.getLgeCarPropertyAgent();
        this.mPropertyList = this.mPropertyAgent.getPropertyList();
        this.mPropertyAgent.registerListener(LgeVehicleProperty.FACTORY_COMMAND_REQUEST, 0.0f, this.mPropertyEventListener);
        this.mMicomProcessor = MicomProcessor.getInstance();
        this.mUtilProcessor = UtilProcessor.getInstance();
        this.mBluetoothProcessor = BluetoothProcessor.getInstance();
        this.mWifiProcessor = WifiProcessor.getInstance();
        this.mGPSProcessor = GPSProcessor.getInstance();
        this.mModeProcessor = ModeProcessor.getInstance();
        this.mMicomProcessor.setPropertyAgent(this.mPropertyAgent);
        this.mUtilProcessor.initUtilProcessor(this.mContext, this.mPropertyAgent);
        this.mBluetoothProcessor.initBluetoothProcessor(this.mContext);
        this.mWifiProcessor.initWifiProcessor(this.mContext);
        this.mGPSProcessor.initGPSProcessor(this.mContext);
        this.mModeProcessor.initModeProcessor(this.mContext, this.mPropertyAgent);
    }

    public UtilProcessor getUtilProcessorInstance() {
        return this.mUtilProcessor;
    }

    public ModeProcessor getModeProcessorInstance() {
        return this.mModeProcessor;
    }

    private class GeelyCarAtCmdProcessor extends Handler {
        GeelyAtCmdServer mAtCmdServer = new GeelyAtCmdServer();

        GeelyCarAtCmdProcessor() {
        }

        private void doHandleAtCmdResult(AtCmdResult res) {
            Log.i(GeelyFactoryAtCmdService.TAG, "result : " + res.toString());
            LgeCarPropertyValue value = new LgeCarPropertyValue(LgeVehicleProperty.FACTORY_COMMAND_RESULT, 0, res.toBytes());
            GeelyFactoryAtCmdService.this.mPropertyAgent.setProperty(value);
        }

        private void doHandleAtCmdRequest(String req) {
            AtCmdResult res = this.mAtCmdServer.process(req);
            doHandleAtCmdResult(res);
        }

        public void handleAtCmdRequest(String req) {
            Message msg = obtainMessage(1, req);
            sendMessage(msg);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 1:
                    doHandleAtCmdRequest((String) msg.obj);
                    break;
            }
        }
    }
}
