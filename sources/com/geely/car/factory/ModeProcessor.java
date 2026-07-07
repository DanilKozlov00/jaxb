package com.geely.car.factory;

import android.app.ActivityManager;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.lge.car.base.LgeCarPropertyAgent;
import java.io.File;
import java.util.List;
import lge.car.property.LgeCarPropertyValue;
import vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyVehicleProperty;

/* JADX INFO: loaded from: classes.dex */
public class ModeProcessor {
    private static final String TAG = "MPAT.Mode";
    private static ModeProcessor modeProcessor;
    private boolean mbOemSwStatus = false;
    private int mRadioMode = 0;
    private Context mContext = null;
    private ActivityManager mActivityManager = null;
    private List<ActivityManager.RunningTaskInfo> taskInfo = null;
    private LgeCarPropertyAgent mPropertyAgent = null;

    private ModeProcessor() {
    }

    public static synchronized ModeProcessor getInstance() {
        if (modeProcessor == null) {
            modeProcessor = new ModeProcessor();
        }
        return modeProcessor;
    }

    public void initModeProcessor(Context context, LgeCarPropertyAgent agent) {
        this.mContext = context;
        this.mPropertyAgent = agent;
        Context context2 = this.mContext;
        Context context3 = this.mContext;
        this.mActivityManager = (ActivityManager) context2.getSystemService("activity");
        File file = new File("/etc/version.txt");
        this.mbOemSwStatus = file.exists();
    }

    public void setCurrentMode(String modeToChange) {
        String activityName;
        String packageName;
        boolean bFound;
        String packageName2 = new String("");
        String activityName2 = new String("");
        if (this.mbOemSwStatus) {
            activityName = activityName2;
            packageName = packageName2;
            bFound = false;
            for (int cnt = 0; cnt < DefLib.MODE_MATRIX_OEM.length; cnt++) {
                if (DefLib.MODE_MATRIX_OEM[cnt][0].equals(modeToChange)) {
                    packageName = DefLib.MODE_MATRIX_OEM[cnt][1];
                    activityName = DefLib.MODE_MATRIX_OEM[cnt][2];
                    Log.i(TAG, "setCurrentMode() OEM change to: " + packageName + " " + activityName);
                    bFound = true;
                }
            }
        } else {
            activityName = activityName2;
            packageName = packageName2;
            bFound = false;
            for (int cnt2 = 0; cnt2 < DefLib.MODE_MATRIX_AOSP.length; cnt2++) {
                if (DefLib.MODE_MATRIX_AOSP[cnt2][0].equals(modeToChange)) {
                    packageName = DefLib.MODE_MATRIX_AOSP[cnt2][1];
                    activityName = DefLib.MODE_MATRIX_AOSP[cnt2][2];
                    Log.i(TAG, "setCurrentMode() AOSP change to: " + packageName + " " + activityName);
                    bFound = true;
                }
            }
        }
        if (bFound) {
            startModeChange(packageName, activityName);
            giveDelay(1000);
        }
    }

    public String getCurrentMode() {
        if (getIsPacActivation()) {
            return DefLib.PAC_CAMERA_MODE;
        }
        this.taskInfo = this.mActivityManager.getRunningTasks(1);
        if (this.taskInfo.size() <= 0) {
            Log.e(TAG, "getCurrentMode() no tasks");
            return DefLib.INVALID_MODE;
        }
        ComponentName topActivity = this.taskInfo.get(0).topActivity;
        String currentPackageName = topActivity.getPackageName();
        String topRunningAvtivity = topActivity.getClassName().toString();
        Log.i(TAG, "getCurrentMode() current top package: " + currentPackageName + ", top activity: " + topRunningAvtivity);
        if (this.mbOemSwStatus) {
            for (int cnt = 0; cnt < DefLib.MODE_MATRIX_OEM.length; cnt++) {
                if (DefLib.MODE_MATRIX_OEM[cnt][2].equals(topRunningAvtivity)) {
                    String currentMode = DefLib.MODE_MATRIX_OEM[cnt][0];
                    if (currentMode.equals(DefLib.FM_RADIO_MODE)) {
                        return this.mRadioMode == 1 ? DefLib.FM_RADIO_MODE : DefLib.AM_RADIO_MODE;
                    }
                    return currentMode;
                }
            }
            return DefLib.INVALID_MODE;
        }
        for (int cnt2 = 0; cnt2 < DefLib.MODE_MATRIX_AOSP.length; cnt2++) {
            if (DefLib.MODE_MATRIX_AOSP[cnt2][2].equals(topRunningAvtivity)) {
                String currentMode2 = DefLib.MODE_MATRIX_OEM[cnt2][0];
                if (currentMode2.equals(DefLib.FM_RADIO_MODE)) {
                    return this.mRadioMode == 1 ? DefLib.FM_RADIO_MODE : DefLib.AM_RADIO_MODE;
                }
                return currentMode2;
            }
        }
        return DefLib.INVALID_MODE;
    }

