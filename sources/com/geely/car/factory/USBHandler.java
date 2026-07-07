package com.geely.car.factory;

import com.lge.factory.atcommand.AtCmdHandler;
import com.lge.factory.atcommand.AtCmdResult;

/* JADX INFO: loaded from: classes.dex */
public class USBHandler extends AtCmdHandler {
    private static final String TAG = "MPAT.USB";
    private UtilProcessor mUtilProcessor = UtilProcessor.getInstance();

    @Override // com.lge.factory.atcommand.AtCmdHandler
    public AtCmdResult handleCommand(String cmd, String arg) {
        if (((cmd.hashCode() == 2017360780 && cmd.equals(DefLib.ID_USB_CHECK_CHECK)) ? (byte) 0 : (byte) -1) == 0) {
            AtCmdResult ret = new AtCmdResult(cmd, this.mUtilProcessor.getUsbRandomMusicFile() != null ? 1 : 0);
            return ret;
        }
        AtCmdResult ret2 = new AtCmdResult(cmd, 1);
        return ret2;
    }
}
