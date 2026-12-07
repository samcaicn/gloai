package com.yunke.home.ui.videobank.add.local;
final class LocalVideoViewModel$deleteVideo$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic long $duration;
    final synthetic int $fileCount;
    final synthetic Integer $groupId;
    final synthetic com.yunke.home.model.db.table.VideoMaterialEntity $videoMaterialEntity;
    int label;
    final synthetic com.yunke.home.ui.videobank.add.local.LocalVideoViewModel this$0;

    public LocalVideoViewModel$deleteVideo$1(Integer p1, com.yunke.home.ui.videobank.add.local.LocalVideoViewModel p2, com.yunke.home.model.db.table.VideoMaterialEntity p3, int p4, long p5, kotlin.coroutines.c p7)
    {
        this.$groupId = p1;
        this.this$0 = p2;
        this.$videoMaterialEntity = p3;
        this.$fileCount = p4;
        this.$duration = p5;
        super(2, p7);
        return;
    }

    public final kotlin.coroutines.c create(Object p9, kotlin.coroutines.c p10)
    {
        return new com.yunke.home.ui.videobank.add.local.LocalVideoViewModel$deleteVideo$1(this.$groupId, this.this$0, this.$videoMaterialEntity, this.$fileCount, this.$duration, p10);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.videobank.add.local.LocalVideoViewModel$deleteVideo$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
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
            timber.log.Timber$a v6_9 = this.$groupId;
            if (v6_9 != null) {
                com.yunke.home.model.db.MaterialDatabase.Companion.get(this.this$0.getApplication()).videoMaterialGroupDao().updateGroup(v6_9.intValue(), this.$fileCount, this.$duration);
            }
            com.yunke.home.model.db.MaterialDatabase.Companion.get(this.this$0.getApplication()).videoMaterialDao().deleteVideoMaterial(this.$videoMaterialEntity.getId());
            try {
                timber.log.Timber$a v6_6 = new java.io.File(this.$videoMaterialEntity.getFilePath());
            } catch (kotlin.l v5_5) {
                timber.log.Timber.a.s(v5_5);
                return kotlin.l.a;
            }
            if (!v6_6.exists()) {
                return kotlin.l.a;
            } else {
                v6_6.delete();
                return kotlin.l.a;
            }
        }
    }
}
