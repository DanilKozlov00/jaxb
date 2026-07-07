package com.lge.car;

import android.car.Car;
import android.car.CarNotConnectedException;
import android.car.hardware.CarPropertyConfig;
import android.car.hardware.CarPropertyValue;
import android.car.hardware.property.CarPropertyManager;
import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import com.lge.car.base.LgeCarPropertyAgent;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import lge.car.property.ILgeCarPropertyEventListener;
import lge.car.property.LgeCarPropertyConfig;
import lge.car.property.LgeCarPropertyEvent;
import lge.car.property.LgeCarPropertyValue;

/* JADX INFO: loaded from: classes.dex */
public class LgeCarPropertyAgentImpl implements LgeCarPropertyAgent {
    private final Car mCar;
    private CarPropertyManager mCarPropertyManager;
    private final Context mContext;
    private Map<Integer, LgeCarPropertyConfig<?>> mLgeConfigs;
    private final Map<IBinder, Client> mClientMap = new ConcurrentHashMap();
    private final Map<Integer, List<Client>> mPropIdClientMap = new ConcurrentHashMap();
    private final EventListener mEventListener = new EventListener();
    private final Object mLock = new Object();
    private boolean mListenerIsSet = false;

    private class Client implements IBinder.DeathRecipient {
        private final ILgeCarPropertyEventListener mListener;
        private final IBinder mListenerBinder;
        private final SparseArray<Float> mRateMap = new SparseArray<>();

        Client(ILgeCarPropertyEventListener listener) {
            this.mListener = listener;
            this.mListenerBinder = listener.asBinder();
            try {
                this.mListenerBinder.linkToDeath(this, 0);
                LgeCarPropertyAgentImpl.this.mClientMap.put(this.mListenerBinder, this);
            } catch (RemoteException e) {
                Log.e(LgeCarLog.TAG_PROPERTY, "Failed to link death for recipient. " + e);
                throw new IllegalStateException("CarNotConnected");
            }
        }

        void addProperty(int propId, float rate) {
            this.mRateMap.put(propId, Float.valueOf(rate));
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            Log.d(LgeCarLog.TAG_PROPERTY, "binderDied " + this.mListenerBinder);
            for (int i = 0; i < this.mRateMap.size(); i++) {
                int propId = this.mRateMap.keyAt(i);
                LgeCarPropertyAgentImpl.this.unregisterListenerBinderLocked(propId, this.mListenerBinder);
            }
            release();
        }

        ILgeCarPropertyEventListener getListener() {
            return this.mListener;
        }

        IBinder getListenerBinder() {
            return this.mListenerBinder;
        }

        float getRate(int propId) {
            return this.mRateMap.get(propId, Float.valueOf(0.0f)).floatValue();
        }

        void release() {
            this.mListenerBinder.unlinkToDeath(this, 0);
            LgeCarPropertyAgentImpl.this.mClientMap.remove(this.mListenerBinder);
        }

        void removeProperty(int propId) {
            this.mRateMap.remove(propId);
            if (this.mRateMap.size() == 0) {
                release();
            }
        }
    }

    private class EventListener implements CarPropertyManager.CarPropertyEventListener {
        EventListener() {
        }

        public void onChangeEvent(CarPropertyValue value) {
            int propId = value.getPropertyId();
            List<Client> clients = (List) LgeCarPropertyAgentImpl.this.mPropIdClientMap.get(Integer.valueOf(propId));
            if (clients == null) {
                Log.d(LgeCarLog.TAG_PROPERTY, "onChangeEvent: no listener registered for propId=0x" + Integer.toHexString(propId));
                return;
            }
            for (Client c : clients) {
                ILgeCarPropertyEventListener listener = c.getListener();
                LgeCarPropertyEvent newEvent = new LgeCarPropertyEvent(0, LgeCarPropertyUtils.toLgeCarPropertyValue(value));
                try {
                    listener.onEvent(newEvent);
                } catch (RemoteException ex) {
                    Log.e(LgeCarLog.TAG_PROPERTY, "onEvent calling failed: " + ex);
                }
            }
        }

        public void onErrorEvent(int propId, int zone) {
        }
    }

    public LgeCarPropertyAgentImpl(Context context, Car car) {
        Log.d(LgeCarLog.TAG_PROPERTY, "Constructor");
        this.mContext = context;
        this.mCar = car;
    }

    public LgeCarPropertyAgentImpl(Context context, CarPropertyManager manager) {
        Log.d(LgeCarLog.TAG_PROPERTY, "Constructor");
        this.mCar = null;
        this.mContext = context;
        this.mCarPropertyManager = manager;
        populateConfigMap();
    }

    public void init() {
        try {
            this.mCarPropertyManager = (CarPropertyManager) this.mCar.getCarManager("property");
        } catch (CarNotConnectedException e) {
            Log.e(LgeCarLog.TAG_PROPERTY, "Failed to get a connection", e);
        }
        populateConfigMap();
    }

    public void release() {
        for (Client c : this.mClientMap.values()) {
            c.release();
        }
        this.mClientMap.clear();
        this.mPropIdClientMap.clear();
        this.mListenerIsSet = false;
    }

