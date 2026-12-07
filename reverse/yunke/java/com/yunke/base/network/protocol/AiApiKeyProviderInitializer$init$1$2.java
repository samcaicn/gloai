package com.yunke.base.network.protocol;
final class AiApiKeyProviderInitializer$init$1$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $companyCode;
    final synthetic String $owner;
    final synthetic com.yunke.base.model.UserInfo $userInfo;
    int label;

    public AiApiKeyProviderInitializer$init$1$2(String p1, com.yunke.base.model.UserInfo p2, String p3, kotlin.coroutines.c p4)
    {
        this.$companyCode = p1;
        this.$userInfo = p2;
        this.$owner = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.base.network.protocol.AiApiKeyProviderInitializer$init$1$2(this.$companyCode, this.$userInfo, this.$owner, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.base.network.protocol.AiApiKeyProviderInitializer$init$1$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p14)
    {
        Object[] v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_2 = this.label;
        try {
            if (v1_2 == null) {
                kotlin.e.b(p14);
                com.yunke.base.network.protocol.a v5_1 = new com.yunke.base.model.GetApiKeyByCompanyCodeRequest(this.$companyCode, 0, this.$userInfo.getToken(), this.$userInfo.getUserId(), 2, 0);
                this.label = 1;
                p14 = ((com.yunke.base.data.a) com.android.sdk.net.NetContext.Companion.get().serviceFactory().create(com.yunke.base.data.a)).a(v5_1, this);
                if (p14 != v0_0) {
                    Object[] v0_2 = ((com.yunke.base.model.ApiKeyResponse) ((com.yunke.base.model.HttpResult200) p14).getData());
                    if (!((com.yunke.base.model.HttpResult200) p14).isSuccess()) {
                        kotlin.l v13_3 = timber.log.Timber.a.v("AiApiKeyProvider");
                        String v14_7 = ((com.yunke.base.model.HttpResult200) p14).getMessage();
                        Object[] v0_4 = new StringBuilder();
                        v0_4.append("获取 AI API Key 失败: ");
                        v0_4.append(v14_7);
                        Object[] v0_5 = new Object[0];
                        v13_3.r(v0_4.toString(), v0_5);
                    } else {
                        com.yunke.base.network.protocol.a.e(com.yunke.base.network.protocol.a.a, this.$owner, v0_2.getKey(), v0_2.getExpires_at(), 0, 8, 0);
                        kotlin.l v13_5 = timber.log.Timber.a.v("AiApiKeyProvider");
                        String v14_9 = v0_2.getExpires_at();
                        Object[] v0_7 = new StringBuilder();
                        v0_7.append("AI API Key 已获取并缓存，过期时间: ");
                        v0_7.append(v14_9);
                        Object[] v0_8 = new Object[0];
                        v13_5.a(v0_7.toString(), v0_8);
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_2 != 1) {
                    kotlin.l v13_1 = new IllegalStateException;
                    v13_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v13_1;
                } else {
                    kotlin.e.b(p14);
                }
            }
        } catch (Object[] v0_9) {
            String v1_7 = new Object[0];
            timber.log.Timber.a.v("AiApiKeyProvider").t(v0_9, "获取 AI API Key 异常", v1_7);
        }
        return kotlin.l.a;
    }
}
