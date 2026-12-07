package com.yunke.base.model;
final class YKOSSSCredentialProvider$getFederationToken$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.base.model.YKOSSSCredentialProvider this$0;

    public YKOSSSCredentialProvider$getFederationToken$1(com.yunke.base.model.YKOSSSCredentialProvider p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.base.model.YKOSSSCredentialProvider$getFederationToken$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.base.model.YKOSSSCredentialProvider$getFederationToken$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        com.alibaba.sdk.android.oss.common.auth.OSSFederationToken v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p7);
                com.yunke.base.model.STSCredentials v7_6 = com.yunke.base.model.YKOSSSCredentialProvider.access$getAppRepository(this.this$0);
                this.label = 1;
                p7 = v7_6.c(this);
                if (p7 == v0_0) {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    com.yunke.base.model.YKOSSSCredentialProvider v6_1 = new IllegalStateException;
                    v6_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v6_1;
                } else {
                    kotlin.e.b(p7);
                }
            }
        } catch (com.alibaba.sdk.android.oss.common.auth.OSSFederationToken v0_1) {
            throw new com.alibaba.sdk.android.oss.ClientException("getFederationToken error", v0_1);
        }
        com.yunke.base.model.YKOSSSCredentialProvider.access$setStsCredentials$p(this.this$0, ((com.yunke.base.model.STSCredentials) p7));
        return new com.alibaba.sdk.android.oss.common.auth.OSSFederationToken(((com.yunke.base.model.STSCredentials) p7).getAccessKeyId(), ((com.yunke.base.model.STSCredentials) p7).getAccessKeySecret(), ((com.yunke.base.model.STSCredentials) p7).getSecurityToken(), ((com.yunke.base.model.STSCredentials) p7).getExpirationTs());
    }
}
