package com.geely.car.telematics.iplm;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import geely.car.telematics.iplm.CarIplmEcu;
import geely.car.telematics.iplm.CarIplmIpActivity;
import geely.car.telematics.iplm.CarIplmProperty;
import geely.car.telematics.iplm.CarIplmResourceGroup;
import geely.car.telematics.iplm.ICarIplmCallback;
import java.util.ArrayList;
import java.util.List;
import vendor.lge.hardware.automotive.telematics.geely.iplm.V1_0.IIplmCallback;
import vendor.lge.hardware.automotive.telematics.geely.iplm.V1_0.IplmEcu;
import vendor.lge.hardware.automotive.telematics.geely.iplm.V1_0.IplmIpActivity;
import vendor.lge.hardware.automotive.telematics.geely.iplm.V1_0.IplmProperty;
import vendor.lge.hardware.automotive.telematics.geely.iplm.V1_0.IplmResourceGroup;

/* JADX INFO: loaded from: classes.dex */
public class IplmCallback extends IIplmCallback.Stub {
    private static final String TAG = "[TEMsvc]IplmCallback";
    private final ICarIplmCallback mCallback;
    private final CarIplmService mCarIplm;
    private final Context mContext;

    public IplmCallback(Context context, CarIplmService carIplm, ICarIplmCallback cb) {
        this.mContext = context;
        this.mCarIplm = carIplm;
        this.mCallback = cb;
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.iplm.V1_0.IIplmCallback
    public void onGetIplmProperties(ArrayList<IplmProperty> halprops) {
        List<CarIplmProperty> carprops = new ArrayList<>();
        for (IplmProperty halprop : halprops) {
            Log.i(TAG, "onGetIplmProperties() :  >> prop name = " + halprop.name + ", prop state = " + halprop.state);
            carprops.add(new CarIplmProperty(halprop.name, halprop.state));
        }
        try {
            this.mCallback.onCarGetIplmProperties(carprops);
            Log.i(TAG, "onGetIplmProperties() success");
        } catch (RemoteException e) {
            Log.e(TAG, "onGetIplmProperties() failed", e);
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.iplm.V1_0.IIplmCallback
    public void onGetIplmLocalConfig(ArrayList<IplmProperty> halprops) {
        List<CarIplmProperty> carprops = new ArrayList<>();
        for (IplmProperty halprop : halprops) {
            Log.i(TAG, "onGetIplmLocalConfig() :  >> prop name = " + halprop.name + ", prop state = " + halprop.state);
            carprops.add(new CarIplmProperty(halprop.name, halprop.state));
        }
        try {
            this.mCallback.onCarGetIplmLocalConfig(carprops);
            Log.i(TAG, "onGetIplmLocalConfig() success");
        } catch (RemoteException e) {
            Log.e(TAG, "onGetIplmLocalConfig() failed", e);
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.iplm.V1_0.IIplmCallback
    public void onGetIplmEcus(ArrayList<IplmEcu> halecus) {
        List<CarIplmEcu> carecus = new ArrayList<>();
        for (IplmEcu halecu : halecus) {
            Log.i(TAG, "onGetIplmEcus() : ecu name = " + halecu.name);
            ArrayList<CarIplmProperty> carprops = new ArrayList<>();
            for (IplmProperty halprop : halecu.props) {
                Log.i(TAG, "onGetIplmEcus() :  >> prop name = " + halprop.name + ", prop state = " + halprop.state);
                carprops.add(new CarIplmProperty(halprop.name, halprop.state));
            }
            carecus.add(new CarIplmEcu(halecu.name, carprops));
        }
        try {
            this.mCallback.onCarGetIplmEcus(carecus);
            Log.i(TAG, "onGetIplmEcus() success");
        } catch (RemoteException e) {
            Log.e(TAG, "onGetIplmEcus() failed", e);
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.iplm.V1_0.IIplmCallback
    public void onGetIplmEcusAllLists(ArrayList<IplmEcu> halecus) {
        List<CarIplmEcu> carecus = new ArrayList<>();
        for (IplmEcu halecu : halecus) {
            Log.i(TAG, "onGetIplmEcusAllLists() : ecu name = " + halecu.name);
            ArrayList<CarIplmProperty> carprops = new ArrayList<>();
            for (IplmProperty halprop : halecu.props) {
                Log.i(TAG, "onGetIplmEcusAllLists() :  >> prop name = " + halprop.name + ", prop state = " + halprop.state);
                carprops.add(new CarIplmProperty(halprop.name, halprop.state));
            }
            carecus.add(new CarIplmEcu(halecu.name, carprops));
        }
        try {
            this.mCallback.onCarGetIplmEcusAllLists(carecus);
            Log.i(TAG, "onGetIplmEcusAllLists() success");
        } catch (RemoteException e) {
            Log.e(TAG, "onGetIplmEcusAllLists() failed", e);
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.iplm.V1_0.IIplmCallback
    public void onGetIplmResourceGroups(ArrayList<IplmResourceGroup> halrgs) {
        List<CarIplmResourceGroup> carrgs = new ArrayList<>();
        for (IplmResourceGroup halrg : halrgs) {
            Log.i(TAG, "onGetIplmResourceGroups() : rg name = " + halrg.name);
            ArrayList<CarIplmProperty> carprops = new ArrayList<>();
            for (IplmProperty halprop : halrg.props) {
                Log.i(TAG, "onGetIplmResourceGroups() :  >> prop name = " + halprop.name + ", prop state = " + halprop.state);
                carprops.add(new CarIplmProperty(halprop.name, halprop.state));
            }
            carrgs.add(new CarIplmResourceGroup(halrg.name, carprops));
        }
        try {
            this.mCallback.onCarGetIplmResourceGroups(carrgs);
            Log.i(TAG, "onGetIplmResourceGroups() success");
        } catch (RemoteException e) {
            Log.e(TAG, "onGetIplmResourceGroups() failed", e);
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.iplm.V1_0.IIplmCallback
    public void onGetIplmResourceGroupsAllLists(ArrayList<IplmResourceGroup> halrgs) {
        List<CarIplmResourceGroup> carrgs = new ArrayList<>();
        for (IplmResourceGroup halrg : halrgs) {
            Log.i(TAG, "onGetIplmResourceGroupsAllLists() : rg name = " + halrg.name);
            ArrayList<CarIplmProperty> carprops = new ArrayList<>();
            for (IplmProperty halprop : halrg.props) {
                Log.i(TAG, "onGetIplmResourceGroupsAllLists() :  >> prop name = " + halprop.name + ", prop state = " + halprop.state);
                carprops.add(new CarIplmProperty(halprop.name, halprop.state));
            }
            carrgs.add(new CarIplmResourceGroup(halrg.name, carprops));
        }
        try {
            this.mCallback.onCarGetIplmResourceGroupsAllLists(carrgs);
            Log.i(TAG, "onGetIplmResourceGroupsAllLists() success");
        } catch (RemoteException e) {
            Log.e(TAG, "onGetIplmResourceGroupsAllLists() failed", e);
        }
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.iplm.V1_0.IIplmCallback
    public void onGetIplmIpActivityLists(ArrayList<IplmIpActivity> halipacts) {
        List<CarIplmIpActivity> caripacts = new ArrayList<>();
        for (IplmIpActivity halipact : halipacts) {
            Log.i(TAG, "onGetIplmIpActivityLists() : ipact rg_id = " + ((int) halipact.rg_id));
            ArrayList<CarIplmProperty> carprops = new ArrayList<>();
            for (IplmProperty halprop : halipact.props) {
                Log.i(TAG, "onGetIplmIpActivityLists() :  >> prop name = " + halprop.name + ", prop state = " + halprop.state);
                carprops.add(new CarIplmProperty(halprop.name, halprop.state));
            }
            caripacts.add(new CarIplmIpActivity(halipact.rg_id, carprops));
        }
        try {
            this.mCallback.onCarGetIplmIpActivityLists(caripacts);
            Log.i(TAG, "onGetIplmIpActivityLists() success");
        } catch (RemoteException e) {
            Log.e(TAG, "onGetIplmIpActivityLists() failed", e);
        }
    }
}
