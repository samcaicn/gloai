package com.yunke.home.data;
final class VideoMaterialRepository$deleteGroup$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $groupId;
    int label;

    public VideoMaterialRepository$deleteGroup$2(int p1, kotlin.coroutines.c p2)
    {
        this.$groupId = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.data.VideoMaterialRepository$deleteGroup$2(this.$groupId, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.VideoMaterialRepository$deleteGroup$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v4_1 = new IllegalStateException;
            v4_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v4_1;
        } else {
            kotlin.e.b(p5);
            com.yunke.home.model.db.dao.VideoMaterialDao v5_9 = com.yunke.home.model.db.MaterialDatabase.Companion;
            v5_9.getInstance().videoMaterialGroupDao().deleteVideoMaterialGroup(this.$groupId);
            int v0_4 = this.$groupId;
            com.yunke.home.model.db.dao.VideoMaterialDao v5_4 = v5_9.getInstance().videoMaterialDao().getVideoMaterialListByGroup(this.$groupId).iterator();
            while (v5_4.hasNext()) {
                kotlin.l v1_3 = ((com.yunke.home.model.db.table.VideoMaterialEntity) v5_4.next());
                if (com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().videoMaterialDao().hasFileByGroupId(v1_3.getFilePath(), v0_4) == null) {
                    try {
                        timber.log.Timber$a v2_5 = new java.io.File(v1_3.getFilePath());
                    } catch (kotlin.l v1_6) {
                        timber.log.Timber.a.s(v1_6);
                    }
                    if (v2_5.exists()) {
                        v2_5.delete();
                    }
                }
            }
            com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().videoMaterialDao().deleteVideoMaterialFromGroup(this.$groupId);
            return kotlin.l.a;
        }
    }
}
