package com.geely.car.diag;

import android.util.Log;
import com.lge.car.base.LgeCarPropertyAgent;
import lge.car.property.ILgeCarPropertyEventListener;
import lge.car.property.LgeCarPropertyEvent;
import lge.car.property.LgeCarPropertyValue;
import vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyVehicleProperty;

/* JADX INFO: loaded from: classes.dex */
public class MicomProcessor {
    private static final String TAG = "GeelyCarDiagService.Micom";
    private static MicomProcessor micomProcessor;
    private LgeCarPropertyAgent mPropertyAgent;
    private byte[] micomResultBytes;
    private boolean bIsMicomResultReady = false;
    private final ILgeCarPropertyEventListener mPropertyEventListener = new ILgeCarPropertyEventListener.Stub() { // from class: com.geely.car.diag.MicomProcessor.1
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
        this.mPropertyAgent.registerListener(GeelyVehicleProperty.DIAG_MICOM_RESULT, 0.0f, this.mPropertyEventListener);
    }

    public void doHandleMicomRequest(byte[] byteArray) {
        Log.d(TAG, "doHandleMicomRequest" + byteArray);
        this.bIsMicomResultReady = false;
        LgeCarPropertyValue value = new LgeCarPropertyValue(GeelyVehicleProperty.DIAG_MICOM_REQUEST, 0, byteArray);
        Log.d(TAG, "LgeCarPropertyValue = " + value.toString());
        Log.d(TAG, "LgeCarPropertyValue getPropertyId = " + value.getPropertyId());
        Log.d(TAG, "LgeCarPropertyValue getStatus = " + value.getStatus());
        Log.d(TAG, "LgeCarPropertyValue getValue= " + value.getValue().toString());
        this.mPropertyAgent.setProperty(value);
    }

    public byte[] getMicomResultBytes() {
        int cnt = 0;
        while (!this.bIsMicomResultReady) {
            cnt++;
            if (200 <= cnt) {
                Log.w(TAG, "getMicomResultBytes() micom not response");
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
