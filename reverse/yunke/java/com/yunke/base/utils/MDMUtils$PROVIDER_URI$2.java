package com.yunke.base.utils;
final class MDMUtils$PROVIDER_URI$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.base.utils.MDMUtils$PROVIDER_URI$2 INSTANCE;

    static MDMUtils$PROVIDER_URI$2()
    {
        com.yunke.base.utils.MDMUtils$PROVIDER_URI$2.INSTANCE = new com.yunke.base.utils.MDMUtils$PROVIDER_URI$2();
        return;
    }

    public MDMUtils$PROVIDER_URI$2()
    {
        super(0);
        return;
    }

    public final android.net.Uri invoke()
    {
        return android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider");
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
