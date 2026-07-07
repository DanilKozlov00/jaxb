package com.geely.car.power;

import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.util.Slog;
import android.view.IWindowManager;
import com.google.protobuf.InvalidProtocolBufferException;
import com.lge.car.Manifest;
import com.lge.car.base.LgeCarPropertyAgent;
import com.lge.car.base.LgeCarServiceBase;
import com.lge.car.base.LgeCarServiceHelper;
import geely.car.power.IGeelyCarPower;
import java.io.PrintWriter;
import java.util.List;
import lge.car.property.ILgeCarPropertyEventListener;
import lge.car.property.LgeCarPropertyConfig;
import lge.car.property.LgeCarPropertyEvent;
import lge.car.property.LgeCarPropertyValue;
import vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto;
import vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyVehicleProperty;

/* JADX INFO: loaded from: classes.dex */
public class GeelyCarPowerService extends IGeelyCarPower.Stub implements LgeCarServiceBase {
    private static final int MSG_CHANGE_BRIGHTNESS = 0;
    private static final int MSG_IM_MODE_CHANGE = 2;
    private static final int MSG_RESTORE_BRIGHTNESS = 1;
    private static final String TAG = "GeelyCarPowerService";
    private final Context mContext;
    private PowerHandler mHandler;
    private LgeCarPropertyAgent mPropertyAgent;
    private List<LgeCarPropertyConfig> mPropertyList;
    private ILgeCarPropertyEventListener mPropertyListEventListener;
    private int mBrightnessLevelTemporary = -1;
    private IBinder mBrightnessRequestToken = null;
    private int mDaymodeSetting = -1;
    private int mDaymodeBrightness = -1;
    private int mDaymodeSync = -1;
    private final Object mLock = new Object();
    private IWindowManager mWindowManager = null;
    private IBinder.DeathRecipient mDeathRecipient = new IBinder.DeathRecipient() { // from class: com.geely.car.power.-$$Lambda$GeelyCarPowerService$Y4SEmUAvrIG5tBu8d8PqYNhMFRc
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            GeelyCarPowerService.lambda$new$0(this.f$0);
        }
    };
    private final ILgeCarPropertyEventListener mPropertyEventListener = new ILgeCarPropertyEventListener.Stub() { // from class: com.geely.car.power.GeelyCarPowerService.1
        public void onEvent(LgeCarPropertyEvent event) {
            switch (event.getEventType()) {
                case 0:
                    LgeCarPropertyValue value = event.getLgeCarPropertyValue();
                    Slog.d(GeelyCarPowerService.TAG, "onEvent propId : " + value.getPropertyId() + ", value : " + value.getValue());
                    if (value.getPropertyId() == 561005316) {
                        try {
                            GeelyProto.PublicAttrValue paValue = GeelyProto.PublicAttrValue.parseFrom((byte[]) value.getValue());
                            int format = paValue.getFormat();
                            int status = paValue.getStatus();
                            Slog.d(GeelyCarPowerService.TAG, "format:" + format + ", status:" + status);
                            if (format == 0) {
                                if (status == 1) {
                                    GeelyCarPowerService.this.sendEventShutDownPopup(1);
                                } else if (status == 0) {
                                    GeelyCarPowerService.this.sendEventShutDownPopup(0);
                                }
                            } else if (format == 1) {
                                if (status == 1) {
                                    GeelyCarPowerService.this.sendEventLowBattery(1);
                                } else if (status == 0) {
                                    GeelyCarPowerService.this.sendEventLowBattery(0);
                                }
                            }
                            return;
                        } catch (InvalidProtocolBufferException e) {
                            Slog.e(GeelyCarPowerService.TAG, "err1: ", e);
                            return;
                        } catch (Exception e2) {
                            Slog.e(GeelyCarPowerService.TAG, "err2: ", e2);
                            return;
                        }
                    }
                    if (value.getPropertyId() == 557859585) {
                        int im_mode = ((Integer) value.getValue()).intValue();
                        Slog.d(GeelyCarPowerService.TAG, "im_mode=" + im_mode);
                        GeelyCarPowerService.this.mHandler.obtainMessage(2, im_mode, 0).sendToTarget();
                        return;
                    }
                    return;
                case 1:
                    Slog.d(GeelyCarPowerService.TAG, "onErrorEvent" + event);
                    return;
                default:
                    throw new IllegalArgumentException();
            }
        }
    };

    public static /* synthetic */ void lambda$new$0(GeelyCarPowerService geelyCarPowerService) {
        synchronized (geelyCarPowerService.mLock) {
            Slog.w(TAG, "brightnes requestor has died");
            geelyCarPowerService.mBrightnessRequestToken = null;
            geelyCarPowerService.mBrightnessLevelTemporary = -1;
            geelyCarPowerService.mHandler.obtainMessage(1, geelyCarPowerService.mDaymodeBrightness, 0).sendToTarget();
        }
    }

    public GeelyCarPowerService(Context context) {
        Slog.d(TAG, "Called constructor");
        this.mContext = context;
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void init() {
        Slog.d(TAG, "Called init");
        Slog.d(TAG, this.mContext.getString(R.string.geely_car_power_test));
        HandlerThread thread = new HandlerThread(TAG);
        thread.start();
        this.mHandler = new PowerHandler(thread.getLooper());
        try {
            IBinder b = ServiceManager.getServiceOrThrow("window");
            this.mWindowManager = IWindowManager.Stub.asInterface(b);
        } catch (ServiceManager.ServiceNotFoundException | SecurityException e) {
            Slog.e(TAG, "Failed to get window manager", e);
        }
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
        this.mPropertyAgent.registerListener(GeelyVehicleProperty.Shutdown_Popup, 0.0f, this.mPropertyEventListener);
        this.mPropertyAgent.registerListener(GeelyVehicleProperty.IM_Mode, 0.0f, this.mPropertyEventListener);
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getServiceName() {
        return "power";
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getServicePermission() {
        return Manifest.permission.POWER;
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void dump(PrintWriter pw) {
        synchronized (this.mLock) {
            dumpInternalLocked(pw);
        }
    }

    private void dumpInternalLocked(PrintWriter pw) {
        pw.println(TAG);
        pw.println("  mDaymodeBrightness=" + this.mDaymodeBrightness);
        pw.println("  mBrightnessLevelTemporary=" + this.mBrightnessLevelTemporary);
    }

    public void acquireBrightness(int brightness, IBinder token) {
        int uid = Binder.getCallingUid();
        int pid = Binder.getCallingPid();
        long ident = Binder.clearCallingIdentity();
        Slog.d(TAG, "acquireBrightness brightness=" + brightness + " from uid=" + uid + ", pid=" + pid);
        if (!isValidBrightness(brightness)) {
            throw new IllegalArgumentException("Invalid brghtness level=" + brightness);
        }
        try {
            synchronized (this.mLock) {
                acquireBrightnessLocked(brightness, token);
            }
        } finally {
            Binder.restoreCallingIdentity(ident);
        }
    }

    public void releaseBrightness(IBinder token) {
        int uid = Binder.getCallingUid();
        int pid = Binder.getCallingPid();
        long ident = Binder.clearCallingIdentity();
        Slog.d(TAG, "releaseBrightness from uid=" + uid + ", pid=" + pid);
        try {
            synchronized (this.mLock) {
                releaseBrightnessLocked(token);
            }
        } finally {
            Binder.restoreCallingIdentity(ident);
        }
    }

    private boolean isValidBrightness(int brightness) {
        if (brightness < 0 || brightness > 15) {
            return false;
        }
        return true;
    }

    private void acquireBrightnessLocked(int brightness, IBinder token) {
        if (this.mBrightnessRequestToken != null) {
            Slog.w(TAG, "Nested brightness request is not supported, previous one is removed");
            this.mBrightnessRequestToken.unlinkToDeath(this.mDeathRecipient, 0);
            this.mBrightnessRequestToken = null;
            this.mBrightnessLevelTemporary = -1;
        }
        boolean success = false;
        try {
            token.linkToDeath(this.mDeathRecipient, 0);
            success = true;
        } catch (RemoteException e) {
            Slog.e(TAG, "requestor suddenly died while linking death recipient");
        }
        if (success) {
            this.mBrightnessRequestToken = token;
            this.mBrightnessLevelTemporary = brightness;
            this.mHandler.obtainMessage(0, brightness, 0).sendToTarget();
        }
    }

    private void releaseBrightnessLocked(IBinder token) {
        if (this.mBrightnessRequestToken == null) {
            Slog.w(TAG, "there's no request, something goes wrong");
            return;
        }
        this.mBrightnessRequestToken.unlinkToDeath(this.mDeathRecipient, 0);
        this.mBrightnessRequestToken = null;
        this.mBrightnessLevelTemporary = -1;
        this.mHandler.obtainMessage(1, this.mDaymodeBrightness, 0).sendToTarget();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleBrightnessChanged(int brightness) {
        Slog.d(TAG, "handleBrightnessChanged brightness=" + brightness);
        getDaymodeSync();
        getDaymodeSetting();
        getDaymodeBrightness();
        this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.CB_IL_DayModeBrightnessTemp, 0, Integer.valueOf(brightness)));
    }

    private void getDaymodeSetting() {
        LgeCarPropertyValue val = this.mPropertyAgent.getProperty(GeelyVehicleProperty.PA_IL_DaymodeSetting, 0);
        try {
            GeelyProto.PublicAttrValue paValue = GeelyProto.PublicAttrValue.parseFrom((byte[]) val.getValue());
            GeelyProto.Availability avail = paValue.getAvailability();
            this.mDaymodeSetting = paValue.getInt32Data();
            Slog.d(TAG, "avail: " + avail + ", mDaymodeSetting: " + this.mDaymodeSetting);
        } catch (InvalidProtocolBufferException e) {
            Slog.e(TAG, "err1: ", e);
        } catch (Exception e2) {
            Slog.e(TAG, "err2: ", e2);
        }
    }

    private void getDaymodeBrightness() {
        LgeCarPropertyValue val = this.mPropertyAgent.getProperty(GeelyVehicleProperty.PA_IL_DayModeBrightness, 0);
        try {
            GeelyProto.PublicAttrValue paValue = GeelyProto.PublicAttrValue.parseFrom((byte[]) val.getValue());
            GeelyProto.Availability avail = paValue.getAvailability();
            this.mDaymodeBrightness = paValue.getInt32Data();
            Slog.d(TAG, "avail: " + avail + ", mDaymodeBrightness: " + this.mDaymodeBrightness);
        } catch (InvalidProtocolBufferException e) {
            Slog.e(TAG, "err1: ", e);
        } catch (Exception e2) {
            Slog.e(TAG, "err2: ", e2);
        }
    }

    private void getDaymodeSync() {
        LgeCarPropertyValue val = this.mPropertyAgent.getProperty(GeelyVehicleProperty.PA_IL_DayModeSync, 0);
        try {
            GeelyProto.PublicAttrValue paValue = GeelyProto.PublicAttrValue.parseFrom((byte[]) val.getValue());
            GeelyProto.Availability avail = paValue.getAvailability();
            this.mDaymodeSync = paValue.getInt32Data();
            Slog.d(TAG, "avail: " + avail + ", mDaymodeSync: " + this.mDaymodeSync);
        } catch (InvalidProtocolBufferException e) {
            Slog.e(TAG, "err1: ", e);
        } catch (Exception e2) {
            Slog.e(TAG, "err2: ", e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleBrightnessRestored(int brightness) {
        Slog.d(TAG, "handleBrightnessRestored brightness=" + brightness);
        this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.CB_IL_DayModeBrightnessRestore, 0, new Integer[]{Integer.valueOf(this.mDaymodeBrightness), Integer.valueOf(this.mDaymodeSetting), Integer.valueOf(this.mDaymodeSync)}));
        this.mDaymodeBrightness = -1;
        this.mDaymodeSetting = -1;
        this.mDaymodeSync = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleImModeChange(int im_mode) {
        Slog.d(TAG, "handleImModeChange im_mode=" + im_mode);
        if (im_mode == 0) {
            try {
                this.mWindowManager.setEventDispatching(false);
                return;
            } catch (RemoteException | SecurityException e) {
                Slog.e(TAG, "failed to set event dispatching", e);
                return;
            }
        }
        try {
            this.mWindowManager.setEventDispatching(true);
        } catch (RemoteException | SecurityException e2) {
            Slog.e(TAG, "failed to set event dispatching", e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class PowerHandler extends Handler {
        public PowerHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 0:
                    int brightness = msg.arg1;
                    GeelyCarPowerService.this.handleBrightnessChanged(brightness);
                    break;
                case 1:
                    int brightness2 = msg.arg1;
                    GeelyCarPowerService.this.handleBrightnessRestored(brightness2);
                    break;
                case 2:
                    int im_mode = msg.arg1;
                    GeelyCarPowerService.this.handleImModeChange(im_mode);
                    break;
                default:
                    Slog.w(GeelyCarPowerService.TAG, "Unknown message=" + msg.what);
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendEventLowBattery(int show) {
        Intent ecarxIntent = new Intent("com.ecarx.power.broadcast.action.POWER_LOW_BATTERY");
        ecarxIntent.putExtra("show", show);
        this.mContext.sendBroadcast(ecarxIntent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendEventShutDownPopup(int show) {
        Intent ecarxIntent = new Intent("com.ecarx.power.broadcast.action.POWER_SHUT_DOWN_POP");
        ecarxIntent.putExtra("show", show);
        this.mContext.sendBroadcast(ecarxIntent);
    }
}
