package com.lge.car;

import android.car.Car;
import android.car.CarNotConnectedException;
import android.car.hardware.property.CarPropertyManager;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.ShellCallback;
import android.os.ShellCommand;
import android.os.Trace;
import android.util.Log;
import com.lge.car.base.LgeCarPropertyAgent;
import com.lge.car.base.LgeCarServiceBase;
import com.lge.car.base.LgeCarServiceHelper;
import com.lge.config.Features;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lge.car.ILgeCar;

/* JADX INFO: loaded from: classes.dex */
public class ILgeCarImpl extends ILgeCar.Stub implements LgeCarServiceHelper {
    private static final String TAG = "ILgeCarImpl";
    private static ILgeCarImpl sInstance;
    private LgeCarServiceBase[] mAllServices;
    private List<LgeCarServiceBase> mAllServicesList;
    private boolean mBootCompleteHandled;
    private boolean mBootCompleted;
    private Car mCar;
    private Context mContext;
    private boolean mInitialized;
    private LgeCarPropertyService mLgeCarPropertyService;
    private LgeCarTimeService mLgeCarTimeService;
    private LgeCarPluginLoader mPluginLoader;
    private LgeCarPropertyAgentImpl mPropertyAgent;
    private Map<String, LgeCarServiceBase> mServiceMap;
    private boolean mIsServiceReady = false;
    private final int MSG_READY_PLUGIN_SERVICE = 0;
    private final int MSG_READY_COMMON_SERVICE = 1;
    private final int MSG_READY_ALL_SERVICE = 2;
    private final int MSG_RESET_COMMON_SERVICE = 3;
    private Object mSync = new Object();
    private Handler mHandler = new Handler(Looper.getMainLooper()) { // from class: com.lge.car.ILgeCarImpl.1
        private boolean mCommonFinished;
        private boolean mPluginFinished;

        @Override // android.os.Handler
        public void handleMessage(Message m) {
            int i = 0;
            switch (m.what) {
                case 0:
                    Log.d(ILgeCarImpl.TAG, "MSG_READY_PLUGIN_SERVICE");
                    this.mPluginFinished = true;
                    List<LgeCarServiceBase> pluginServices = ILgeCarImpl.this.mPluginLoader.getPluginServices();
                    for (LgeCarServiceBase ps : pluginServices) {
                        ILgeCarImpl.this.mServiceMap.put(ps.getServiceName(), ps);
                        ILgeCarImpl.this.mAllServicesList.add(ps);
                    }
                    break;
                case 1:
                    Log.d(ILgeCarImpl.TAG, "MSG_READY_COMMON_SERVICE");
                    this.mCommonFinished = true;
                    ILgeCarImpl.this.mLgeCarTimeService.init();
                    ILgeCarImpl.this.mServiceMap.put(ILgeCarImpl.this.mLgeCarPropertyService.getServiceName(), ILgeCarImpl.this.mLgeCarPropertyService);
                    ILgeCarImpl.this.mServiceMap.put(ILgeCarImpl.this.mLgeCarTimeService.getServiceName(), ILgeCarImpl.this.mLgeCarTimeService);
                    ILgeCarImpl.this.mAllServicesList.add(ILgeCarImpl.this.mLgeCarPropertyService);
                    ILgeCarImpl.this.mAllServicesList.add(ILgeCarImpl.this.mLgeCarTimeService);
                    break;
                case 2:
                    Log.d(ILgeCarImpl.TAG, "MSG_READY_ALL_SERVICE");
                    if (ILgeCarImpl.this.mBootCompleted && !ILgeCarImpl.this.mBootCompleteHandled) {
                        LgeCarServiceBase[] lgeCarServiceBaseArr = ILgeCarImpl.this.mAllServices;
                        int length = lgeCarServiceBaseArr.length;
                        while (i < length) {
                            LgeCarServiceBase service = lgeCarServiceBaseArr[i];
                            service.onBootCompleted();
                            i++;
                        }
                        ILgeCarImpl.this.mBootCompleteHandled = true;
                        return;
                    }
                    return;
                case 3:
                    Log.d(ILgeCarImpl.TAG, "com.lge.ivi.action.COMMON_BINDER_CHANGED");
                    Intent intent = new Intent("com.lge.ivi.action.COMMON_BINDER_CHANGED");
                    ILgeCarImpl.this.mContext.sendBroadcast(intent);
                    return;
            }
            synchronized (ILgeCarImpl.sInstance) {
                if (this.mPluginFinished && this.mCommonFinished) {
                    ILgeCarImpl.this.mAllServices = (LgeCarServiceBase[]) ILgeCarImpl.this.mAllServicesList.toArray(new LgeCarServiceBase[0]);
                    LgeCarServiceBase[] lgeCarServiceBaseArr2 = ILgeCarImpl.this.mAllServices;
                    int length2 = lgeCarServiceBaseArr2.length;
                    while (i < length2) {
                        LgeCarServiceBase service2 = lgeCarServiceBaseArr2[i];
                        service2.setHelper(ILgeCarImpl.sInstance);
                        i++;
                    }
                    ILgeCarImpl.this.mIsServiceReady = true;
                    ILgeCarImpl.sInstance.notifyAll();
                    ILgeCarImpl.this.mHandler.sendEmptyMessage(2);
                }
            }
        }
    };

