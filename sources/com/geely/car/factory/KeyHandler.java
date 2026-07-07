package com.geely.car.factory;

import com.lge.factory.atcommand.AtCmdHandler;

/* JADX INFO: loaded from: classes.dex */
public class KeyHandler extends AtCmdHandler {
    private static final String TAG = "MPAT.Key";
    private UtilProcessor mUtilProcessor = UtilProcessor.getInstance();

    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    @Override // com.lge.factory.atcommand.AtCmdHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.lge.factory.atcommand.AtCmdResult handleCommand(java.lang.String r4, java.lang.String r5) {
        /*
            r3 = this;
            int r0 = r4.hashCode()
            r1 = -2098587331(0xffffffff82ea193d, float:-3.4397696E-37)
            r2 = 0
            if (r0 == r1) goto L38
            r1 = -1463465950(0xffffffffa8c54822, float:-2.1902676E-14)
            if (r0 == r1) goto L2e
            r1 = 1135385668(0x43ac9c44, float:345.22083)
            if (r0 == r1) goto L24
            r1 = 1336316251(0x4fa6915b, float:5.5890877E9)
            if (r0 == r1) goto L1a
            goto L42
        L1a:
            java.lang.String r0 = "ATTESTATION_PROVISIONING_KEY_REQ"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L42
            r0 = 2
            goto L43
        L24:
            java.lang.String r0 = "ATTESTATION_PROVISIONING_CHECK_REQ"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L42
            r0 = 3
            goto L43
        L2e:
            java.lang.String r0 = "CHECK_SECURE_BOOT_KEY_REQ"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L42
            r0 = 1
            goto L43
        L38:
            java.lang.String r0 = "ENABLE_SECURE_BOOT_KEY_REQ"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L42
            r0 = r2
            goto L43
        L42:
            r0 = -1
        L43:
            switch(r0) {
                case 0: goto L74;
                case 1: goto L68;
                case 2: goto L5a;
                case 3: goto L4c;
                default: goto L46;
            }
        L46:
            com.lge.factory.atcommand.AtCmdResult r0 = new com.lge.factory.atcommand.AtCmdResult
            r0.<init>(r4, r2)
            goto L82
        L4c:
            com.lge.factory.atcommand.AtCmdResult r0 = new com.lge.factory.atcommand.AtCmdResult
            com.geely.car.factory.UtilProcessor r1 = r3.mUtilProcessor
            java.lang.String r2 = "/vendor/bin/LgKmVerifyKeybox"
            boolean r1 = r1.getProcCmdExecResult(r2)
            r0.<init>(r4, r1)
            goto L82
        L5a:
            com.lge.factory.atcommand.AtCmdResult r0 = new com.lge.factory.atcommand.AtCmdResult
            com.geely.car.factory.UtilProcessor r1 = r3.mUtilProcessor
            java.lang.String r2 = "/vendor/bin/LgKmInstallKeyBox"
            boolean r1 = r1.getProcCmdExecResult(r2)
            r0.<init>(r4, r1)
            goto L82
        L68:
            com.lge.factory.atcommand.AtCmdResult r0 = new com.lge.factory.atcommand.AtCmdResult
            com.geely.car.factory.UtilProcessor r1 = r3.mUtilProcessor
            boolean r1 = r1.getIsQfuseComplete()
            r0.<init>(r4, r1)
            goto L82
        L74:
            com.lge.factory.atcommand.AtCmdResult r0 = new com.lge.factory.atcommand.AtCmdResult
            com.geely.car.factory.UtilProcessor r1 = r3.mUtilProcessor
            java.lang.String r2 = "/vendor/bin/enable_secureboot"
            boolean r1 = r1.getProcCmdExecResult(r2)
            r0.<init>(r4, r1)
        L82:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geely.car.factory.KeyHandler.handleCommand(java.lang.String, java.lang.String):com.lge.factory.atcommand.AtCmdResult");
    }
}
