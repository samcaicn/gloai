package com.yunke.auxiliary.http;
public final class HttpClient {
    public static final com.yunke.auxiliary.http.HttpClient INSTANCE;
    private static final String TAG;
    private static okhttp3.OkHttpClient mOkHttpClient;

    public static synthetic void $r8$lambda$a8VXUF9ohvF2XyuoXTRRnDlufBM(String p0)
    {
        com.yunke.auxiliary.http.HttpClient.initOkHttpClient$lambda$0(p0);
        return;
    }

    static HttpClient()
    {
        void v0_1 = new com.yunke.auxiliary.http.HttpClient();
        com.yunke.auxiliary.http.HttpClient.INSTANCE = v0_1;
        com.yunke.auxiliary.http.HttpClient.TAG = "HttpClient";
        v0_1.initOkHttpClient();
        return;
    }

    private HttpClient()
    {
        return;
    }

    private final retrofit2.Retrofit getRetrofit(String p2)
    {
        retrofit2.Retrofit v2_3 = new retrofit2.Retrofit$Builder().baseUrl(p2).client(com.yunke.auxiliary.http.HttpClient.mOkHttpClient).addConverterFactory(((retrofit2.Converter$Factory) retrofit2.converter.gson.GsonConverterFactory.create())).addCallAdapterFactory(((retrofit2.CallAdapter$Factory) com.jakewharton.retrofit2.adapter.kotlin.coroutines.CoroutineCallAdapterFactory.Companion.create())).build();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "build(...)");
        return v2_3;
    }

    private final okhttp3.Interceptor headerInterceptor()
    {
        return ((okhttp3.Interceptor) new com.yunke.auxiliary.http.HttpClient$headerInterceptor$$inlined$invoke$1());
    }

    private final void initOkHttpClient()
    {
        try {
            okhttp3.OkHttpClient v0_4 = new okhttp3.OkHttpClient$Builder().retryOnConnectionFailure(1).addInterceptor(this.headerInterceptor()).connectTimeout(30, java.util.concurrent.TimeUnit.SECONDS).writeTimeout(30, java.util.concurrent.TimeUnit.SECONDS).readTimeout(60, java.util.concurrent.TimeUnit.SECONDS);
        } catch (okhttp3.OkHttpClient v0_5) {
            com.yunke.auxiliary.util.LogUtil.e("okhttp", new StringBuilder("err: ").append(v0_5).toString());
            return;
        }
        if (com.yunke.auxiliary.http.HttpClient.mOkHttpClient != null) {
            return;
        } else {
            okhttp3.Interceptor v1_8 = new okhttp3.logging.HttpLoggingInterceptor(new com.yunke.auxiliary.http.HttpClient$$ExternalSyntheticLambda0());
            v1_8.level(okhttp3.logging.HttpLoggingInterceptor$Level.BODY);
            v0_4.addInterceptor(((okhttp3.Interceptor) v1_8));
            com.yunke.auxiliary.http.HttpClient.mOkHttpClient = v0_4.build();
            return;
        }
    }

    private static final void initOkHttpClient$lambda$0(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "message");
        if (p2.length() < 2000) {
            String v0_2 = com.yunke.auxiliary.http.HttpClient.TAG;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "TAG");
            com.yunke.auxiliary.util.LogUtil.w(v0_2, p2);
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
