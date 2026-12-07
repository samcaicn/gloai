package com.yunke.guitask.api;
public final class a {
    public static final com.yunke.guitask.api.a a;

    static a()
    {
        com.yunke.guitask.api.a.a = new com.yunke.guitask.api.a();
        return;
    }

    private a()
    {
        return;
    }

    public final com.yunke.guitask.api.g a()
    {
        com.yunke.guitask.api.g v3_0 = new okhttp3.logging.HttpLoggingInterceptor;
        v3_0(0, 1, 0);
        v3_0.b(okhttp3.logging.HttpLoggingInterceptor$Level.BODY);
        String v0_3 = java.util.concurrent.TimeUnit.SECONDS;
        com.yunke.guitask.api.g v3_9 = new retrofit2.Retrofit$Builder().baseUrl("https://ark.cn-beijing.volces.com/").client(new okhttp3.OkHttpClient$a().a(v3_0).a(new com.yunke.guitask.api.a$a()).e(30, v0_3).R(60, v0_3).U(60, v0_3).c()).addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create()).build().create(com.yunke.guitask.api.g);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_9, "create(...)");
        return ((com.yunke.guitask.api.g) v3_9);
    }
}
