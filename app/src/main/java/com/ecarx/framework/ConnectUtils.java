package com.ecarx.framework;

/* JADX INFO: loaded from: classes.dex */
public class ConnectUtils {
    private ConnectUtils() {
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(android.content.Context r5) {
        /*
            r2 = 0
            r1 = 1
            java.lang.String r0 = "connectivity"
            java.lang.Object r0 = r5.getSystemService(r0)
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0
            if (r0 != 0) goto Le
        Ld:
            return r2
        Le:
            android.net.NetworkInfo r3 = r0.getNetworkInfo(r2)
            android.net.NetworkInfo r4 = r0.getNetworkInfo(r1)
            android.net.NetworkInfo r0 = r0.getActiveNetworkInfo()
            if (r0 != 0) goto L3d
            if (r3 == 0) goto L2d
            boolean r0 = r3.isConnected()
            if (r0 != 0) goto L2a
            boolean r0 = r3.isConnectedOrConnecting()
            if (r0 == 0) goto L2d
        L2a:
            r0 = r1
        L2b:
            r2 = r0
            goto Ld
        L2d:
            if (r4 == 0) goto L5b
            boolean r0 = r4.isConnected()
            if (r0 != 0) goto L3b
            boolean r0 = r4.isConnectedOrConnecting()
            if (r0 == 0) goto L5b
        L3b:
            r0 = r1
            goto L2b
        L3d:
            boolean r4 = r0.isConnected()
            if (r4 != 0) goto L49
            boolean r0 = r0.isConnectedOrConnecting()
            if (r0 == 0) goto L5b
        L49:
            if (r3 == 0) goto L5b
            boolean r0 = r3.isConnected()
            if (r0 != 0) goto L57
            boolean r0 = r3.isConnectedOrConnecting()
            if (r0 == 0) goto L59
        L57:
            r0 = r1
            goto L2b
        L59:
            r0 = r1
            goto L2b
        L5b:
            r0 = r2
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ecarx.framework.ConnectUtils.a(android.content.Context):boolean");
    }
}
