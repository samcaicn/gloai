package com.yunke.home.ui.liveStream;
final class BaseLiveViewModel$saveInteractiveStrategy$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.model.vo.InteractiveStrategyVO $interactiveStrategyVO;
    int label;

    public BaseLiveViewModel$saveInteractiveStrategy$1(com.yunke.home.model.vo.InteractiveStrategyVO p1, kotlin.coroutines.c p2)
    {
        this.$interactiveStrategyVO = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.liveStream.BaseLiveViewModel$saveInteractiveStrategy$1(this.$interactiveStrategyVO, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.BaseLiveViewModel$saveInteractiveStrategy$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.model.vo.InteractiveStrategyVO v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p5);
            String v5_3 = new com.yunke.home.ui.liveStream.BaseLiveViewModel$saveInteractiveStrategy$1$1(this.$interactiveStrategyVO, 0);
            this.label = 1;
            if (kotlinx.coroutines.m2.c(v5_3, this) == v0) {
                return v0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v4_2 = new IllegalStateException;
                v4_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_2;
            } else {
                kotlin.e.b(p5);
            }
        }
        return kotlin.l.a;
    }
}
