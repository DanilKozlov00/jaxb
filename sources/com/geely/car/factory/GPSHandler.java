package com.geely.car.factory;

import com.lge.factory.atcommand.AtCmdHandler;

/* JADX INFO: loaded from: classes.dex */
public class GPSHandler extends AtCmdHandler {
    private static final String TAG = "MPAT.GPS";
    private GPSProcessor mGPSProcessor = GPSProcessor.getInstance();

    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    @Override // com.lge.factory.atcommand.AtCmdHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.lge.factory.atcommand.AtCmdResult handleCommand(java.lang.String r4, java.lang.String r5) {
        /*
            r3 = this;
            int r0 = r4.hashCode()
            r1 = -1490550146(0xffffffffa728027e, float:-2.3316035E-15)
            r2 = 0
            if (r0 == r1) goto L1a
            r1 = 1447927299(0x564d9e03, float:5.6519635E13)
            if (r0 == r1) goto L10
            goto L24
        L10:
            java.lang.String r0 = "GPS_RESULT_VALUE_REQ"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L24
            r0 = r2
            goto L25
        L1a:
            java.lang.String r0 = "GYRO_RESULT_VALUE_REQ"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L24
            r0 = 1
            goto L25
        L24:
            r0 = -1
        L25:
            switch(r0) {
                case 0: goto L3a;
                case 1: goto L2e;
                default: goto L28;
            }
        L28:
            com.lge.factory.atcommand.AtCmdResult r0 = new com.lge.factory.atcommand.AtCmdResult
            r0.<init>(r4, r2)
            goto L46
        L2e:
            com.lge.factory.atcommand.AtCmdResult r0 = new com.lge.factory.atcommand.AtCmdResult
            com.geely.car.factory.GPSProcessor r1 = r3.mGPSProcessor
            java.lang.String r1 = r1.getGyroResult()
            r0.<init>(r4, r1)
            goto L46
        L3a:
            com.lge.factory.atcommand.AtCmdResult r0 = new com.lge.factory.atcommand.AtCmdResult
            com.geely.car.factory.GPSProcessor r1 = r3.mGPSProcessor
            java.lang.String r1 = r1.getGPSResult()
            r0.<init>(r4, r1)
        L46:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geely.car.factory.GPSHandler.handleCommand(java.lang.String, java.lang.String):com.lge.factory.atcommand.AtCmdResult");
    }
}
