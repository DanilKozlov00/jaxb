package com.ecarx.framework;

import android.util.Log;
import com.ecarx.sdk.pki.PKIAPI;
import com.ecarx.sdk.pki.UrlType;
import com.google.gson.Gson;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: loaded from: classes.dex */
public class ApiClient {
    private Retrofit a;
    private OkHttpClient b;

    private ApiClient() {
    }

    private static class Holder {
        private static ApiClient a = new ApiClient();

        private Holder() {
        }
    }

    public static ApiClient a() {
        return Holder.a;
    }

    public void b() {
        if (this.b == null) {
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            builder.connectTimeout(60L, TimeUnit.SECONDS).readTimeout(60L, TimeUnit.SECONDS).writeTimeout(60L, TimeUnit.SECONDS).addInterceptor(new HeaderInterceptor());
            builder.addNetworkInterceptor(new HttpLoggingInterceptor(new HttpLoggingInterceptor.Logger() { // from class: com.ecarx.framework.ApiClient.1
                @Override // okhttp3.logging.HttpLoggingInterceptor.Logger
                public void log(String str) {
                    Log.w("TAG", str);
                }
            }).setLevel(HttpLoggingInterceptor.Level.BODY));
            SSLSocketFactory sSLSocketFactory = PKIAPI.getInstance().getSSLSocketFactory();
            X509TrustManager x509TrustManager = PKIAPI.getInstance().getX509TrustManager();
            HostnameVerifier hostnameVerifier = PKIAPI.getInstance().getHostnameVerifier();
            try {
                builder.sslSocketFactory(sSLSocketFactory, x509TrustManager);
                builder.hostnameVerifier(hostnameVerifier);
            } catch (NullPointerException e) {
                e.printStackTrace();
            }
            this.b = builder.build();
        }
        if (this.a == null) {
            this.a = new Retrofit.Builder().baseUrl(PKIAPI.getInstance().getBaseUrl(UrlType.HTTP)).client(this.b).addCallAdapterFactory(RxJava2CallAdapterFactory.create()).addConverterFactory(GsonConverterFactory.create(new Gson())).build();
        }
    }

    public <T> T a(Class<T> cls) {
        return (T) this.a.create(cls);
    }
}