    public ILgeCarImpl(Context serviceContext, Car car) {
        this.mContext = serviceContext;
        this.mCar = car;
        Trace.traceBegin(2048L, "ILgeCarImpl.loadPlugin");
        this.mPluginLoader = new LgeCarPluginLoader(serviceContext, R.xml.lge_car_plugin);
        Trace.traceEnd(2048L);
        this.mPropertyAgent = new LgeCarPropertyAgentImpl(serviceContext, car);
        this.mLgeCarPropertyService = new LgeCarPropertyService(serviceContext, this.mPropertyAgent, this.mPluginLoader.getCarPropertySpec());
        this.mLgeCarTimeService = new LgeCarTimeService(serviceContext, this.mPropertyAgent);
        this.mServiceMap = new HashMap();
        List<LgeCarServiceBase> allServices = new ArrayList<>();
        this.mServiceMap.put(this.mLgeCarPropertyService.getServiceName(), this.mLgeCarPropertyService);
        this.mServiceMap.put(this.mLgeCarTimeService.getServiceName(), this.mLgeCarTimeService);
        allServices.add(this.mLgeCarPropertyService);
        allServices.add(this.mLgeCarTimeService);
        List<LgeCarServiceBase> pluginServices = this.mPluginLoader.getPluginServices();
        if (pluginServices != null) {
            for (LgeCarServiceBase ps : pluginServices) {
                this.mServiceMap.put(ps.getServiceName(), ps);
                allServices.add(ps);
            }
        }
        this.mAllServices = (LgeCarServiceBase[]) allServices.toArray(new LgeCarServiceBase[0]);
    }

    public ILgeCarImpl(Context serviceContext) {
        Log.d(TAG, "ILgeCarImpl created");
        this.mCar = null;
        this.mServiceMap = new HashMap();
        this.mAllServicesList = new ArrayList();
        this.mContext = serviceContext;
    }

    public static synchronized ILgeCarImpl getInstance(Context serviceContext) {
        if (sInstance == null) {
            sInstance = new ILgeCarImpl(serviceContext);
        }
        return sInstance;
    }

    public void handleBootComplete() {
        if (this.mIsServiceReady && !this.mBootCompleteHandled) {
            Log.d(TAG, "Start onBootCompleted");
            for (LgeCarServiceBase service : this.mAllServices) {
                service.onBootCompleted();
            }
            this.mBootCompleteHandled = true;
        }
        this.mBootCompleted = true;
    }

