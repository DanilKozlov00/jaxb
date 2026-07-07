package com.geely.car.gnss.did;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.GnssStatus;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.SystemProperties;
import android.util.Slog;
import com.lge.car.base.LgeCarPropertyAgent;
import com.lge.car.base.LgeCarServiceBase;
import com.lge.car.base.LgeCarServiceHelper;
import java.io.PrintWriter;
import java.util.List;
import lge.car.property.LgeCarPropertyConfig;
import lge.car.property.LgeCarPropertyValue;
import vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyVehicleProperty;

/* JADX INFO: loaded from: classes.dex */
public class GeelyGNSSDidService implements LgeCarServiceBase {
    private static final String ACTION_BOOT_COMPLETED = "android.intent.action.BOOT_COMPLETED";
    public static final String SERVICE_NAME = "Geely_GNSS_DID_Service";
    private static final String TAG = "GNSS_DID";
    private final Context mContext;
    private GnssStatus.Callback mGnssStatusCb;
    private LocationManager mLocationManager;
    private LgeCarPropertyAgent mPropertyAgent;
    private List<LgeCarPropertyConfig> mPropertyList;
    private CheckBootCompleteReceiver mReceiver;
    private int[] SatelliteSignalStrength = {GeelyVehicleProperty.DID_GPS_Satellite_01_Signal_Strength, GeelyVehicleProperty.DID_GPS_Satellite_02_Signal_Strength, GeelyVehicleProperty.DID_GPS_Satellite_03_Signal_Strength, GeelyVehicleProperty.DID_GPS_Satellite_04_Signal_Strength, GeelyVehicleProperty.DID_GPS_Satellite_05_Signal_Strength, GeelyVehicleProperty.DID_GPS_Satellite_06_Signal_Strength, GeelyVehicleProperty.DID_GPS_Satellite_07_Signal_Strength, GeelyVehicleProperty.DID_GPS_Satellite_08_Signal_Strength, GeelyVehicleProperty.DID_GPS_Satellite_09_Signal_Strength, GeelyVehicleProperty.DID_GPS_Satellite_10_Signal_Strength, GeelyVehicleProperty.DID_GPS_Satellite_11_Signal_Strength, GeelyVehicleProperty.DID_GPS_Satellite_12_Signal_Strength, GeelyVehicleProperty.DID_GPS_Satellite_13_Signal_Strength, GeelyVehicleProperty.DID_GPS_Satellite_14_Signal_Strength, GeelyVehicleProperty.DID_GPS_Satellite_15_Signal_Strength, GeelyVehicleProperty.DID_GPS_Satellite_16_Signal_Strength, GeelyVehicleProperty.DID_GPS_Satellite_17_Signal_Strength, GeelyVehicleProperty.DID_GPS_Satellite_18_Signal_Strength, GeelyVehicleProperty.DID_GPS_Satellite_19_Signal_Strength, GeelyVehicleProperty.DID_GPS_Satellite_20_Signal_Strength, GeelyVehicleProperty.DID_GPS_Satellite_21_Signal_Strength, GeelyVehicleProperty.DID_GPS_Satellite_22_Signal_Strength, GeelyVehicleProperty.DID_GPS_Satellite_23_Signal_Strength, GeelyVehicleProperty.DID_GPS_Satellite_24_Signal_Strength, GeelyVehicleProperty.DID_GPS_Satellite_25_Signal_Strength, GeelyVehicleProperty.DID_GPS_Satellite_26_Signal_Strength, GeelyVehicleProperty.DID_GPS_Satellite_27_Signal_Strength, GeelyVehicleProperty.DID_GPS_Satellite_28_Signal_Strength, GeelyVehicleProperty.DID_GPS_Satellite_29_Signal_Strength, GeelyVehicleProperty.DID_GPS_Satellite_30_Signal_Strength, GeelyVehicleProperty.DID_GPS_Satellite_31_Signal_Strength, GeelyVehicleProperty.DID_GPS_Satellite_32_Signal_Strength};
    private final LocationListener mLocationListener = new LocationListener() { // from class: com.geely.car.gnss.did.GeelyGNSSDidService.1
        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String provider) {
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String provider) {
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String provider, int status, Bundle extras) {
        }
    };

    private class CheckBootCompleteReceiver extends BroadcastReceiver {
        private CheckBootCompleteReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals(GeelyGNSSDidService.ACTION_BOOT_COMPLETED)) {
                Slog.d(GeelyGNSSDidService.TAG, "Boot Completed!!!");
                try {
                    GeelyGNSSDidService.this.mLocationManager.requestLocationUpdates("gps", 1000L, 1.0f, GeelyGNSSDidService.this.mLocationListener);
                    GeelyGNSSDidService.this.mLocationManager.registerGnssStatusCallback(GeelyGNSSDidService.this.mGnssStatusCb);
                } catch (SecurityException e) {
                }
            }
        }
    }

    private boolean isBootCompleted() {
        return SystemProperties.getBoolean("sys.boot_completed", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void satelliteStatusChanged(GnssStatus status) {
        int mSvCount = status.getSatelliteCount();
        if (mSvCount > 32) {
            mSvCount = 32;
        }
        this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DID_GPS_Number_of_detected_Satellites, 0, Integer.valueOf(mSvCount)));
        for (int i = 0; i < mSvCount; i++) {
            this.mPropertyAgent.setProperty(new LgeCarPropertyValue(this.SatelliteSignalStrength[i], 0, Integer.valueOf((int) status.getCn0DbHz(i))));
        }
        if (mSvCount < 32) {
            for (int i2 = mSvCount; i2 < 32; i2++) {
                this.mPropertyAgent.setProperty(new LgeCarPropertyValue(this.SatelliteSignalStrength[i2], 0, 0));
            }
        }
    }

    public GeelyGNSSDidService(Context context) {
        Slog.d(TAG, "Called constructor");
        this.mContext = context;
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void init() {
        Slog.d(TAG, "Called init");
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void release() {
        Slog.d(TAG, "Called release");
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void setHelper(LgeCarServiceHelper helper) {
        Slog.d(TAG, "Called setHelper");
        this.mPropertyAgent = helper.getLgeCarPropertyAgent();
        this.mPropertyList = this.mPropertyAgent.getPropertyList();
        this.mLocationManager = (LocationManager) this.mContext.getSystemService("location");
        this.mGnssStatusCb = new GnssStatus.Callback() { // from class: com.geely.car.gnss.did.GeelyGNSSDidService.2
            @Override // android.location.GnssStatus.Callback
            public void onSatelliteStatusChanged(GnssStatus status) {
                GeelyGNSSDidService.this.satelliteStatusChanged(status);
            }
        };
        if (isBootCompleted()) {
            Slog.d(TAG, "Already Boot Completed!!!");
            try {
                this.mLocationManager.requestLocationUpdates("gps", 1000L, 1.0f, this.mLocationListener);
                this.mLocationManager.registerGnssStatusCallback(this.mGnssStatusCb);
                return;
            } catch (SecurityException e) {
                return;
            }
        }
        this.mReceiver = new CheckBootCompleteReceiver();
        IntentFilter filter = new IntentFilter(ACTION_BOOT_COMPLETED);
        this.mContext.registerReceiver(this.mReceiver, filter);
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getServiceName() {
        return SERVICE_NAME;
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
}
