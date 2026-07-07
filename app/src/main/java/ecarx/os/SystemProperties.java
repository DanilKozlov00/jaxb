package ecarx.os;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import ecarx.app.TBoxManager;
import java.io.UnsupportedEncodingException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class SystemProperties {
    public static final int BTAD = 4;
    public static final int CIS_VEHI_CMD_ID_GET_CONFIG = 5;
    public static final int CIS_VEHI_CMD_ID_GET_VIN = 7;
    public static final int CIS_VEHI_CMD_ID_SET_CONFIG = 6;
    public static final int CIS_VEHI_CMD_ID_SET_VIN = 8;
    private static final int CORE_HARDWARE = 3;
    private static final int CORE_SOFTWARE = 7;
    private static final int CORE_SOFTWARE_DATE = 11;
    public static final int DEVICE_SYS_NODE = 7;
    public static final int HARDWARD_TYPE_OVERALL = 1;
    public static final int HARDWARD_TYPE_UNKNOWN = 0;
    private static final int IHUID_DATA = 13;
    private static String INVALID_FF = null;
    public static final String KEY_VEHICLE_TYPE = "ro.vehi.type";
    private static final int MAIN_BOARD_HARDWARE = 1;
    private static final int MCU_SOFTWARE = 5;
    private static final int MCU_SOFTWARE_DATE = 9;
    private static final String NL_3AM = "NL-3AM";
    private static final String NL_3AS = "NL-3AS";
    private static final String PRODUCT = "ro.build.product";
    private static final String PROJECT_XE1109M = "xe1109m";
    private static final String PROJECT_XE1109S = "xe1109s";
    public static final String SYS_PROP_IHUID = "persist.sys.ihuid";
    public static final String SYS_PROP_IHU_HW_VERSION = "sys.ihu.hardware";
    public static final String SYS_PROP_MCU_SW_VERSION = "sys.mcu.software";
    public static final String SYS_PROP_MCU_VEHICLE_TYPE = "sys.mcu.vehicle.type";
    public static final String SYS_PROP_TBOX_HW_VERSION = "sys.tbox.hardware";
    public static final String SYS_PROP_TBOX_ICCID = "sys.tbox.iccid";
    public static final String SYS_PROP_TBOX_ID = "sys.tbox.id";
    public static final String SYS_PROP_TBOX_IMEI = "sys.tbox.imei";
    public static final String SYS_PROP_TBOX_IMSI = "sys.tbox.imsi";
    public static final String SYS_PROP_TBOX_MCU_VERSION = "sys.tbox.software.mcu";
    public static final String SYS_PROP_TBOX_MPU_VERSION = "sys.tbox.software.mpu";
    public static final String SYS_PROP_TBOX_SIM = "sys.tbox.sim";
    public static final String SYS_PROP_TBOX_SUPPLIERID = "sys.tbox.supplierID";
    public static final String SYS_PROP_UUID = "persist.sys.uuid";
    public static final String SYS_PROP_VIN = "persist.sys.vin";
    public static final String SYS_PROP_XDSN = "persist.sys.xdsn";
    private static final String TAG = "ECarXSystemProperties";
    private static final int TBOX_HARDWARE = 2;
    private static final int TBOX_SOFTWARE = 6;
    private static final int TBOX_SOFTWARE_DATE = 10;
    private static final int TFT_HARDWARE = 4;
    private static final int TFT_SOFTWARE = 8;
    private static final int TFT_SOFTWARE_DATE = 12;
    public static final int VCONFIG = 25;
    private static final int VEHICLE_TYPE_DATA = 16;
    public static final int VEHICLE_TYPE_GEELY_NL3A = 1;
    public static final int VEHICLE_TYPE_UNKNOWN = 0;
    public static final int WIFIAD = 3;
    private static final int WIFI_MAC_DATA = 14;
    private static final int XDSN_DATA = 15;

    private static native String ioctl_return_string(int i, int i2, int i3);

    public static native int ioctl_setArray(int i, int i2, byte[] bArr);

    private static native String native_nvramread(int i);

    private static native int native_nvramwrite(String str, int i);

    private static boolean readFromSip() {
        return getInt("sys.property.read.sip", 0) == 1;
    }

    public static boolean inConfigWriteMode() {
        return getInt("sys.property.config.mode", 0) == 1;
    }

    private static String getStrTrim(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str.trim();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String getVIN() throws java.lang.Throwable {
        /*
            r1 = 0
            boolean r0 = readFromSip()
            if (r0 == 0) goto L52
            r0 = r1
        L8:
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto L14
            boolean r2 = validatePropFF(r0)
            if (r2 != 0) goto L4d
        L14:
            ecarx.os.DeviceOperator r3 = new ecarx.os.DeviceOperator     // Catch: java.lang.Exception -> L5a java.lang.Throwable -> L80
            r2 = 4
            r4 = 118(0x76, float:1.65E-43)
            r3.<init>(r2, r4)     // Catch: java.lang.Exception -> L5a java.lang.Throwable -> L80
            r3.open()     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8a
            r1 = 7
            java.lang.String r0 = r3.control(r1)     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8a
            java.lang.String r1 = "ECarXSystemProperties"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8a
            r2.<init>()     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8a
            java.lang.String r4 = "getVIN vin : "
            java.lang.StringBuilder r2 = r2.append(r4)     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8a
            java.lang.StringBuilder r2 = r2.append(r0)     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8a
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8a
            android.util.Log.d(r1, r2)     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8a
            java.lang.String r1 = "persist.sys.vin"
            java.lang.String r2 = getStrTrim(r0)     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8a
            set(r1, r2)     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8a
            if (r3 == 0) goto L4d
            r3.close()
        L4d:
            java.lang.String r0 = getStrTrim(r0)
            return r0
        L52:
            java.lang.String r0 = "persist.sys.vin"
            java.lang.String r0 = get(r0)
            goto L8
        L5a:
            r2 = move-exception
            r3 = r1
        L5c:
            java.lang.String r1 = "ECarXSystemProperties"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L88
            r4.<init>()     // Catch: java.lang.Throwable -> L88
            java.lang.String r5 = "getVIN error : "
            java.lang.StringBuilder r4 = r4.append(r5)     // Catch: java.lang.Throwable -> L88
            java.lang.String r2 = r2.getMessage()     // Catch: java.lang.Throwable -> L88
            java.lang.StringBuilder r2 = r4.append(r2)     // Catch: java.lang.Throwable -> L88
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L88
            android.util.Log.d(r1, r2)     // Catch: java.lang.Throwable -> L88
            if (r3 == 0) goto L4d
            r3.close()
            goto L4d
        L80:
            r0 = move-exception
            r3 = r1
        L82:
            if (r3 == 0) goto L87
            r3.close()
        L87:
            throw r0
        L88:
            r0 = move-exception
            goto L82
        L8a:
            r1 = move-exception
            r2 = r1
            goto L5c
        */
        throw new UnsupportedOperationException("Method not decompiled: ecarx.os.SystemProperties.getVIN():java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean setVINCode(java.lang.String r6) throws java.lang.Throwable {
        /*
            r0 = 0
            boolean r1 = inConfigWriteMode()
            if (r1 != 0) goto L8
        L7:
            return r0
        L8:
            boolean r1 = android.text.TextUtils.isEmpty(r6)
            if (r1 != 0) goto L7
            int r1 = r6.length()
            r2 = 17
            if (r1 != r2) goto L7
            r3 = 0
            ecarx.os.DeviceOperator r2 = new ecarx.os.DeviceOperator     // Catch: java.lang.Exception -> L5e java.lang.Throwable -> L84
            r1 = 4
            r4 = 118(0x76, float:1.65E-43)
            r2.<init>(r1, r4)     // Catch: java.lang.Exception -> L5e java.lang.Throwable -> L84
            r2.open()     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L8e
            r1 = 8
            java.lang.String r3 = r6.trim()     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L8e
            byte[] r3 = r3.getBytes()     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L8e
            int r1 = r2.control(r1, r3)     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L8e
            java.lang.String r3 = "ECarXSystemProperties"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L8e
            r4.<init>()     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L8e
            java.lang.String r5 = "set vin : "
            java.lang.StringBuilder r4 = r4.append(r5)     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L8e
            java.lang.StringBuilder r4 = r4.append(r6)     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L8e
            java.lang.String r5 = " return ret = "
            java.lang.StringBuilder r4 = r4.append(r5)     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L8e
            java.lang.StringBuilder r4 = r4.append(r1)     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L8e
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L8e
            android.util.Log.d(r3, r4)     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L8e
            if (r1 != 0) goto L58
            r0 = 1
        L58:
            if (r2 == 0) goto L7
            r2.close()
            goto L7
        L5e:
            r1 = move-exception
            r2 = r3
        L60:
            java.lang.String r3 = "ECarXSystemProperties"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8c
            r4.<init>()     // Catch: java.lang.Throwable -> L8c
            java.lang.String r5 = "setVINCode error : "
            java.lang.StringBuilder r4 = r4.append(r5)     // Catch: java.lang.Throwable -> L8c
            java.lang.String r1 = r1.getMessage()     // Catch: java.lang.Throwable -> L8c
            java.lang.StringBuilder r1 = r4.append(r1)     // Catch: java.lang.Throwable -> L8c
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L8c
            android.util.Log.d(r3, r1)     // Catch: java.lang.Throwable -> L8c
            if (r2 == 0) goto L7
            r2.close()
            goto L7
        L84:
            r0 = move-exception
            r2 = r3
        L86:
            if (r2 == 0) goto L8b
            r2.close()
        L8b:
            throw r0
        L8c:
            r0 = move-exception
            goto L86
        L8e:
            r1 = move-exception
            goto L60
        */
        throw new UnsupportedOperationException("Method not decompiled: ecarx.os.SystemProperties.setVINCode(java.lang.String):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String getVConfig() throws java.lang.Throwable {
        /*
            r1 = 0
            boolean r0 = readFromSip()
            if (r0 == 0) goto L2a
            r0 = r1
        L8:
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 == 0) goto L74
            ecarx.os.DeviceOperator r3 = new ecarx.os.DeviceOperator     // Catch: java.lang.Exception -> L79 java.lang.Throwable -> L9f
            r2 = 4
            r4 = 118(0x76, float:1.65E-43)
            r3.<init>(r2, r4)     // Catch: java.lang.Exception -> L79 java.lang.Throwable -> L9f
            r3.open()     // Catch: java.lang.Throwable -> La7 java.lang.Exception -> La9
            r1 = 32
            byte[] r4 = new byte[r1]     // Catch: java.lang.Throwable -> La7 java.lang.Exception -> La9
            r1 = 5
            int r1 = r3.control(r1, r4)     // Catch: java.lang.Throwable -> La7 java.lang.Exception -> La9
            if (r1 >= 0) goto L32
            if (r3 == 0) goto L29
            r3.close()
        L29:
            return r0
        L2a:
            java.lang.String r0 = "persist.sys.vehi.config"
            java.lang.String r0 = get(r0)
            goto L8
        L32:
            java.lang.String r1 = ""
            r2 = 0
        L36:
            r5 = 8
            if (r2 >= r5) goto L64
            r5 = r4[r2]     // Catch: java.lang.Throwable -> La7 java.lang.Exception -> La9
            r5 = r5 & 255(0xff, float:3.57E-43)
            java.lang.String r5 = java.lang.Integer.toHexString(r5)     // Catch: java.lang.Throwable -> La7 java.lang.Exception -> La9
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La7 java.lang.Exception -> La9
            r6.<init>()     // Catch: java.lang.Throwable -> La7 java.lang.Exception -> La9
            java.lang.StringBuilder r1 = r6.append(r1)     // Catch: java.lang.Throwable -> La7 java.lang.Exception -> La9
            java.lang.String r6 = "0X"
            java.lang.StringBuilder r1 = r1.append(r6)     // Catch: java.lang.Throwable -> La7 java.lang.Exception -> La9
            java.lang.StringBuilder r1 = r1.append(r5)     // Catch: java.lang.Throwable -> La7 java.lang.Exception -> La9
            java.lang.String r5 = "|"
            java.lang.StringBuilder r1 = r1.append(r5)     // Catch: java.lang.Throwable -> La7 java.lang.Exception -> La9
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> La7 java.lang.Exception -> La9
            int r2 = r2 + 1
            goto L36
        L64:
            java.lang.String r0 = "persist.sys.vehi.config"
            java.lang.String r2 = getStrTrim(r1)     // Catch: java.lang.Throwable -> La7 java.lang.Exception -> Lac
            set(r0, r2)     // Catch: java.lang.Throwable -> La7 java.lang.Exception -> Lac
            if (r3 == 0) goto Laf
            r3.close()
            r0 = r1
        L74:
            java.lang.String r0 = getStrTrim(r0)
            goto L29
        L79:
            r2 = move-exception
            r3 = r1
        L7b:
            java.lang.String r1 = "ECarXSystemProperties"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La7
            r4.<init>()     // Catch: java.lang.Throwable -> La7
            java.lang.String r5 = "getVConfig error : "
            java.lang.StringBuilder r4 = r4.append(r5)     // Catch: java.lang.Throwable -> La7
            java.lang.String r2 = r2.getMessage()     // Catch: java.lang.Throwable -> La7
            java.lang.StringBuilder r2 = r4.append(r2)     // Catch: java.lang.Throwable -> La7
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> La7
            android.util.Log.d(r1, r2)     // Catch: java.lang.Throwable -> La7
            if (r3 == 0) goto L74
            r3.close()
            goto L74
        L9f:
            r0 = move-exception
            r3 = r1
        La1:
            if (r3 == 0) goto La6
            r3.close()
        La6:
            throw r0
        La7:
            r0 = move-exception
            goto La1
        La9:
            r1 = move-exception
            r2 = r1
            goto L7b
        Lac:
            r2 = move-exception
            r0 = r1
            goto L7b
        Laf:
            r0 = r1
            goto L74
        */
        throw new UnsupportedOperationException("Method not decompiled: ecarx.os.SystemProperties.getVConfig():java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean setVConfig(java.lang.String r7) throws java.lang.Throwable {
        /*
            r6 = 8
            r0 = 0
            boolean r1 = inConfigWriteMode()
            if (r1 != 0) goto La
        L9:
            return r0
        La:
            java.lang.String r1 = "\\|"
            java.lang.String[] r2 = r7.split(r1)
            boolean r1 = android.text.TextUtils.isEmpty(r7)
            if (r1 != 0) goto L9
            int r1 = r2.length
            if (r1 != r6) goto L9
            byte[] r4 = new byte[r6]
            r1 = r0
        L1d:
            if (r1 >= r6) goto L30
            r3 = r2[r1]
            int r3 = hexToInt(r3)
            r5 = -1
            if (r3 == r5) goto L9
            r3 = r3 & 255(0xff, float:3.57E-43)
            byte r3 = (byte) r3
            r4[r1] = r3
            int r1 = r1 + 1
            goto L1d
        L30:
            r3 = 0
            ecarx.os.DeviceOperator r2 = new ecarx.os.DeviceOperator     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L96
            r1 = 4
            r5 = 118(0x76, float:1.65E-43)
            r2.<init>(r1, r5)     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L96
            r2.open()     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La0
            r1 = 6
            int r1 = r2.control(r1, r4)     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La0
            java.lang.String r3 = "ECarXSystemProperties"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La0
            r4.<init>()     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La0
            java.lang.String r5 = "set config : "
            java.lang.StringBuilder r4 = r4.append(r5)     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La0
            java.lang.StringBuilder r4 = r4.append(r7)     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La0
            java.lang.String r5 = " return ret = "
            java.lang.StringBuilder r4 = r4.append(r5)     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La0
            java.lang.StringBuilder r4 = r4.append(r1)     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La0
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La0
            android.util.Log.d(r3, r4)     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La0
            if (r1 != 0) goto L69
            r0 = 1
        L69:
            if (r2 == 0) goto L9
            r2.close()
            goto L9
        L6f:
            r1 = move-exception
            r2 = r3
        L71:
            java.lang.String r3 = "ECarXSystemProperties"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L9e
            r4.<init>()     // Catch: java.lang.Throwable -> L9e
            java.lang.String r5 = "setConfig error : "
            java.lang.StringBuilder r4 = r4.append(r5)     // Catch: java.lang.Throwable -> L9e
            java.lang.String r1 = r1.getMessage()     // Catch: java.lang.Throwable -> L9e
            java.lang.StringBuilder r1 = r4.append(r1)     // Catch: java.lang.Throwable -> L9e
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L9e
            android.util.Log.d(r3, r1)     // Catch: java.lang.Throwable -> L9e
            if (r2 == 0) goto L9
            r2.close()
            goto L9
        L96:
            r0 = move-exception
            r2 = r3
        L98:
            if (r2 == 0) goto L9d
            r2.close()
        L9d:
            throw r0
        L9e:
            r0 = move-exception
            goto L98
        La0:
            r1 = move-exception
            goto L71
        */
        throw new UnsupportedOperationException("Method not decompiled: ecarx.os.SystemProperties.setVConfig(java.lang.String):boolean");
    }

    private static int hexToInt(String str) {
        int i;
        int i2;
        int i3 = 0;
        char[] charArray = str.toCharArray();
        if (charArray.length > 4 || charArray.length < 3) {
            Log.d(TAG, "setConfig error : num length is not correct:" + charArray.length);
            return -1;
        }
        if (charArray[0] != '0' || charArray[1] != 'X') {
            Log.d(TAG, "setConfig error : is not correct num");
            return -1;
        }
        for (int i4 = 2; i4 < charArray.length; i4++) {
            if (charArray[i4] >= '0' && charArray[i4] <= '9') {
                i = i3 * 16;
                i2 = charArray[i4] - '0';
            } else {
                if (charArray[i4] < 'A' || charArray[i4] > 'F') {
                    return -1;
                }
                i = i3 * 16;
                i2 = (charArray[i4] - 'A') + 10;
            }
            i3 = i + i2;
        }
        return i3;
    }

    public static String getIHUID() {
        String strIoctl_return_string = readFromSip() ? null : get(SYS_PROP_IHUID);
        if (TextUtils.isEmpty(strIoctl_return_string) || !validatePropFF(strIoctl_return_string)) {
            strIoctl_return_string = ioctl_return_string(7, 13, 0);
            set(SYS_PROP_IHUID, getStrTrim(strIoctl_return_string));
        }
        return getStrTrim(strIoctl_return_string);
    }

    public static boolean setIHUID(String str) {
        if (!inConfigWriteMode() || TextUtils.isEmpty(str) || str.length() != 24) {
            return false;
        }
        try {
            int iIoctl_setArray = ioctl_setArray(7, 13, str.trim().getBytes());
            Log.d(TAG, "set ihuid  : " + str + " return ret = " + iIoctl_setArray);
            return iIoctl_setArray == 0;
        } catch (Exception e) {
            Log.d(TAG, "setIHUID error : " + e.getMessage());
            return false;
        }
    }

    public static String getWifiMac() {
        return ioctl_return_string(7, 14, 0);
    }

    public static String getXDSN() {
        String strIoctl_return_string = readFromSip() ? null : get(SYS_PROP_XDSN);
        if (TextUtils.isEmpty(strIoctl_return_string) || !validatePropFF(strIoctl_return_string)) {
            strIoctl_return_string = ioctl_return_string(7, 15, 0);
            set(SYS_PROP_XDSN, getStrTrim(strIoctl_return_string));
        }
        return getStrTrim(strIoctl_return_string);
    }

    public static boolean setXDSN(String str) {
        if (!inConfigWriteMode() || TextUtils.isEmpty(str) || str.length() != 24) {
            return false;
        }
        try {
            int iIoctl_setArray = ioctl_setArray(7, 15, str.trim().getBytes());
            Log.d(TAG, "set xdsn  : " + str + " return ret = " + iIoctl_setArray);
            return iIoctl_setArray == 0;
        } catch (Exception e) {
            Log.d(TAG, "setXDSN error : " + e.getMessage());
            return false;
        }
    }

    public static String getIHUHardwareVersion() {
        String strTrim = readFromSip() ? null : get(SYS_PROP_IHU_HW_VERSION);
        if (TextUtils.isEmpty(strTrim)) {
            strTrim = getStrTrim(ioctl_return_string(7, 1, 0));
            if (strTrim != null && strTrim.equalsIgnoreCase("V3.0")) {
                strTrim = "V2.0";
            }
            set(SYS_PROP_IHU_HW_VERSION, getStrTrim(strTrim));
        }
        return getStrTrim(strTrim);
    }

    public static String getTboxHardwareVersion() {
        String strIoctl_return_string = readFromSip() ? null : get(SYS_PROP_TBOX_HW_VERSION);
        if (TextUtils.isEmpty(strIoctl_return_string)) {
            strIoctl_return_string = ioctl_return_string(7, 2, 0);
            set(SYS_PROP_TBOX_HW_VERSION, getStrTrim(strIoctl_return_string));
        }
        return getStrTrim(strIoctl_return_string);
    }

    public static String getMCUSoftwareVersion() {
        String strIoctl_return_string = ioctl_return_string(7, 5, 0);
        if (TextUtils.isEmpty(strIoctl_return_string)) {
            strIoctl_return_string = get(SYS_PROP_MCU_SW_VERSION);
        } else {
            set(SYS_PROP_MCU_SW_VERSION, getStrTrim(strIoctl_return_string));
        }
        return getStrTrim(strIoctl_return_string);
    }

    public static String getTboxMCUVersion(Context context) {
        String strC = get(SYS_PROP_TBOX_MCU_VERSION);
        if (TextUtils.isEmpty(strC)) {
            TBoxManager tBoxManagerA = TBoxManager.a(context);
            if (tBoxManagerA == null) {
                return "";
            }
            strC = tBoxManagerA.C();
            set(SYS_PROP_TBOX_MCU_VERSION, getStrTrim(strC));
        }
        return getStrTrim(strC);
    }

    public static String getTboxSoftwareVersion(Context context) {
        String strD = get(SYS_PROP_TBOX_MPU_VERSION);
        if (TextUtils.isEmpty(strD)) {
            TBoxManager tBoxManagerA = TBoxManager.a(context);
            if (tBoxManagerA == null) {
                return "";
            }
            strD = tBoxManagerA.D();
            set(SYS_PROP_TBOX_MPU_VERSION, getStrTrim(strD));
        }
        return getStrTrim(strD);
    }

    public static String getIMEI(Context context) {
        String strG = get(SYS_PROP_TBOX_IMEI);
        if (TextUtils.isEmpty(strG)) {
            TBoxManager tBoxManagerA = TBoxManager.a(context);
            if (tBoxManagerA == null) {
                return "";
            }
            strG = tBoxManagerA.G();
            set(SYS_PROP_TBOX_IMEI, getStrTrim(strG));
        }
        return getStrTrim(strG);
    }

    public static String getIMSI(Context context) {
        String strF = get(SYS_PROP_TBOX_IMSI);
        if (TextUtils.isEmpty(strF)) {
            TBoxManager tBoxManagerA = TBoxManager.a(context);
            if (tBoxManagerA == null) {
                return "";
            }
            strF = tBoxManagerA.F();
            set(SYS_PROP_TBOX_IMSI, getStrTrim(strF));
        }
        return getStrTrim(strF);
    }

    public static String getICCID(Context context) {
        String strH = get(SYS_PROP_TBOX_ICCID);
        if (TextUtils.isEmpty(strH)) {
            TBoxManager tBoxManagerA = TBoxManager.a(context);
            if (tBoxManagerA == null) {
                return "";
            }
            strH = tBoxManagerA.H();
            set(SYS_PROP_TBOX_ICCID, getStrTrim(strH));
        }
        return getStrTrim(strH);
    }

    public static String getMSISDN(Context context) {
        String strI = get(SYS_PROP_TBOX_SIM);
        if (TextUtils.isEmpty(strI)) {
            TBoxManager tBoxManagerA = TBoxManager.a(context);
            if (tBoxManagerA == null) {
                return "";
            }
            strI = tBoxManagerA.I();
            set(SYS_PROP_TBOX_SIM, getStrTrim(strI));
        }
        return getStrTrim(strI);
    }

    public static int getHardwareType() {
        return 1;
    }

    public static int getVehicleType() {
        return getInt(KEY_VEHICLE_TYPE, 0);
    }

    public static String getVehicleTypeStr() {
        String str = get(PRODUCT);
        if (str.equals(PROJECT_XE1109S)) {
            return NL_3AS;
        }
        if (str.equals(PROJECT_XE1109M)) {
            return NL_3AM;
        }
        return null;
    }

    public static String getProductSN() {
        return getXDSN();
    }

    public static String getUUID() {
        return get(SYS_PROP_UUID);
    }

    static {
        try {
            Log.i("JNI", "Trying to load libecarx_jni.so");
            System.loadLibrary("ecarx_jni");
        } catch (UnsatisfiedLinkError e) {
            Log.e("JNI", "WARING:could not load libecarx_jni.so");
        }
    }

    public static String get(String str) {
        return android.os.SystemProperties.get(str);
    }

    public static String get(String str, String str2) {
        return android.os.SystemProperties.get(str, str2);
    }

    public static int getInt(String str, int i) {
        return android.os.SystemProperties.getInt(str, i);
    }

    public static long getLong(String str, long j) {
        return android.os.SystemProperties.getLong(str, j);
    }

    public static boolean getBoolean(String str, boolean z) {
        return android.os.SystemProperties.getBoolean(str, z);
    }

    public static void set(String str, String str2) {
        android.os.SystemProperties.set(str, str2);
    }

    public static String nvramread(int i) {
        return native_nvramread(i);
    }

    public static int nvramwrite(String str, int i) {
        return native_nvramwrite(str, i);
    }

    private static boolean validatePropFF(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (INVALID_FF == null) {
            try {
                INVALID_FF = new String(new byte[]{-1}, "UTF-8");
            } catch (UnsupportedEncodingException e) {
            }
        }
        Matcher matcher = Pattern.compile(INVALID_FF).matcher(str);
        int i = 0;
        while (matcher.find()) {
            i++;
            matcher.group();
        }
        Log.e(TAG, "validatePropFF  0xFF count=" + i);
        return i < 1;
    }
}
