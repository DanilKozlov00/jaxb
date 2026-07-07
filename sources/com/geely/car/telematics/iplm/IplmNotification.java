package com.geely.car.telematics.iplm;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import com.geely.car.telematics.BinderInterfaceContainer;
import geely.car.telematics.iplm.CarIplmEcu;
import geely.car.telematics.iplm.CarIplmIpActivity;
import geely.car.telematics.iplm.CarIplmProperty;
import geely.car.telematics.iplm.CarIplmResourceGroup;
import geely.car.telematics.iplm.ICarIplmNotification;
import java.util.ArrayList;
import java.util.Iterator;
import vendor.lge.hardware.automotive.telematics.geely.iplm.V1_0.IIplmNotification;
import vendor.lge.hardware.automotive.telematics.geely.iplm.V1_0.IplmEcu;
import vendor.lge.hardware.automotive.telematics.geely.iplm.V1_0.IplmIpActivity;
import vendor.lge.hardware.automotive.telematics.geely.iplm.V1_0.IplmProperty;
import vendor.lge.hardware.automotive.telematics.geely.iplm.V1_0.IplmResourceGroup;

/* JADX INFO: loaded from: classes.dex */
public class IplmNotification extends IIplmNotification.Stub {
    private static final String TAG = "[TEMsvc]IplmNotification";
    private final BinderInterfaceContainer<ICarIplmNotification> mCallbackContainer = new BinderInterfaceContainer<>();
    private final CarIplmService mCarIplm;
    private final Context mContext;

    public IplmNotification(Context context, CarIplmService carIplm) {
        this.mContext = context;
        this.mCarIplm = carIplm;
    }

    public void addBinder(ICarIplmNotification cb) {
        this.mCallbackContainer.addBinder(cb);
    }

    public void removeBinder(ICarIplmNotification cb) {
        this.mCallbackContainer.removeBinder(cb);
    }

    public void clearBinder() {
        this.mCallbackContainer.clear();
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.iplm.V1_0.IIplmNotification
    public void onIplmPropertyChanged(ArrayList<IplmProperty> halprops) {
        ArrayList<CarIplmProperty> carprops = new ArrayList<>();
        for (IplmProperty halprop : halprops) {
            carprops.add(new CarIplmProperty(halprop.name, halprop.state));
        }
        Iterator it = this.mCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarIplmNotification> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                callback.binderInterface.onCarIplmPropertyChanged(carprops);
                Log.i(TAG, "onIplmPropertyChanged() success");
            } catch (RemoteException e) {
                Log.e(TAG, "onIplmPropertyChanged() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.iplm.V1_0.IIplmNotification
    public void onIplmResourceGroupPropertyChanged(IplmResourceGroup halrg) {
        ArrayList<CarIplmProperty> carprops = new ArrayList<>();
        for (IplmProperty halprop : halrg.props) {
            carprops.add(new CarIplmProperty(halprop.name, halprop.state));
        }
        CarIplmResourceGroup carrg = new CarIplmResourceGroup(halrg.name, carprops);
        Iterator it = this.mCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarIplmNotification> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                callback.binderInterface.onCarIplmResourceGroupPropertyChanged(carrg);
                Log.i(TAG, "onIplmResourceGroupPropertyChanged() success");
            } catch (RemoteException e) {
                Log.e(TAG, "onIplmResourceGroupPropertyChanged() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.iplm.V1_0.IIplmNotification
    public void onIplmEcuPropertyChanged(IplmEcu halecu) {
        ArrayList<CarIplmProperty> carprops = new ArrayList<>();
        for (IplmProperty halprop : halecu.props) {
            carprops.add(new CarIplmProperty(halprop.name, halprop.state));
        }
        CarIplmEcu carecu = new CarIplmEcu(halecu.name, carprops);
        Iterator it = this.mCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarIplmNotification> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                callback.binderInterface.onCarIplmEcuPropertyChanged(carecu);
                Log.i(TAG, "onIplmEcuPropertyChanged() success");
            } catch (RemoteException e) {
                Log.e(TAG, "onIplmEcuPropertyChanged() failed", e);
            }
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.iplm.V1_0.IIplmNotification
    public void onIplmIpActivityReqChanged(ArrayList<IplmIpActivity> halipacts) {
        ArrayList<CarIplmIpActivity> caripacts = new ArrayList<>();
        for (IplmIpActivity halipact : halipacts) {
            ArrayList<CarIplmProperty> carprops = new ArrayList<>();
            for (IplmProperty halprop : halipact.props) {
                carprops.add(new CarIplmProperty(halprop.name, halprop.state));
            }
            caripacts.add(new CarIplmIpActivity(halipact.rg_id, carprops));
        }
        Iterator it = this.mCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarIplmNotification> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                callback.binderInterface.onCarIplmIpActivityReqChanged(caripacts);
                Log.i(TAG, "onIplmIpActivityReqChanged() success");
            } catch (RemoteException e) {
                Log.e(TAG, "onIplmIpActivityReqChanged() failed", e);
            }
        }
    }
}
