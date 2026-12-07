package com.yunke.home.ui.interactionbank.detail;
final class InteractionViewModel$saveInteraction$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.model.vo.InteractionDetailVO $vo;
    int label;
    final synthetic com.yunke.home.ui.interactionbank.detail.InteractionViewModel this$0;

    public InteractionViewModel$saveInteraction$1(com.yunke.home.ui.interactionbank.detail.InteractionViewModel p1, com.yunke.home.model.vo.InteractionDetailVO p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$vo = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.interactionbank.detail.InteractionViewModel$saveInteraction$1(this.this$0, this.$vo, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.interactionbank.detail.InteractionViewModel$saveInteraction$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.model.db.table.InteractionMaterialEntity v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p4);
            String v4_3 = com.yunke.home.ui.interactionbank.detail.InteractionViewModel.a(this.this$0);
            com.yunke.home.model.db.table.InteractionMaterialEntity v1_0 = this.$vo.getInteractionMaterialEntity();
            this.label = 1;
            if (v4_3.n(v1_0, this) == v0) {
                return v0;
            }
        } else {
            if (v1_1 != 1) {
                kotlin.l v3_2 = new IllegalStateException;
                v3_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v3_2;
            } else {
                kotlin.e.b(p4);
            }
        }
        return kotlin.l.a;
    }
}
