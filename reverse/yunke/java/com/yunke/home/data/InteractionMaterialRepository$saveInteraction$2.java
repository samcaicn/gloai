package com.yunke.home.data;
final class InteractionMaterialRepository$saveInteraction$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.model.db.table.InteractionMaterialEntity $interactionMaterialEntity;
    int label;

    public InteractionMaterialRepository$saveInteraction$2(com.yunke.home.model.db.table.InteractionMaterialEntity p1, kotlin.coroutines.c p2)
    {
        this.$interactionMaterialEntity = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.data.InteractionMaterialRepository$saveInteraction$2(this.$interactionMaterialEntity, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.InteractionMaterialRepository$saveInteraction$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            Long v4_1 = new IllegalStateException;
            v4_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v4_1;
        } else {
            kotlin.e.b(p5);
            if (this.$interactionMaterialEntity.getId() == 0) {
                int v5_5 = com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().interactionMaterialDao().getMaxOrder();
                if (v5_5 != 0) {
                    this.$interactionMaterialEntity.setOrder((v5_5.intValue() + 1));
                }
            }
            return d4.a.d(com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().interactionMaterialDao().insert(this.$interactionMaterialEntity));
        }
    }
}
