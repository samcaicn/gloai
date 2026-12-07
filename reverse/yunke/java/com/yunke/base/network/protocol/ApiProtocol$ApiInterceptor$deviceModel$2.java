package com.yunke.base.network.protocol;
final class ApiProtocol$ApiInterceptor$deviceModel$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.base.network.protocol.ApiProtocol$ApiInterceptor$deviceModel$2 INSTANCE;

    static ApiProtocol$ApiInterceptor$deviceModel$2()
    {
        com.yunke.base.network.protocol.ApiProtocol$ApiInterceptor$deviceModel$2.INSTANCE = new com.yunke.base.network.protocol.ApiProtocol$ApiInterceptor$deviceModel$2();
        return;
    }

    public ApiProtocol$ApiInterceptor$deviceModel$2()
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
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(android.os.Build.MANUFACTURER);
        v1_1.append(" ");
        v1_1.append(android.os.Build.MODEL);
        return v1_1.toString();
    }
}
