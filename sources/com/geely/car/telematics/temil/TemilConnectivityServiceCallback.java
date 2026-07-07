package com.geely.car.telematics.temil;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import com.geely.car.telematics.BinderInterfaceContainer;
import geely.car.telematics.temil.CarTemilConnectivityInhibition;
import geely.car.telematics.temil.CarTemilInternetGateway;
import geely.car.telematics.temil.CarTemilMQTTConnectionStatus;
import geely.car.telematics.temil.CarTemilSIMConnectionStatus;
import geely.car.telematics.temil.CarTemilSOSStatus;
import geely.car.telematics.temil.ICarTemilConnectivityServiceCallback;
import geely.car.telematics.temil.ICarTemilFactoryResetCallback;
import geely.car.telematics.temil.ICarTemilNetworkConnectionCallback;
import java.util.Iterator;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilConnectivityServiceCallback;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._ConnectivityInhibition;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._InternetGateway;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._MQTTConnectionStatus;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._SIMConnectionStatus;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._SOSStatus;

/* JADX INFO: loaded from: classes.dex */
public class TemilConnectivityServiceCallback extends ITemilConnectivityServiceCallback.Stub {
    private static final String TAG = "[TEMsvc]TemilConnectivityServiceCallback";
    private final CarTemilService mCarTemil;
    private final Context mContext;
    private final BinderInterfaceContainer<ICarTemilConnectivityServiceCallback> mConnectivityServiceCallbackContainer = new BinderInterfaceContainer<>();
    private final BinderInterfaceContainer<ICarTemilFactoryResetCallback> mFactoryResetCallbackContainer = new BinderInterfaceContainer<>();
    private final BinderInterfaceContainer<ICarTemilNetworkConnectionCallback> mNetworkConnectionCallbackContainer = new BinderInterfaceContainer<>();

    public TemilConnectivityServiceCallback(Context context, CarTemilService carTemil) {
        this.mContext = context;
        this.mCarTemil = carTemil;
    }

    public void addBinder(ICarTemilConnectivityServiceCallback cb) {
        this.mConnectivityServiceCallbackContainer.addBinder(cb);
    }

    public void removeBinder(ICarTemilConnectivityServiceCallback cb) {
        this.mConnectivityServiceCallbackContainer.removeBinder(cb);
    }

    public void clearBinder() {
        this.mConnectivityServiceCallbackContainer.clear();
    }

    public void addBinderFactoryReset(ICarTemilFactoryResetCallback cb) {
        this.mFactoryResetCallbackContainer.addBinder(cb);
    }

    public void removeBinderFactoryReset(ICarTemilFactoryResetCallback cb) {
        this.mFactoryResetCallbackContainer.removeBinder(cb);
    }

    public void clearBinderFactoryReset() {
        this.mFactoryResetCallbackContainer.clear();
    }

    public void addBinderNetworkConnection(ICarTemilNetworkConnectionCallback cb) {
        this.mNetworkConnectionCallbackContainer.addBinder(cb);
    }

    public void removeBinderNetworkConnection(ICarTemilNetworkConnectionCallback cb) {
        this.mNetworkConnectionCallbackContainer.removeBinder(cb);
    }

