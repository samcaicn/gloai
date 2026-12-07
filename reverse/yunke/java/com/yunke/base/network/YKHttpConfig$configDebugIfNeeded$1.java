package com.yunke.base.network;
final class YKHttpConfig$configDebugIfNeeded$1 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic okhttp3.OkHttpClient$a $builder;

    public YKHttpConfig$configDebugIfNeeded$1(okhttp3.OkHttpClient$a p1)
    {
        this.$builder = p1;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.l.a;
    }

    public final void invoke()
    {
        com.yunke.base.network.CustomHttpLoggingInterceptor v0_1 = new com.yunke.base.network.CustomHttpLoggingInterceptor(com.yunke.base.network.YKHttpConfig$configDebugIfNeeded$1$a.b);
        v0_1.d(com.yunke.base.network.CustomHttpLoggingInterceptor$Level.BODY);
        v0_1.e("token");
        v0_1.e("Authorization");
        this.$builder.b(v0_1);
        return;
    }
}
