package com.yunke.repository.net.host;
public final class PhoneApi extends com.yunke.repository.net.base.NetworkApi {
    public static final com.yunke.repository.net.host.PhoneApi$Companion Companion;
    private static final kotlin.Lazy instance$delegate;
    private final kotlin.Lazy material$delegate;

    static PhoneApi()
    {
        com.yunke.repository.net.host.PhoneApi.Companion = new com.yunke.repository.net.host.PhoneApi$Companion(0);
        com.yunke.repository.net.host.PhoneApi.instance$delegate = kotlin.LazyKt.lazy(kotlin.LazyThreadSafetyMode.SYNCHRONIZED, com.yunke.repository.net.host.PhoneApi$Companion$instance$2.INSTANCE);
        return;
    }

    public PhoneApi()
    {
        this.material$delegate = kotlin.LazyKt.lazy(kotlin.LazyThreadSafetyMode.SYNCHRONIZED, new com.yunke.repository.net.host.PhoneApi$material$2(this));
        return;
    }

    public static final synthetic kotlin.Lazy access$getInstance$delegate$cp()
    {
        return com.yunke.repository.net.host.PhoneApi.instance$delegate;
    }

    public static final synthetic Object access$getService(com.yunke.repository.net.host.PhoneApi p0, Class p1)
    {
        return p0.getService(p1);
    }

    public String getFormal()
    {
        return "http://wxz.yunkecn.com/api/";
    }

    public final com.yunke.repository.net.api.Material getMaterial()
    {
        return ((com.yunke.repository.net.api.Material) this.material$delegate.getValue());
    }

    public String getTest()
    {
        return "http://testwxzapi.yunkecn.com/api/";
    }
}
