package com.ecarx.config_plugin.repo;

import android.util.Log;
import com.ecarx.config_plugin.repo.network.interceptor.HeaderInterceptor;
import com.ecarx.config_plugin.utils.impl.ConfigImplUtils;
import com.ecarx.sdk.pki.PKIAPI;
import com.ecarx.sdk.pki.UrlType;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: loaded from: classes.dex */
public class HttpUtils {
    private static HttpUtils a;
    private OkHttpClient b;
    private Retrofit c;

    public static HttpUtils a() {
        if (a == null) {
            synchronized (HttpUtils.class) {
                if (a == null) {
                    a = new HttpUtils();
                }
            }
        }
        return a;
    }

    private HttpUtils() {
        String baseUrl;
        if (this.b == null) {
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            builder.connectTimeout(20L, TimeUnit.SECONDS).readTimeout(20L, TimeUnit.SECONDS).writeTimeout(20L, TimeUnit.SECONDS).addInterceptor(new HeaderInterceptor());
            builder.addNetworkInterceptor(new HttpLoggingInterceptor(new HttpLoggingInterceptor.Logger() { // from class: com.ecarx.config_plugin.repo.HttpUtils.1
                @Override // okhttp3.logging.HttpLoggingInterceptor.Logger
                public void log(String str) {
                    HttpUtils.a("Config", str);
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
        if (ConfigImplUtils.c()) {
            baseUrl = String.valueOf("http://" + ConfigImplUtils.a());
        } else {
            baseUrl = PKIAPI.getInstance().getBaseUrl(UrlType.HTTP);
        }
        this.c = new Retrofit.Builder().baseUrl(baseUrl).client(this.b).addConverterFactory(GsonConverterFactory.create()).build();
    }

    public Retrofit b() {
        return this.c;
    }

    public <T> T a(Class<T> cls) {
        return (T) this.c.create(cls);
    }

    public static void a(String str, String str2) {
        int length = 2001 - str.length();
        while (str2.length() > length) {
            Log.i(str, str2.substring(0, length));
            str2 = str2.substring(length);
        }
        Log.i(str, str2);
    }
}
