package com.geely.car.factoryreset;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.lge.car.Manifest;
import com.lge.car.base.LgeCarPropertyAgent;
import com.lge.car.base.LgeCarServiceBase;
import com.lge.car.base.LgeCarServiceHelper;
import geely.car.factory.GeelyFactoryManager;
import geely.car.factoryreset.IGeelyFactoryReset;
import geely.car.telematics.temil.CarTemilFactoryReset;
import geely.car.telematics.temil.CarTemilManager;
import geely.car.telematics.temil.ICarTemilFactoryResetCallback;
import java.io.PrintWriter;
import java.util.List;
import lge.car.LgeCar;
import lge.car.base.LgeCarNotConnectedException;
import lge.car.property.ILgeCarPropertyEventListener;
import lge.car.property.LgeCarPropertyConfig;
import lge.car.property.LgeCarPropertyEvent;
import lge.car.property.LgeCarPropertyValue;
import vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyVehicleProperty;

/* JADX INFO: loaded from: classes.dex */
public class GeelyFactoryResetService extends IGeelyFactoryReset.Stub implements LgeCarServiceBase {
    private static final int FACTORY_RESET_ALL_FINISHED = 3;
    private static final int FACTORY_RESET_MICOM_FINISHED = 1;
    private static final int FACTORY_RESET_NOT_FINISHED = 0;
    private static final int FACTORY_RESET_REQUEST_NONE = 0;
    private static final int FACTORY_RESET_REQUEST_TEM_RESET = 1;
    private static final int FACTORY_RESET_TEM_FINISHED = 2;
    private static final String TAG = "GeelyFactoryResetService";
    private CarTemilManager mCarTemilManager;
    private final Context mContext;
    private GeelyFactoryManager mGeelyFactoryManager;
    private LgeCar mLgeCar;
    private LgeCarPropertyAgent mPropertyAgent;
    private List<LgeCarPropertyConfig> mPropertyList;
    private boolean mbMicomFactoryResetFinished = false;
    private boolean mbTemFactoryResetFinished = false;
    private final ServiceConnection mLgeCarConnectionListener = new ServiceConnection() { // from class: com.geely.car.factoryreset.GeelyFactoryResetService.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder iBinder) {
            try {
                GeelyFactoryResetService.this.mCarTemilManager = GeelyFactoryResetService.this.mLgeCar.getLgeCarManager("temil");
                GeelyFactoryResetService.this.mCarTemilManager.registerCarTemilFactoryResetCallback(GeelyFactoryResetService.this.mFactoryResetCallback);
                GeelyFactoryResetService.this.mGeelyFactoryManager = GeelyFactoryResetService.this.mLgeCar.getLgeCarManager("GeelyFactoryService");
                if (GeelyFactoryResetService.this.mGeelyFactoryManager != null) {
                    GeelyFactoryResetService.this.mGeelyFactoryManager.sendFactoryResetFinishStatus(0);
                }
            } catch (LgeCarNotConnectedException e) {
                Log.e(GeelyFactoryResetService.TAG, "Failed to get a connection", e);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
        }
    };
    private final ILgeCarPropertyEventListener mPropertyEventListener = new ILgeCarPropertyEventListener.Stub() { // from class: com.geely.car.factoryreset.GeelyFactoryResetService.2
        public void onEvent(LgeCarPropertyEvent event) {
            switch (event.getEventType()) {
                case 0:
                    GeelyFactoryResetService.this.handlePropertyChangeEvent(event.getLgeCarPropertyValue());
                    break;
            }
        }
    };
    private ICarTemilFactoryResetCallback mFactoryResetCallback = new ICarTemilFactoryResetCallback.Stub() { // from class: com.geely.car.factoryreset.GeelyFactoryResetService.3
        public void onCarSetRequestFactoryDefaultRestore(boolean result, String errMsg) throws RemoteException {
            GeelyFactoryResetService.this.mbTemFactoryResetFinished = result;
            GeelyFactoryResetService.this.sendFactoryResetFinishStatus();
        }
    };

    public GeelyFactoryResetService(Context context) {
        this.mContext = context;
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void init() {
        this.mLgeCar = LgeCar.createLgeCar(this.mContext, this.mLgeCarConnectionListener);
        if (this.mLgeCar != null) {
            this.mLgeCar.connect();
        }
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void release() {
        try {
            if (this.mCarTemilManager != null) {
                this.mCarTemilManager.unregisterCarTemilFactoryResetCallback(this.mFactoryResetCallback);
            }
        } catch (LgeCarNotConnectedException e) {
            e.printStackTrace();
        }
        if (this.mLgeCar != null) {
            this.mLgeCar.disconnect();
        }
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void setHelper(LgeCarServiceHelper helper) {
        this.mPropertyAgent = helper.getLgeCarPropertyAgent();
        this.mPropertyList = this.mPropertyAgent.getPropertyList();
        this.mPropertyAgent.registerListener(GeelyVehicleProperty.FACTORYRESET_REQUEST_ECU_RESET, 0.0f, this.mPropertyEventListener);
        this.mPropertyAgent.registerListener(GeelyVehicleProperty.PA_PSET_FactoryDefault, 0.0f, this.mPropertyEventListener);
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getServiceName() {
        return "factoryreset";
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getServicePermission() {
        return Manifest.permission.FACTORYRESET;
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void dump(PrintWriter writer) {
    }

    public int aaa(int a) {
        this.mPropertyAgent.setProperty(new LgeCarPropertyValue(0, 0, Integer.valueOf(a)));
        return a;
    }

    public int bbb(int b) {
        this.mPropertyAgent.setProperty(new LgeCarPropertyValue(0, 0, Integer.valueOf(b)));
        return b;
    }

    public int ccc(int c) {
        this.mPropertyAgent.setProperty(new LgeCarPropertyValue(0, 0, Integer.valueOf(c)));
        return c;
    }

    private void sendTemFactoryReset() {
        try {
            if (this.mCarTemilManager != null) {
                this.mCarTemilManager.setRequestFactoryDefaultRestore(new CarTemilFactoryReset(true));
            }
        } catch (LgeCarNotConnectedException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendFactoryResetFinishStatus() {
        Log.v(TAG, "sendFactoryResetFinishedStatus() mbMicomFactoryResetFinished: " + String.valueOf(this.mbMicomFactoryResetFinished) + ", mbTemFactoryResetFinished: " + String.valueOf(this.mbTemFactoryResetFinished));
        try {
            if (this.mGeelyFactoryManager != null) {
                int finishedMode = 0;
                if (this.mbMicomFactoryResetFinished) {
                    finishedMode = 0 + 1;
                }
                if (this.mbTemFactoryResetFinished) {
                    finishedMode += 2;
                }
                this.mGeelyFactoryManager.sendFactoryResetFinishStatus(finishedMode);
            }
        } catch (LgeCarNotConnectedException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlePropertyChangeEvent(LgeCarPropertyValue prop) {
        int propId = prop.getPropertyId();
        if (propId == 557843223) {
            if (Integer.class.equals(prop.getValue().getClass()) && ((Integer) prop.getValue()).intValue() == 1) {
                sendTemFactoryReset();
                return;
            }
            return;
        }
        if (propId == 560993112 && byte[].class.equals(prop.getValue().getClass())) {
            try {
                byte[] temp = (byte[]) prop.getValue();
                if ((temp[3] >> 1) == 1) {
                    this.mbMicomFactoryResetFinished = true;
                    sendFactoryResetFinishStatus();
                }
            } catch (ArrayIndexOutOfBoundsException e) {
                Log.e(TAG, "ArrayIndexOutOfBoundsException");
            }
        }
    }
}