    public void startModeChange(final String packageName, final String activityName) {
        new Thread(new Runnable() { // from class: com.geely.car.factory.ModeProcessor.1
            @Override // java.lang.Runnable
            public void run() {
                Looper.prepare();
                new Handler().post(new Runnable() { // from class: com.geely.car.factory.ModeProcessor.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            Intent intent = new Intent();
                            intent.setComponent(new ComponentName(packageName, activityName));
                            intent.setFlags(268435456);
                            ModeProcessor.this.mContext.startActivity(intent);
                        } catch (ActivityNotFoundException e) {
                            Log.e(ModeProcessor.TAG, "ActivityNotFoundException");
                        }
                    }
                });
                Looper.loop();
            }
        }).start();
    }

    public void waitModeChanged(final String mode) {
        new Thread(new Runnable() { // from class: com.geely.car.factory.ModeProcessor.2
            @Override // java.lang.Runnable
            public void run() {
                Looper.prepare();
                new Handler().post(new Runnable() { // from class: com.geely.car.factory.ModeProcessor.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        int cnt = 0;
                        while (!mode.equals(ModeProcessor.this.getCurrentMode())) {
                            try {
                                cnt++;
                                if (8 <= cnt) {
                                    Log.e(ModeProcessor.TAG, "waitModeChanged() activity not changed: " + mode);
                                    return;
                                }
                                ModeProcessor.this.giveDelay(DefLib.PROCESS_STATE_POLLING_TIME);
                            } catch (Exception e) {
                                Log.e(ModeProcessor.TAG, "waitModeChanged() error");
                                return;
                            }
                        }
                    }
                });
                Looper.loop();
            }
        }).start();
    }

    public boolean setParkingAssistCameraEnable(boolean bOnOff) {
        Intent appIntent;
        if (bOnOff) {
            appIntent = new Intent(DefLib.INTENT_START_PARKING_ASSIST_CAMERA);
        } else {
            appIntent = new Intent(DefLib.INTENT_STOP_PARKING_ASSIST_CAMERA);
        }
        this.mContext.sendBroadcast(appIntent);
        return true;
    }

    public boolean startCameraTestApp(int cameraMode, boolean bIsOn) {
        if (bIsOn) {
            Intent appIntent = new Intent("android.intent.action.VIEW");
            appIntent.setComponent(new ComponentName(DefLib.PAC_WAM_DRV_TEST_PACKAGE_NAME, DefLib.PAC_WAM_DRV_TEST_ACTIVITY_NAME));
            appIntent.setFlags(268435456);
            this.mContext.startActivity(appIntent);
            giveDelay(1000);
            if (cameraMode == 1) {
                sendIntent(DefLib.ACTION_CAMERA_PAC_MODE, 1);
            } else if (cameraMode == 3) {
                sendIntent(DefLib.ACTION_CAMERA_DVR_MODE, 1);
            } else {
                Log.e(TAG, "startCameraTestApp() not defined cameraMode - " + Integer.toString(cameraMode));
            }
        } else {
            if (cameraMode == 1) {
                sendIntent(DefLib.ACTION_CAMERA_PAC_MODE, 0);
            } else if (cameraMode == 3) {
                sendIntent(DefLib.ACTION_CAMERA_DVR_MODE, 0);
            } else {
                Log.e(TAG, "startCameraTestApp() not defined cameraMode - " + Integer.toString(cameraMode));
            }
            giveDelay(1000);
            setCurrentMode(DefLib.HOME_MODE);
        }
        return true;
    }

    public boolean getIsPacActivation() {
        if (this.mPropertyAgent == null) {
            return false;
        }
        LgeCarPropertyValue prop = this.mPropertyAgent.getProperty(GeelyVehicleProperty.PA_PAC_Activation, 0);
        byte[] pacActiveVal = (byte[]) prop.getValue();
        return (pacActiveVal[3] & 255) == 1;
    }

    public int getPacCameraType() {
        if (this.mPropertyAgent == null) {
            return 0;
        }
        LgeCarPropertyValue prop = this.mPropertyAgent.getProperty(GeelyVehicleProperty.PA_PAC_CameraType, 0);
        byte[] pacCameraTypeVal = (byte[]) prop.getValue();
        return pacCameraTypeVal[3] & 255;
    }

    public void setRadioMode(int mode) {
        this.mRadioMode = mode;
    }

    public int getRadioMode() {
        return this.mRadioMode;
    }

    public void giveDelay(int delayTimeMilliSecond) {
        try {
            Thread.sleep(delayTimeMilliSecond);
        } catch (InterruptedException e) {
            Log.e(TAG, "");
        }
    }

    public void sendIntent(String action, int arg) {
        Intent sendIntent = new Intent(action);
        sendIntent.putExtra("intVariableName", arg);
        if (this.mContext != null) {
            this.mContext.sendBroadcast(sendIntent);
        }
    }
}
