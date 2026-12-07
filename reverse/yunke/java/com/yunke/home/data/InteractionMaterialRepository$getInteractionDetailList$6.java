package com.yunke.home.data;
final class InteractionMaterialRepository$getInteractionDetailList$6 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $groupId;
    final synthetic com.yunke.api.live.model.LivePlatform $livePlatform;
    int label;
    final synthetic com.yunke.home.data.InteractionMaterialRepository this$0;

    public InteractionMaterialRepository$getInteractionDetailList$6(int p1, com.yunke.api.live.model.LivePlatform p2, com.yunke.home.data.InteractionMaterialRepository p3, kotlin.coroutines.c p4)
    {
        this.$groupId = p1;
        this.$livePlatform = p2;
        this.this$0 = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.data.InteractionMaterialRepository$getInteractionDetailList$6(this.$groupId, this.$livePlatform, this.this$0, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.InteractionMaterialRepository$getInteractionDetailList$6) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v2_4 = new IllegalStateException;
            v2_4("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_4;
        } else {
            kotlin.e.b(p3);
            return com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().interactionMaterialDao().getListByGroupIdAndLivePlatform(this.$groupId, this.$livePlatform.getValue(), com.yunke.home.data.InteractionMaterialRepository.a(this.this$0));
        }
    }
}
