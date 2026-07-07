package com.ecarx.sdk.tsp.impl;

import com.ecarx.sdk.tsp.IAuthType;

/* JADX INFO: loaded from: classes.dex */
final class AuthType implements IAuthType {
    private static final int NoneWaySSLAuth = 2;
    private static final int OneWaySSLAuth = 1;
    public static final String PROP_PERSIST_TSP_AUTH_TYPE = "persist.sys.tsp_auth";
    private static final int TwoWaySSLAuth = 0;
    private int authType;

    public AuthType(int i) {
        if (i != 2 && i != 1 && i != 0) {
            this.authType = 0;
        } else {
            this.authType = i;
        }
    }

    @Override // com.ecarx.sdk.tsp.IAuthType
    public boolean isNoneWaySSLAuth() {
        return this.authType == 2;
    }

    @Override // com.ecarx.sdk.tsp.IAuthType
    public boolean isOneWaySSLAuth() {
        return this.authType == 1;
    }

    @Override // com.ecarx.sdk.tsp.IAuthType
    public boolean isTwoWaySSLAuth() {
        return this.authType == 0;
    }

    @Override // com.ecarx.sdk.tsp.IAuthType
    public String string() {
        return this.authType + "";
    }
}