    public void initPluginService() {
        synchronized (this.mSync) {
            this.mPluginLoader = new LgeCarPluginLoader(this.mContext, R.xml.lge_car_plugin, this.mHandler);
            if (this.mPropertyAgent != null && this.mLgeCarPropertyService == null) {
                this.mLgeCarPropertyService = new LgeCarPropertyService(this.mContext, this.mPropertyAgent, this.mPluginLoader.getCarPropertySpec());
            }
            if (this.mLgeCarPropertyService != null && !this.mInitialized) {
                this.mHandler.sendEmptyMessage(1);
                this.mInitialized = true;
            }
        }
    }

    public void initCommonService(IBinder service) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Log.d(TAG, "ILgeCarImpl : initCommonService");
        boolean isFirst = this.mPropertyAgent == null;
        CarPropertyManager propMgr = null;
        if (!isFirst) {
            this.mInitialized = false;
        }
        try {
            Constructor<CarPropertyManager> constructor = CarPropertyManager.class.getDeclaredConstructor(IBinder.class, Handler.class, Boolean.TYPE, String.class);
            constructor.setAccessible(true);
            propMgr = constructor.newInstance(service, new Handler(Looper.getMainLooper()), false, "CarPropertyManager");
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (!isFirst) {
            this.mAllServicesList.remove(this.mLgeCarPropertyService);
            this.mAllServicesList.remove(this.mLgeCarTimeService);
            this.mLgeCarPropertyService = null;
            this.mLgeCarTimeService = null;
        }
        synchronized (this.mSync) {
            this.mPropertyAgent = new LgeCarPropertyAgentImpl(this.mContext, propMgr);
            if (this.mPluginLoader != null && this.mLgeCarPropertyService == null) {
                this.mLgeCarPropertyService = new LgeCarPropertyService(this.mContext, this.mPropertyAgent, this.mPluginLoader.getCarPropertySpec());
            }
            this.mLgeCarTimeService = new LgeCarTimeService(this.mContext, this.mPropertyAgent);
            if (this.mLgeCarPropertyService != null && !this.mInitialized) {
                this.mHandler.sendEmptyMessage(1);
                this.mInitialized = true;
            }
        }
        if (!isFirst) {
            this.mHandler.sendEmptyMessage(3);
        }
    }

    public void init() {
        Trace.traceBegin(2048L, "ILgeCarImpl.init");
        synchronized (this) {
            this.mPropertyAgent.init();
            for (LgeCarServiceBase service : this.mAllServices) {
                service.init();
            }
            for (LgeCarServiceBase service2 : this.mAllServices) {
                service2.setHelper(this);
            }
            this.mIsServiceReady = true;
            notifyAll();
        }
        Trace.traceEnd(2048L);
    }

    public void release() {
        for (int i = this.mAllServices.length - 1; i >= 0; i--) {
            this.mAllServices[i].release();
        }
        this.mPropertyAgent.release();
    }

    public String getLgeCarManagerName(String serviceName) {
        LgeCarServiceBase service = this.mServiceMap.get(serviceName);
        if (service == null) {
            return null;
        }
        return service.getManagerName();
    }

    public IBinder getLgeCarService(String serviceName) {
        String permission;
        if ("Hyundai".equals(Features.LAMPAUTO_FEATURE_OEM)) {
            synchronized (sInstance) {
                try {
                    if (!this.mIsServiceReady) {
                        Log.d(TAG, "getLgeCarService waiting : serviceName=" + serviceName);
                        sInstance.wait();
                        Log.d(TAG, "getLgeCarService ready!!");
                    }
                } catch (InterruptedException e) {
                    Log.e(LgeCarLog.TAG_SERVICE, "getLgeCarService: " + serviceName, e);
                }
            }
        } else {
            synchronized (this) {
                try {
                    if (!this.mIsServiceReady) {
                        wait();
                    }
                } catch (InterruptedException e2) {
                    Log.e(LgeCarLog.TAG_SERVICE, "getLgeCarService: " + serviceName, e2);
                }
            }
        }
        LgeCarServiceBase service = this.mServiceMap.get(serviceName);
        if (service != null && (permission = service.getServicePermission()) != null) {
            assertPermission(this.mContext, permission);
        }
        return (IBinder) service;
    }

