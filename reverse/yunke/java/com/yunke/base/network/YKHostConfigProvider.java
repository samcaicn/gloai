package com.yunke.base.network;
public final class YKHostConfigProvider implements com.android.sdk.net.HostConfigProvider {
    public final j4.a a;
    public final com.yunke.base.network.environment.a b;
    public final kotlin.c c;
    public final kotlin.c d;
    public final kotlin.c e;

    public YKHostConfigProvider(j4.a p2, com.yunke.base.network.environment.a p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "getToken");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "environmentProvider");
        this.a = p2;
        this.b = p3;
        this.c = kotlin.d.a(new com.yunke.base.network.YKHostConfigProvider$httpConfig$2(this));
        this.d = kotlin.d.a(com.yunke.base.network.YKHostConfigProvider$apiHandler$2.INSTANCE);
        this.e = kotlin.d.a(com.yunke.base.network.YKHostConfigProvider$exceptionFactory$2.INSTANCE);
        return;
    }

    public static final synthetic com.yunke.base.network.environment.a a(com.yunke.base.network.YKHostConfigProvider p0)
    {
        return p0.b;
    }

    public static final synthetic j4.a b(com.yunke.base.network.YKHostConfigProvider p0)
    {
        return p0.a;
    }

    public com.android.sdk.net.core.provider.ApiHandler aipHandler()
    {
        return this.c();
    }

    public final com.android.sdk.net.core.provider.ApiHandler c()
    {
        return ((com.android.sdk.net.core.provider.ApiHandler) this.d.getValue());
    }

    public final com.android.sdk.net.core.result.ExceptionFactory d()
    {
        return ((com.android.sdk.net.core.result.ExceptionFactory) this.e.getValue());
    }

    public final com.android.sdk.net.core.provider.HttpConfig e()
    {
        return ((com.android.sdk.net.core.provider.HttpConfig) this.c.getValue());
    }

    public com.android.sdk.net.core.result.ExceptionFactory exceptionFactory()
    {
        return this.d();
    }

    public com.android.sdk.net.core.provider.HttpConfig httpConfig()
    {
        return this.e();
    }
}