    @Override // com.lge.car.base.LgeCarPropertyAgent
    public void registerListener(int propId, float rate, ILgeCarPropertyEventListener listener) {
        Log.d(LgeCarLog.TAG_PROPERTY, "registerListener: propId=0x" + Integer.toHexString(propId) + " rate=" + rate);
        if (this.mLgeConfigs.get(Integer.valueOf(propId)) == null) {
            Log.e(LgeCarLog.TAG_PROPERTY, "registerListener: propId is not in config list:  " + propId);
            return;
        }
        if (listener == null) {
            Log.e(LgeCarLog.TAG_PROPERTY, "registerListener: Listener is null.");
            throw new IllegalArgumentException("listener cannot be null.");
        }
        IBinder listenerBinder = listener.asBinder();
        synchronized (this.mLock) {
            Client client = this.mClientMap.get(listenerBinder);
            if (client == null) {
                client = new Client(listener);
            }
            client.addProperty(propId, rate);
            List<Client> clients = this.mPropIdClientMap.get(Integer.valueOf(propId));
            if (clients == null) {
                clients = new CopyOnWriteArrayList();
                this.mPropIdClientMap.put(Integer.valueOf(propId), clients);
            }
            if (!clients.contains(client)) {
                clients.add(client);
            }
            try {
                this.mCarPropertyManager.registerListener(this.mEventListener, propId, rate);
            } catch (CarNotConnectedException e) {
                Log.e(LgeCarLog.TAG_PROPERTY, "Failed to get a connection", e);
            }
        }
    }

    @Override // com.lge.car.base.LgeCarPropertyAgent
    public void unregisterListener(int propId, ILgeCarPropertyEventListener listener) {
        Log.d(LgeCarLog.TAG_PROPERTY, "unregisterListener propId=0x" + Integer.toHexString(propId));
        if (listener == null) {
            Log.e(LgeCarLog.TAG_PROPERTY, "unregisterListener: Listener is null.");
            throw new IllegalArgumentException("Listener is null");
        }
        IBinder listenerBinder = listener.asBinder();
        synchronized (this.mLock) {
            unregisterListenerBinderLocked(propId, listenerBinder);
        }
    }

    @Override // com.lge.car.base.LgeCarPropertyAgent
    public List<LgeCarPropertyConfig> getPropertyList() {
        if (this.mLgeConfigs == null) {
            populateConfigMap();
        }
        return new ArrayList(this.mLgeConfigs.values());
    }

    @Override // com.lge.car.base.LgeCarPropertyAgent
    public LgeCarPropertyValue getProperty(int propId, int zone) {
        if (this.mLgeConfigs.get(Integer.valueOf(propId)) == null) {
            Log.e(LgeCarLog.TAG_PROPERTY, "getProperty: propId is not in config list:0x" + Integer.toHexString(propId));
            return null;
        }
        try {
            return LgeCarPropertyUtils.toLgeCarPropertyValue(this.mCarPropertyManager.getProperty(propId, zone));
        } catch (CarNotConnectedException e) {
            Log.e(LgeCarLog.TAG_PROPERTY, "Failed to get a connection", e);
            return null;
        }
    }

    @Override // com.lge.car.base.LgeCarPropertyAgent
    public void setProperty(LgeCarPropertyValue value) {
        int propId = value.getPropertyId();
        if (this.mLgeConfigs.get(Integer.valueOf(propId)) == null) {
            Log.e(LgeCarLog.TAG_PROPERTY, "setProperty: propId is not in config list:0x" + Integer.toHexString(propId));
            return;
        }
        try {
            this.mCarPropertyManager.setProperty(value.getValue().getClass(), value.getPropertyId(), value.getAreaId(), value.getValue());
        } catch (CarNotConnectedException e) {
            Log.e(LgeCarLog.TAG_PROPERTY, "Failed to get a connection", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unregisterListenerBinderLocked(int propId, IBinder listenerBinder) {
        Client client = this.mClientMap.get(listenerBinder);
        List<Client> propertyClients = this.mPropIdClientMap.get(Integer.valueOf(propId));
        if (this.mLgeConfigs.get(Integer.valueOf(propId)) == null) {
            Log.e(LgeCarLog.TAG_PROPERTY, "unregisterListener: propId is not in config list:0x" + Integer.toHexString(propId));
            return;
        }
        if (client == null || propertyClients == null) {
            Log.e(LgeCarLog.TAG_PROPERTY, "unregisterListenerBinderLocked: Listener was not previously registered.");
            return;
        }
        if (propertyClients.remove(client)) {
            client.removeProperty(propId);
        } else {
            Log.e(LgeCarLog.TAG_PROPERTY, "unregisterListenerBinderLocked: Listener was not registered for propId=0x" + Integer.toHexString(propId));
        }
        if (propertyClients.isEmpty()) {
            this.mCarPropertyManager.unregisterListener(this.mEventListener, propId);
            this.mPropIdClientMap.remove(Integer.valueOf(propId));
            if (this.mPropIdClientMap.isEmpty()) {
                this.mCarPropertyManager.unregisterListener(this.mEventListener);
                this.mListenerIsSet = false;
                return;
            }
            return;
        }
        float maxRate = 0.0f;
        for (Client c : propertyClients) {
            float rate = c.getRate(propId);
            if (rate > maxRate) {
                maxRate = rate;
            }
        }
        try {
            this.mCarPropertyManager.registerListener(this.mEventListener, propId, maxRate);
        } catch (CarNotConnectedException e) {
            Log.e(LgeCarLog.TAG_PROPERTY, "Failed to get a connection", e);
        }
    }

    private void populateConfigMap() {
        List<CarPropertyConfig> propertyList = new ArrayList<>();
        try {
            propertyList = this.mCarPropertyManager.getPropertyList();
        } catch (CarNotConnectedException e) {
            Log.e(LgeCarLog.TAG_PROPERTY, "PopulateConfigMap: Failed to get a connection", e);
        }
        this.mLgeConfigs = new ConcurrentHashMap();
        for (CarPropertyConfig c : propertyList) {
            this.mLgeConfigs.put(Integer.valueOf(c.getPropertyId()), LgeCarPropertyUtils.toLgeCarPropertyConfig(c));
        }
    }
}
