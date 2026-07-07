package com.ecarx.changeenv;

import io.reactivex.Observable;
import retrofit2.http.Body;
import retrofit2.http.PUT;
import retrofit2.http.Path;

/* JADX INFO: loaded from: classes.dex */
public interface ConfigApi {
    @PUT("/device-platform/ecarx_device/config/{deviceId}")
    Observable<Object> a(@Path("deviceId") String str, @Body SyncEnvBody syncEnvBody);
}