    public int getLgeCarConnectionType() {
        return 5;
    }

    @Override // com.lge.car.base.LgeCarServiceHelper
    public LgeCarServiceBase getInternalLgeCarService(String serviceName) {
        return this.mServiceMap.get(serviceName);
    }

    @Override // com.lge.car.base.LgeCarServiceHelper
    public LgeCarPropertyAgent getLgeCarPropertyAgent() {
        return this.mPropertyAgent;
    }

    @Override // com.lge.car.base.LgeCarServiceHelper
    public Object getCarManager(String serviceName) {
        try {
            Object mgr = this.mCar.getCarManager(serviceName);
            return mgr;
        } catch (CarNotConnectedException e) {
            Log.e(LgeCarLog.TAG_SERVICE, "getCarManager: " + serviceName, e);
            return null;
        }
    }

    public static boolean hasPermission(Context context, String permission) {
        return permission != null && context.checkCallingOrSelfPermission(permission) == 0;
    }

    public static void assertPermission(Context context, String permission) {
        if (context.checkCallingOrSelfPermission(permission) != 0) {
            throw new SecurityException("requires " + permission);
        }
    }

    public static void assertAnyPermission(Context context, String... permissions) {
        for (String permission : permissions) {
            if (context.checkCallingOrSelfPermission(permission) == 0) {
                return;
            }
        }
        throw new SecurityException("requires any of " + Arrays.toString(permissions));
    }

    protected void dump(FileDescriptor fd, PrintWriter writer, String[] args) {
        if (this.mContext.checkCallingOrSelfPermission("android.permission.DUMP") != 0) {
            writer.println("Permission Denial: can't dump LgeCarService from from pid=" + Binder.getCallingPid() + ", uid=" + Binder.getCallingUid() + " without permission android.permission.DUMP");
            return;
        }
        if (args == null || args.length == 0) {
            writer.println("*dump lge car service*");
            writer.println("*Dump all services*");
            for (LgeCarServiceBase service : this.mAllServices) {
                dumpLgeService(service, writer);
            }
        }
    }

    private void dumpLgeService(LgeCarServiceBase service, PrintWriter writer) {
        try {
            service.dump(writer);
        } catch (Exception e) {
            writer.println("Failed dumping: " + service.getClass().getName());
            e.printStackTrace(writer);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onShellCommand(FileDescriptor in, FileDescriptor out, FileDescriptor err, String[] args, ShellCallback callback, ResultReceiver resultReceiver) {
        Log.d(LgeCarLog.TAG_SERVICE, "onShellCommand called");
        if (args != null && args.length > 0) {
            if ("--service".equals(args[0])) {
                if (args[1] != null) {
                    String serviceName = args[1];
                    LgeCarServiceBase service = this.mServiceMap.get(serviceName);
                    if (service != null) {
                        String[] serviceArgs = (String[]) Arrays.copyOfRange(args, 2, args.length);
                        try {
                            service.lgeShellCommand(in, out, err, serviceArgs, callback, resultReceiver);
                            return;
                        } catch (RemoteException e) {
                            Log.e(LgeCarLog.TAG_SERVICE, "lgeShellCommand: " + e);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            new LgeCarShellCommand().exec(this, in, out, err, args, callback, resultReceiver);
        }
    }

    private class LgeCarShellCommand extends ShellCommand {
        private LgeCarShellCommand() {
        }

        public int onCommand(String cmd) {
            Log.d(LgeCarLog.TAG_SERVICE, "LgeCarShellCommand called= " + cmd);
            return -1;
        }

        public void onHelp() {
        }
    }
}
