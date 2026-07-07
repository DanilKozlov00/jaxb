package com.ecarx.sdk.tsp.impl;

import com.ecarx.sdk.tsp.IEnvType;

/* JADX INFO: loaded from: classes.dex */
final class EnvType implements IEnvType {
    private static final String DEVELOPMENT = "development";
    private static final String PRODUCTION = "production";
    public static final String PROP_PERSIST_TSP_ENV_TYPE = "persist.sys.tsp_env";
    private static final String STAGING = "staging";
    private static final String TESTING = "testing";
    private String envType;

    public EnvType(String str) {
        if (str == null || (!str.equals(PRODUCTION) && !str.equals(STAGING) && !str.equals(TESTING) && !str.equals(DEVELOPMENT))) {
            this.envType = PRODUCTION;
        } else {
            this.envType = str;
        }
    }

    @Override // com.ecarx.sdk.tsp.IEnvType
    public boolean isProductionEnv() {
        return this.envType.equals(PRODUCTION);
    }

    @Override // com.ecarx.sdk.tsp.IEnvType
    public boolean isStagingEnv() {
        return this.envType.equals(STAGING);
    }

    @Override // com.ecarx.sdk.tsp.IEnvType
    public boolean isTestingEnv() {
        return this.envType.equals(TESTING);
    }

    @Override // com.ecarx.sdk.tsp.IEnvType
    public boolean isDevelopment() {
        return this.envType.equals(DEVELOPMENT);
    }

    @Override // com.ecarx.sdk.tsp.IEnvType
    public String string() {
        return this.envType;
    }
}
