package com.geely.car.factory;

import com.lge.factory.atcommand.AtCmdHandler;

/* JADX INFO: loaded from: classes.dex */
public class MpModeHandler extends AtCmdHandler {
    private static final String TAG = "MPAT.MpMode";
    private MicomProcessor mMicomProcessor = MicomProcessor.getInstance();

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025  */
    @Override // com.lge.factory.atcommand.AtCmdHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.lge.factory.atcommand.AtCmdResult handleCommand(java.lang.String r10, java.lang.String r11) {
        /*
            r9 = this;
            int r0 = r10.hashCode()
            r1 = -1762049010(0xffffffff96f9440e, float:-4.0271068E-25)
            r2 = 0
            r3 = 1
            if (r0 == r1) goto L1b
            r1 = 228374430(0xd9cb79e, float:9.6584465E-31)
            if (r0 == r1) goto L11
            goto L25
        L11:
            java.lang.String r0 = "MP_MODE_ON_REQ"
            boolean r0 = r10.equals(r0)
            if (r0 == 0) goto L25
            r0 = r2
            goto L26
        L1b:
            java.lang.String r0 = "MP_MODE_OFF_REQ"
            boolean r0 = r10.equals(r0)
            if (r0 == 0) goto L25
            r0 = r3
            goto L26
        L25:
            r0 = -1
        L26:
            r1 = 5
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 6
            r8 = 2608(0xa30, float:3.655E-42)
            switch(r0) {
                case 0: goto L5b;
                case 1: goto L36;
                default: goto L30;
            }
        L30:
            com.lge.factory.atcommand.AtCmdResult r1 = new com.lge.factory.atcommand.AtCmdResult
            r1.<init>(r10, r2)
            goto L80
        L36:
            byte[] r0 = new byte[r7]
            r0[r2] = r3
            r0[r3] = r3
            r0[r6] = r2
            com.geely.car.factory.MicomProcessor r3 = r9.mMicomProcessor
            byte r3 = r3.hiByte(r8)
            r0[r5] = r3
            com.geely.car.factory.MicomProcessor r3 = r9.mMicomProcessor
            byte r3 = r3.loByte(r8)
            r0[r4] = r3
            r0[r1] = r2
            com.geely.car.factory.MicomProcessor r1 = r9.mMicomProcessor
            r1.doHandleMicomRequest(r0)
            com.lge.factory.atcommand.AtCmdResult r1 = new com.lge.factory.atcommand.AtCmdResult
            r1.<init>(r10)
            goto L80
        L5b:
            byte[] r0 = new byte[r7]
            r0[r2] = r3
            r0[r3] = r3
            r0[r6] = r2
            com.geely.car.factory.MicomProcessor r2 = r9.mMicomProcessor
            byte r2 = r2.hiByte(r8)
            r0[r5] = r2
            com.geely.car.factory.MicomProcessor r2 = r9.mMicomProcessor
            byte r2 = r2.loByte(r8)
            r0[r4] = r2
            r0[r1] = r3
            com.geely.car.factory.MicomProcessor r1 = r9.mMicomProcessor
            r1.doHandleMicomRequest(r0)
            com.lge.factory.atcommand.AtCmdResult r1 = new com.lge.factory.atcommand.AtCmdResult
            r1.<init>(r10)
        L80:
            r0 = r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geely.car.factory.MpModeHandler.handleCommand(java.lang.String, java.lang.String):com.lge.factory.atcommand.AtCmdResult");
    }
}
