package com.ecarx.sdk.tsp.impl;

import android.content.Context;
import com.ecarx.sdk.tsp.IAuthType;
import com.ecarx.sdk.tsp.IEnvType;
import com.ecarx.sdk.tsp.TspAPI;

/* JADX INFO: loaded from: classes.dex */
public final class TspAPIImpl extends TspAPI {
    private Context context;

    public TspAPIImpl(Context context) {
        this.context = context.getApplicationContext();
    }

    @Override // com.ecarx.sdk.tsp.TspAPI
    public String getHttpHost() {
        return "api.xchanger.cn";
    }

    @Override // com.ecarx.sdk.tsp.TspAPI
    public String getMqttHost() {
        return TspConstant.MQTT_SERVER_HOST;
    }

    @Override // com.ecarx.sdk.tsp.TspAPI
    public IEnvType getEnvType() {
        return new EnvType(PropertiesUtil.getStringProp(this.context, "persist.sys.tsp_env"));
    }

    @Override // com.ecarx.sdk.tsp.TspAPI
    public IAuthType getAuthType() {
        return new AuthType(PropertiesUtil.getIntProp(this.context, AuthType.PROP_PERSIST_TSP_AUTH_TYPE));
    }
}
