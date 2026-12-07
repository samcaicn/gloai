package com.yunke.base.network.hbx;
public final class HBXHttpConfig$configDebugIfNeeded$1$a implements com.yunke.base.network.CustomHttpLoggingInterceptor$Logger {
    public static final com.yunke.base.network.hbx.HBXHttpConfig$configDebugIfNeeded$1$a b;

    static HBXHttpConfig$configDebugIfNeeded$1$a()
    {
        com.yunke.base.network.hbx.HBXHttpConfig$configDebugIfNeeded$1$a.b = new com.yunke.base.network.hbx.HBXHttpConfig$configDebugIfNeeded$1$a();
        return;
    }

    public HBXHttpConfig$configDebugIfNeeded$1$a()
    {
        return;
    }

    public final void a(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "message");
        Object[] v0_2 = new Object[0];
        timber.log.Timber.a.v("=HBXHttp=").k(p2, v0_2);
        return;
    }
}
