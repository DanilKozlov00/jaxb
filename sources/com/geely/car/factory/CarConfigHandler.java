package com.geely.car.factory;

import android.util.Log;
import com.lge.factory.atcommand.AtCmdHandler;
import com.lge.factory.atcommand.AtCmdResult;

/* JADX INFO: loaded from: classes.dex */
public class CarConfigHandler extends AtCmdHandler {
    private static final String TAG = "MPAT.CarConfig";
    private MicomProcessor mMicomProcessor = MicomProcessor.getInstance();

    @Override // com.lge.factory.atcommand.AtCmdHandler
    public AtCmdResult handleCommand(String cmd, String arg) {
        if (((cmd.hashCode() == 2089302055 && cmd.equals(DefLib.ID_CAR_CONFIG_READ_CHECK)) ? (byte) 0 : (byte) -1) == 0) {
            if (arg.equals("")) {
                Log.e(TAG, "no argument");
                return new AtCmdResult(cmd);
            }
            int configNum = Integer.parseInt(arg);
            if (configNum >= 1 && configNum <= 460) {
                int pageNum = ((configNum - 1) / 7) + 1;
                int payloadOrder = (pageNum - 1) / 22;
                int idxInPage = configNum;
                while (idxInPage > 7) {
                    idxInPage -= 7;
                }
                byte[] carConfig = {2, 1, 1, this.mMicomProcessor.hiByte(DefLib.SIGNAL_CarConfig), this.mMicomProcessor.loByte(DefLib.SIGNAL_CarConfig), (byte) payloadOrder};
                this.mMicomProcessor.doHandleMicomRequest(carConfig);
                byte[] carConfigData = this.mMicomProcessor.getMicomResultBytes();
                int idxInPayload = (((pageNum - 1) - (payloadOrder * 22)) * 8) + idxInPage;
                int carConfigValue = carConfigData[idxInPayload + 2] & 255;
                AtCmdResult ret = new AtCmdResult(cmd, String.valueOf(carConfigValue));
                return ret;
            }
            Log.e(TAG, "invalid argument range");
            return new AtCmdResult(cmd);
        }
        AtCmdResult ret2 = new AtCmdResult(cmd, 0);
        return ret2;
    }
}
