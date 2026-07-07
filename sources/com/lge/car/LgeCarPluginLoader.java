package com.lge.car;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.lge.car.base.LgeCarPropertySpecBase;
import com.lge.car.base.LgeCarServiceBase;
import com.lge.config.Features;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
class LgeCarPluginLoader {
    private static final String CAR_PROPERTY_SPEC_ATTR_SPEC_CLASS = "SpecClass";
    private static final String CAR_PROPERTY_SPEC_ELEMENT = "CarPropertySpec";
    private static final int MSG_INIT_PLUGIN = 1;
    private static final int MSG_START_LOAD_PLUGIN = 0;
    private static final String PLUGIN_SERVICE_ATTR_SERVICE_CLASS = "ServiceClass";
    private static final String PLUGIN_SERVICE_ELEMENT = "PluginService";
    private static final String ROOT_ELEMENT = "LgeCarPlugin";
    private LgeCarPropertySpecBase mCarPropertySpec;
    private final Context mContext;
    private Handler mHandler;
    private List<LgeCarServiceBase> mPluginServices;
    private int mServiceCount;
    private final int mXmlConfiguration;
    private String carPropertySpec = null;
    private List<String> pluginServiceList = null;
    private Handler mPluginHandler = new Handler(Looper.getMainLooper()) { // from class: com.lge.car.LgeCarPluginLoader.1
        @Override // android.os.Handler
        public void handleMessage(Message m) {
            if (m.what == 0) {
                LgeCarPluginLoader.this.initPluginComponents();
                return;
            }
            if (m.what == 1) {
                LgeCarServiceBase service = (LgeCarServiceBase) m.obj;
                service.init();
                LgeCarPluginLoader.access$110(LgeCarPluginLoader.this);
                if (LgeCarPluginLoader.this.mServiceCount == 0) {
                    LgeCarPluginLoader.this.mHandler.sendEmptyMessage(0);
                }
            }
        }
    };

    static /* synthetic */ int access$110(LgeCarPluginLoader x0) {
        int i = x0.mServiceCount;
        x0.mServiceCount = i - 1;
        return i;
    }

    LgeCarPluginLoader(Context context, int xmlConfiguration) {
        this.mContext = context;
        this.mXmlConfiguration = xmlConfiguration;
        loadPluginComponents();
    }

    LgeCarPluginLoader(Context context, int xmlConfiguration, Handler handler) {
        this.mContext = context;
        this.mXmlConfiguration = xmlConfiguration;
        this.mHandler = handler;
        loadPluginComponents();
    }

    LgeCarPropertySpecBase getCarPropertySpec() {
        return this.mCarPropertySpec;
    }

    List<LgeCarServiceBase> getPluginServices() {
        return this.mPluginServices;
    }

