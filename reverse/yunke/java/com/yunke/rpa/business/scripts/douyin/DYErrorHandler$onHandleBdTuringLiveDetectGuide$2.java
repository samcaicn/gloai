package com.yunke.rpa.business.scripts.douyin;
final class DYErrorHandler$onHandleBdTuringLiveDetectGuide$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public DYErrorHandler$onHandleBdTuringLiveDetectGuide$2(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.rpa.business.scripts.douyin.DYErrorHandler$onHandleBdTuringLiveDetectGuide$2;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.douyin.DYErrorHandler$onHandleBdTuringLiveDetectGuide$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v4_4 = new IllegalStateException;
            v4_4("call to \'resume\' before \'invoke\' with coroutine");
            throw v4_4;
        } else {
            kotlin.e.b(p5);
            com.yunke.rpa.windows.v0.a();
            com.yunke.rpa.windows.v0.b(com.yunke.base.YKAppContext.Companion.getContext(), com.yunke.rpa.business.scripts.douyin.m.r(), (((long) com.yunke.api.live.LiveConfig.a.l()) * 1000));
            return kotlin.l.a;
        }
    }
}
