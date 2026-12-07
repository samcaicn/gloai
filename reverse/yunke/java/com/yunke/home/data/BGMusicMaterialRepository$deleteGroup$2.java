package com.yunke.home.data;
final class BGMusicMaterialRepository$deleteGroup$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic long $groupId;
    int label;

    public BGMusicMaterialRepository$deleteGroup$2(long p1, kotlin.coroutines.c p3)
    {
        this.$groupId = p1;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.data.BGMusicMaterialRepository$deleteGroup$2(this.$groupId, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.BGMusicMaterialRepository$deleteGroup$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v5_1 = new IllegalStateException;
            v5_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v5_1;
        } else {
            kotlin.e.b(p6);
            com.yunke.home.model.db.dao.BGMusicMaterialDao v6_9 = com.yunke.home.model.db.MaterialDatabase.Companion;
            v6_9.getInstance().bgMusicMaterialGroupDao().deleteGroup(this.$groupId);
            long v0_4 = this.$groupId;
            com.yunke.home.model.db.dao.BGMusicMaterialDao v6_4 = v6_9.getInstance().bgMusicMaterialDao().getVoiceMaterialByGroupId(this.$groupId).iterator();
            while (v6_4.hasNext()) {
                kotlin.l v2_2 = ((com.yunke.home.model.db.table.BGMusicMaterialEntity) v6_4.next());
                if (com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().voiceMaterialDao().hasFileByGroupId(v2_2.getFilePath(), v0_4) == null) {
                    try {
                        timber.log.Timber$a v3_5 = new java.io.File(v2_2.getFilePath());
                    } catch (kotlin.l v2_5) {
                        timber.log.Timber.a.s(v2_5);
                    }
                    if (v3_5.exists()) {
                        v3_5.delete();
                    }
                }
            }
            com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().bgMusicMaterialDao().deleteVoiceByGroupId(this.$groupId);
            return kotlin.l.a;
        }
    }
}
