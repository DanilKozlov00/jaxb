package com.geely.car.factory;

import com.lge.factory.atcommand.AtCmdHandler;

/* JADX INFO: loaded from: classes.dex */
public class InitializationHandler extends AtCmdHandler {
    private static final String TAG = "MPAT.Initialization";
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
            r1 = -1972398068(0xffffffff8a6f980c, float:-1.1536028E-32)
            r2 = 0
            r3 = 1
            if (r0 == r1) goto L1b
            r1 = 559750276(0x215d1c84, float:7.4915453E-19)
            if (r0 == r1) goto L11
            goto L25
        L11:
            java.lang.String r0 = "FACTORY_INIT_REQ"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L25
            r0 = r2
            goto L26
        L1b:
            java.lang.String r0 = "FACTORY_INIT_FINISH_REQ"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L25
            r0 = r3
            goto L26
        L25:
            r0 = -1
        L26:
            switch(r0) {
                case 0: goto L48;
                case 1: goto L2f;
                default: goto L29;
            }
        L29:
            com.lge.factory.atcommand.AtCmdResult r0 = new com.lge.factory.atcommand.AtCmdResult
            r0.<init>(r5, r3)
            goto L53
        L2f:
            com.geely.car.factory.UtilProcessor r0 = r4.mUtilProcessor
            boolean r0 = r0.getFactoryResetFinishStatus()
            if (r0 != r3) goto L42
            com.geely.car.factory.UtilProcessor r0 = r4.mUtilProcessor
            r0.sendAndroidSystemResetIntent()
            com.lge.factory.atcommand.AtCmdResult r0 = new com.lge.factory.atcommand.AtCmdResult
            r0.<init>(r5, r3)
            goto L53
        L42:
            com.lge.factory.atcommand.AtCmdResult r0 = new com.lge.factory.atcommand.AtCmdResult
            r0.<init>(r5, r2)
            goto L53
        L48:
            com.geely.car.factory.MicomProcessor r0 = r4.mMicomProcessor
            r0.resetFactoryDefault()
            com.lge.factory.atcommand.AtCmdResult r0 = new com.lge.factory.atcommand.AtCmdResult
            r0.<init>(r5, r3)
        L53:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geely.car.factory.InitializationHandler.handleCommand(java.lang.String, java.lang.String):com.lge.factory.atcommand.AtCmdResult");
    }
}
