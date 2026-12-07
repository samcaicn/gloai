package com.yunke.base.network;
public final class YKHttpConfig$configDebugIfNeeded$1$a implements com.yunke.base.network.CustomHttpLoggingInterceptor$Logger {
    public static final com.yunke.base.network.YKHttpConfig$configDebugIfNeeded$1$a b;

    static YKHttpConfig$configDebugIfNeeded$1$a()
    {
        com.yunke.base.network.YKHttpConfig$configDebugIfNeeded$1$a.b = new com.yunke.base.network.YKHttpConfig$configDebugIfNeeded$1$a();
        return;
    }

    public YKHttpConfig$configDebugIfNeeded$1$a()
    {
        return;
    }

    public final void a(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "message");
        Object[] v0_2 = new Object[0];
        timber.log.Timber.a.v("=OkHttp=").k(p2, v0_2);
        return;
    }
}
