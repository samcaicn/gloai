package com.yunke.home.ui.videobank.add.local;
final class LocalVideoViewModel$deleteGroup$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $groupId;
    int label;
    final synthetic com.yunke.home.ui.videobank.add.local.LocalVideoViewModel this$0;

    public LocalVideoViewModel$deleteGroup$1(com.yunke.home.ui.videobank.add.local.LocalVideoViewModel p1, int p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$groupId = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.videobank.add.local.LocalVideoViewModel$deleteGroup$1(this.this$0, this.$groupId, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.videobank.add.local.LocalVideoViewModel$deleteGroup$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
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
            com.yunke.home.model.db.dao.VideoMaterialDao v3_9 = com.yunke.home.model.db.MaterialDatabase.Companion;
            v3_9.get(this.this$0.getApplication()).videoMaterialGroupDao().deleteVideoMaterialGroup(this.$groupId);
            com.yunke.home.model.db.dao.VideoMaterialDao v3_4 = v3_9.get(this.this$0.getApplication()).videoMaterialDao().getVideoMaterialListByGroup(this.$groupId).iterator();
            while (v3_4.hasNext()) {
                try {
                    timber.log.Timber$a v1_2 = new java.io.File(((com.yunke.home.model.db.table.VideoMaterialEntity) v3_4.next()).getFilePath());
                } catch (Throwable v0_14) {
                    timber.log.Timber.a.s(v0_14);
                }
                if (v1_2.exists()) {
                    v1_2.delete();
                }
            }
            com.yunke.home.model.db.MaterialDatabase.Companion.get(this.this$0.getApplication()).videoMaterialDao().deleteVideoMaterialFromGroup(this.$groupId);
            return kotlin.l.a;
        }
    }
}
