package com.yunke.base;
final class YKAppContext$downloadClient$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.base.YKAppContext$downloadClient$2 INSTANCE;

    static YKAppContext$downloadClient$2()
    {
        com.yunke.base.YKAppContext$downloadClient$2.INSTANCE = new com.yunke.base.YKAppContext$downloadClient$2();
        return;
    }

    public YKAppContext$downloadClient$2()
    {
        super(0);
        return;
    }

    public final com.sdk.android.download.DownloadClient invoke()
    {
        this = new com.sdk.android.download.ClientConfiguration;
        this();
        this.setFollowRedirectsEnable(1);
        return new com.sdk.android.download.DownloadClient(com.yunke.base.YKAppContext.Companion.getContext(), this);
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
