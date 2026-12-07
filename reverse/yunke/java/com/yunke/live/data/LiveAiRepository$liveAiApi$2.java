package com.yunke.live.data;
final class LiveAiRepository$liveAiApi$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.live.data.LiveAiRepository$liveAiApi$2 INSTANCE;

    static LiveAiRepository$liveAiApi$2()
    {
        com.yunke.live.data.LiveAiRepository$liveAiApi$2.INSTANCE = new com.yunke.live.data.LiveAiRepository$liveAiApi$2();
        return;
    }

    public LiveAiRepository$liveAiApi$2()
    {
        super(0);
        return;
    }

    public final com.yunke.live.data.a invoke()
    {
        return ((com.yunke.live.data.a) com.android.sdk.net.NetContext.Companion.get().serviceFactory().create(com.yunke.live.data.a));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
