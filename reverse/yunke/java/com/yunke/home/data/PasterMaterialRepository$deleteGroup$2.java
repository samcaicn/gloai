package com.yunke.home.data;
final class PasterMaterialRepository$deleteGroup$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic long $groupId;
    int label;

    public PasterMaterialRepository$deleteGroup$2(long p1, kotlin.coroutines.c p3)
    {
        this.$groupId = p1;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.data.PasterMaterialRepository$deleteGroup$2(this.$groupId, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.PasterMaterialRepository$deleteGroup$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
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
            com.yunke.home.model.db.dao.PasterMaterialDao v4_9 = com.yunke.home.model.db.MaterialDatabase.Companion;
            v4_9.getInstance().pasterMaterialGroupDao().deleteGroup(this.$groupId);
            com.yunke.home.model.db.dao.PasterMaterialDao v4_4 = v4_9.getInstance().pasterMaterialDao().getVoiceMaterialByGroupId(this.$groupId).iterator();
            while (v4_4.hasNext()) {
                try {
                    timber.log.Timber$a v1_2 = new java.io.File(((com.yunke.home.model.db.table.PasterMaterialEntity) v4_4.next()).getFilePath());
                } catch (Throwable v0_10) {
                    timber.log.Timber.a.s(v0_10);
                }
                if (v1_2.exists()) {
                    v1_2.delete();
                }
            }
            com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().pasterMaterialDao().deleteVoiceByGroupId(this.$groupId);
            return kotlin.l.a;
        }
    }
}
