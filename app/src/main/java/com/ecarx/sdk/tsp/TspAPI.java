package com.ecarx.sdk.tsp;

import android.content.Context;
import com.ecarx.sdk.tsp.impl.TspAPIImpl;

/* JADX INFO: loaded from: classes.dex */
public abstract class TspAPI {
    private static final String TAG = "TspAPI";

    public abstract IAuthType getAuthType();

    public abstract IEnvType getEnvType();

    public abstract String getHttpHost();

    public abstract String getMqttHost();

    public static TspAPI create(Context context) {
        return new TspAPIImpl(context);
    }
}
