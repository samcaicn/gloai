package com.yunke.helper.provider;
final class ExternalTaskProvider$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    public static final com.yunke.helper.provider.ExternalTaskProvider$a a;

    static ExternalTaskProvider$a()
    {
        com.yunke.helper.provider.ExternalTaskProvider$a.a = new com.yunke.helper.provider.ExternalTaskProvider$a();
        return;
    }

    ExternalTaskProvider$a()
    {
        super(0);
        return;
    }

    public final com.yunke.helper.provider.ExternalTaskDispatcher a()
    {
        return new com.yunke.helper.provider.ExternalTaskDispatcher(new com.yunke.helper.provider.ExternalTaskOrchestrator(), new com.yunke.helper.rgx.PhoneBridgeHostBridge());
    }

    public bridge synthetic Object invoke()
    {
        return this.a();
    }
}
