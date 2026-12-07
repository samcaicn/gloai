package com.yunke.base.network;
public final class YKHttpConfig implements com.android.sdk.net.core.provider.HttpConfig {
    public static final com.yunke.base.network.YKHttpConfig$Companion Companion;
    public final j4.a a;
    public final com.yunke.base.network.environment.a b;

    static YKHttpConfig()
    {
        com.yunke.base.network.YKHttpConfig.Companion = new com.yunke.base.network.YKHttpConfig$Companion(0);
        return;
    }

    public YKHttpConfig(j4.a p2, com.yunke.base.network.environment.a p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "getToken");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "environmentProvider");
        this.a = p2;
        this.b = p3;
        return;
    }

    public static synthetic boolean a(String p0, javax.net.ssl.SSLSession p1)
    {
        return com.yunke.base.network.YKHttpConfig.e(p0, p1);
    }

    public static final synthetic void b(com.yunke.base.network.YKHttpConfig p0, okhttp3.OkHttpClient$a p1)
    {
        p0.d(p1);
        return;
    }

    public static final boolean e(String p0, javax.net.ssl.SSLSession p1)
    {
        return 1;
    }

    public String baseUrl()
    {
        return this.b.a().getBaseUrl();
    }

    public final void c(okhttp3.OkHttpClient$a p2)
    {
        com.yunke.base.utils.g.b(new com.yunke.base.network.YKHttpConfig$configDebugIfNeeded$1(p2));
        com.yunke.base.utils.g.b(new com.yunke.base.network.YKHttpConfig$configDebugIfNeeded$2(this, p2));
        return;
    }

    public void configHttp(okhttp3.OkHttpClient$a p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "builder");
        com.yunke.base.network.protocol.ApiProtocol v0_2 = java.util.concurrent.TimeUnit.SECONDS;
        p5.e(15, v0_2).R(120, v0_2).U(120, v0_2);
        com.yunke.base.network.protocol.ApiProtocol.a.b(p5, this.a);
        this.c(p5);
        return;
    }

    public boolean configRetrofit(okhttp3.OkHttpClient p1, retrofit2.Retrofit$Builder p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "okHttpClient");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "builder");
        return 0;
    }

    public final void d(okhttp3.OkHttpClient$a p3)
    {
        okhttp3.OkHttpClient$a v2_2 = com.android.sdk.net.core.https.HttpsUtils.getSslSocketFactory(0, 0, 0);
        javax.net.ssl.SSLSocketFactory v0 = v2_2.sSLSocketFactory;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0, "sSLSocketFactory");
        okhttp3.OkHttpClient$a v2_3 = v2_2.trustManager;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "trustManager");
        p3.T(v0, v2_3).N(new com.yunke.base.network.b());
        return;
    }
}
