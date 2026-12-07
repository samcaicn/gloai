package com.yunke.base;
final class YKAppContext$oSSClient$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.base.YKAppContext$oSSClient$2 INSTANCE;

    static YKAppContext$oSSClient$2()
    {
        com.yunke.base.YKAppContext$oSSClient$2.INSTANCE = new com.yunke.base.YKAppContext$oSSClient$2();
        return;
    }

    public YKAppContext$oSSClient$2()
    {
        super(0);
        return;
    }

    public final com.alibaba.sdk.android.oss.OSSClient invoke()
    {
        this = new com.yunke.base.model.YKOSSSCredentialProvider;
        this();
        return new com.alibaba.sdk.android.oss.OSSClient(com.yunke.base.YKAppContext.Companion.getContext(), "https://oss-cn-beijing.aliyuncs.com", this);
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
