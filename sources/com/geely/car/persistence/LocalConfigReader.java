package com.geely.car.persistence;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import geely.car.persistence.CarLocalConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.NoSuchElementException;
import vendor.lge.hardware.automotive.persistence.geely.V1_0.IPersistencehw;
import vendor.lge.hardware.automotive.persistence.geely.V1_0.LocalConfig;

/* JADX INFO: loaded from: classes.dex */
public class LocalConfigReader {
    private static final String LOG_TAG = "PSRV.LocalConfigReader";
    private static HashMap<String, String> mConfigValue = new HashMap<>();
    private Context mContext;

    private LocalConfigReader(Context context) {
        this.mContext = context;
        IPersistencehw pHal = getPersistence();
        if (pHal != null) {
            try {
                ArrayList<LocalConfig> configs = pHal.getAllLocalConfigs();
                for (LocalConfig cf : configs) {
                    mConfigValue.put(cf.name, cf.value);
                }
            } catch (RemoteException e) {
                Log.e(LOG_TAG, "Failed to get ILocalConfig");
            }
        }
    }

    private List<CarLocalConfig> getCarLocalConfigsPrivate(List<String> configNames) {
        Log.i(LOG_TAG, "getCarLocalConfigsPrivate() Enter");
        ArrayList<CarLocalConfig> rawLocalConfigs = new ArrayList<>();
        for (String str : configNames) {
            Log.i(LOG_TAG, "in [" + str + "]");
        }
        for (String cn : configNames) {
            int statusCode = 2;
            String value = mConfigValue.get(cn);
            if (value != null && !value.isEmpty()) {
                statusCode = 0;
            }
            Log.i(LOG_TAG, "out [" + cn + "] [" + value + "] [" + statusCode + "]");
            CarLocalConfig temp = new CarLocalConfig(cn, value, statusCode);
            rawLocalConfigs.add(temp);
        }
        Log.i(LOG_TAG, "getCarLocalConfigsPrivate() Exit");
        return rawLocalConfigs;
    }

    public static List<CarLocalConfig> getCarLocalConfigs(List<String> configNames) {
        LocalConfigReader reader = LocalConfigReaderFactory.getInstance().get();
        if (reader != null) {
            return reader.getCarLocalConfigsPrivate(configNames);
        }
        throw new RuntimeException("need to call initialize()");
    }

    public static void init(Context context) {
        LocalConfigReaderFactory factory = LocalConfigReaderFactory.getInstance();
        factory.set(new LocalConfigReader(context));
    }

    private static IPersistencehw getPersistence() {
        try {
            Log.i(LOG_TAG, "getPersistence()");
            return IPersistencehw.getService();
        } catch (RemoteException e) {
            Log.e(LOG_TAG, "getPersistence() - Failed to get IPersistencehw service", e);
            return null;
        } catch (NoSuchElementException e2) {
            Log.e(LOG_TAG, "getPersistence() - IPersistencehw service not registered yet", e2);
            return null;
        }
    }
}
