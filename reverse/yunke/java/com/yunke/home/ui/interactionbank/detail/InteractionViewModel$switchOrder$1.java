package com.yunke.home.ui.interactionbank.detail;
final class InteractionViewModel$switchOrder$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.model.db.table.InteractionMaterialEntity $item1;
    final synthetic com.yunke.home.model.db.table.InteractionMaterialEntity $item2;
    int label;
    final synthetic com.yunke.home.ui.interactionbank.detail.InteractionViewModel this$0;

    public InteractionViewModel$switchOrder$1(com.yunke.home.ui.interactionbank.detail.InteractionViewModel p1, com.yunke.home.model.db.table.InteractionMaterialEntity p2, com.yunke.home.model.db.table.InteractionMaterialEntity p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$item1 = p2;
        this.$item2 = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.interactionbank.detail.InteractionViewModel$switchOrder$1(this.this$0, this.$item1, this.$item2, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.interactionbank.detail.InteractionViewModel$switchOrder$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.model.db.table.InteractionMaterialEntity v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p5);
            String v5_3 = com.yunke.home.ui.interactionbank.detail.InteractionViewModel.a(this.this$0);
            com.yunke.home.model.db.table.InteractionMaterialEntity v1_1 = this.$item1;
            com.yunke.home.model.db.table.InteractionMaterialEntity v3 = this.$item2;
            this.label = 1;
            if (v5_3.p(v1_1, v3, this) == v0) {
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
