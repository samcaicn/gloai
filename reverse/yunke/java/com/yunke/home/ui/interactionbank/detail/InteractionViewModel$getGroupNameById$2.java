package com.yunke.home.ui.interactionbank.detail;
final class InteractionViewModel$getGroupNameById$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $groupId;
    int label;
    final synthetic com.yunke.home.ui.interactionbank.detail.InteractionViewModel this$0;

    public InteractionViewModel$getGroupNameById$2(com.yunke.home.ui.interactionbank.detail.InteractionViewModel p1, int p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$groupId = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.interactionbank.detail.InteractionViewModel$getGroupNameById$2(this.this$0, this.$groupId, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.interactionbank.detail.InteractionViewModel$getGroupNameById$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1_0 = this.label;
        if (v1_0 == 0) {
            kotlin.e.b(p4);
            com.yunke.home.model.db.table.InteractionMaterialGroupEntity v4_4 = com.yunke.home.ui.interactionbank.detail.InteractionViewModel.a(this.this$0);
            int v1_1 = this.$groupId;
            this.label = 1;
            p4 = v4_4.e(v1_1, this);
            if (p4 == v0) {
                return v0;
            }
        } else {
            if (v1_0 != 1) {
                int v3_1 = new IllegalStateException;
                v3_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v3_1;
            } else {
                kotlin.e.b(p4);
            }
        }
        if (((com.yunke.home.model.db.table.InteractionMaterialGroupEntity) p4) == null) {
            return 0;
        } else {
            return ((com.yunke.home.model.db.table.InteractionMaterialGroupEntity) p4).getGroupName();
        }
    }
}
