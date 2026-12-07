package com.yunke.home.data;
final class InteractionMaterialRepository$getInteractionDetailList$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $groupId;
    final synthetic int $offset;
    final synthetic int $pageSize;
    final synthetic int $type;
    int label;
    final synthetic com.yunke.home.data.InteractionMaterialRepository this$0;

    public InteractionMaterialRepository$getInteractionDetailList$2(com.yunke.home.data.InteractionMaterialRepository p1, int p2, int p3, int p4, int p5, kotlin.coroutines.c p6)
    {
        this.this$0 = p1;
        this.$type = p2;
        this.$groupId = p3;
        this.$pageSize = p4;
        this.$offset = p5;
        super(2, p6);
        return;
    }

    public final kotlin.coroutines.c create(Object p8, kotlin.coroutines.c p9)
    {
        return new com.yunke.home.data.InteractionMaterialRepository$getInteractionDetailList$2(this.this$0, this.$type, this.$groupId, this.$pageSize, this.$offset, p9);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.InteractionMaterialRepository$getInteractionDetailList$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            java.util.List v3_3 = new IllegalStateException;
            v3_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v3_3;
        } else {
            kotlin.e.b(p4);
            com.yunke.home.model.db.dao.InteractionMaterialDao v4_1 = com.yunke.home.data.InteractionMaterialRepository.a(this.this$0);
            if (this.$type != -1) {
                if (this.$groupId != -1) {
                    return com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().interactionMaterialDao().getByTypeAndGroupId(this.$groupId, this.$type, this.$pageSize, this.$offset);
                } else {
                    return com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().interactionMaterialDao().getByType(this.$type, this.$pageSize, this.$offset);
                }
            } else {
                if (this.$groupId != -1) {
                    return com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().interactionMaterialDao().getListByGroupId(this.$groupId, this.$pageSize, this.$offset, v4_1);
                } else {
                    return com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().interactionMaterialDao().getList(this.$pageSize, this.$offset, v4_1);
                }
            }
        }
    }
}
