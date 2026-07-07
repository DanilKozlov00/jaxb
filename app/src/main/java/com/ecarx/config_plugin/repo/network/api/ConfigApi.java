package com.ecarx.config_plugin.repo.network.api;

import com.ecarx.config_plugin.repo.entity.BaseEntity;
import com.ecarx.config_plugin.repo.entity.ECarxIdRes;
import com.ecarx.config_plugin.repo.entity.EcarxInfoBody;
import com.ecarx.config_plugin.repo.network.body.MachineInfoBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Path;

/* JADX INFO: loaded from: classes.dex */
public interface ConfigApi {
    @POST("/device_platform/ecarx_device/verification/{deviceId}")
    Call<BaseEntity> deviceRegister(@Path("deviceId") String str, @Body MachineInfoBody machineInfoBody, @Header("Authorization") String str2);

    @POST("/device-platform/ecarx_device/device_activation")
    Call<ECarxIdRes> getEcarxId(@Body EcarxInfoBody ecarxInfoBody, @Header("Authorization") String str);
}
