package com.yunke.home.ui.liveStream;
final class BaseLiveViewModel$loadInteractiveStrategy$1$data$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public BaseLiveViewModel$loadInteractiveStrategy$1$data$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.home.ui.liveStream.BaseLiveViewModel$loadInteractiveStrategy$1$data$1;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.BaseLiveViewModel$loadInteractiveStrategy$1$data$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v1_6 = new IllegalStateException;
            v1_6("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_6;
        } else {
            kotlin.e.b(p2);
            return com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h().d("home_interactive_strategy", com.yunke.home.model.vo.InteractiveStrategyVO);
        }
    }
}
