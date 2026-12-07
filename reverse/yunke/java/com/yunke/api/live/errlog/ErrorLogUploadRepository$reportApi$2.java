package com.yunke.api.live.errlog;
final class ErrorLogUploadRepository$reportApi$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.api.live.errlog.ErrorLogUploadRepository$reportApi$2 INSTANCE;

    static ErrorLogUploadRepository$reportApi$2()
    {
        com.yunke.api.live.errlog.ErrorLogUploadRepository$reportApi$2.INSTANCE = new com.yunke.api.live.errlog.ErrorLogUploadRepository$reportApi$2();
        return;
    }

    public ErrorLogUploadRepository$reportApi$2()
    {
        super(0);
        return;
    }

    public final com.yunke.base.network.a invoke()
    {
        return ((com.yunke.base.network.a) com.android.sdk.net.NetContext.Companion.get().serviceFactory().create(com.yunke.base.network.a));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
