package com.ecarx.config_plugin.repo.network.interceptor;

import com.ecarx.config_plugin.utils.impl.AppApiImplUtils;
import com.ecarx.config_plugin.utils.impl.SysApiImplUtils;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public class HeaderInterceptor implements Interceptor {
    public static final String a = "ihu_i8V00";
    private static final String b = "HeaderInterceptor";
    private static final String c = "Accept";
    private static final String d = "Content-Type";
    private static final String e = "X-ENV-TYPE";
    private static final String f = "X-APP-ID";
    private static final String g = "requestId";
    private static final String h = "timestamp";
    private static final String i = "Accept-Language";
    private static final String j = "application/json;responseformat=1";
    private static final String k = "application/json";
    private static final String l = "ihu_info_sync";

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        return chain.proceed(chain.request().newBuilder().addHeader(c, j).addHeader(d, k).addHeader(g, AppApiImplUtils.b()).addHeader(h, AppApiImplUtils.a()).addHeader(e, SysApiImplUtils.b()).addHeader(f, l).build());
    }
}
