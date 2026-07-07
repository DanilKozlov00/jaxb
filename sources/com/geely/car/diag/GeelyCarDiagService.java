package com.geely.car.diag;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.lge.car.Manifest;
import com.lge.car.base.LgeCarPropertyAgent;
import com.lge.car.base.LgeCarServiceBase;
import com.lge.car.base.LgeCarServiceHelper;
import geely.car.diag.IGeelyCarDiag;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import lge.car.property.LgeCarPropertyConfig;
import lge.car.property.LgeCarPropertyValue;
import vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyVehicleProperty;

/* JADX INFO: loaded from: classes.dex */
public class GeelyCarDiagService extends IGeelyCarDiag.Stub implements LgeCarServiceBase {
    private static final String TAG = "GeelyCarDiagService";
    private final Context mContext;
    private LgeCarPropertyAgent mPropertyAgent;
    private List<LgeCarPropertyConfig> mPropertyList;
    private MicomProcessor mMicomProcessor = MicomProcessor.getInstance();
    String AP_Version = null;
    String AP_CEVT_PN = null;
    String AP_VCC_PN = null;
    String LANG_CEVT_PN = null;
    String LANG_VCC_PN = null;

    public GeelyCarDiagService(Context context) {
        Log.d(TAG, "Called constructor");
        this.mContext = context;
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void init() {
        Log.d(TAG, "Called init");
        Log.d(TAG, this.mContext.getString(R.string.geely_car_diag_test));
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void release() {
        Log.d(TAG, "Called release");
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void setHelper(LgeCarServiceHelper helper) {
        Log.d(TAG, "Called setHelper");
        this.mPropertyAgent = helper.getLgeCarPropertyAgent();
        this.mPropertyList = this.mPropertyAgent.getPropertyList();
        this.mMicomProcessor = MicomProcessor.getInstance();
        this.mMicomProcessor.setPropertyAgent(this.mPropertyAgent);
        if (readVersions()) {
            writePartnumbers();
        }
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getServiceName() {
        return "diag";
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getServicePermission() {
        return Manifest.permission.DIAG;
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void dump(PrintWriter writer) {
    }

    public int aaa(int a) {
        Log.d(TAG, "Called aaa(" + a + ")");
        this.mPropertyAgent.setProperty(new LgeCarPropertyValue(0, 0, Integer.valueOf(a)));
        return a;
    }

    public int bbb(int b) {
        Log.d(TAG, "Called bbb(" + b + ")");
        this.mPropertyAgent.setProperty(new LgeCarPropertyValue(0, 0, Integer.valueOf(b)));
        return b;
    }

    public int ccc(int c) {
        Log.d(TAG, "Called ccc(" + c + ")");
        this.mPropertyAgent.setProperty(new LgeCarPropertyValue(0, 0, Integer.valueOf(c)));
        return c;
    }

    private boolean readVersions() {
        Log.d(TAG, "readVersion 0.004");
        try {
            File file = new File("/etc/version.txt");
            FileReader filereader = new FileReader(file);
            BufferedReader bufReader = new BufferedReader(filereader);
            while (true) {
                String ret = bufReader.readLine();
                if (ret != null) {
                    String[] tokens = ret.split(":");
                    if (tokens[0].equals(DefLib.HEADER_AP_VERSION) && tokens[1].length() > 0) {
                        this.AP_Version = tokens[1];
                        Log.d(TAG, "AP_Version = " + this.AP_Version);
                    } else if (tokens[0].equals(DefLib.HEADER_AP_CEVT_PN) && tokens[1].length() > 0) {
                        this.AP_CEVT_PN = tokens[1];
                        Log.d(TAG, "AP_CEVT_PN = " + this.AP_CEVT_PN + " Length = " + tokens[1].length());
                    } else if (tokens[0].equals(DefLib.HEADER_LANG_CEVT_PN) && tokens[1].length() > 0) {
                        this.LANG_CEVT_PN = tokens[1];
                        Log.d(TAG, "LANG_CEVT_PN = " + this.LANG_CEVT_PN + " Length = " + tokens[1].length());
                    }
                } else {
                    bufReader.close();
                    return true;
                }
            }
        } catch (FileNotFoundException e) {
            Log.e(TAG, "File not found");
            return false;
        } catch (IOException e2) {
            Log.e(TAG, "IOException");
            return false;
        }
    }

    private void writePartnumbers() {
        Log.d(TAG, "writePartnumbers");
        write_IHU_AP_CEVT_PN_F1AE();
        write_LANG_CEVT_PN_F1AF();
    }

    private void write_IHU_AP_VER() {
    }

    private void write_IHU_AP_CEVT_PN_F1AE() {
        if (this.AP_CEVT_PN == null || TextUtils.isEmpty(this.AP_CEVT_PN)) {
            Log.d(TAG, "Invalid AP_CEVT_PN");
            return;
        }
        Log.d(TAG, "AP_CEVT_PN = " + this.AP_CEVT_PN);
        byte[] setSavePartNumber = {2, 2, 2, this.mMicomProcessor.hiByte((short) 310), this.mMicomProcessor.loByte((short) 310), -15, -82, 1, hexStringToByte(this.AP_CEVT_PN.charAt(0), this.AP_CEVT_PN.charAt(1)), hexStringToByte(this.AP_CEVT_PN.charAt(2), this.AP_CEVT_PN.charAt(3)), hexStringToByte(this.AP_CEVT_PN.charAt(4), this.AP_CEVT_PN.charAt(5)), hexStringToByte(this.AP_CEVT_PN.charAt(6), this.AP_CEVT_PN.charAt(7)), hexStringToByte(this.AP_CEVT_PN.charAt(8), this.AP_CEVT_PN.charAt(9)), 32, 32, 66};
        this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DIAG_SAVE_AP_PARTNUMBER, 0, setSavePartNumber));
        Log.d(TAG, "Send micomrequest");
    }

    private void write_IHU_VCC_PN_F12E() {
    }

    private void write_LANG_CEVT_PN_F1AF() {
        if (this.LANG_CEVT_PN == null || TextUtils.isEmpty(this.LANG_CEVT_PN)) {
            Log.d(TAG, "Invalid LANG_CEVT_PN");
            return;
        }
        Log.d(TAG, "LANG_CEVT_PN = " + this.LANG_CEVT_PN);
        byte[] setSavePartNumber = {2, 2, 2, this.mMicomProcessor.hiByte((short) 310), this.mMicomProcessor.loByte((short) 310), -15, -81, 1, hexStringToByte(this.LANG_CEVT_PN.charAt(0), this.LANG_CEVT_PN.charAt(1)), hexStringToByte(this.LANG_CEVT_PN.charAt(2), this.LANG_CEVT_PN.charAt(3)), hexStringToByte(this.LANG_CEVT_PN.charAt(4), this.LANG_CEVT_PN.charAt(5)), hexStringToByte(this.LANG_CEVT_PN.charAt(6), this.LANG_CEVT_PN.charAt(7)), hexStringToByte(this.LANG_CEVT_PN.charAt(8), this.LANG_CEVT_PN.charAt(9)), 32, 32, 66};
        this.mPropertyAgent.setProperty(new LgeCarPropertyValue(GeelyVehicleProperty.DIAG_SAVE_AP_LANG_PARTNUMBER, 0, setSavePartNumber));
        Log.d(TAG, "Send micomrequest");
    }

    private void write_LANG_VCC_PN_F12F() {
    }

    byte[] toBytes(char[] chars) {
        CharBuffer charBuffer = CharBuffer.wrap(chars);
        ByteBuffer byteBuffer = Charset.forName("UTF-8").encode(charBuffer);
        byte[] bytes = Arrays.copyOfRange(byteBuffer.array(), byteBuffer.position(), byteBuffer.limit());
        Arrays.fill(byteBuffer.array(), (byte) 0);
        return bytes;
    }

    public static byte hexStringToByte(char msb, char lsb) {
        return (byte) ((Character.digit(msb, 16) << 4) + Character.digit(lsb, 16));
    }
}
