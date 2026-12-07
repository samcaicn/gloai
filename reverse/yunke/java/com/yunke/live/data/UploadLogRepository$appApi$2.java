package com.yunke.live.data;
final class UploadLogRepository$appApi$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.live.data.UploadLogRepository$appApi$2 INSTANCE;

    static UploadLogRepository$appApi$2()
    {
        com.yunke.live.data.UploadLogRepository$appApi$2.INSTANCE = new com.yunke.live.data.UploadLogRepository$appApi$2();
        return;
    }

    public UploadLogRepository$appApi$2()
    {
        super(0);
        return;
    }

    public final com.yunke.live.data.b invoke()
    {
        return ((com.yunke.live.data.b) com.android.sdk.net.NetContext.Companion.get().serviceFactory().create(com.yunke.live.data.b));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
