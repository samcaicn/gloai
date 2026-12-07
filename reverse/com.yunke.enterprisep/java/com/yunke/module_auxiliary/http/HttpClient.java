package com.yunke.module_auxiliary.http;
public final class HttpClient {
    public static final com.yunke.module_auxiliary.http.HttpClient INSTANCE;
    private static final String TAG;
    private static okhttp3.OkHttpClient mOkHttpClient;

    public static HttpClient()
    {
        void v0_1 = new com.yunke.module_auxiliary.http.HttpClient();
        com.yunke.module_auxiliary.http.HttpClient.INSTANCE = v0_1;
        com.yunke.module_auxiliary.http.HttpClient.TAG = "HttpClient";
        v0_1.initOkHttpClient();
        return;
    }

    private HttpClient()
    {
        return;
    }

    public static synthetic void a(String p0)
    {
        com.yunke.module_auxiliary.http.HttpClient.initOkHttpClient$lambda$0(p0);
        return;
    }

    private final retrofit2.Retrofit getRetrofit(String p2)
    {
        retrofit2.Retrofit v2_3 = new retrofit2.Retrofit$Builder().baseUrl(p2).client(com.yunke.module_auxiliary.http.HttpClient.mOkHttpClient).addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create()).addCallAdapterFactory(com.jakewharton.retrofit2.adapter.kotlin.coroutines.CoroutineCallAdapterFactory.Companion.create()).build();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "build(...)");
        return v2_3;
    }

    private final okhttp3.Interceptor headerInterceptor()
    {
        return new com.yunke.module_auxiliary.http.HttpClient$headerInterceptor$$inlined$invoke$1();
    }

    private final void initOkHttpClient()
    {
        try {
            okhttp3.logging.HttpLoggingInterceptor v1_8 = java.util.concurrent.TimeUnit.SECONDS;
            okhttp3.OkHttpClient v0_4 = new okhttp3.OkHttpClient$Builder().retryOnConnectionFailure(1).addInterceptor(this.headerInterceptor()).connectTimeout(30, v1_8).writeTimeout(30, v1_8).readTimeout(60, v1_8);
        } catch (okhttp3.OkHttpClient v0_5) {
            okhttp3.logging.HttpLoggingInterceptor v1_3 = new StringBuilder("err: ");
            v1_3.append(v0_5);
            com.yunke.module_auxiliary.util.LogUtil.e("okhttp", v1_3.toString());
            return;
        }
        if (com.yunke.module_auxiliary.http.HttpClient.mOkHttpClient != null) {
            return;
        } else {
            okhttp3.logging.HttpLoggingInterceptor v1_6 = new okhttp3.logging.HttpLoggingInterceptor(new com.google.android.exoplayer2.offline.b());
            v1_6.level(okhttp3.logging.HttpLoggingInterceptor$Level.BODY);
            v0_4.addInterceptor(v1_6);
            com.yunke.module_auxiliary.http.HttpClient.mOkHttpClient = v0_4.build();
            return;
        }
    }

    private static final void initOkHttpClient$lambda$0(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "message");
        if (p2.length() < 2000) {
            String v0_2 = com.yunke.module_auxiliary.http.HttpClient.TAG;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "TAG");
            com.yunke.module_auxiliary.util.LogUtil.w(v0_2, p2);
        }
        return;
    }

    public final Object create(Class p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "service");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "baseUrl");
        return this.getRetrofit(p3).create(p2);
    }
}
