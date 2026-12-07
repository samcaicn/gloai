package com.yunke.home.ui.liveStream;
final class BaseLiveViewModel$loadInteractiveStrategy$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    private synthetic Object L$0;
    int label;
    final synthetic com.yunke.home.ui.liveStream.BaseLiveViewModel this$0;

    public BaseLiveViewModel$loadInteractiveStrategy$1(com.yunke.home.ui.liveStream.BaseLiveViewModel p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        com.yunke.home.ui.liveStream.BaseLiveViewModel$loadInteractiveStrategy$1 v0_1 = new com.yunke.home.ui.liveStream.BaseLiveViewModel$loadInteractiveStrategy$1(this.this$0, p3);
        v0_1.L$0 = p2;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.BaseLiveViewModel$loadInteractiveStrategy$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p37)
    {
        com.yunke.home.model.vo.InteractiveStrategyVO v2_0;
        com.yunke.home.ui.liveStream.BaseLiveViewModel v1_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.model.vo.InteractiveStrategyVO v2_2 = this.label;
        if (v2_2 == null) {
            kotlin.e.b(p37);
            com.yunke.home.model.vo.InteractiveStrategyVO v2_5 = ((kotlinx.coroutines.m0) this.L$0);
            int v4_0 = kotlinx.coroutines.x0.b();
            int v5_1 = new com.yunke.home.ui.liveStream.BaseLiveViewModel$loadInteractiveStrategy$1$data$1(0);
            this.L$0 = v2_5;
            this.label = 1;
            v2_0 = kotlinx.coroutines.g.e(v4_0, v5_1, this);
            if (v2_0 == v1_0) {
                return v1_0;
            }
        } else {
            if (v2_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.e.b(p37);
                v2_0 = p37;
            }
        }
        com.yunke.home.model.vo.InteractiveStrategyVO v2_1 = ((com.yunke.home.model.vo.InteractiveStrategyVO) v2_0);
        if (v2_1 == null) {
            int v3_2 = new com.yunke.home.model.vo.InteractiveStrategyVO(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1073741823, 0);
            com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h().c("home_interactive_strategy", v3_2);
            v2_1 = v3_2;
        }
        this.this$0.o(v2_1.getInteractionReplyVoiceRatio());
        this.this$0.s(v2_1.getUserActionReplyVoiceRatio());
        com.yunke.home.ui.liveStream.BaseLiveViewModel.a(this.this$0).setValue(v2_1);
        return kotlin.l.a;
    }
}
