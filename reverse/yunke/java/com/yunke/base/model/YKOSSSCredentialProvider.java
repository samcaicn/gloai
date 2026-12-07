package com.yunke.base.model;
public final class YKOSSSCredentialProvider extends com.alibaba.sdk.android.oss.common.auth.OSSFederationCredentialProvider {
    public static final String BUCKET = "yk-livem";
    public static final com.yunke.base.model.YKOSSSCredentialProvider$Companion Companion = None;
    public static final String ENDPOINT = "https://oss-cn-beijing.aliyuncs.com";
    public static final String HOST = "https://yk-livem-cdn.yunkecn.com";
    private final kotlin.c appRepository$delegate;
    private volatile com.yunke.base.model.STSCredentials stsCredentials;

    static YKOSSSCredentialProvider()
    {
        com.yunke.base.model.YKOSSSCredentialProvider.Companion = new com.yunke.base.model.YKOSSSCredentialProvider$Companion(0);
        return;
    }

    public YKOSSSCredentialProvider()
    {
        this.appRepository$delegate = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, com.yunke.base.model.YKOSSSCredentialProvider$appRepository$2.INSTANCE);
        return;
    }

    public static final synthetic com.yunke.base.data.AppRepository access$getAppRepository(com.yunke.base.model.YKOSSSCredentialProvider p0)
    {
        return p0.getAppRepository();
    }

    public static final synthetic void access$setStsCredentials$p(com.yunke.base.model.YKOSSSCredentialProvider p0, com.yunke.base.model.STSCredentials p1)
    {
        p0.stsCredentials = p1;
        return;
    }

    private final com.yunke.base.data.AppRepository getAppRepository()
    {
        return ((com.yunke.base.data.AppRepository) this.appRepository$delegate.getValue());
    }

    public com.alibaba.sdk.android.oss.common.auth.OSSFederationToken getFederationToken()
    {
        return ((com.alibaba.sdk.android.oss.common.auth.OSSFederationToken) kotlinx.coroutines.g.d(0, new com.yunke.base.model.YKOSSSCredentialProvider$getFederationToken$1(this, 0), 1, 0));
    }

    public final declared_synchronized com.yunke.base.model.STSCredentials getSTSCredentials()
    {
        if (this.getCachedToken() == null) {
            this.getFederationToken();
        } else {
            if ((com.alibaba.sdk.android.oss.common.utils.DateUtil.getFixedSkewedTimeMillis() / ((long) 1000)) > (this.getCachedToken().getExpiration() - ((long) 1200))) {
            }
        }
        return this.stsCredentials;
    }
}
