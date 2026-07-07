package com.geely.car.factory;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.location.GnssStatus;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class GPSProcessor {
    private static final String TAG = "MPAT.GPS";
    private static GPSProcessor gpsProcessor;
    private static String mAccelResultValue;
    private static String mGPSResultValue;
    private static String mGyroResultValue;
    private Sensor mAccelSensor;
    private SensorEventListener mAccelSensorListener;
    private Context mContext;
    private Sensor mGyroSensor;
    private SensorEventListener mGyroSensorListener;
    private SensorManager mSensorManager;
    private boolean mbIsGnssCbRegistered;
    private boolean mbIsGyroListenerRegistered;
    private LocationManager mLocationManager = null;
    private LocationListener mLocationListener = new LocationListener() { // from class: com.geely.car.factory.GPSProcessor.1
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
    private GnssStatus.Callback mGnssStatusCb = new GnssStatus.Callback() { // from class: com.geely.car.factory.GPSProcessor.2
        @Override // android.location.GnssStatus.Callback
        public void onSatelliteStatusChanged(GnssStatus status) {
            int svCount = status.getSatelliteCount();
            String unused = GPSProcessor.mGPSResultValue = Integer.toString(svCount);
            for (int i = 0; i < svCount; i++) {
                GPSProcessor.access$084("," + Float.toString(status.getCn0DbHz(i)));
            }
            GPSProcessor.this.mLocationManager.removeUpdates(GPSProcessor.this.mLocationListener);
            GPSProcessor.this.mLocationManager.unregisterGnssStatusCallback(GPSProcessor.this.mGnssStatusCb);
        }
    };

    static /* synthetic */ String access$084(Object x0) {
        String str = mGPSResultValue + x0;
        mGPSResultValue = str;
        return str;
    }

    private class GyroSensorListener implements SensorEventListener {
        private GyroSensorListener() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int accuracy) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent event) {
            double value_0 = event.values[0];
            double value_1 = event.values[1];
            double value_2 = event.values[2];
            String unused = GPSProcessor.mGyroResultValue = String.format("%.10f", Double.valueOf(GPSProcessor.this.restoreUbxGyroResult(value_0))) + "," + String.format("%.10f", Double.valueOf(GPSProcessor.this.restoreUbxGyroResult(value_1))) + "," + String.format("%.10f", Double.valueOf(GPSProcessor.this.restoreUbxGyroResult(value_2)));
        }
    }

    private class AccelSensorListener implements SensorEventListener {
        private AccelSensorListener() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int accuracy) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent event) {
            double value_0 = event.values[0];
            double value_1 = event.values[1];
            double value_2 = event.values[2];
            String unused = GPSProcessor.mAccelResultValue = String.format("%.10f", Double.valueOf(value_0)) + "," + String.format("%.10f", Double.valueOf(value_1)) + "," + String.format("%.10f", Double.valueOf(value_2));
        }
    }

    private GPSProcessor() {
    }

    public static synchronized GPSProcessor getInstance() {
        if (gpsProcessor == null) {
            gpsProcessor = new GPSProcessor();
        }
        return gpsProcessor;
    }

    public void initGPSProcessor(Context context) {
        this.mbIsGnssCbRegistered = false;
        this.mbIsGyroListenerRegistered = false;
        mGPSResultValue = DefLib.FM_RADIO_MODE;
        mGyroResultValue = "0.0,0.0,0.0";
        this.mContext = context;
        registerGnssStatusCb(false);
        registerGyroChangedListener(false);
    }

    public void registerGnssStatusCb(boolean isRetry) {
        this.mbIsGnssCbRegistered = true;
        if (isRetry) {
            this.mLocationManager.unregisterGnssStatusCallback(this.mGnssStatusCb);
            this.mLocationManager = null;
        }
        Context context = this.mContext;
        Context context2 = this.mContext;
        this.mLocationManager = (LocationManager) context.getSystemService("location");
        this.mLocationManager.registerGnssStatusCallback(this.mGnssStatusCb);
        this.mLocationManager.requestLocationUpdates("gps", 100L, 1.0f, this.mLocationListener);
        try {
            Thread.sleep(1000L);
        } catch (InterruptedException e) {
            Log.e(TAG, "registerGnssStatusCb() sleep error");
        }
    }

    public void registerGyroChangedListener(boolean isRetry) {
        this.mbIsGyroListenerRegistered = true;
        if (isRetry) {
            this.mSensorManager.unregisterListener(this.mGyroSensorListener);
            this.mSensorManager.unregisterListener(this.mAccelSensorListener);
            this.mSensorManager = null;
            this.mGyroSensor = null;
            this.mGyroSensorListener = null;
            this.mAccelSensor = null;
            this.mAccelSensorListener = null;
        }
        Context context = this.mContext;
        Context context2 = this.mContext;
        this.mSensorManager = (SensorManager) context.getSystemService("sensor");
        this.mGyroSensor = this.mSensorManager.getDefaultSensor(4);
        this.mGyroSensorListener = new GyroSensorListener();
        this.mAccelSensor = this.mSensorManager.getDefaultSensor(1);
        this.mAccelSensorListener = new AccelSensorListener();
        this.mSensorManager.registerListener(this.mGyroSensorListener, this.mGyroSensor, 3);
        this.mSensorManager.registerListener(this.mAccelSensorListener, this.mAccelSensor, 3);
        try {
            Thread.sleep(1000L);
        } catch (InterruptedException e) {
            Log.e(TAG, "registerGyroChangedListener() sleep error");
        }
    }

    public String getGPSResult() {
        if (!this.mbIsGnssCbRegistered) {
            registerGnssStatusCb(false);
        } else if (mGPSResultValue.equals(DefLib.FM_RADIO_MODE)) {
            Log.i(TAG, "getGPSResult() retry to register gnss listener.");
            registerGnssStatusCb(true);
        }
        return mGPSResultValue;
    }

    public String getGyroResult() {
        if (!this.mbIsGyroListenerRegistered) {
            registerGyroChangedListener(false);
        } else if (mGyroResultValue.equals("0.0,0.0,0.0")) {
            Log.i(TAG, "getGyroResult() retry to register sensor listener.");
            registerGyroChangedListener(true);
        }
        return mGyroResultValue;
    }

    public double restoreUbxGyroResult(double result) {
        return (180.0d * result) / 3.141592653589793d;
    }
}
