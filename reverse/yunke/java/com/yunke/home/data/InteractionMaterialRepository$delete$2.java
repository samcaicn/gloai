package com.yunke.home.data;
final class InteractionMaterialRepository$delete$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.model.db.table.InteractionMaterialEntity $interactionMaterialEntity;
    int label;

    public InteractionMaterialRepository$delete$2(com.yunke.home.model.db.table.InteractionMaterialEntity p1, kotlin.coroutines.c p2)
    {
        this.$interactionMaterialEntity = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.data.InteractionMaterialRepository$delete$2(this.$interactionMaterialEntity, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.InteractionMaterialRepository$delete$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v3_1 = new IllegalStateException;
            v3_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v3_1;
        } else {
            kotlin.e.b(p4);
            com.yunke.home.model.db.dao.InteractionMaterialVoiceDao v4_9 = com.yunke.home.model.db.MaterialDatabase.Companion;
            v4_9.getInstance().interactionMaterialDao().deleteById(this.$interactionMaterialEntity.getId());
            com.yunke.home.model.db.dao.InteractionMaterialVoiceDao v4_4 = v4_9.getInstance().interactionMaterialVoiceDao().getListByMId(this.$interactionMaterialEntity.getId()).iterator();
            while (v4_4.hasNext()) {
                java.io.File v1_3 = new java.io.File(((com.yunke.home.model.db.table.InteractionMaterialVoiceEntity) v4_4.next()).getUrl());
                if (v1_3.exists()) {
                    v1_3.delete();
                }
            }
            com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().interactionMaterialVoiceDao().deleteByMId(this.$interactionMaterialEntity.getId());
            return kotlin.l.a;
        }
    }
}
