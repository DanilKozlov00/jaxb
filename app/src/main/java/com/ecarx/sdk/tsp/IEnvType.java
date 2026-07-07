package com.ecarx.sdk.tsp;

/* JADX INFO: loaded from: classes.dex */
public interface IEnvType {
    boolean isDevelopment();

    boolean isProductionEnv();

    boolean isStagingEnv();

    boolean isTestingEnv();

    String string();
}
