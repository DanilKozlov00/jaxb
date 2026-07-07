package com.geely.car.telematics.temil;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import com.geely.car.telematics.BinderInterfaceContainer;
import geely.car.telematics.temil.CarTemilOTAAssignmentSync;
import geely.car.telematics.temil.ICarTemilOTASoftwareDownloadServiceCallback;
import java.util.Iterator;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilOTASoftwareDownloadServiceCallback;
import vendor.lge.hardware.automotive.telematics.geely.temil.V1_0._OTAAssignmentSync;

/* JADX INFO: loaded from: classes.dex */
public class TemilOTASoftwareDownloadServiceCallback extends ITemilOTASoftwareDownloadServiceCallback.Stub {
    private static final String TAG = "[TEMsvc]TemilOTASoftwareDownloadServiceCallback";
    private final CarTemilService mCarTemil;
    private final Context mContext;
    private final BinderInterfaceContainer<ICarTemilOTASoftwareDownloadServiceCallback> mOTASoftwareDownloadServiceCallbackContainer = new BinderInterfaceContainer<>();

    public TemilOTASoftwareDownloadServiceCallback(Context context, CarTemilService carTemil) {
        this.mContext = context;
        this.mCarTemil = carTemil;
    }

    public void addBinder(ICarTemilOTASoftwareDownloadServiceCallback cb) {
        this.mOTASoftwareDownloadServiceCallbackContainer.addBinder(cb);
    }

    public void removeBinder(ICarTemilOTASoftwareDownloadServiceCallback cb) {
        this.mOTASoftwareDownloadServiceCallbackContainer.removeBinder(cb);
    }

    public void clearBinder() {
        this.mOTASoftwareDownloadServiceCallbackContainer.clear();
    }

    @Override // vendor.lge.hardware.automotive.telematics.geely.temil.V1_0.ITemilOTASoftwareDownloadServiceCallback
    public void onRequestOTAAssignmentSync(boolean result, String errMsg, _OTAAssignmentSync assign) {
        CarTemilOTAAssignmentSync carTemilOTAAssignmentSync;
        if (result) {
            Log.d(TAG, "onRequestOTAAssignmentSync() :  newAssignment = " + assign.newAssignment + ", installationOrder = " + assign.installationOrder + ", assignmentInformation = " + assign.assignmentInformation);
            carTemilOTAAssignmentSync = new CarTemilOTAAssignmentSync(assign.newAssignment, assign.installationOrder, assign.assignmentInformation);
        } else {
            Log.e(TAG, "onRequestOTAAssignmentSync() : errMsg = " + errMsg);
            carTemilOTAAssignmentSync = new CarTemilOTAAssignmentSync();
        }
        Iterator it = this.mOTASoftwareDownloadServiceCallbackContainer.getInterfaces().iterator();
        while (it.hasNext()) {
            BinderInterfaceContainer.BinderInterface<ICarTemilOTASoftwareDownloadServiceCallback> callback = (BinderInterfaceContainer.BinderInterface) it.next();
            try {
                Log.i(TAG, "onRequestOTAAssignmentSync() success");
                callback.binderInterface.onCarRequestOTAAssignmentSync(result, errMsg, carTemilOTAAssignmentSync);
            } catch (RemoteException e) {
                Log.e(TAG, "onRequestOTAAssignmentSync() failed", e);
            }
        }
    }
}
