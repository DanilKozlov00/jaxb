package com.geely.car.factory;

import android.util.Log;
import com.lge.car.base.LgeCarPropertyAgent;
import lge.car.property.ILgeCarPropertyEventListener;
import lge.car.property.LgeCarPropertyEvent;
import lge.car.property.LgeCarPropertyValue;
import vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyVehicleProperty;

/* JADX INFO: loaded from: classes.dex */
public class MicomProcessor {
    private static final String TAG = "MPAT.Micom";
    private static MicomProcessor micomProcessor;
    private LgeCarPropertyAgent mPropertyAgent;
    private byte[] micomResultBytes;
    private boolean bIsMicomResultReady = false;
    private final ILgeCarPropertyEventListener mPropertyEventListener = new ILgeCarPropertyEventListener.Stub() { // from class: com.geely.car.factory.MicomProcessor.1
        public void onEvent(LgeCarPropertyEvent event) {
            switch (event.getEventType()) {
                case 0:
                    LgeCarPropertyValue prop = event.getLgeCarPropertyValue();
                    MicomProcessor.this.micomResultBytes = (byte[]) prop.getValue();
                    MicomProcessor.this.bIsMicomResultReady = true;
                    break;
            }
        }
    };

    private MicomProcessor() {
    }

    public static synchronized MicomProcessor getInstance() {
        if (micomProcessor == null) {
            micomProcessor = new MicomProcessor();
        }
        return micomProcessor;
    }

    public byte hiByte(short s) {
        return (byte) (s >> 8);
    }

    public byte loByte(short s) {
        return (byte) (s & 255);
    }

    public void setPropertyAgent(LgeCarPropertyAgent agent) {
        this.mPropertyAgent = agent;
        this.mPropertyAgent.registerListener(GeelyVehicleProperty.FACTORY_MICOM_RESULT, 0.0f, this.mPropertyEventListener);
    }

    public int getCSDBrightness() {
        LgeCarPropertyValue prop = this.mPropertyAgent.getProperty(GeelyVehicleProperty.PA_IL_DayModeBrightness, 0);
        byte[] dayModeBrightnessVal = (byte[]) prop.getValue();
        return dayModeBrightnessVal[3] >> 1;
    }

    public void setCSDBrightness(int brightness) {
        LgeCarPropertyValue value = new LgeCarPropertyValue(GeelyVehicleProperty.CB_IL_DayModeBrightness, 0, Integer.valueOf(brightness));
        this.mPropertyAgent.setProperty(value);
    }

    public void resetFactoryDefault() {
        LgeCarPropertyValue value = new LgeCarPropertyValue(GeelyVehicleProperty.CB_PSET_FactoryDefault, 0, 1);
        this.mPropertyAgent.setProperty(value);
    }

    public void doHandleMicomRequest(byte[] byteArray) {
        this.bIsMicomResultReady = false;
        LgeCarPropertyValue value = new LgeCarPropertyValue(GeelyVehicleProperty.FACTORY_MICOM_REQUEST, 0, byteArray);
        this.mPropertyAgent.setProperty(value);
    }

    public byte[] getMicomResultBytes() {
        int cnt = 0;
        while (!this.bIsMicomResultReady) {
            cnt++;
            if (200 <= cnt) {
                Log.e(TAG, "getMicomResultBytes() micom not response");
                return null;
            }
            try {
                Thread.sleep(10L);
            } catch (InterruptedException e) {
                Log.e(TAG, "getMicomResultBytes() sleep error");
            }
        }
        return this.micomResultBytes;
    }
}
