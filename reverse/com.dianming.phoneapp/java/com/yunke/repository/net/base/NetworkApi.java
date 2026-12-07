package com.yunke.repository.net.base;
public abstract class NetworkApi implements com.yunke.repository.net.environment.IEnvironment {
    public static final com.yunke.repository.net.base.NetworkApi$Companion Companion;
    private static com.yunke.repository.net.base.INetworkRequiredInfo iNetworkRequiredInfo;
    private static boolean mIsFormal;
    private static final java.util.HashMap retrofitHashMap;
    private String mBaseUrl;
    private okhttp3.OkHttpClient mOkHttpClient;

    static NetworkApi()
    {
        com.yunke.repository.net.base.NetworkApi.Companion = new com.yunke.repository.net.base.NetworkApi$Companion(0);
        com.yunke.repository.net.base.NetworkApi.retrofitHashMap = new java.util.HashMap();
        com.yunke.repository.net.base.NetworkApi.mIsFormal = 1;
        return;
    }

    public NetworkApi()
    {
        if (!com.yunke.repository.net.base.NetworkApi.mIsFormal) {
            String v0_1 = this.getTest();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "test");
            this.mBaseUrl = v0_1;
        }
        String v0_2 = this.getFormal();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "formal");
        this.mBaseUrl = v0_2;
        return;
    }

    public static final synthetic void access$setINetworkRequiredInfo$cp(com.yunke.repository.net.base.INetworkRequiredInfo p0)
    {
        com.yunke.repository.net.base.NetworkApi.iNetworkRequiredInfo = p0;
        return;
    }

    private final okhttp3.OkHttpClient getOkHttpClient()
    {
        if (this.mOkHttpClient == null) {
            okhttp3.OkHttpClient v0_4 = new okhttp3.OkHttpClient$Builder();
            v0_4.addInterceptor(new com.yunke.repository.net.interceptor.RequestHeaderInterceptor(com.yunke.repository.net.base.NetworkApi.iNetworkRequiredInfo));
            v0_4.addInterceptor(new okhttp3.logging.HttpLoggingInterceptor(0, 1, 0).setLevel(okhttp3.logging.HttpLoggingInterceptor$Level.BODY));
            this.mOkHttpClient = v0_4.build();
        }
        okhttp3.OkHttpClient v0_2 = this.mOkHttpClient;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
        return v0_2;
    }

    private final retrofit2.Retrofit getRetrofit(Class p5)
    {
        java.util.HashMap v0 = com.yunke.repository.net.base.NetworkApi.retrofitHashMap;
        retrofit2.Retrofit v1_0 = this.mBaseUrl;
        String v2_4 = p5.getName();
        StringBuilder v3_3 = new StringBuilder();
        v3_3.append(v1_0);
        v3_3.append(v2_4);
        if (v0.get(v3_3.toString()) == null) {
            retrofit2.Retrofit v1_3 = new retrofit2.Retrofit$Builder();
            v1_3.baseUrl(this.mBaseUrl);
            v1_3.client(this.getOkHttpClient());
            v1_3.addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create());
            retrofit2.Retrofit v1_4 = v1_3.build();
            String v2_3 = this.mBaseUrl;
            String v5_1 = p5.getName();
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append(v2_3);
            v3_1.append(v5_1);
            v0.put(v3_1.toString(), v1_4);
            return v1_4;
        } else {
            retrofit2.Retrofit v1_5 = this.mBaseUrl;
            String v5_3 = p5.getName();
            String v2_6 = new StringBuilder();
            v2_6.append(v1_5);
            v2_6.append(v5_3);
            return ((retrofit2.Retrofit) v0.get(v2_6.toString()));
        }
    }

    protected final Object getService(Class p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "service");
        retrofit2.Retrofit v0_1 = this.getRetrofit(p2);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
        return v0_1.create(p2);
    }
}
