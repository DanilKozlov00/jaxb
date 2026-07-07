package com.geely.car.telematics.temil;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import com.geely.car.telematics.BinderInterfaceContainer;
import geely.car.telematics.temil.CarTemilConnectivityInhibition;
import geely.car.telematics.temil.CarTemilMQTTConnectionStatus;
import geely.car.telematics.temil.CarTemilSIMConnectionStatus;
import geely.car.telematics.temil.CarTemilSOSStatus;
import geely.car.telematics.temil.ICarTemilConnectivityServiceNotification;
import geely.car.telematics.temil.ICarTemilFactoryResetNotification;
import geely.car.telematics.temil.ICarTemilNetworkConnectionNotification;
import java.util.Iterator;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilConnectivityServiceNotification;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._ConnectivityInhibition;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._MQTTConnectionStatus;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._SIMConnectionStatus;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._SOSStatus;

/* JADX INFO: loaded from: classes.dex */
public class TemilConnectivityServiceNotification extends ITemilConnectivityServiceNotification.Stub {
    private static final String TAG = "[TEMsvc]TemilConnectivityServiceNotification";
    private final CarTemilService mCarTemil;
    private final Context mContext;
    private int mDataConnectionStatus;
    private int mSignalStrength;
    private int mSimStatus;
    private int mTechnology;
    private final BinderInterfaceContainer<ICarTemilConnectivityServiceNotification> mConnectivityServiceNotificationContainer = new BinderInterfaceContainer<>();
    private final BinderInterfaceContainer<ICarTemilFactoryResetNotification> mFactoryResetNotificationContainer = new BinderInterfaceContainer<>();
    private final BinderInterfaceContainer<ICarTemilNetworkConnectionNotification> mNetworkConnectionNotificationContainer = new BinderInterfaceContainer<>();
    private int mLogCount = 0;
    private int mMQTTConnectionStatus = 100;

    public TemilConnectivityServiceNotification(Context context, CarTemilService carTemil) {
        this.mContext = context;
        this.mCarTemil = carTemil;
    }

    public void addBinder(ICarTemilConnectivityServiceNotification cb) {
        this.mConnectivityServiceNotificationContainer.addBinder(cb);
    }

    public void removeBinder(ICarTemilConnectivityServiceNotification cb) {
        this.mConnectivityServiceNotificationContainer.removeBinder(cb);
    }

    public void addBinderFactoryReset(ICarTemilFactoryResetNotification cb) {
        this.mFactoryResetNotificationContainer.addBinder(cb);
    }

    public void removeBinderFactoryReset(ICarTemilFactoryResetNotification cb) {
        this.mFactoryResetNotificationContainer.removeBinder(cb);
    }

    public void clearBinderFactoryReset() {
        this.mFactoryResetNotificationContainer.clear();
    }

    public void addBinderNetworkConnection(ICarTemilNetworkConnectionNotification cb) {
        this.mNetworkConnectionNotificationContainer.addBinder(cb);
    }

    public void removeBinderNetworkConnection(ICarTemilNetworkConnectionNotification cb) {
        this.mNetworkConnectionNotificationContainer.removeBinder(cb);
    }

    public void clearBinderNetworkConnection() {
        this.mNetworkConnectionNotificationContainer.clear();
    }

