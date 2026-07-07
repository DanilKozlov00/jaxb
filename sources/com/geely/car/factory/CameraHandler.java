package com.geely.car.factory;

import com.lge.factory.atcommand.AtCmdHandler;

/* JADX INFO: loaded from: classes.dex */
public class CameraHandler extends AtCmdHandler {
    private static final String TAG = "MPAT.Camera";
    private ModeProcessor mModeProcessor = ModeProcessor.getInstance();
    private UtilProcessor mUtilProcessor = UtilProcessor.getInstance();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003d  */
    @Override // com.lge.factory.atcommand.AtCmdHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.lge.factory.atcommand.AtCmdResult handleCommand(java.lang.String r5, java.lang.String r6) {
        /*
            r4 = this;
            int r0 = r5.hashCode()
            r1 = 0
            r2 = 3
            r3 = 1
            switch(r0) {
                case -1589397223: goto L33;
                case 116074792: goto L29;
                case 626401597: goto L1f;
                case 1986858575: goto L15;
                case 2016571891: goto Lb;
                default: goto La;
            }
        La:
            goto L3d
        Lb:
            java.lang.String r0 = "REAR_OFF_REQ"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L3d
            r0 = r3
            goto L3e
        L15:
            java.lang.String r0 = "DVR_OFF_REQ"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L3d
            r0 = r2
            goto L3e
        L1f:
            java.lang.String r0 = "DVR_ON_REQ"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L3d
            r0 = 2
            goto L3e
        L29:
            java.lang.String r0 = "DVR_CHECK_REQ"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L3d
            r0 = 4
            goto L3e
        L33:
            java.lang.String r0 = "REAR_ON_REQ"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L3d
            r0 = r1
            goto L3e
        L3d:
            r0 = -1
        L3e:
            switch(r0) {
                case 0: goto L77;
                case 1: goto L6b;
                case 2: goto L5f;
                case 3: goto L53;
                case 4: goto L47;
                default: goto L41;
            }
        L41:
            com.lge.factory.atcommand.AtCmdResult r0 = new com.lge.factory.atcommand.AtCmdResult
            r0.<init>(r5, r3)
            goto L83
        L47:
            com.lge.factory.atcommand.AtCmdResult r0 = new com.lge.factory.atcommand.AtCmdResult
            com.geely.car.factory.UtilProcessor r1 = r4.mUtilProcessor
            boolean r1 = r1.getIsDvrConnectedByLog()
            r0.<init>(r5, r1)
            goto L83
        L53:
            com.lge.factory.atcommand.AtCmdResult r0 = new com.lge.factory.atcommand.AtCmdResult
            com.geely.car.factory.ModeProcessor r3 = r4.mModeProcessor
            boolean r1 = r3.startCameraTestApp(r2, r1)
            r0.<init>(r5, r1)
            goto L83
        L5f:
            com.lge.factory.atcommand.AtCmdResult r0 = new com.lge.factory.atcommand.AtCmdResult
            com.geely.car.factory.ModeProcessor r1 = r4.mModeProcessor
            boolean r1 = r1.startCameraTestApp(r2, r3)
            r0.<init>(r5, r1)
            goto L83
        L6b:
            com.lge.factory.atcommand.AtCmdResult r0 = new com.lge.factory.atcommand.AtCmdResult
            com.geely.car.factory.ModeProcessor r2 = r4.mModeProcessor
            boolean r1 = r2.setParkingAssistCameraEnable(r1)
            r0.<init>(r5, r1)
            goto L83
        L77:
            com.lge.factory.atcommand.AtCmdResult r0 = new com.lge.factory.atcommand.AtCmdResult
            com.geely.car.factory.ModeProcessor r1 = r4.mModeProcessor
            boolean r1 = r1.setParkingAssistCameraEnable(r3)
            r0.<init>(r5, r1)
        L83:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geely.car.factory.CameraHandler.handleCommand(java.lang.String, java.lang.String):com.lge.factory.atcommand.AtCmdResult");
    }
}