    private void loadPluginComponents() {
        int eventType;
        Log.i(LgeCarLog.TAG_PLUGIN, "loadPluginComponents");
        try {
            XmlResourceParser parser = this.mContext.getResources().getXml(this.mXmlConfiguration);
            do {
                eventType = parser.next();
                if (eventType == 1) {
                    break;
                }
            } while (eventType != 2);
            if (!ROOT_ELEMENT.equals(parser.getName())) {
                Log.e(LgeCarLog.TAG_PLUGIN, "Meta-data does not start with LgeCarPlugin tag");
                parser.close();
                return;
            }
            while (true) {
                int eventType2 = parser.next();
                if (eventType2 != 1) {
                    if (eventType2 == 2) {
                        String name = parser.getName();
                        byte b = -1;
                        int iHashCode = name.hashCode();
                        if (iHashCode != 638764292) {
                            if (iHashCode == 1782919138 && name.equals(PLUGIN_SERVICE_ELEMENT)) {
                                b = 1;
                            }
                        } else if (name.equals(CAR_PROPERTY_SPEC_ELEMENT)) {
                            b = 0;
                        }
                        switch (b) {
                            case 0:
                                this.carPropertySpec = parser.getAttributeValue(null, CAR_PROPERTY_SPEC_ATTR_SPEC_CLASS);
                                if (this.carPropertySpec == null) {
                                    Log.w(LgeCarLog.TAG_PLUGIN, "Attribute SpecClass doesn't exist");
                                }
                                break;
                            case 1:
                                String serviceClass = parser.getAttributeValue(null, PLUGIN_SERVICE_ATTR_SERVICE_CLASS);
                                if (serviceClass == null) {
                                    Log.w(LgeCarLog.TAG_PLUGIN, "Attribute ServiceClass doesn't exist");
                                } else {
                                    if (this.pluginServiceList == null) {
                                        this.pluginServiceList = new ArrayList();
                                    }
                                    if ("Hyundai".equals(Features.LAMPAUTO_FEATURE_OEM) && serviceClass.equals("com.hyundai.car.systempopup.SystemPopupService")) {
                                        try {
                                            LgeCarServiceBase service = (LgeCarServiceBase) Class.forName(serviceClass).getConstructor(Context.class).newInstance(this.mContext);
                                            service.init();
                                            this.mPluginServices = new ArrayList();
                                            this.mPluginServices.add(service);
                                        } catch (Exception ex) {
                                            Log.w(LgeCarLog.TAG_PLUGIN, "Failed to load service class", ex);
                                        }
                                    } else {
                                        this.pluginServiceList.add(serviceClass);
                                    }
                                }
                                break;
                            default:
                                Log.w(LgeCarLog.TAG_PLUGIN, "Unknown element: " + parser.getName());
                                break;
                        }
                    }
                } else {
                    parser.close();
                    if (this.carPropertySpec != null) {
                        try {
                            try {
                                this.mCarPropertySpec = (LgeCarPropertySpecBase) Class.forName(this.carPropertySpec).getConstructor(Context.class).newInstance(this.mContext);
                                Log.i(LgeCarLog.TAG_PLUGIN, "CarPropertySpec: " + this.carPropertySpec);
                            } catch (IllegalAccessException | IllegalArgumentException | InstantiationException | NoSuchMethodException | SecurityException | InvocationTargetException ex2) {
                                Log.w(LgeCarLog.TAG_PLUGIN, "Failed to create car property spec", ex2);
                            }
                        } catch (ClassNotFoundException ex3) {
                            Log.w(LgeCarLog.TAG_PLUGIN, "Failed to load car property spec class", ex3);
                        }
                    }
                    if ("Hyundai".equals(Features.LAMPAUTO_FEATURE_OEM)) {
                        this.mPluginHandler.sendEmptyMessage(0);
                        return;
                    } else {
                        initPluginComponents();
                        return;
                    }
                }
            }
        } catch (IOException | XmlPullParserException ex4) {
            Log.e(LgeCarLog.TAG_PLUGIN, "Failed to parse lge_car_plugin.xml file", ex4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initPluginComponents() {
        if ("Hyundai".equals(Features.LAMPAUTO_FEATURE_OEM)) {
            if (this.pluginServiceList != null) {
                this.mServiceCount = this.pluginServiceList.size();
                Iterator<String> it = this.pluginServiceList.iterator();
                while (it.hasNext()) {
                    LoaderThread thread = new LoaderThread(it.next());
                    thread.start();
                }
                return;
            }
            return;
        }
        if (this.pluginServiceList != null) {
            this.mPluginServices = new ArrayList();
            for (String ps : this.pluginServiceList) {
                try {
                    try {
                        LgeCarServiceBase service = (LgeCarServiceBase) Class.forName(ps).getConstructor(Context.class).newInstance(this.mContext);
                        this.mPluginServices.add(service);
                        Log.i(LgeCarLog.TAG_PLUGIN, "PluginService: " + ps);
                    } catch (IllegalAccessException | IllegalArgumentException | InstantiationException | NoSuchMethodException | SecurityException | InvocationTargetException ex) {
                        Log.w(LgeCarLog.TAG_PLUGIN, "Failed to create service", ex);
                    }
                } catch (ClassNotFoundException ex2) {
                    Log.w(LgeCarLog.TAG_PLUGIN, "Failed to load service class", ex2);
                }
            }
        }
    }

    private class LoaderThread extends Thread {
        String mName;

        public LoaderThread(String ps) {
            this.mName = ps;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                try {
                    LgeCarServiceBase service = (LgeCarServiceBase) Class.forName(this.mName).getConstructor(Context.class).newInstance(LgeCarPluginLoader.this.mContext);
                    synchronized (LgeCarPluginLoader.this.mPluginServices) {
                        LgeCarPluginLoader.this.mPluginServices.add(service);
                    }
                    Message m = Message.obtain(LgeCarPluginLoader.this.mPluginHandler, 1, service);
                    LgeCarPluginLoader.this.mPluginHandler.sendMessage(m);
                    Log.i(LgeCarLog.TAG_PLUGIN, "PluginService: " + this.mName);
                } catch (IllegalAccessException | IllegalArgumentException | InstantiationException | NoSuchMethodException | SecurityException | InvocationTargetException ex) {
                    Log.w(LgeCarLog.TAG_PLUGIN, "Failed to create service", ex);
                    LgeCarPluginLoader.access$110(LgeCarPluginLoader.this);
                    if (LgeCarPluginLoader.this.mServiceCount == 0) {
                        LgeCarPluginLoader.this.mHandler.sendEmptyMessage(0);
                    }
                }
            } catch (ClassNotFoundException ex2) {
                Log.w(LgeCarLog.TAG_PLUGIN, "Failed to load service class", ex2);
                LgeCarPluginLoader.access$110(LgeCarPluginLoader.this);
                if (LgeCarPluginLoader.this.mServiceCount == 0) {
                    LgeCarPluginLoader.this.mHandler.sendEmptyMessage(0);
                }
            }
        }
    }
}
