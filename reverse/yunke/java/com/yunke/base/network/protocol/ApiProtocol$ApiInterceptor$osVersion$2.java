package com.yunke.base.network.protocol;
final class ApiProtocol$ApiInterceptor$osVersion$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.base.network.protocol.ApiProtocol$ApiInterceptor$osVersion$2 INSTANCE;

    static ApiProtocol$ApiInterceptor$osVersion$2()
    {
        com.yunke.base.network.protocol.ApiProtocol$ApiInterceptor$osVersion$2.INSTANCE = new com.yunke.base.network.protocol.ApiProtocol$ApiInterceptor$osVersion$2();
        return;
    }

    public ApiProtocol$ApiInterceptor$osVersion$2()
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
        v1_1.append("Android ");
        v1_1.append(android.os.Build$VERSION.RELEASE);
        v1_1.append(" (API ");
        v1_1.append(android.os.Build$VERSION.SDK_INT);
        v1_1.append(")");
        return v1_1.toString();
    }
}
