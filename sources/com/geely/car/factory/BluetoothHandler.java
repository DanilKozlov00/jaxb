package com.geely.car.factory;

import com.lge.factory.atcommand.AtCmdHandler;

/* JADX INFO: loaded from: classes.dex */
public class BluetoothHandler extends AtCmdHandler {
    private static final String TAG = "MPAT.Bluetooth";
    private MicomProcessor mMicomProcessor = MicomProcessor.getInstance();
    private UtilProcessor mUtilProcessor = UtilProcessor.getInstance();
    private BluetoothProcessor mBluetoothProcessor = BluetoothProcessor.getInstance();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0065  */
    @Override // com.lge.factory.atcommand.AtCmdHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.lge.factory.atcommand.AtCmdResult handleCommand(java.lang.String r5, java.lang.String r6) {
        /*
            Method dump skipped, instruction units count: 332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geely.car.factory.BluetoothHandler.handleCommand(java.lang.String, java.lang.String):com.lge.factory.atcommand.AtCmdResult");
    }

    private void sendChangeAudioVolumeCtrl(int channel, int volume) {
        byte[] changeAudioVolumeCtrl = {1, 2, 0, this.mMicomProcessor.hiByte(DefLib.SIGNAL_ChangeAudioVolumeCtrl), this.mMicomProcessor.loByte(DefLib.SIGNAL_ChangeAudioVolumeCtrl), (byte) channel, (byte) volume};
        this.mMicomProcessor.doHandleMicomRequest(changeAudioVolumeCtrl);
    }

    private boolean isValidVolumeLevel(int volume) {
        return volume >= 0 && volume <= 39;
    }
}
