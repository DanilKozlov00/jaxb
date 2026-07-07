package com.lge.car;

import android.app.Service;
import android.car.Car;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.util.Log;
import com.lge.config.Features;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public class LgeCarService extends Service {
    private Car mCar;
    private final ServiceConnection mCarConnectionListener = new ServiceConnection() { // from class: com.lge.car.LgeCarService.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder iBinder) {
            Log.d(LgeCarLog.TAG_SERVICE, "Connected to " + name.flattenToString());
            LgeCarService.this.mILgeCarImpl.init();
            Log.i(LgeCarLog.TAG_SERVICE, "LGE Car Service started");
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            Log.d(LgeCarLog.TAG_SERVICE, "Disconnected from " + name.flattenToString());
        }
    };
    private HandlerThread mHandlerThread;
    private ILgeCarImpl mILgeCarImpl;

    @Override // android.app.Service
    public void onCreate() {
        Log.i(LgeCarLog.TAG_SERVICE, "Service onCreate");
        this.mHandlerThread = new HandlerThread("LGE-VEHICLE-EVENT");
        this.mHandlerThread.start();
        if ("Hyundai".equals(Features.LAMPAUTO_FEATURE_OEM)) {
            this.mILgeCarImpl = ILgeCarImpl.getInstance(this);
            this.mILgeCarImpl.initPluginService();
        } else {
            this.mCar = Car.createCar(this, this.mCarConnectionListener, new Handler(this.mHandlerThread.getLooper()));
            this.mILgeCarImpl = new ILgeCarImpl(this, this.mCar);
            this.mCar.connect();
        }
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        Log.i(LgeCarLog.TAG_SERVICE, "Service onDestroy");
        this.mILgeCarImpl.release();
        if (!"Hyundai".equals(Features.LAMPAUTO_FEATURE_OEM)) {
            this.mCar.disconnect();
        }
        this.mHandlerThread.quitSafely();
        try {
            this.mHandlerThread.join(1000L);
        } catch (InterruptedException e) {
            Log.e(LgeCarLog.TAG_SERVICE, "Timeout while joining for handler thread to join.");
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        return 1;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.mILgeCarImpl;
    }

    @Override // android.app.Service
    protected void dump(FileDescriptor fd, PrintWriter writer, String[] args) {
        this.mILgeCarImpl.dump(fd, writer, args);
    }
}
