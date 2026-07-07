package ecarx.os;

import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class VehicleConfig {
    public static final int AIR_CONDITIONER_AREA_DEFAULT = 1;
    public static final int AIR_CONDITIONER_DUAL_AREA = 1;
    public static final int AIR_CONDITIONER_SINGLE_AREA = 0;
    public static final int CAMERA_DATA_TYPE_CVBS = 1;
    public static final int CAMERA_DATA_TYPE_MIPI = 2;
    public static final int CAMERA_TYPE_360_HD = 3;
    public static final int CAMERA_TYPE_360_NORMAL = 2;
    public static final int CAMERA_TYPE_DEFAULT = 3;
    public static final int CAMERA_TYPE_REAR = 1;
    private static final int CIS_VEHI_CMD_ID_GET_CONFIG = 5;
    public static final int FEATURE_AVM = 2;
    public static final int FEATURE_BCM = 3;
    public static final int FEATURE_DVR = 1;
    public static final int FEATURE_NO_SUPPORT = 0;
    public static final int FEATURE_SUPPORT = 1;
    public static final String KEY_VEHICLE_CONFIG_AIR_CONDITIONER_TYPE = "sys.vehicle_cfg.air_Conditioner";
    public static final String KEY_VEHICLE_CONFIG_TRANMISSION_TYPE = "sys.vehicle_cfg.transmission_t";
    public static final String PROP_VEHICLE_TYPE_STR = "persist.sys.vehi.config";
    private static final int SYS_NODE_CMD_VEHICLE_CONFIG = 20;
    private static final String TAG = "VehicleConfig";
    public static final int VEHICLE_CONFIG_AIR_CONDITIONER_TYPE_ATC = 0;
    public static final int VEHICLE_CONFIG_AIR_CONDITIONER_TYPE_ETC = 1;
    public static final int VEHICLE_CONFIG_AIR_CONDITIONER_TYPE_MTC = 2;
    public static final int VEHICLE_CONFIG_AIR_CONDITIONER_TYPE_UNKNOWN = -1;
    private static final String VEHICLE_CONFIG_AVM = "ro.config.avm";
    private static final String VEHICLE_CONFIG_BCM = "ro.config.bcm";
    private static final String VEHICLE_CONFIG_DVR = "ro.config.dvr";
    public static final int VEHICLE_CONFIG_TRANSMISSION_TYPE_AMT = 2;
    public static final int VEHICLE_CONFIG_TRANSMISSION_TYPE_AT = 0;
    public static final int VEHICLE_CONFIG_TRANSMISSION_TYPE_MT = 1;
    public static final int VEHICLE_CONFIG_TRANSMISSION_TYPE_UNKNOWN = -1;

    /* JADX WARN: Removed duplicated region for block: B:31:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String getTransmissionTypeStr() throws java.lang.Throwable {
        /*
            r3 = 0
            java.lang.String r0 = "sys.vehicle_cfg.transmission_t"
            java.lang.String r0 = ecarx.os.SystemProperties.get(r0)
            if (r0 == 0) goto L10
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L54
        L10:
            r1 = 8
            byte[] r1 = new byte[r1]
            ecarx.os.DeviceOperator r2 = new ecarx.os.DeviceOperator     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L87
            r4 = 4
            r5 = 118(0x76, float:1.65E-43)
            r2.<init>(r4, r5)     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L87
            r2.open()     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L91
            r4 = 5
            int r4 = r2.control(r4, r1)     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L91
            if (r4 < 0) goto L2d
            r4 = 5
            r1 = r1[r4]     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L91
            switch(r1) {
                case 0: goto L55;
                case 1: goto L59;
                case 2: goto L5d;
                default: goto L2c;
            }     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L91
        L2c:
            r0 = r3
        L2d:
            java.lang.String r1 = "VehicleConfig"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L91
            r3.<init>()     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L91
            java.lang.String r4 = "getTransmissionTypeStr : "
            java.lang.StringBuilder r3 = r3.append(r4)     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L91
            java.lang.StringBuilder r3 = r3.append(r0)     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L91
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L91
            android.util.Log.d(r1, r3)     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L91
            if (r0 == 0) goto L4f
            java.lang.String r1 = "sys.vehicle_cfg.transmission_t"
            ecarx.os.SystemProperties.set(r1, r0)     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L91
        L4f:
            if (r2 == 0) goto L54
            r2.close()
        L54:
            return r0
        L55:
            java.lang.String r0 = "AT"
            goto L2d
        L59:
            java.lang.String r0 = "MT"
            goto L2d
        L5d:
            java.lang.String r0 = "AMT"
            goto L2d
        L61:
            r1 = move-exception
            r2 = r3
        L63:
            java.lang.String r3 = "VehicleConfig"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8f
            r4.<init>()     // Catch: java.lang.Throwable -> L8f
            java.lang.String r5 = "getTransmissionTypeStr error : "
            java.lang.StringBuilder r4 = r4.append(r5)     // Catch: java.lang.Throwable -> L8f
            java.lang.String r1 = r1.getMessage()     // Catch: java.lang.Throwable -> L8f
            java.lang.StringBuilder r1 = r4.append(r1)     // Catch: java.lang.Throwable -> L8f
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L8f
            android.util.Log.d(r3, r1)     // Catch: java.lang.Throwable -> L8f
            if (r2 == 0) goto L54
            r2.close()
            goto L54
        L87:
            r0 = move-exception
            r2 = r3
        L89:
            if (r2 == 0) goto L8e
            r2.close()
        L8e:
            throw r0
        L8f:
            r0 = move-exception
            goto L89
        L91:
            r1 = move-exception
            goto L63
        */
        throw new UnsupportedOperationException("Method not decompiled: ecarx.os.VehicleConfig.getTransmissionTypeStr():java.lang.String");
    }

    public static int getAirConditionerTypeStr() {
        return -1;
    }

    public static final String toStringAirConditionerArea(int i) {
        switch (i) {
            case 0:
                return "SINGLE_AREA";
            case 1:
                return "DUAL_AREA";
            default:
                return "toStringAirConditionerArea - " + String.valueOf(i);
        }
    }

    public static int getAirConditionerArea() {
        String[] strArrSplit;
        String str = SystemProperties.get(PROP_VEHICLE_TYPE_STR);
        try {
            if (TextUtils.isEmpty(str) || (strArrSplit = str.split("\\|")) == null || strArrSplit.length <= 4) {
                return 1;
            }
            int iIntValue = !TextUtils.isEmpty(strArrSplit[2]) ? Integer.decode(strArrSplit[2]).intValue() : 1;
            if (iIntValue == 0 || 1 == iIntValue) {
                return iIntValue;
            }
            return 1;
        } catch (Exception e) {
            Log.i(TAG, "getAirConditionerArea error : " + e.getMessage());
            return 1;
        }
    }

    public static final String toStringCameraType(int i) {
        switch (i) {
            case 1:
                return "CAMERA_TYPE_REAR";
            case 2:
                return "CAMERA_TYPE_360_NORMAL";
            case 3:
                return "CAMERA_TYPE_360_HD";
            default:
                return "toStringCameraType - " + String.valueOf(i);
        }
    }

    public static int getCameraType() {
        String[] strArrSplit;
        int i;
        String str = SystemProperties.get(PROP_VEHICLE_TYPE_STR);
        try {
            if (TextUtils.isEmpty(str) || (strArrSplit = str.split("\\|")) == null || strArrSplit.length <= 4) {
                return 3;
            }
            if (TextUtils.isEmpty(strArrSplit[1])) {
                i = 3;
            } else {
                i = ((Integer.decode(strArrSplit[1]).intValue() & 2) >> 1) == 1 ? 3 : 1;
            }
            if (1 == i || 2 == i || 1 == i) {
                return i;
            }
            return 3;
        } catch (Exception e) {
            Log.i(TAG, "getCameraType error : " + e.getMessage());
            return 3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int getCameraDataType() {
        /*
            r2 = 2
            r0 = 1
            java.lang.String r1 = "persist.sys.vehi.config"
            java.lang.String r1 = ecarx.os.SystemProperties.get(r1)
            boolean r3 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> L3c
            if (r3 != 0) goto L3b
            java.lang.String r3 = "\\|"
            java.lang.String[] r1 = r1.split(r3)     // Catch: java.lang.Exception -> L3c
            if (r1 == 0) goto L3b
            int r3 = r1.length     // Catch: java.lang.Exception -> L3c
            r4 = 4
            if (r3 <= r4) goto L3b
            r3 = 1
            r3 = r1[r3]     // Catch: java.lang.Exception -> L3c
            boolean r3 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Exception -> L3c
            if (r3 != 0) goto L5e
            r3 = 1
            r1 = r1[r3]     // Catch: java.lang.Exception -> L3c
            java.lang.Integer r1 = java.lang.Integer.decode(r1)     // Catch: java.lang.Exception -> L3c
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L3c
            r1 = r1 & 2
            int r1 = r1 >> 1
            if (r1 != r0) goto L5e
            r1 = r2
        L37:
            if (r0 == r1) goto L5c
            if (r2 == r1) goto L5c
        L3b:
            return r0
        L3c:
            r1 = move-exception
            java.lang.String r2 = "VehicleConfig"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "getCameraDataType error : "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r1 = r1.getMessage()
            java.lang.StringBuilder r1 = r3.append(r1)
            java.lang.String r1 = r1.toString()
            android.util.Log.i(r2, r1)
            goto L3b
        L5c:
            r0 = r1
            goto L3b
        L5e:
            r1 = r0
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: ecarx.os.VehicleConfig.getCameraDataType():int");
    }

    public static int getFeatureSupport(int i) {
        switch (i) {
            case 1:
                return SystemProperties.getInt(VEHICLE_CONFIG_DVR, 1);
            case 2:
                return SystemProperties.getInt(VEHICLE_CONFIG_AVM, 0);
            case 3:
                return SystemProperties.getInt(VEHICLE_CONFIG_BCM, 1);
            default:
                return 0;
        }
    }
}
