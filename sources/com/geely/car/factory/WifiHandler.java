package com.geely.car.factory;

import com.lge.factory.atcommand.AtCmdHandler;

/* JADX INFO: loaded from: classes.dex */
public class WifiHandler extends AtCmdHandler {
    private static final String TAG = "MPAT.Wifi";
    private WifiProcessor mWifiProcessor = WifiProcessor.getInstance();

    /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
    @Override // com.lge.factory.atcommand.AtCmdHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.lge.factory.atcommand.AtCmdResult handleCommand(java.lang.String r5, java.lang.String r6) {
        /*
            r4 = this;
            int r0 = r5.hashCode()
            r1 = -473402695(0xffffffffe3c872b9, float:-7.395231E21)
            r2 = 0
            r3 = 1
            if (r0 == r1) goto L39
            r1 = 387009485(0x17114bcd, float:4.69477E-25)
            if (r0 == r1) goto L2f
            r1 = 604557911(0x2408d257, float:2.9668464E-17)
            if (r0 == r1) goto L25
            r1 = 1476079363(0x57fb2f03, float:5.5235866E14)
            if (r0 == r1) goto L1b
            goto L43
        L1b:
            java.lang.String r0 = "WIFI_AP_CONNECTION_REQ"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L43
            r0 = 2
            goto L44
        L25:
            java.lang.String r0 = "WIFI_START_REQ"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L43
            r0 = r2
            goto L44
        L2f:
            java.lang.String r0 = "WIFI_AP_SEARCH_REQ"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L43
            r0 = r3
            goto L44
        L39:
            java.lang.String r0 = "WIFI_INIT_REQ"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L43
            r0 = 3
            goto L44
        L43:
            r0 = -1
        L44:
            switch(r0) {
                case 0: goto L80;
                case 1: goto L6f;
                case 2: goto L5e;
                case 3: goto L4d;
                default: goto L47;
            }
        L47:
            com.lge.factory.atcommand.AtCmdResult r0 = new com.lge.factory.atcommand.AtCmdResult
            r0.<init>(r5, r3)
            goto L91
        L4d:
            com.geely.car.factory.WifiProcessor r0 = r4.mWifiProcessor
            r0.setWifiEnable(r2)
            com.lge.factory.atcommand.AtCmdResult r0 = new com.lge.factory.atcommand.AtCmdResult
            com.geely.car.factory.WifiProcessor r1 = r4.mWifiProcessor
            boolean r1 = r1.getWifiEnableResult(r2)
            r0.<init>(r5, r1)
            goto L91
        L5e:
            com.geely.car.factory.WifiProcessor r0 = r4.mWifiProcessor
            r0.handleWifiAPConnect(r6)
            com.lge.factory.atcommand.AtCmdResult r0 = new com.lge.factory.atcommand.AtCmdResult
            com.geely.car.factory.WifiProcessor r1 = r4.mWifiProcessor
            boolean r1 = r1.getWifiAPConnectResult()
            r0.<init>(r5, r1)
            goto L91
        L6f:
            com.geely.car.factory.WifiProcessor r0 = r4.mWifiProcessor
            r0.handleWifiAPSearch(r6)
            com.lge.factory.atcommand.AtCmdResult r0 = new com.lge.factory.atcommand.AtCmdResult
            com.geely.car.factory.WifiProcessor r1 = r4.mWifiProcessor
            boolean r1 = r1.getWifiAPSearchResult()
            r0.<init>(r5, r1)
            goto L91
        L80:
            com.geely.car.factory.WifiProcessor r0 = r4.mWifiProcessor
            r0.setWifiEnable(r3)
            com.lge.factory.atcommand.AtCmdResult r0 = new com.lge.factory.atcommand.AtCmdResult
            com.geely.car.factory.WifiProcessor r1 = r4.mWifiProcessor
            boolean r1 = r1.getWifiEnableResult(r3)
            r0.<init>(r5, r1)
        L91:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geely.car.factory.WifiHandler.handleCommand(java.lang.String, java.lang.String):com.lge.factory.atcommand.AtCmdResult");
    }
}
