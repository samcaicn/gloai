package com.yunke.base.app;
public final class a {
    public static final com.yunke.base.app.a a;

    static a()
    {
        com.yunke.base.app.a.a = new com.yunke.base.app.a();
        return;
    }

    private a()
    {
        return;
    }

    public final void a(android.app.Application p4, j4.a p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "application");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "getToken");
        com.android.sdk.net.NetContext.Companion.get().init(p4, new com.yunke.base.network.YKBodyParserProvider(p4), new com.yunke.base.network.YKHostConfigProvider(p5, com.yunke.base.YKAppContext.Companion.getContext().getEnvironmentProvider()));
        return;
    }
}
