package com.yunke.lib_http.http;
public final class HttpManage {
    public static final com.yunke.lib_http.http.HttpManage INSTANCE;
    private static final String apiKey;
    private static okhttp3.OkHttpClient mOkHttpClient;

    static HttpManage()
    {
        com.yunke.lib_http.http.HttpManage.INSTANCE = new com.yunke.lib_http.http.HttpManage();
        com.yunke.lib_http.http.HttpManage.apiKey = "9316555a31774533bc3fbe87bcca5433.cJApkPi1Z8lKckPs";
        return;
    }

    private HttpManage()
    {
        return;
    }

    public static synthetic okhttp3.Response a(okhttp3.Interceptor$Chain p0)
    {
        return com.yunke.lib_http.http.HttpManage.headInterceptor$lambda$0(p0);
    }

    private final okhttp3.Interceptor headInterceptor()
    {
        this = new zq1;
        super();
        return super;
    }

    private static final okhttp3.Response headInterceptor$lambda$0(okhttp3.Interceptor$Chain p4)
    {
        p4.getClass();
        okhttp3.Request v0_5 = p4.request().newBuilder();
        String v2_4 = new StringBuilder("Bearer ");
        v2_4.append(com.yunke.lib_http.http.HttpManage.apiKey);
        return p4.proceed(v0_5.header("Authorization", v2_4.toString()).header("Content-Type", "application/json").header("Connection", "keep-alive").build());
    }

    public final com.yunke.lib_http.http.HttpManage instance()
    {
        if (com.yunke.lib_http.http.HttpManage.mOkHttpClient == null) {
            java.util.concurrent.TimeUnit v3 = java.util.concurrent.TimeUnit.SECONDS;
            com.yunke.lib_http.http.HttpManage.mOkHttpClient = new okhttp3.OkHttpClient$Builder().addInterceptor(this.headInterceptor()).connectTimeout(30, v3).writeTimeout(30, v3).readTimeout(60, v3).retryOnConnectionFailure(1).addInterceptor(new com.yunke.lib_http.http.HttpLogInterceptor()).build();
        }
        return this;
    }

    public final Object request(String p4, String p5, kotlin.coroutines.Continuation p6)
    {
        if (com.yunke.lib_http.http.HttpManage.mOkHttpClient == null) {
            this.instance();
        }
        okhttp3.Response v3_1 = okhttp3.RequestBody.Companion.create(okhttp3.MediaType.Companion.parse("application/json; charset=utf-8"), p5);
        Throwable v5_1 = com.yunke.lib_http.http.HttpManage.mOkHttpClient;
        if (v5_1 != null) {
            okhttp3.Response v3_4 = v5_1.newCall(new okhttp3.Request$Builder().url(p4).post(v3_1).build());
            if (v3_4 != null) {
                okhttp3.Response v3_5 = v3_4.execute();
                if (v3_5 != null) {
                    if (!v3_5.isSuccessful()) {
                        int v1_2 = v3_5.code();
                        StringBuilder v2_1 = new StringBuilder("Request failed with code: ");
                        v2_1.append(v1_2);
                        com.yunke.lib_http.bean.HttpRequestBean v4_5 = new com.yunke.lib_http.bean.HttpRequestBean(0, v2_1.toString());
                        kotlin.io.CloseableKt.closeFinally(v3_5, 0);
                        return v4_5;
                    } else {
                        String v6_3;
                        String v6_2 = v3_5.body();
                        if (v6_2 == null) {
                            v6_3 = "";
                        } else {
                            v6_3 = v6_2.string();
                            if (v6_3 == null) {
                            }
                        }
                        com.yunke.lib_http.bean.HttpRequestBean v4_8 = new com.yunke.lib_http.bean.HttpRequestBean(1, v6_3);
                        kotlin.io.CloseableKt.closeFinally(v3_5, 0);
                        return v4_8;
                    }
                }
            }
        }
        okhttp3.Response v3_6 = new com.yunke.lib_http.bean.HttpRequestBean;
        v3_6(0, "Request failed");
        return v3_6;
    }
}
