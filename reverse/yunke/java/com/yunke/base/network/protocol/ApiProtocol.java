package com.yunke.base.network.protocol;
public final class ApiProtocol {
    public static final com.yunke.base.network.protocol.ApiProtocol a;

    static ApiProtocol()
    {
        com.yunke.base.network.protocol.ApiProtocol.a = new com.yunke.base.network.protocol.ApiProtocol();
        return;
    }

    private ApiProtocol()
    {
        return;
    }

    public static final synthetic void a(com.yunke.base.network.protocol.ApiProtocol p0, String p1, okhttp3.i p2, okhttp3.i$a p3)
    {
        p0.c(p1, p2, p3);
        return;
    }

    public final void b(okhttp3.OkHttpClient$a p1, j4.a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "builder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "getToken");
        com.yunke.base.network.protocol.AiApiKeyProviderInitializer.a.a();
        com.yunke.base.network.protocol.ApiProtocol$ApiInterceptor v0_3 = new com.yunke.base.network.protocol.ApiProtocol$ApiInterceptor;
        v0_3(p2);
        p1.a(v0_3);
        return;
    }

    public final void c(String p5, okhttp3.i p6, okhttp3.i$a p7)
    {
        okhttp3.HttpUrl v4_1 = okhttp3.HttpUrl.Companion.parse(p5);
        if (v4_1 != null) {
            String v5_5 = p6.k().e();
            java.util.List v0 = v4_1.e();
            okhttp3.HttpUrl$Builder v1_1 = p6.k().k();
            String v6_2 = p6.k().n();
            int v3 = 0;
            while (v3 < v6_2) {
                v1_1.q(0);
                v3++;
            }
            v1_1.s(v4_1.s()).h(v4_1.i()).n(v4_1.o());
            okhttp3.HttpUrl v4_3 = v0.iterator();
            while (v4_3.hasNext()) {
                v1_1.a(((String) v4_3.next()));
            }
            okhttp3.HttpUrl v4_4 = v5_5.iterator();
            while (v4_4.hasNext()) {
                v1_1.a(((String) v4_4.next()));
            }
            p7.o(v1_1.d());
        }
        return;
    }
}
