package com.yunke.home.data;
final class InteractionMaterialRepository$deleteGroup$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $groupId;
    int label;

    public InteractionMaterialRepository$deleteGroup$2(int p1, kotlin.coroutines.c p2)
    {
        this.$groupId = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.data.InteractionMaterialRepository$deleteGroup$2(this.$groupId, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.InteractionMaterialRepository$deleteGroup$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v2_1 = new IllegalStateException;
            v2_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_1;
        } else {
            kotlin.e.b(p3);
            com.yunke.home.model.db.dao.InteractionMaterialVoiceDao v3_9 = com.yunke.home.model.db.MaterialDatabase.Companion;
            v3_9.getInstance().interactionMaterialGroupDao().deleteGroup(this.$groupId);
            com.yunke.home.model.db.dao.InteractionMaterialVoiceDao v3_4 = v3_9.getInstance().interactionMaterialVoiceDao().getListByGroupId(this.$groupId).iterator();
            while (v3_4.hasNext()) {
                int v1_3 = new java.io.File(((com.yunke.home.model.db.table.InteractionMaterialVoiceEntity) v3_4.next()).getUrl());
                if (v1_3.exists()) {
                    v1_3.delete();
                }
            }
            com.yunke.home.model.db.dao.InteractionMaterialVoiceDao v3_5 = com.yunke.home.model.db.MaterialDatabase.Companion;
            v3_5.getInstance().interactionMaterialDao().deleteByGroupId(this.$groupId);
            v3_5.getInstance().interactionMaterialVoiceDao().deleteByGroupId(this.$groupId);
            return kotlin.l.a;
        }
    }
}