    public void clearBinderNetworkConnection() {
        this.mNetworkConnectionCallbackContainer.clear();
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilConnectivityServiceCallback
    public void onSetRequestFactoryDefaultRestore(boolean result, String errMsg) {
        Iterator it = this.mFactoryResetCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilFactoryResetCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onSetRequestFactoryDefaultRestore() success");
                callback.binderInterface.onCarSetRequestFactoryDefaultRestore(result, errMsg);
            } catch (RemoteException e) {
                Log.e(TAG, "onSetRequestFactoryDefaultRestore() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilConnectivityServiceCallback
    public void onRequestConnectivityInhibition(boolean result, String errMsg, _ConnectivityInhibition inhibition) {
        CarTemilConnectivityInhibition carTemilConnectivityInhibition;
        if (result) {
            Log.d(TAG, "onRequestConnectivityInhibition() : ConnectivityInhibitionResult = " + inhibition.connectivityInhibitionResult + ", InhibitionDeactivated = " + inhibition.inhibitionDeactivated);
            carTemilConnectivityInhibition = new CarTemilConnectivityInhibition(inhibition.connectivityInhibitionResult, inhibition.inhibitionDeactivated);
        } else {
            Log.e(TAG, "onRequestConnectivityInhibition() : errMsg = " + errMsg);
            carTemilConnectivityInhibition = new CarTemilConnectivityInhibition();
        }
        Iterator it = this.mNetworkConnectionCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilNetworkConnectionCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onRequestConnectivityInhibition() success");
                callback.binderInterface.onCarRequestConnectivityInhibition(result, errMsg, carTemilConnectivityInhibition);
            } catch (RemoteException e) {
                Log.e(TAG, "onRequestConnectivityInhibition() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilConnectivityServiceCallback
    public void onSetRequestConnectivityInhibition(boolean result, String errMsg, _ConnectivityInhibition inhibition) {
        CarTemilConnectivityInhibition carTemilConnectivityInhibition;
        if (result) {
            Log.d(TAG, "onSetRequestConnectivityInhibition() : ConnectivityInhibitionResult = " + inhibition.connectivityInhibitionResult + ", InhibitionDeactivated = " + inhibition.inhibitionDeactivated);
            carTemilConnectivityInhibition = new CarTemilConnectivityInhibition(inhibition.connectivityInhibitionResult, inhibition.inhibitionDeactivated);
        } else {
            Log.e(TAG, "onSetRequestConnectivityInhibition() : errMsg = " + errMsg);
            carTemilConnectivityInhibition = new CarTemilConnectivityInhibition();
        }
        Iterator it = this.mNetworkConnectionCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilNetworkConnectionCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onSetRequestConnectivityInhibition() success");
                callback.binderInterface.onCarSetRequestConnectivityInhibition(result, errMsg, carTemilConnectivityInhibition);
            } catch (RemoteException e) {
                Log.e(TAG, "onSetRequestConnectivityInhibition() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilConnectivityServiceCallback
    public void onRequestInternetGateway(boolean result, String errMsg, _InternetGateway gateway) {
        CarTemilInternetGateway carTemilInternetGateway;
        if (result) {
            Log.d(TAG, "onRequestInternetGateway() : gatewayEcu = " + gateway.gatewayEcu);
            carTemilInternetGateway = new CarTemilInternetGateway(gateway.gatewayEcu);
        } else {
            Log.e(TAG, "onRequestInternetGateway() : errMsg = " + errMsg);
            carTemilInternetGateway = new CarTemilInternetGateway();
        }
        Iterator it = this.mNetworkConnectionCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilNetworkConnectionCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onRequestInternetGateway() success");
                callback.binderInterface.onCarRequestInternetGateway(result, errMsg, carTemilInternetGateway);
            } catch (RemoteException e) {
                Log.e(TAG, "onRequestInternetGateway() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilConnectivityServiceCallback
    public void onSetRequestInternetGateway(boolean result, String errMsg, _InternetGateway gateway) {
        CarTemilInternetGateway carTemilInternetGateway;
        if (result) {
            Log.d(TAG, "onRequestInternetGateway() : gatewayEcu = " + gateway.gatewayEcu);
            carTemilInternetGateway = new CarTemilInternetGateway(gateway.gatewayEcu);
        } else {
            Log.e(TAG, "onRequestInternetGateway() : errMsg = " + errMsg);
            carTemilInternetGateway = new CarTemilInternetGateway();
        }
        Iterator it = this.mNetworkConnectionCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilNetworkConnectionCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onSetRequestInternetGateway() success");
                callback.binderInterface.onCarSetRequestInternetGateway(result, errMsg, carTemilInternetGateway);
            } catch (RemoteException e) {
                Log.e(TAG, "onSetRequestInternetGateway() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilConnectivityServiceCallback
    public void onRequestMQTTConnectionStatus(boolean result, String errMsg, _MQTTConnectionStatus mqtt) {
        CarTemilMQTTConnectionStatus carTemilMQTTConnectionStatus;
        if (result) {
            Log.d(TAG, "onRequestMQTTConnectionStatus() : mqttConnectionStatus = " + mqtt.mqttConnectionStatus + ", mqttConnectionTime = " + mqtt.mqttConnectionTime);
            carTemilMQTTConnectionStatus = new CarTemilMQTTConnectionStatus(mqtt.mqttConnectionStatus, mqtt.mqttConnectionTime);
        } else {
            Log.e(TAG, "onRequestMQTTConnectionStatus() : errMsg = " + errMsg);
            carTemilMQTTConnectionStatus = new CarTemilMQTTConnectionStatus();
        }
        Iterator it = this.mNetworkConnectionCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilNetworkConnectionCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onRequestMQTTConnectionStatus() success");
                callback.binderInterface.onCarRequestMQTTConnectionStatus(result, errMsg, carTemilMQTTConnectionStatus);
            } catch (RemoteException e) {
                Log.e(TAG, "onRequestMQTTConnectionStatus() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilConnectivityServiceCallback
    public void onRequestSIMConnectionStatus(boolean result, String errMsg, _SIMConnectionStatus simStatus) {
        CarTemilSIMConnectionStatus carTemilSIMConnectionStatus;
        if (result) {
            Log.d(TAG, "onRequestSIMConnectionStatus() : status = " + simStatus.status + ", technology = " + simStatus.technology + ", dataConnectionStatus = " + simStatus.dataConnectionStatus + ", sstrength = " + simStatus.sstrength);
            carTemilSIMConnectionStatus = new CarTemilSIMConnectionStatus(simStatus.status, simStatus.technology, simStatus.dataConnectionStatus, simStatus.sstrength);
        } else {
            Log.e(TAG, "onRequestSIMConnectionStatus() : errMsg = " + errMsg);
            carTemilSIMConnectionStatus = new CarTemilSIMConnectionStatus();
        }
        Iterator it = this.mConnectivityServiceCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilConnectivityServiceCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onRequestSIMConnectionStatus() success");
                callback.binderInterface.onCarRequestSIMConnectionStatus(result, errMsg, carTemilSIMConnectionStatus);
            } catch (RemoteException e) {
                Log.e(TAG, "onRequestSIMConnectionStatus() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilConnectivityServiceCallback
    public void onRequestSOSStatus(boolean result, String errMsg, _SOSStatus status) {
        CarTemilSOSStatus carTemilSOSStatus;
        if (result) {
            Log.d(TAG, "onRequestSOSStatus() : sosStatus = " + status.sosStatus);
            carTemilSOSStatus = new CarTemilSOSStatus(status.sosStatus);
        } else {
            Log.e(TAG, "onRequestSOSStatus() : errMsg = " + errMsg);
            carTemilSOSStatus = new CarTemilSOSStatus();
        }
        Iterator it = this.mConnectivityServiceCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilConnectivityServiceCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onRequestSOSStatus() success");
                callback.binderInterface.onCarRequestSOSStatus(result, errMsg, carTemilSOSStatus);
            } catch (RemoteException e) {
                Log.e(TAG, "onRequestSOSStatus() failed", e);
            }
        }
    }
}