    public void clearBinder() {
        this.mConnectivityServiceNotificationContainer.clear();
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilConnectivityServiceNotification
    public void onFactoryDefaultRestoreReceived(boolean result) {
        Iterator it = this.mFactoryResetNotificationContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilFactoryResetNotification> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onFactoryDefaultRestoreReceived() success");
                callback.binderInterface.onCarFactoryDefaultRestoreReceived(result);
            } catch (RemoteException e) {
                Log.e(TAG, "onFactoryDefaultRestoreReceived() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilConnectivityServiceNotification
    public void onConnectivityInhibitionReceived(_ConnectivityInhibition inhibition) {
        CarTemilConnectivityInhibition carTemilConnectivityInhibition = new CarTemilConnectivityInhibition(inhibition.connectivityInhibitionResult, inhibition.inhibitionDeactivated);
        Log.d(TAG, "onConnectivityInhibitionReceived() : ConnectivityInhibitionResult = " + inhibition.connectivityInhibitionResult + ", InhibitionDeactivated = " + inhibition.inhibitionDeactivated);
        Iterator it = this.mNetworkConnectionNotificationContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilNetworkConnectionNotification> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onConnectivityInhibitionReceived() success");
                callback.binderInterface.onCarConnectivityInhibitionReceived(carTemilConnectivityInhibition);
            } catch (RemoteException e) {
                Log.e(TAG, "onConnectivityInhibitionReceived() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilConnectivityServiceNotification
    public void onMQTTConnectionStatusReceived(_MQTTConnectionStatus mqtt) {
        CarTemilMQTTConnectionStatus carTemilMQTTConnectionStatus = new CarTemilMQTTConnectionStatus(mqtt.mqttConnectionStatus, mqtt.mqttConnectionTime);
        if (this.mMQTTConnectionStatus != mqtt.mqttConnectionStatus) {
            Log.d(TAG, "onMQTTConnectionStatusReceived() : mqttConnectionStatus = " + mqtt.mqttConnectionStatus + ", mqttConnectionTime = " + mqtt.mqttConnectionTime);
            this.mMQTTConnectionStatus = mqtt.mqttConnectionStatus;
        }
        Iterator it = this.mNetworkConnectionNotificationContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilNetworkConnectionNotification> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                callback.binderInterface.onCarMQTTConnectionStatusReceived(carTemilMQTTConnectionStatus);
            } catch (RemoteException e) {
                Log.e(TAG, "onMQTTConnectionStatusReceived() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilConnectivityServiceNotification
    public void onSIMConnectionStatusReceived(_SIMConnectionStatus simStatus) {
        CarTemilSIMConnectionStatus carTemilSIMConnectionStatus = new CarTemilSIMConnectionStatus(simStatus.status, simStatus.technology, simStatus.dataConnectionStatus, simStatus.sstrength);
        boolean displayLog = (this.mSimStatus == simStatus.status && this.mTechnology == simStatus.technology && this.mDataConnectionStatus == simStatus.dataConnectionStatus && this.mSignalStrength == simStatus.sstrength) ? false : true;
        this.mLogCount++;
        if (displayLog || this.mLogCount > 30) {
            Log.d(TAG, "onSIMConnectionStatusReceived() : status = " + simStatus.status + ", technology = " + simStatus.technology + ", dataConnectionStatus = " + simStatus.dataConnectionStatus + ", sstrength = " + simStatus.sstrength);
            this.mLogCount = 0;
        }
        Iterator it = this.mConnectivityServiceNotificationContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilConnectivityServiceNotification> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            if (displayLog) {
                try {
                    Log.i(TAG, "onSIMConnectionStatusReceived() success");
                } catch (RemoteException e) {
                    Log.e(TAG, "onSIMConnectionStatusReceived() failed", e);
                }
            }
            callback.binderInterface.onCarSIMConnectionStatusReceived(carTemilSIMConnectionStatus);
        }
        this.mSimStatus = simStatus.status;
        this.mTechnology = simStatus.technology;
        this.mDataConnectionStatus = simStatus.dataConnectionStatus;
        this.mSignalStrength = simStatus.sstrength;
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilConnectivityServiceNotification
    public void onRequestSOSStatusReceived(_SOSStatus status) {
        CarTemilSOSStatus carTemilSOSStatus = new CarTemilSOSStatus(status.sosStatus);
        Log.d(TAG, "onRequestSOSStatusReceived() : sosStatus = " + status.sosStatus);
        Iterator it = this.mConnectivityServiceNotificationContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilConnectivityServiceNotification> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onRequestSOSStatusReceived() success");
                callback.binderInterface.onCarRequestSOSStatusReceived(carTemilSOSStatus);
            } catch (RemoteException e) {
                Log.e(TAG, "onRequestSOSStatusReceived() failed", e);
            }
        }
    }
}
