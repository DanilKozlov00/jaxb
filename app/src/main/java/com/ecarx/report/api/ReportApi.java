package com.ecarx.report.api;

import io.reactivex.Observable;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.PUT;

/* JADX INFO: loaded from: classes.dex */
public interface ReportApi {
    @POST("device-platform/ecarx_remote_ihu_log/platform_activeUpload")
    Observable<ActiveCodeMsg> active(@Body ActiveRequest activeRequest);

    @PUT("device-platform/ecarx_remote_ihu_log/update/uploadstatus")
    Observable<ReportCodeMsg> report(@Body ReportRequest reportRequest);
}
