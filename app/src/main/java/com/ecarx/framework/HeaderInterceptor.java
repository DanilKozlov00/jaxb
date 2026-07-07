package com.ecarx.framework;

import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public class HeaderInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        return chain.proceed(chain.request().newBuilder().addHeader("Accept", "application/json;responseformat=3").addHeader("X-ENV-TYPE", ConfigCompat.c()).addHeader("X-APP-ID", ConfigCompat.d()).build());
    }
}
