package com.yunke.rpa.data;
public final class g {
    public final kotlin.c a;
    public final com.yunke.live.data.LiveAiRepository b;

    public g()
    {
        this.a = kotlin.d.a(com.yunke.rpa.data.NewAiRepository$mNewAiApi$2.INSTANCE);
        this.b = new com.yunke.live.data.LiveAiRepository();
        return;
    }

    public final Object a(com.yunke.rpa.business.scripts.aiimg.model.AiVisionRequestModel p4, kotlin.coroutines.c p5)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.rpa.data.NewAiRepository$getAiNewImgPositionWithJsonRelease$2(this, p4, 0), p5);
    }

    public final Object b(String p4, String p5, kotlin.coroutines.jvm.internal.SuspendLambda p6)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.rpa.data.NewAiRepository$agentChat$2(this, p4, p5, 0), p6);
    }
}
