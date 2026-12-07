package com.yunke.home.ui.interactionbank.local;
final class LocalInteractionTabViewModel$saveInteraction$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $groupId;
    final synthetic com.yunke.api.live.model.RoomType $roomType;
    int label;
    final synthetic com.yunke.home.ui.interactionbank.local.LocalInteractionTabViewModel this$0;

    public LocalInteractionTabViewModel$saveInteraction$1(com.yunke.home.ui.interactionbank.local.LocalInteractionTabViewModel p1, String p2, com.yunke.api.live.model.RoomType p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$groupId = p2;
        this.$roomType = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.interactionbank.local.LocalInteractionTabViewModel$saveInteraction$1(this.this$0, this.$groupId, this.$roomType, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.interactionbank.local.LocalInteractionTabViewModel$saveInteraction$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v1_3 = new IllegalStateException;
            v1_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_3;
        } else {
            kotlin.e.b(p2);
            this.this$0.e(this.$groupId, this.$roomType);
            return kotlin.l.a;
        }
    }
}
