package com.yunke.lib_http.http;
public final class HttpClient {
    public static final com.yunke.lib_http.http.HttpClient INSTANCE;
    private static okhttp3.OkHttpClient mOkHttpClient;

    static HttpClient()
    {
        void v0_1 = new com.yunke.lib_http.http.HttpClient();
        com.yunke.lib_http.http.HttpClient.INSTANCE = v0_1;
        v0_1.initOkHttpClient();
        return;
    }

    private HttpClient()
    {
        return;
    }

    private final retrofit2.Retrofit getRetrofit(String p1)
    {
        retrofit2.Retrofit v0_0 = new retrofit2.Retrofit$Builder;
        v0_0();
        retrofit2.Retrofit v0_3 = v0_0.baseUrl(p1).client(com.yunke.lib_http.http.HttpClient.mOkHttpClient).addConverterFactory(com.yunke.lib_http.http.ApiGsonConverterFactory.Companion.create()).addCallAdapterFactory(new rn0()).build();
        v0_3.getClass();
        return v0_3;
    }

    private final okhttp3.Interceptor headerInterceptor()
    {
        this = new com.yunke.lib_http.http.HttpClient$headerInterceptor$$inlined$invoke$1;
        this();
        return this;
    }

    private final void initOkHttpClient()
    {
        try {
            com.yunke.lib_http.http.HttpLogInterceptor v0_9 = java.util.concurrent.TimeUnit.SECONDS;
            okhttp3.OkHttpClient v3_8 = new okhttp3.OkHttpClient$Builder().retryOnConnectionFailure(1).addInterceptor(new com.yunke.lib_http.http.ApiPathInterceptor()).addInterceptor(new com.yunke.lib_http.http.NetworkAvailabilityInterceptor(com.yunke.lib_common.BaseApplication.getContext())).addInterceptor(this.headerInterceptor()).addInterceptor(new com.yunke.lib_http.http.TimeoutInterceptor()).addInterceptor(new com.yunke.lib_http.http.HttpErrorInterceptor()).addInterceptor(new com.yunke.lib_http.http.TokenExpiredInterceptor()).connectTimeout(30, v0_9).writeTimeout(30, v0_9).readTimeout(60, v0_9);
        } catch (okhttp3.OkHttpClient v3_10) {
            com.yunke.lib_http.http.HttpLogInterceptor v0_15 = new StringBuilder("err: ");
            v0_15.append(v3_10);
            com.yunke.lib_common.util.LogUtil.e("okhttp", v0_15.toString());
            return;
        }
        if (com.yunke.lib_http.http.HttpClient.mOkHttpClient == null) {
            v3_8.addInterceptor(new com.yunke.lib_http.http.HttpLogInterceptor());
            com.yunke.lib_http.http.HttpClient.mOkHttpClient = v3_8.build();
        }
        return;
    }

    public final Object create(Class p1, String p2)
    {
        p1.getClass();
        p2.getClass();
        return this.getRetrofit(p2).create(p1);
    }
}
