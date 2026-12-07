package com.yunke.base.network.hbx;
public final class HBXHttpConfig implements com.android.sdk.net.core.provider.HttpConfig {
    public static final com.yunke.base.network.hbx.HBXHttpConfig$Companion Companion;

    static HBXHttpConfig()
    {
        com.yunke.base.network.hbx.HBXHttpConfig.Companion = new com.yunke.base.network.hbx.HBXHttpConfig$Companion(0);
        return;
    }

    public HBXHttpConfig()
    {
        return;
    }

    public static synthetic boolean a(String p0, javax.net.ssl.SSLSession p1)
    {
        return com.yunke.base.network.hbx.HBXHttpConfig.e(p0, p1);
    }

    public static final synthetic void b(com.yunke.base.network.hbx.HBXHttpConfig p0, okhttp3.OkHttpClient$a p1)
    {
        p0.d(p1);
        return;
    }

    private final void c(okhttp3.OkHttpClient$a p2)
    {
        com.yunke.base.utils.g.b(new com.yunke.base.network.hbx.HBXHttpConfig$configDebugIfNeeded$1(p2));
        com.yunke.base.utils.g.b(new com.yunke.base.network.hbx.HBXHttpConfig$configDebugIfNeeded$2(this, p2));
        return;
    }

    private final void d(okhttp3.OkHttpClient$a p3)
    {
        okhttp3.OkHttpClient$a v2_2 = com.android.sdk.net.core.https.HttpsUtils.getSslSocketFactory(0, 0, 0);
        javax.net.ssl.SSLSocketFactory v0 = v2_2.sSLSocketFactory;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0, "sSLSocketFactory");
        okhttp3.OkHttpClient$a v2_3 = v2_2.trustManager;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "trustManager");
        p3.T(v0, v2_3).N(new com.yunke.base.network.hbx.b());
        return;
    }

    private static final boolean e(String p0, javax.net.ssl.SSLSession p1)
    {
        return 1;
    }

    public String baseUrl()
    {
        return "https://huibo.baidu.com";
    }

    public void configHttp(okhttp3.OkHttpClient$a p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "builder");
        com.yunke.base.network.hbx.a v0_2 = java.util.concurrent.TimeUnit.SECONDS;
        p5.e(10, v0_2).R(30, v0_2).U(30, v0_2);
        com.yunke.base.network.hbx.a.a.a(p5);
        this.c(p5);
        return;
    }

    public boolean configRetrofit(okhttp3.OkHttpClient p1, retrofit2.Retrofit$Builder p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "okHttpClient");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "builder");
        return 0;
    }
}
