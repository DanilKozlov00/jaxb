package com.lge.factory.atcommand;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.lge.car.base.LgeCarPropertyAgent;
import com.lge.car.base.LgeCarServiceBase;
import com.lge.car.base.LgeCarServiceHelper;
import java.io.PrintWriter;
import java.util.List;
import lge.car.property.ILgeCarPropertyEventListener;
import lge.car.property.LgeCarPropertyConfig;
import lge.car.property.LgeCarPropertyEvent;
import lge.car.property.LgeCarPropertyValue;
import vendor.lge.hardware.automotive.vehicle.common.V2_0.LgeVehicleProperty;

/* JADX INFO: loaded from: classes.dex */
public class LgeFactoryAtCmdService implements LgeCarServiceBase {
    public static final int AT_COMMAND_REQ = 1;
    public static final int AT_COMMAND_RES = 2;
    private static final String SERVICE_NAME = "LgeFactoryAtCmdService";
    private static final String TAG = "LgeFactoryAtCmdService";
    private final Context mContext;
    private LgeCarAtCmdProcessor mProcessor;
    private LgeCarPropertyAgent mPropertyAgent;
    private List<LgeCarPropertyConfig> mPropertyList;
    private final int FACTORY_COMMAND_REQUEST = LgeVehicleProperty.FACTORY_COMMAND_REQUEST;
    private final int FACTORY_COMMAND_RESULT = LgeVehicleProperty.FACTORY_COMMAND_RESULT;
    private final ILgeCarPropertyEventListener mPropertyEventListener = new ILgeCarPropertyEventListener.Stub() { // from class: com.lge.factory.atcommand.LgeFactoryAtCmdService.1
        public void onEvent(LgeCarPropertyEvent event) {
            switch (event.getEventType()) {
                case 0:
                    LgeCarPropertyValue prop = event.getLgeCarPropertyValue();
                    if (String.class.equals(prop.getValue().getClass())) {
                        Log.d("LgeFactoryAtCmdService", "String value");
                        LgeFactoryAtCmdService.this.mProcessor.handleAtCmdRequest((String) prop.getValue());
                    } else if (byte[].class.equals(prop.getValue().getClass())) {
                        Log.d("LgeFactoryAtCmdService", "byte value");
                        byte[] temp = (byte[]) prop.getValue();
                        String req = new String(temp);
                        LgeFactoryAtCmdService.this.mProcessor.handleAtCmdRequest(req);
                    }
                    break;
            }
        }
    };

    public LgeFactoryAtCmdService(Context context) {
        Log.d("LgeFactoryAtCmdService", "Called constructor");
        this.mContext = context;
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void init() {
        Log.d("LgeFactoryAtCmdService", "Called init:561011200");
        this.mProcessor = new LgeCarAtCmdProcessor();
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void release() {
        Log.d("LgeFactoryAtCmdService", "Called release");
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void setHelper(LgeCarServiceHelper helper) {
        Log.d("LgeFactoryAtCmdService", "Called setHelper");
        this.mPropertyAgent = helper.getLgeCarPropertyAgent();
        this.mPropertyList = this.mPropertyAgent.getPropertyList();
        this.mPropertyAgent.registerListener(LgeVehicleProperty.FACTORY_COMMAND_REQUEST, 0.0f, this.mPropertyEventListener);
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getServiceName() {
        return "LgeFactoryAtCmdService";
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

    private class LgeCarAtCmdProcessor extends Handler {
        AtCmdServer mAtCmdServer = new AtCmdServer();

        LgeCarAtCmdProcessor() {
        }

        private void doHandleAtCmdResult(AtCmdResult res) {
            Log.d("LgeFactoryAtCmdService", "result : " + res.toString());
            LgeCarPropertyValue value = new LgeCarPropertyValue(LgeVehicleProperty.FACTORY_COMMAND_RESULT, 0, res.toBytes());
            LgeFactoryAtCmdService.this.mPropertyAgent.setProperty(value);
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
