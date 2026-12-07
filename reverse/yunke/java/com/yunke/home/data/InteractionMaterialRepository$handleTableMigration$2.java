package com.yunke.home.data;
final class InteractionMaterialRepository$handleTableMigration$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public InteractionMaterialRepository$handleTableMigration$2(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.home.data.InteractionMaterialRepository$handleTableMigration$2;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.InteractionMaterialRepository$handleTableMigration$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p21)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.e.b(p21);
            try {
                com.yunke.home.model.db.dao.InteractionMaterialOldDao v0_4 = com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().interactionMaterialOldDao().getList().iterator();
            } catch (com.yunke.home.model.db.dao.InteractionMaterialOldDao v0_12) {
                timber.log.Timber.a.s(v0_12);
                return kotlin.l.a;
            }
            while (v0_4.hasNext()) {
                com.yunke.home.model.db.dao.InteractionMaterialVoiceDao v1_2 = ((com.yunke.home.model.db.table.InteractionMaterialOldEntity) v0_4.next());
                com.yunke.home.model.db.MaterialDatabase$Companion v2_2 = com.yunke.home.model.db.MaterialDatabase.Companion;
                long vtmp19 = v2_2.getInstance().interactionMaterialDao().insert(new com.yunke.home.model.db.table.InteractionMaterialEntity(((long) v1_2.getId()), v1_2.getGroupId(), v1_2.getType(), v1_2.getName(), v1_2.getCreateTime(), v1_2.getUpdateTime(), 0, v1_2.getOrder(), v1_2.getReply(), com.yunke.api.live.model.LivePlatform.DY.getValue(), 64, 0));
                if (v1_2.getUrl().length() > 0) {
                    v2_2.getInstance().interactionMaterialVoiceDao().insert(new com.yunke.home.model.db.table.InteractionMaterialVoiceEntity(0, v1_2.getGroupId(), vtmp19, (((long) v1_2.getDuration()) * 1000), v1_2.getUrl(), v1_2.getSize(), v1_2.getFileName(), v1_2.getCreateTime(), 0, 257, 0));
                }
            }
            com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().interactionMaterialOldDao().deleteAll();
            return kotlin.l.a;
        }
    }
}
