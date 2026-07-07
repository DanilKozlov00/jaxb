package com.geely.car.factory;

import com.lge.factory.atcommand.AtCmdHandler;

/* JADX INFO: loaded from: classes.dex */
public class AutoTestStartHandler extends AtCmdHandler {
    private static final String TAG = "MPAT.AutoTestStart";
    private MicomProcessor mMicomProcessor = MicomProcessor.getInstance();
    private UtilProcessor mUtilProcessor = UtilProcessor.getInstance();

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025  */
    @Override // com.lge.factory.atcommand.AtCmdHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.lge.factory.atcommand.AtCmdResult handleCommand(java.lang.String r5, java.lang.String r6) {
        /*
            r4 = this;
            int r0 = r5.hashCode()
            r1 = -1219622463(0xffffffffb74e09c1, float:-1.2280828E-5)
            r2 = 1
            r3 = 0
            if (r0 == r1) goto L1b
            r1 = -650656801(0xffffffffd937c3df, float:-3.2328302E15)
            if (r0 == r1) goto L11
            goto L25
        L11:
            java.lang.String r0 = "SET_ENABLE_REQ"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L25
            r0 = r3
            goto L26
        L1b:
            java.lang.String r0 = "BOOTING_STATE_REQ"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L25
            r0 = r2
            goto L26
        L25:
            r0 = -1
        L26:
            switch(r0) {
                case 0: goto L3b;
                case 1: goto L2f;
                default: goto L29;
            }
        L29:
            com.lge.factory.atcommand.AtCmdResult r0 = new com.lge.factory.atcommand.AtCmdResult
            r0.<init>(r5, r3)
            goto L4e
        L2f:
            com.lge.factory.atcommand.AtCmdResult r0 = new com.lge.factory.atcommand.AtCmdResult
            com.geely.car.factory.UtilProcessor r1 = r4.mUtilProcessor
            boolean r1 = r1.getIsBootComplete()
            r0.<init>(r5, r1)
            goto L4e
        L3b:
            java.lang.String r0 = "persist.vendor.lge.mpautotestmode"
            java.lang.String r1 = "1"
            android.os.SystemProperties.set(r0, r1)
            com.geely.car.factory.MicomProcessor r0 = r4.mMicomProcessor
            r1 = 4
            r0.setCSDBrightness(r1)
            com.lge.factory.atcommand.AtCmdResult r0 = new com.lge.factory.atcommand.AtCmdResult
            r0.<init>(r5, r2)
        L4e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geely.car.factory.AutoTestStartHandler.handleCommand(java.lang.String, java.lang.String):com.lge.factory.atcommand.AtCmdResult");
    }
}
