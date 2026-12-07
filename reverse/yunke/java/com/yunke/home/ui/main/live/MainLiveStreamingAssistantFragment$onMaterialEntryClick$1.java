package com.yunke.home.ui.main.live;
final class MainLiveStreamingAssistantFragment$onMaterialEntryClick$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.main.live.MainLiveStreamingAssistantFragment this$0;

    public MainLiveStreamingAssistantFragment$onMaterialEntryClick$1(com.yunke.home.ui.main.live.MainLiveStreamingAssistantFragment p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.main.live.MainLiveStreamingAssistantFragment$onMaterialEntryClick$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.main.live.MainLiveStreamingAssistantFragment$onMaterialEntryClick$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p10)
    {
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        long v1_0 = this.label;
        if (v1_0 == 0) {
            kotlin.e.b(p10);
            com.yunke.api.live.LanSoContext v3 = com.yunke.api.live.LanSoContext.a;
            if ((!v3.o()) || (!v3.n())) {
                com.yunke.api.live.LanSoContext.m(v3, com.yunke.base.YKAppContext.Companion.getContext(), 0, 0, 6, 0);
                this.label = 1;
                if (kotlinx.coroutines.DelayKt.b(500, this) == v0_0) {
                    return v0_0;
                }
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v9_1 = new IllegalStateException;
                v9_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v9_1;
            } else {
                kotlin.e.b(p10);
            }
        }
        kotlin.l v9_3 = this.this$0.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_3, "requireContext(...)");
        com.yunke.home.ui.pasterbank.add.ShowPasterBankActivity.Companion.to(v9_3);
        return kotlin.l.a;
    }
}
