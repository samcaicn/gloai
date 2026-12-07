package com.yunke.base.network.protocol;
final class ApiProtocol$ApiInterceptor$serverEnv$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.base.network.protocol.ApiProtocol$ApiInterceptor$serverEnv$2 INSTANCE;

    static ApiProtocol$ApiInterceptor$serverEnv$2()
    {
        com.yunke.base.network.protocol.ApiProtocol$ApiInterceptor$serverEnv$2.INSTANCE = new com.yunke.base.network.protocol.ApiProtocol$ApiInterceptor$serverEnv$2();
        return;
    }

    public ApiProtocol$ApiInterceptor$serverEnv$2()
    {
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }

    public final String invoke()
    {
        return com.yunke.base.YKAppContext.Companion.getContext().getEnvironmentProvider().a().getName();
    }
}
