package com.geely.car.factory;

import com.lge.factory.atcommand.AtCmdHandler;

/* JADX INFO: loaded from: classes.dex */
public class DIMHandler extends AtCmdHandler {
    private static final String TAG = "MPAT.DIM";
    private UtilProcessor mUtilProcessor = UtilProcessor.getInstance();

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
            r1 = -1770611243(0xffffffff96769dd5, float:-1.9921525E-25)
            r2 = 1
            if (r0 == r1) goto L1a
            r1 = 693904567(0x295c24b7, float:4.8881658E-14)
            if (r0 == r1) goto L10
            goto L24
        L10:
            java.lang.String r0 = "DIM_OFF_REQ"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L24
            r0 = r2
            goto L25
        L1a:
            java.lang.String r0 = "DIM_ON_REQ"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L24
            r0 = 0
            goto L25
        L24:
            r0 = -1
        L25:
            switch(r0) {
                case 0: goto L3b;
                case 1: goto L2e;
                default: goto L28;
            }
        L28:
            com.lge.factory.atcommand.AtCmdResult r0 = new com.lge.factory.atcommand.AtCmdResult
            r0.<init>(r4, r2)
            goto L47
        L2e:
            com.lge.factory.atcommand.AtCmdResult r0 = new com.lge.factory.atcommand.AtCmdResult
            com.geely.car.factory.UtilProcessor r1 = r3.mUtilProcessor
            boolean r1 = r1.getIsDimConnectedByRegister()
            r1 = r1 ^ r2
            r0.<init>(r4, r1)
            goto L47
        L3b:
            com.lge.factory.atcommand.AtCmdResult r0 = new com.lge.factory.atcommand.AtCmdResult
            com.geely.car.factory.UtilProcessor r1 = r3.mUtilProcessor
            boolean r1 = r1.getIsDimConnectedByRegister()
            r0.<init>(r4, r1)
        L47:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geely.car.factory.DIMHandler.handleCommand(java.lang.String, java.lang.String):com.lge.factory.atcommand.AtCmdResult");
    }
}
