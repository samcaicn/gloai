package com.yunke.base.network.protocol;
final class AiApiKeyProviderInitializer$init$1 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.base.network.protocol.AiApiKeyProviderInitializer$init$1 INSTANCE;

    static AiApiKeyProviderInitializer$init$1()
    {
        com.yunke.base.network.protocol.AiApiKeyProviderInitializer$init$1.INSTANCE = new com.yunke.base.network.protocol.AiApiKeyProviderInitializer$init$1();
        return;
    }

    public AiApiKeyProviderInitializer$init$1()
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
        String v5_1 = com.yunke.base.data.d.a.l();
        if (v5_1 != null) {
            int v3 = v5_1.getCompany();
            if (v3 != 0) {
                if (kotlin.text.StringsKt__StringsKt.W(v3)) {
                    v3 = 0;
                }
                if (v3 != 0) {
                    String v0_0 = v5_1.getUserId();
                    com.yunke.base.network.protocol.a v1_1 = new StringBuilder();
                    v1_1.append(v0_0);
                    v1_1.append("|");
                    v1_1.append(v3);
                    String v0_2 = v1_1.toString();
                    com.yunke.base.network.protocol.a v1_2 = com.yunke.base.network.protocol.a.a;
                    com.yunke.base.network.protocol.AiApiKeyProviderInitializer$init$1$2 v4_1 = v1_2.b(v0_2);
                    if (v4_1 == null) {
                        kotlinx.coroutines.g.d(0, new com.yunke.base.network.protocol.AiApiKeyProviderInitializer$init$1$2(v3, v5_1, v0_2, 0), 1, 0);
                        return v1_2.b(v0_2);
                    } else {
                        return v4_1;
                    }
                }
            }
            String v0_4 = new Object[0];
            timber.log.Timber.a.v("AiApiKeyProvider").r("company_code 为空，无法获取 AI API Key", v0_4);
            return 0;
        } else {
            String v0_5 = new Object[0];
            timber.log.Timber.a.v("AiApiKeyProvider").r("未登录，无法获取 AI API Key", v0_5);
            return 0;
        }
    }
}
