package com.yunke.base.network;
public final class YKBodyParserProvider implements com.android.sdk.net.BodyParserProvider {
    public final android.app.Application a;
    public final kotlin.c b;
    public final kotlin.c c;

    public YKBodyParserProvider(android.app.Application p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "application");
        this.a = p2;
        this.b = kotlin.d.a(com.yunke.base.network.YKBodyParserProvider$errorBodyParser$2.INSTANCE);
        this.c = kotlin.d.a(new com.yunke.base.network.YKBodyParserProvider$errorMessage$2(this));
        return;
    }

    public static final synthetic android.app.Application a(com.yunke.base.network.YKBodyParserProvider p0)
    {
        return p0.a;
    }

    public final com.android.sdk.net.core.provider.ErrorBodyParser b()
    {
        return ((com.android.sdk.net.core.provider.ErrorBodyParser) this.b.getValue());
    }

    public final com.android.sdk.net.core.provider.ErrorMessage c()
    {
        return ((com.android.sdk.net.core.provider.ErrorMessage) this.c.getValue());
    }

    public com.android.sdk.net.coroutines.CoroutinesResultPostProcessor coroutinesResultPostProcessor()
    {
        return 0;
    }

    public com.android.sdk.net.core.provider.ErrorBodyParser errorBodyHandler()
    {
        return this.b();
    }

    public com.android.sdk.net.core.provider.ErrorMessage errorMessage()
    {
        return this.c();
    }
}
