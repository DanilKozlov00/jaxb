package com.lge.extendedradio;

import android.hardware.radio.ProgramSelector;
import android.hardware.radio.RadioManager;
import android.hardware.radio.RadioTuner;
import android.util.Log;
import com.lge.extendedradio.ExtendedDrmProgram;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class RadioUtilsBase {
    private static final String TAG = "RadioUtilsBase";
    protected RadioTuner mRadioTuner;

    protected RadioUtilsBase(RadioTuner radioTuner) {
        this.mRadioTuner = radioTuner;
    }

    public List<RadioManager.ProgramInfo> getLastChannelInfo() {
        Log.d(TAG, "getLastChannelInfo()");
        if (this.mRadioTuner == null) {
            Log.e(TAG, "getLastChannelInfo mRadioTuner is null");
            return null;
        }
        new HashMap();
        ArrayList<String> list = new ArrayList<>();
        list.add(ExtendedRadioParam.GETPARAM_RADIO_GET_CHANNELINFO);
        Map<String, String> keyMap = this.mRadioTuner.getParameters(list);
        return convertLastChannelInfo(keyMap);
    }

    private List<RadioManager.ProgramInfo> convertLastChannelInfo(Map<String, String> parameters) {
        Log.d(TAG, "convertLastChannelInfo() ");
        List<RadioManager.ProgramInfo> programInfos = new ArrayList<>();
        if (parameters != null) {
            Log.d(TAG, "" + parameters.get(ExtendedRadioParam.GETPARAM_RADIO_GET_CHANNELINFO));
        }
        String strParameters = parameters.get(ExtendedRadioParam.GETPARAM_RADIO_GET_CHANNELINFO);
        if (strParameters == null || strParameters.length() == 0) {
            Log.e(TAG, "Json string is null or length 0. In this case, Do not control early service");
            return null;
        }
        try {
            JSONArray array = new JSONArray(strParameters);
            for (int i = 0; i < array.length(); i++) {
                try {
                    JSONObject subObj = array.getJSONObject(i);
                    RadioManager.ProgramInfo info = convertJsonToProgramInfo(subObj);
                    programInfos.add(info);
                } catch (JSONException e) {
                    Log.e(TAG, "Can't get JSONObject for programInfo");
                }
            }
            return programInfos;
        } catch (JSONException e2) {
            Log.e(TAG, "Can't get JSONArray from Json string, Do not control early service");
            return null;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(53:120|9|10|(3:141|11|12)|15|(2:139|16)|(48:17|(8:19|118|20|21|147|22|(2:30|152)(2:29|153)|37)(1:149)|40|41|42|129|43|44|133|45|46|128|52|143|53|54|57|112|58|59|62|126|63|64|114|65|66|122|67|68|145|69|70|137|71|72|88|124|89|90|135|91|92|131|93|94|102|103)|38|39|42|129|43|44|133|45|46|128|52|143|53|54|57|112|58|59|62|126|63|64|114|65|66|122|67|68|145|69|70|137|71|72|88|124|89|90|135|91|92|131|93|94|102|103) */
    /* JADX WARN: Can't wrap try/catch for region: R(56:120|9|10|141|11|12|15|139|16|(48:17|(8:19|118|20|21|147|22|(2:30|152)(2:29|153)|37)(1:149)|40|41|42|129|43|44|133|45|46|128|52|143|53|54|57|112|58|59|62|126|63|64|114|65|66|122|67|68|145|69|70|137|71|72|88|124|89|90|135|91|92|131|93|94|102|103)|38|39|42|129|43|44|133|45|46|128|52|143|53|54|57|112|58|59|62|126|63|64|114|65|66|122|67|68|145|69|70|137|71|72|88|124|89|90|135|91|92|131|93|94|102|103) */
    /* JADX WARN: Can't wrap try/catch for region: R(59:110|7|8|120|9|10|141|11|12|15|139|16|(48:17|(8:19|118|20|21|147|22|(2:30|152)(2:29|153)|37)(1:149)|40|41|42|129|43|44|133|45|46|128|52|143|53|54|57|112|58|59|62|126|63|64|114|65|66|122|67|68|145|69|70|137|71|72|88|124|89|90|135|91|92|131|93|94|102|103)|38|39|42|129|43|44|133|45|46|128|52|143|53|54|57|112|58|59|62|126|63|64|114|65|66|122|67|68|145|69|70|137|71|72|88|124|89|90|135|91|92|131|93|94|102|103) */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x023c, code lost:
    
        r31 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0240, code lost:
    
        android.util.Log.e(com.lge.extendedradio.RadioUtilsBase.TAG, "primaryIdObj type/value is null.");
        r0 = null;
        r4 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0154, code lost:
    
        android.util.Log.e(com.lge.extendedradio.RadioUtilsBase.TAG, "physicallyTunedToObj type/vlaue is null.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x015d, code lost:
    
        android.util.Log.e(com.lge.extendedradio.RadioUtilsBase.TAG, "physicallyTunedToObj is null.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0170, code lost:
    
        android.util.Log.e(com.lge.extendedradio.RadioUtilsBase.TAG, "programInfoFlags is null");
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0183, code lost:
    
        android.util.Log.e(com.lge.extendedradio.RadioUtilsBase.TAG, "signalQuality is null");
        r15 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01cd, code lost:
    
        r16 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01d1, code lost:
    
        r16 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01db, code lost:
    
        r2 = r0;
        r16 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01e9, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01f1, code lost:
    
        android.util.Log.e(com.lge.extendedradio.RadioUtilsBase.TAG, "vendorInfoObj shortid/sid is null.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01fc, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0204, code lost:
    
        android.util.Log.e(com.lge.extendedradio.RadioUtilsBase.TAG, "vendorInfoObj is null");
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0232, code lost:
    
        r31 = r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.hardware.radio.RadioManager.ProgramInfo convertJsonToProgramInfo(org.json.JSONObject r39) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 687
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lge.extendedradio.RadioUtilsBase.convertJsonToProgramInfo(org.json.JSONObject):android.hardware.radio.RadioManager$ProgramInfo");
    }

    private int checkBand(ProgramSelector.Identifier identifier) {
        long frequency = identifier.getValue();
        if (identifier.getType() == 1) {
            if (frequency == 0) {
                return 0;
            }
            if (frequency < 50000) {
                return 1;
            }
            return 2;
        }
        if (identifier.getType() == 10) {
            return 6;
        }
        if (identifier.getType() != 8) {
            return 0;
        }
        return 5;
    }

    public void setEngineeringMode(Map<String, String> parameters) {
        if (this.mRadioTuner == null) {
            Log.e(TAG, "setEngineeringMode mRadioTuner is null");
        } else {
            Log.d(TAG, "setEngineeringMode mRadioTuner");
            this.mRadioTuner.setParameters(parameters);
        }
    }

    public ExtendedChunk getBGSInfo(Map<String, String> parameters) throws JSONException {
        boolean isCompleted = false;
        String bgsInfo = parameters.get(ExtendedRadioParam.GETPARAM_RADIO_GET_BGS_FM);
        if (bgsInfo == null || bgsInfo.length() == 0) {
            Log.e(TAG, "getBGSInfo bgsInfo is null or length 0.");
            return null;
        }
        Log.d(TAG, "getBGSInfo : " + bgsInfo);
        try {
            JSONObject obj = new JSONObject(bgsInfo);
            try {
                isCompleted = obj.getBoolean("Completed");
            } catch (JSONException e) {
                Log.e(TAG, "Completed is null");
            }
            RadioManager.ProgramInfo programInfo = convertJsonToProgramInfo(obj);
            try {
                String modified = obj.getString("Modified");
                ExtendedChunk chunk = new ExtendedChunk(isCompleted, modified.equals("Update") ? programInfo : null, modified.equals("Delete") ? programInfo : null);
                return chunk;
            } catch (JSONException e2) {
                Log.e(TAG, "Modified is null");
                return null;
            }
        } catch (JSONException e3) {
            Log.e(TAG, "getBGSInfo obj is null");
            return null;
        }
    }

    public List<ExtendedDrmProgram.VendorInfo> getDrmVendorInfo(Map<String, String> parameters) {
        Log.d(TAG, "getDrmVendorInfo() ");
        List<ExtendedDrmProgram.VendorInfo> vendorInfos = new ArrayList<>();
        String vendorInfo = parameters.get(ExtendedRadioParam.GETPARAM_RADIO_GET_DRM_VENDOR_PROGRAM_INFO);
        if (vendorInfo == null || vendorInfo.length() == 0) {
            Log.e(TAG, "getDrmVendorInfo vendorInfo is null or length 0.");
            return null;
        }
        try {
            JSONObject obj = new JSONObject(vendorInfo);
            JSONArray metaDataObj = obj.getJSONArray("MetaData");
            for (int i = 0; i < metaDataObj.length(); i++) {
                try {
                    JSONObject subObj = metaDataObj.getJSONObject(i);
                    ExtendedDrmProgram.VendorInfo info = convertJsonToDrmVendorInfo(subObj);
                    vendorInfos.add(info);
                } catch (JSONException e) {
                    Log.e(TAG, "Can't get subObj for vendorInfo");
                }
            }
            return vendorInfos;
        } catch (JSONException e2) {
            Log.e(TAG, "Can't get JsonObject from Json string");
            return null;
        }
    }

    private ExtendedDrmProgram.VendorInfo convertJsonToDrmVendorInfo(JSONObject obj) throws JSONException {
        Log.d(TAG, "convertJsonToDrmVendorInfo() ");
        if (obj == null) {
            Log.e(TAG, "obj is null");
            return null;
        }
        long shortId = 0;
        try {
            long sid = obj.getLong("sid");
            String name = obj.getString("name");
            try {
                shortId = obj.getLong("shortid");
            } catch (JSONException e) {
                Log.e(TAG, "shortId is null");
            }
            Log.d(TAG, "sid " + sid + ", name " + name + ", shortId " + shortId);
            ExtendedDrmProgram.VendorInfo vendorInfo = new ExtendedDrmProgram.VendorInfo(name, sid, shortId);
            return vendorInfo;
        } catch (JSONException e2) {
            Log.e(TAG, "sid/name is null");
            return null;
        }
    }
}
