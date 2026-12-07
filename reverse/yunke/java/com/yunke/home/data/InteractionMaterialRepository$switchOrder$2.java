package com.yunke.home.data;
final class InteractionMaterialRepository$switchOrder$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.model.db.table.InteractionMaterialEntity $item1;
    final synthetic com.yunke.home.model.db.table.InteractionMaterialEntity $item2;
    int label;

    public InteractionMaterialRepository$switchOrder$2(com.yunke.home.model.db.table.InteractionMaterialEntity p1, com.yunke.home.model.db.table.InteractionMaterialEntity p2, kotlin.coroutines.c p3)
    {
        this.$item1 = p1;
        this.$item2 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.data.InteractionMaterialRepository$switchOrder$2(this.$item1, this.$item2, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.InteractionMaterialRepository$switchOrder$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v2_3 = new IllegalStateException;
            v2_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_3;
        } else {
            kotlin.e.b(p3);
            String v3_4 = com.yunke.home.model.db.MaterialDatabase.Companion;
            v3_4.getInstance().interactionMaterialDao().update(this.$item1);
            v3_4.getInstance().interactionMaterialDao().update(this.$item2);
            return kotlin.l.a;
        }
    }
}
